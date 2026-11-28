# NEXUS Development Roadmap

## Milestone 0 — Android UI scaffold
- [x] Kotlin + Compose project structure
- [x] Animated node navigation prototype
- [ ] CI build verification

## Milestone 1 — Identity & local data
- [ ] Key generation and secure key storage
- [ ] Identity QR export/import
- [ ] Encrypted local database

## Milestone 2 — Peer transport
- [ ] LAN peer discovery
- [ ] Connection negotiation
- [ ] Authenticated encrypted channel
- [ ] Direct message transport

## Milestone 3 — Messenger features
- [ ] Conversation list and chat screen
- [ ] Message persistence and retry queue
- [ ] Group conversation foundations
- [ ] Attachments and voice messages

## Milestone 4 — Spatial interface
- [ ] 3D menu scene and gestures
- [ ] Node state visualization
- [ ] Chat transitions and reduced-motion option

## Security and architecture principles
- Never invent cryptographic protocols; use reviewed libraries.
- Do not store chat payloads on a blockchain.
- Relays, if added, must forward ciphertext only and be optional.
- Document limitations, metadata risks, and threat model before beta.
