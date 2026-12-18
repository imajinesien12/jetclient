# Jet Client (Fabric) — Minecraft 1.21.4

Hanya menampilkan informasi / mengubah opsi bawaan game. Tidak ada cheat (tanpa killaura, reach hack, x-ray, dll).

## Build
1. JDK 21 + IntelliJ IDEA.
2. Buka https://fabricmc.net/develop, pilih 1.21.4, samakan angka di `gradle.properties` (yarn_mappings, loader_version,
   fabric_version) dan versi Loom di `build.gradle` dengan template resminya. Salin `gradlew`, `gradlew.bat`, folder `gradle/`.
3. `./gradlew build` -> jar di `build/libs/` (yang tanpa `-sources`). Taruh di folder mods bersama Fabric API.
4. Di game: **Right Shift** atau **M** = buka menu (Right Shift lagi = tutup). Ganti tombol di Options > Controls > Jet Client. C = zoom, P = set waypoint, Y/U/I/O = emote.

## Modul (28)
- PvP: CPS, Keystrokes (keyboard + mouse), Combo, Reach, Hitboxes, Armor (ikon asli), Potion, Target HUD
- Crystal: Crystal Items, Totem Pop Counter, Crystal CPS, Damage Indicator, Alert HP Rendah
- Survival: Koordinat, Jam & Hari, Waypoint, Alert Durability, Batas Chunk
- Roleplay: Emote, Chat RP (timestamp), Mode Sinematik
- Visual: Fullbright (efek night vision lokal)
- Performa: Mode Hemat (partikel minimal, tanpa bayangan/awan, HUD tanpa latar), FPS Limit 60
- Utility: FPS, Ping, Toggle Sprint, Zoom

## Belum dipindahkan dari preview
Motion Blur dan Crosshair Warna (butuh shader/render kustom, tidak aman untuk VulkanMod), Freelook (butuh mixin kamera),
Nametag RP (butuh mixin renderer), Hit Flash, slider per modul, editor posisi HUD, Entity Culling (sudah ada di VulkanMod).

## Status
BELUM dikompilasi atau diuji. Dua mixin (PopMixin, ChatStampMixin) dan beberapa pemanggilan (`debugRenderer.toggleShowChunkBorder`,
`setRenderHitboxes`) memakai nama Yarn 1.21.4 dari ingatan; kirim pesan error build ke Claude bila ada yang tidak cocok.
Versi lain (1.20.1 sampai 1.21.11) perlu Stonecutter karena API HUD/input berubah.
