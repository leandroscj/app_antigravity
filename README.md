# Antigravity Remote (Android)

App Android simples e exclusivo para uso pessoal, exibindo o [Antigravity Remote](https://antigravity.google.com/remote) em uma WebView dedicada com o ícone oficial do Antigravity.

## Recursos

- WebView em tela cheia apontando para `https://antigravity.google.com/remote`
- Suporte a cookies e autenticação Google no próprio WebView
- Barra de progresso no carregamento, suporte ao botão Voltar e tela de fallback offline com botão de recarregar
- Ícone oficial do Antigravity em todas as densidades (`mipmap-*`) e Adaptive Icon (`mipmap-anydpi-v26`)

## CI/CD & GitFlow

O projeto usa GitHub Actions ([`.github/workflows/android.yml`](.github/workflows/android.yml)) com o fluxo:

- `feature/*` → build (`assembleDebug` + `testDebugUnitTest`) → PR automático para `develop`
- `develop` → build → bump automático de versão (`versionCode` / SemVer) em `release/vX.Y.Z` + PR para `main`
- `main` → build → publicação automática de GitHub Release `vX.Y.Z` com o `antigravity_debug.apk` anexado
