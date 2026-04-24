# Server-Core

2017/2018 Minecraft server core plugin that provides network-wide APIs, commands, and shared systems for player data, cosmetics, stats, clans, coins, NPCs, holograms, and server status.

## What It Does

- Exposes reusable APIs for chat, clans, coins, countries, custom packets, disguises, grades, holograms, NPCs, player data, spells, stats, status, and worlds.
- Provides server commands for packet/world teleport helpers, reload handling, settings, ping checks, NPC creation, and disguise control.
- Centralizes shared network features used by lobby and game-mode plugins.
- Acts as a later-generation core layer compared to older network-core projects.

## Repository Layout

- `src/info/techwizmatt/ServerCore/API/` - shared network APIs and service helpers.
- `src/info/techwizmatt/ServerCore/commands/` - administrative and utility command handlers.
- `plugin.yml` - Bukkit plugin metadata and command declarations.

## Tech Stack

- Java
- Bukkit/Spigot-style plugin APIs
- Shared Minecraft network backend utilities

## Status

Archived 2017/2018 server-core project. It is retained as historical reference for network-wide Minecraft infrastructure.
