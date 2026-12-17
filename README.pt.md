[English](README.md) · [Deutsch](README.de.md) · [Español](README.es.md) · [Français](README.fr.md) · [Italiano](README.it.md) · [**Português**](README.pt.md) · [Русский](README.ru.md) · [हिन्दी](README.hi.md) · [简体中文](README.zh-CN.md)

# WalkChime — o temporizador que espera por você

**Defina o tempo de descanso. Caminhe no seu ritmo.**

Um temporizador de intervalos gratuito para Android. Escolha quanto tempo descansar e caminhe pelo tempo que quiser. O WalkChime registra a duração da caminhada e inicia o próximo descanso quando você toca na bandeira de chegada.

**[Baixe o APK mais recente](https://github.com/SergeK76/WalkChime/releases/latest)** · Android 8.0+ · cerca de 13 MB · sem acesso à internet, anúncios ou rastreamento

## Por que criei o WalkChime

Uma pessoa próxima a mim estava reaprendendo a andar de muletas após colocar uma prótese de quadril. Precisava se levantar regularmente, andar um pouco e voltar a descansar. Já sabíamos quanto tempo duraria o descanso. O tempo de caminhada dependia de como ela se sentia.

Procurei um temporizador que nos lembrasse de levantar e aguardasse o fim da caminhada. Como não encontrei um que atendesse a essa necessidade, criei o meu.

## Como funciona um ciclo

| Etapa | Temporizador com intervalos fixos | WalkChime no modo caminhada |
| --- | --- | --- |
| Descanso | Duração predefinida | Duração predefinida |
| Início da caminhada | No horário previsto | O alerta se repete até você tocar em “Iniciar caminhada” |
| Duração da caminhada | Predefinida | O cronômetro mede o tempo de caminhada |
| Próximo descanso | Quando o tempo acaba | Quando você toca em “Terminar caminhada” |

## Modo normal

Defina um intervalo de 30 minutos, por exemplo. Quando o tempo acabar, o alerta se repetirá até você tocar em **OK** no aplicativo ou na notificação. Começa então uma nova contagem de 30 minutos. Repita quantas vezes quiser.

## Modo caminhada

1. Ative o modo em **Configurações → Caminhadas**. Escolha o tempo de descanso e inicie o temporizador.
2. Quando o alerta tocar, toque em **Iniciar caminhada**. O alerta para e o cronômetro começa a contar. A tela e a notificação mostram o número da caminhada do dia.
3. Toque na bandeira **Terminar caminhada**. O WalkChime salva a caminhada e inicia o próximo descanso na hora.

Caminhe dois minutos hoje e cinco amanhã com as mesmas configurações.

## Audiolivros durante a caminhada

Escolha uma pasta com audiolivros, podcasts ou músicas. Os arquivos tocam em ordem enquanto você caminha. O áudio para ao terminar a caminhada. Na próxima, o reprodutor volta 30 segundos para você retomar o fio da história.

Controle a reprodução pelo miniplayer, pela tela de bloqueio ou pelos fones Bluetooth. O áudio pausa durante chamadas ou ao desconectar os fones. O cronômetro continua contando.

## Histórico de caminhadas

Toque no ícone do gráfico para ver o horário de início e a duração de cada caminhada. Compare o número de caminhadas e o tempo total caminhando por dia, semana, mês ou ano.

## Quando usar o WalkChime

* Durante a recuperação de uma cirurgia ou lesão, se o médico recomendar alternar caminhada e descanso.
* Para caminhar regularmente ao longo do dia.
* Para exercícios e alongamentos em que você conta repetições.
* Para fazer pausas longe da tela durante o trabalho ou os estudos.

## Mais recursos

* **Pausa:** pause e retome o temporizador no app ou pela notificação.
* **Configure o intervalo:** escolha horas (`00–23`), minutos (`00–59`) e segundos (`00–59`) nos seletores ou use uma predefinição. Toque e segure uma predefinição para alterar o tempo. Os quatro últimos intervalos iniciados aparecem abaixo das predefinições para reutilização rápida.
* **Escolha os sons:** ouça sons do sistema para alarme, notificação e toque, ou selecione um arquivo de áudio do dispositivo. Um interruptor separado desativa o som sem perder o toque escolhido.
* **Vibração e flash:** ative a vibração ou o flash da câmera para os alertas. Há também um teste de vibração.
* **Controle a tela:** acenda a tela quando um alerta começar ou mantenha-a ligada durante o temporizador.
* **Escolha a aparência:** órbita 3D ou números clássicos, tema claro ou escuro. Funciona na vertical e na horizontal. Escolha entre seis paletas de cores para cada tema.
* **9 idiomas:** inglês, russo, espanhol, português, alemão, francês, chinês simplificado, hindi e italiano.
* **Funciona em segundo plano:** o fim de cada volta é agendado como alarme do Android, então o sinal chega na hora com a tela apagada e na economia de bateria. Um serviço em primeiro plano mantém o temporizador e, se o Android fechar o app, o temporizador se restaura.

## Privacidade

Seus dados ficam no dispositivo. O aplicativo funciona sem acesso à internet, cadastro, anúncios, assinaturas, compras no aplicativo ou análise de uso.

## Instalação

1. **[Baixe o APK mais recente](https://github.com/SergeK76/WalkChime/releases/latest)**
2. Abra o APK baixado. Se o Android pedir, permita a instalação dessa fonte.
3. Para o temporizador funcionar melhor em segundo plano, permita notificações e defina o uso de bateria do WalkChime como **Sem restrições**.

## Apoie o projeto

Dê uma estrela no GitHub, compartilhe o aplicativo ou [sugira uma melhoria ou relate um problema](https://github.com/SergeK76/WalkChime/issues). Gostaria de saber como você usa o WalkChime.

## Licença

[GPL-3.0](LICENSE)

<details>
<summary>Para desenvolvedores — geração do APK, GitHub Actions e estrutura do projeto</summary>

## Gerar o APK localmente

Você precisa do JDK 17 e do Android SDK Platform 34 com Build Tools 34.0.0. Instale o SDK do Android pelo Android Studio. Na primeira execução, o Gradle Wrapper baixa o Gradle 8.7. Se o Gradle não encontrar o SDK, informe o caminho em `local.properties` na raiz do projeto (`sdk.dir=/caminho/para/Android/Sdk`). Esse arquivo local é ignorado pelo Git.

Execute na raiz do projeto:

* macOS / Linux: `./gradlew assembleDebug`
* Windows: `gradlew.bat assembleDebug`

O APK será criado em `app/build/outputs/apk/debug/app-debug.apk`.
A compilação local acima é para desenvolvimento. Para criar uma atualização com a mesma assinatura do GitHub Actions, use `prepareReleaseApk` com a chave do projeto configurada em `~/.android/looptimer/`.
O APK assinado fica em `app/build/outputs/distribution/`.

## Baixar o APK pelo GitHub Actions

O GitHub compila automaticamente quando a branch `main` é atualizada. Os APKs publicados estão em [Releases](https://github.com/SergeK76/WalkChime/releases). Para iniciar uma compilação manual:

1. Abra a aba **Actions** e selecione **Build Android APK**.
2. Clique em **Run workflow**, escolha a branch `main` e inicie a compilação.
3. Após a compilação bem-sucedida, baixe o artefato `WalkChime_<version>`. Ele contém `WalkChime_<version>.apk`.
4. Extraia o arquivo no dispositivo Android e instale o APK. O Android pode pedir permissão para instalar dessa origem.
5. Para o temporizador funcionar melhor em segundo plano, permita notificações e defina o uso de bateria do WalkChime como **Sem restrições**.

## Estrutura do projeto

* `app/src/main/java/io/github/sergek76/looptimer/` — tela, serviço do temporizador, configurações e traduções.
* `app/src/main/res/` — recursos do Android e ícone do app.
* `gradle/wrapper/`, `gradlew` e `gradlew.bat` — Gradle Wrapper.
* `.github/workflows/build_apk.yml` — workflow para gerar o APK.

</details>
