# TargetingTo

## Plugin

O TargetingTo adiciona um visualizador de alvos: ao olhar para um bloco, item ou entidade dentro do alcance, o jogador vê seu nome ou identificador e o pacote de assets ao qual pertence. Quando disponível, o HUD também exibe o ícone do alvo.

O comando `/target` envia ao chat as informações do alvo atual.

## Project Structure

```text
src/
└── main/
    ├── java/sweet/TargetingTo/
    │   ├── commands/       # Comandos do plugin
    │   ├── components/     # Estado do alvo de cada jogador
    │   ├── handlers/       # Leitura e apresentação dos dados do alvo
    │   ├── hud/            # HUD do visualizador
    │   ├── systems/        # Sistemas de inicialização e atualização
    │   └── TargetingToPlugin.java
    └── resources/
        ├── Common/UI/      # Página e imagens do HUD
        └── manifest.json   # Metadados e dependências do plugin
```

O projeto usa Gradle para compilação e empacotamento.

## License -  MIT

A licença MIT permite usar, modificar e distribuir o projeto, inclusive em criações próprias e com fins comerciais, sem royalties. É necessário manter os avisos de copyright e o texto da licença. Ela não limita a renda obtida com essas criações e fornece o software sem garantia.
