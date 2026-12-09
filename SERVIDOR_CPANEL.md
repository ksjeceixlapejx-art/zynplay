# Configuração do Servidor cPanel - Hostinger

## Visão Geral
O aplicativo ZynPlay suporta duas formas de carregar conteúdo:
1. **M3U8 (HLS)**: URL de playlist M3U8 hospedada no servidor
2. **XC API (IPTV)**: API Xtream Codes hospedada no servidor

## Configuração no cPanel

### 1. Criar conta de hospedagem
- Acesse o painel da Hostinger
- Crie um domínio (ex: play.zynplay.com)
- Ative o cPanel

### 2. Estrutura de pastas no servidor
```
/public_html/
├── streams/          # Arquivos M3U8 e segmentos TS
├── api/              # Endpoints XC API (player_api.php)
├── posters/          # Imagens dos filmes/séries
├── hls/              # Playlists HLS convertidas
├── downloads/        # APKs para atualização
└── version.json      # Arquivo de versão
```

### 3. Configurar XC API (Xtream Codes)
1. Baixe o painel XC (Xtream Codes UI) ou use uma alternativa como Streama
2. Instale no cPanel via Softaculous ou upload manual
3. Configure a URL base: `https://seudominio.com:8080`
4. Crie usuários e senha para autenticação
5. Os endpoints serão:
   - `https://seudominio.com/player_api.php?username=USER&password=PASS&action=get_live_streams`
   - `https://seudominio.com/player_api.php?username=USER&password=PASS&action=get_vod_streams`

### 4. Configurar HLS (M3U8)
1. Coloque os arquivos `.m3u8` e segmentos `.ts` na pasta `/streams/`
2. Configure CORS no `.htaccess`:
```apache
<IfModule mod_headers.c>
    Header set Access-Control-Allow-Origin "*"
    Header set Access-Control-Allow-Methods "GET, POST, OPTIONS"
    Header set Access-Control-Allow-Headers "Content-Type"
</IfModule>
```

### 5. Configurar SSL
- Ative o SSL gratuito (Let's Encrypt) no cPanel
- Force HTTPS em todas as requisições

### 6. Configurar sistema de atualização automática
1. Crie a pasta `/downloads/` no `/public_html/`
2. Faça upload do APK compilado (ZynPlay.apk) para `/downloads/`
3. Crie o arquivo `version.json` na raiz (`/public_html/version.json`) com:
```json
{
  "version": "1.1",
  "versionCode": 2,
  "url": "https://seudominio.com/downloads/ZynPlay.apk",
  "notes": "Descrição da nova versão"
}
```
4. No app, acesse **Configurações** → toque em **Atualizar Agora**
5. O app baixará o APK e solicitará permissão de instalação

### 7. Testar no aplicativo
1. Abra o ZynPlay
2. Toque em "Lista"
3. Escolha "M3U8" e cole a URL da playlist
   OU escolha "XC API" e preencha servidor, usuário e senha
4. Salve e acesse a grade de canais/filmes/séries

## Formato da lista M3U8
```
#EXTM3U
#EXTINF:-1 tvg-id="canal1" tvg-name="Canal 1" tvg-logo="https://seudominio.com/posters/canal1.png" group-title="TV Ao Vivo",Canal 1
https://seudominio.com/streams/canal1.m3u8
```

## Formato da XC API
- **Live Streams**: `action=get_live_streams`
- **VOD (Filmes)**: `action=get_vod_streams` com `category_id` para filmes
- **Séries**: `action=get_series`
- **Info do Stream**: `action=get_live_info&stream_id=ID`

## Segurança
- Use senhas fortes para os usuários XC
- Limite o número de conexões simultâneas
- Implemente tokens de autenticação para M3U8
- Monitore o uso de banda no cPanel
- Mantenha o `version.json` atualizado após cada nova versão do APK
