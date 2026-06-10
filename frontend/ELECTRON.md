# Empacotar como app Electron

Este projeto roda como app web no preview. Para gerar o executável desktop:

```bash
npm install --save-dev electron @electron/packager
npx vite build
npx @electron/packager . "ListaItens" \
  --platform=linux --arch=x64 \
  --out=electron-release --overwrite \
  --ignore='node_modules' --ignore='^/src' \
  --ignore='^/public' --ignore='^/electron-release'
```

Troque `--platform` por `darwin` (macOS) ou `win32` (Windows).

Antes do build, certifique-se que `vite.config.ts` use `base: './'` para que os assets carreguem via `file://`.
