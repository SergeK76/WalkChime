package io.github.sergek76.looptimer

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TimerMathTest {

    private fun session(
        lapStart: Long = 1_000L,
        interval: Long = 60_000L,
        pausedAt: Long? = null,
        waitingSince: Long? = null,
        savedAt: Long = 5_000L
    ) = SavedSession(interval, 2, lapStart, 0L, 0L, pausedAt, waitingSince, savedAt)

    @Test
    fun restoreState_walking() {
        val walking = session().copy(walkStartElapsed = 1L)
        assertEquals(RestoreState.WALKING, restoreState(walking, now = 9_000L))
    }

    @Test
    fun activeElapsed_excludesPausesAndWaiting() {
        assertEquals(50_000L, activeElapsed(now = 80_000L, sessionStart = 10_000L, accumulatedPausedMs = 20_000L))
        assertEquals(0L, activeElapsed(now = 5_000L, sessionStart = 10_000L, accumulatedPausedMs = 0L))
    }

    @Test
    fun pause_shiftsLapEndByPauseLength() {
        // круг начался в 0, пауза с 10 до 25 секунды → конец круга сдвигается на 15 секунд
        val (lapStart, paused) = shiftAfterPause(lapStart = 0L, accumulatedPausedMs = 3_000L, pausedAt = 10_000L, now = 25_000L)
        assertEquals(15_000L, lapStart)
        assertEquals(18_000L, paused)
    }

    @Test
    fun restore_rejectedAfterReboot() {
        val saved = session().copy(bootCount = 8)
        assertFalse(canRestore(saved, 1_000L, 9, 0L))
        assertFalse(canRestore(saved, 600_000L, 9, 0L))
        assertFalse(canRestore(saved.copy(walkStartElapsed = 1L), 600_000L, 9, 0L))
    }

    @Test
    fun restore_sameBootIgnoresWallClockChanges() {
        val saved = session().copy(bootCount = 8, savedAtEpochMs = 100_000L)
        assertTrue(canRestore(saved, 20_000L, 8, 999_000L))
        assertFalse(canRestore(saved, 1_000L, 8, 999_000L))
        assertFalse(canRestore(null, 20_000L, 8, 999_000L))
        assertFalse(canRestore(saved.copy(intervalMs = 0L), 20_000L, 8, 999_000L))
    }

    @Test
    fun restore_legacyOrUnavailableCounterRequiresConsistentClocks() {
        val saved = session().copy(savedAtEpochMs = 100_000L)
        assertTrue(canRestore(saved, 20_000L, 8, 115_000L))
        assertFalse(canRestore(saved, 20_000L, 8, 415_000L))
        assertTrue(canRestore(saved.copy(bootCount = 8), 20_000L, null, 115_000L))
        assertFalse(canRestore(session(), 20_000L, null, 115_000L))
    }

    @Test
    fun restore_picksRightState() {
        assertEquals(RestoreState.COUNTING, restoreState(session(), now = 30_000L))
        assertEquals(RestoreState.LAP_ENDED_WHILE_AWAY, restoreState(session(), now = 61_000L))
        assertEquals(RestoreState.PAUSED, restoreState(session(pausedAt = 20_000L), now = 90_000L))
        assertEquals(RestoreState.WAITING_OK, restoreState(session(waitingSince = 61_000L), now = 90_000L))
    }
}
