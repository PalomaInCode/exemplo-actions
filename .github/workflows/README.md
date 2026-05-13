# Workflows

Este diretório armazena os arquivos de configuração do GitHub Actions (workflows) para o repositório.

Coloque aqui arquivos YAML (*.yml) como `ci.yml` ou `build.yml` para definir pipelines de CI/CD.

O repositório já inclui um workflow de CI: `.github/workflows/ci.yml`. Ele é acionado em push ou pull request para a branch `main` e compila o projeto usando Maven com JDK 17; verifique as execuções em GitHub > Actions para visualizar logs e status.
