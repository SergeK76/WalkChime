[English](README.md) · [Deutsch](README.de.md) · [Español](README.es.md) · [Français](README.fr.md) · [**Italiano**](README.it.md) · [Português](README.pt.md) · [Русский](README.ru.md) · [हिन्दी](README.hi.md) · [简体中文](README.zh-CN.md)

# WalkChime — il timer che ti aspetta

**Imposta il tempo di riposo. Cammina al tuo ritmo.**

Un timer a intervalli gratuito per Android. Scegli quanto riposare e cammina per tutto il tempo che vuoi. WalkChime registra la durata della passeggiata e avvia il riposo successivo quando tocchi la bandiera di arrivo.

**[Scarica l’APK più recente](https://github.com/SergeK76/WalkChime/releases/latest)** · Android 8.0+ · circa 13 MB · senza accesso a internet, pubblicità o tracciamento

## Perché ho creato WalkChime

Una persona a me cara stava imparando di nuovo a camminare con le stampelle dopo un intervento di protesi all’anca. Doveva alzarsi regolarmente, fare qualche passo e riposarsi di nuovo. Sapevamo quanto doveva durare il riposo. La durata della passeggiata dipendeva da come si sentiva.

Cercavo un timer che ci ricordasse di alzarci e aspettasse la fine della passeggiata. Non trovandone uno adatto, ho creato il mio.

## Come funziona un ciclo

| Fase | Timer a intervalli fissi | WalkChime in modalità passeggiata |
| --- | --- | --- |
| Riposo | Durata prestabilita | Durata prestabilita |
| Inizio passeggiata | All’ora prevista | Il segnale si ripete finché non tocchi «Inizia passeggiata» |
| Durata della passeggiata | Prestabilita | Il cronometro misura il tempo di cammino |
| Riposo successivo | Allo scadere del tempo | Quando tocchi «Termina passeggiata» |

## Modalità normale

Imposta il timer, ad esempio, su 30 minuti. Allo scadere del tempo il segnale si ripete finché non tocchi **OK** nell’app o nella notifica. Inizia così un nuovo conto alla rovescia di 30 minuti. Ripeti il ciclo ogni volta che vuoi.

## Modalità passeggiata

1. Attiva la modalità in **Impostazioni → Passeggiate**. Scegli la durata del riposo e avvia il timer.
2. Al segnale tocca **Inizia passeggiata**. Il segnale si interrompe e parte il cronometro. Sullo schermo e nella notifica vedi il numero della passeggiata di oggi.
3. Tocca la bandiera **Termina passeggiata**. WalkChime salva la passeggiata e avvia subito il riposo successivo.

Oggi puoi camminare due minuti, domani cinque, con le stesse impostazioni.

## Audiolibri durante le passeggiate

Scegli una cartella con audiolibri, podcast o musica. I file vengono riprodotti in ordine mentre cammini. L’audio si ferma a fine passeggiata. Alla passeggiata successiva il lettore torna indietro di 30 secondi per aiutarti a riprendere il filo.

Controlla la riproduzione dal mini lettore, dalla schermata di blocco o dalle cuffie Bluetooth. Durante le chiamate o quando scolleghi le cuffie, l’audio va in pausa. Il cronometro continua a funzionare.

## Cronologia delle passeggiate

Tocca l’icona del grafico per vedere l’ora di inizio e la durata di ogni passeggiata. Confronta il numero di passeggiate e il tempo totale di cammino per giorno, settimana, mese o anno.

## Quando usare WalkChime

* Dopo un intervento o un infortunio, se il medico consiglia di alternare camminate e riposo.
* Per fare passeggiate regolari durante la giornata.
* Per allenamenti e stretching quando conti le ripetizioni.
* Per fare pause dallo schermo durante il lavoro o lo studio.

## Altre funzioni

* **Pausa:** metti in pausa e riprendi il timer dall’app o dalla notifica.
* **Imposta l’intervallo:** scegli ore (`00–23`), minuti (`00–59`) e secondi (`00–59`) con le rotelle oppure usa una preimpostazione. Tieni premuta una preimpostazione per cambiarne la durata. Gli ultimi quattro intervalli avviati compaiono sotto le preimpostazioni per riutilizzarli rapidamente.
* **Scegli i suoni:** ascolta in anteprima i suoni di sistema per sveglia, notifiche e chiamate, oppure scegli un file audio dal dispositivo. Un interruttore separato disattiva il suono senza perdere quello scelto.
* **Vibrazione e flash:** attiva la vibrazione o il flash della fotocamera per gli avvisi. È disponibile anche un test della vibrazione.
* **Controlla lo schermo:** riattiva lo schermo all’inizio di un avviso oppure mantienilo acceso durante il timer.
* **Scegli visualizzazione e tema:** orbita 3D o cifre classiche, tema chiaro o scuro. Funziona sia in verticale sia in orizzontale. Scegli tra sei palette di colori per ogni tema.
* **9 lingue:** inglese, russo, spagnolo, portoghese, tedesco, francese, cinese semplificato, hindi e italiano.
* **Funziona in background:** la fine di ogni giro è programmata come sveglia Android, quindi il segnale arriva puntuale a schermo spento e in risparmio energetico. Un servizio in primo piano mantiene attivo il timer e, se Android chiude l’app, il timer si ripristina.

## Privacy

I dati restano sul tuo dispositivo. L’app funziona senza accesso a Internet, registrazione, pubblicità, abbonamenti, acquisti in-app o analisi dell’utilizzo.

## Installazione

1. **[Scarica l’APK più recente](https://github.com/SergeK76/WalkChime/releases/latest)**
2. Apri l’APK scaricato. Se Android lo richiede, consenti l’installazione da questa fonte.
3. Per migliorare il funzionamento in background, consenti le notifiche e imposta l’uso della batteria di WalkChime su **Senza restrizioni**.

## Sostieni il progetto

Lascia una stella su GitHub, condividi l’app o [proponi un miglioramento o segnala un problema](https://github.com/SergeK76/WalkChime/issues). Mi piacerebbe sapere come usi WalkChime.

## Licenza

[GPL-3.0](LICENSE)

<details>
<summary>Per sviluppatori — compilazione dell’APK, GitHub Actions e struttura del progetto</summary>

## Creare l’APK in locale

Servono JDK 17 e Android SDK Platform 34 con Build Tools 34.0.0. Puoi installare Android SDK tramite Android Studio. Al primo avvio, Gradle Wrapper scarica Gradle 8.7. Se Gradle non trova l’SDK, indica il percorso in `local.properties` nella cartella principale del progetto (`sdk.dir=/percorso/Android/Sdk`). Questo file locale è ignorato da Git.

Esegui dalla cartella principale del progetto:

* macOS / Linux: `./gradlew assembleDebug`
* Windows: `gradlew.bat assembleDebug`

L’APK viene creata in `app/build/outputs/apk/debug/app-debug.apk`.
La compilazione locale sopra è destinata allo sviluppo. Per creare un aggiornamento con la stessa firma di GitHub Actions, usa `prepareReleaseApk` con la chiave del progetto configurata in `~/.android/looptimer/`.
L’APK firmato si trova in `app/build/outputs/distribution/`.

## Scaricare l’APK da GitHub Actions

GitHub avvia la compilazione automaticamente quando aggiorni `main`. Gli APK pubblicati sono disponibili in [Releases](https://github.com/SergeK76/WalkChime/releases). Per avviare una compilazione manuale:

1. Apri la scheda **Actions** e seleziona **Build Android APK**.
2. Fai clic su **Run workflow**, scegli il branch `main` e avvia la compilazione.
3. Dopo la compilazione riuscita, scarica l’artefatto `WalkChime_<version>`. Contiene `WalkChime_<version>.apk`.
4. Estrai l’archivio sul dispositivo Android e installa l’APK. Android potrebbe chiederti di consentire l’installazione da questa fonte.
5. Per migliorare il funzionamento in background, consenti le notifiche e imposta l’uso della batteria di WalkChime su **Senza restrizioni**.

## Struttura del progetto

* `app/src/main/java/io/github/sergek76/looptimer/` — schermata, servizio timer, impostazioni e traduzioni.
* `app/src/main/res/` — risorse Android e icona dell’app.
* `gradle/wrapper/`, `gradlew` e `gradlew.bat` — Gradle Wrapper.
* `.github/workflows/build_apk.yml` — workflowe per creare l’APK.

</details>
