# NEXUS Messenger

A privacy-first, decentralized Android messenger project.

## Vision
- Cryptographic identity without mandatory phone numbers
- Peer-to-peer communication, with encrypted relay as an optional fallback
- Offline-first message experience
- Animated spatial node navigation

## Current milestone
**Milestone 0 — UI scaffold.** This repository currently contains a native Android Compose starter and animated node-menu prototype. It is not yet a working secure messenger: networking, cryptographic identity, key exchange, and encrypted message storage are future implementation tasks.


## Stack
- Kotlin / Android
- Jetpack Compose + Material 3
- Gradle Kotlin DSL

## Build
Open in an Android-compatible IDE or use an Android SDK/Gradle environment and run `./gradlew assembleDebug`.

## Security notice
Do not use this scaffold for private or sensitive communication. Security features are not implemented yet.
