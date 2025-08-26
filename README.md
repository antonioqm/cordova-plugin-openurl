# cordova-plugin-openurl

Plugin Cordova moderno para abrir outros apps no **iOS** e **Android**, com fallback seguro para evitar crashes.

## 📦 Instalação

```sh
cordova plugin add ./cordova-plugin-openurl
```

## 🚀 Uso

```js
cordova.plugins.openurl.open(
  'itms-beta://', // Exemplo iOS (TestFlight)
  () => {
    console.log('✅ App aberto com sucesso');
  },
  (err) => {
    console.warn('⚠️ Falha ao abrir, caindo no fallback:', err);
    // Fallback seguro → exemplo com Safari / Play Store
    window.open('https://testflight.apple.com/', '_system');
  }
);
```

## 📱 Exemplos de URLs

### iOS
- `itms-beta://` → abre TestFlight
- `com.apple.TestFlight://` → esquema alternativo
- `itms-apps://apps.apple.com/br/app/id1437169411` → abre App Store

### Android
- `market://details?id=br.com.seuapp` → abre Play Store direto
- `https://play.google.com/store/apps/details?id=br.com.seuapp` → abre no navegador
- `intent://scan/#Intent;scheme=zxing;package=com.google.zxing.client.android;end` → Intent customizado

## 🔑 Segurança / Fallback
- No **iOS**, se `UIApplication.shared.open` não conseguir abrir, o plugin retorna `ERROR` (não crasha).  
- No **Android**, é usado `resolveActivity` antes de chamar `startActivity`. Se não houver app para tratar a URL, retorna `ERROR` também.

## 🛠 Suporte
- ✅ iOS (API moderna `UIApplication.shared.open`)
- ✅ Android (Intent seguro com fallback)
