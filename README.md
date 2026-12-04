# Exercício - Android Studio

**Aluno:** Levi Ribeiro da Cruz
**Turma:** Programação de Aplicativos - Noite (101662 - NOITE) - SENAI

App Android em **Java** com três telas, comparando duas formas de devolver informação para a tela inicial.

## Telas

| Tela | O que faz | Como devolve o dado |
|---|---|---|
| **Home** (`MainActivity`) | Campo para o nome, botão para abrir a Second e botão para abrir a Third (ambos enviam o nome). Mostra dois textos de resposta. | — |
| **Second** (`SecondActivity`) | Saúda o usuário pelo nome e pede a **cidade**. | Abre a Home de novo com `startActivity` (sem `setResult` e sem `finish`). A cidade aparece no **primeiro** texto de resposta. |
| **Third** (`ThirdActivity`) | Saúda o usuário pelo nome e pede a **cor favorita**. | `setResult(RESULT_OK, ...)` seguido de `finish()`. A Home abre a Third por um **launcher** (`registerForActivityResult`) declarado como campo da classe, e a cor aparece no **segundo** texto de resposta. |

Se o usuário sair da Third pelo botão **Voltar** do sistema, a Home recebe `RESULT_CANCELED` e mostra **"Nenhuma cor escolhida"**.

## Comparação das duas formas

- **Second (startActivity):** a Second não "responde" à Home; ela simplesmente abre a Home de novo levando a cidade num extra. Para não empilhar uma Home nova, a Intent usa `FLAG_ACTIVITY_CLEAR_TOP | FLAG_ACTIVITY_SINGLE_TOP` e a Home (`launchMode="singleTop"`) recebe o dado em `onNewIntent`, mantendo o que já estava na tela.
- **Third (launcher):** é o jeito recomendado para "pedir um resultado". A Home registra o launcher, abre a Third com `launch(...)` e recebe o resultado num callback, com o código (`RESULT_OK` / `RESULT_CANCELED`) e os dados.

## Detalhes

- As três Activities estão registradas no `AndroidManifest.xml`.
- Campos vazios mostram erro no próprio campo em vez de fechar o app.
- Os textos de resposta são preservados ao girar a tela (`onSaveInstanceState`).

## Como rodar

1. Abrir a pasta do projeto no Android Studio (File > Open).
2. Aguardar o Gradle sincronizar.
3. Executar em um emulador ou celular (Android 7.0 / API 24 ou superior).

Estrutura principal:

```
app/src/main/
├── AndroidManifest.xml
├── java/br/senai/levi/atividadeandroid/
│   ├── MainActivity.java
│   ├── SecondActivity.java
│   └── ThirdActivity.java
└── res/
    ├── layout/ (activity_main.xml, activity_second.xml, activity_third.xml)
    └── values/ (strings.xml, themes.xml)
```
