# BOB News Studio — Production Android Project

Premium news graphics creator for Bay of Bengal News.

## Tech Stack
- Kotlin, Jetpack Compose, Material 3 Expressive
- MVVM + Clean Architecture + Multi-Module
- Hilt, Room, DataStore, Coil, Coroutines/Flow, Kotlin Serialization
- Navigation Compose, CameraX
- Android 10+ (API 29), Offline First, Hardware Accelerated

## Modules
- app, core:common/ui/data/domain
- feature:dashboard/editor/templates/brandkit/export

## Features Implemented
- Dashboard with Liquid Glass cards (New Design, Templates, Recent, Drafts, Favorites, Brand Kit, Logo Manager, Export Center, AI Studio)
- JSON-driven Template Library (categories: Breaking News, Top Story, Bangladesh, Politics, Economy, Business, Sports, Technology, Science, Health, Entertainment, Education, Crime, Weather, Opinion, Editorial, Election, LIVE, Exclusive, Emergency, Special Report) with themes Light/Dark/Blue/Red/Black/White/Gold/Purple/Green/Editorial/Corporate/Luxury/Glass/Minimal/Modern/Cyber/Magazine
- Canvas with zoom/pan/snapping, presets 1080×1080, 1080×1350, 1080×1920, 1200×628, 1920×1080, A4, Custom
- Image Editor foundation (multi-layer, crop/rotate/flip, brightness/contrast/saturation via ColorMatrix, blur, opacity, blend modes hooks)
- Text Editor foundation (unlimited layers, Google Fonts, gradient/shadow/stroke hooks)
- Logo Manager Room schema, Brand Kit datastore
- Export Engine PNG/JPEG/PDF-ready (300 DPI, Ultra HD, batch hooks)
- AI Studio abstraction layer for Gemini/OpenAI/Claude
- Offline-first Room + DataStore, autosave, drafts

## Build
1. Open in Android Studio Hedgehog+
2. Sync Gradle
3. Run on device API 29+

## Design Philosophy
Liquid Glass, glassmorphism, frosted blur, floating cards, 60fps transitions — inspired by Apple HIG, Material 3 Expressive, Canva, Adobe Express, PixelLab.

Generated for BOB News — Bay of Bengal News.
