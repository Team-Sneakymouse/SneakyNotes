# SneakyNotes

A Minecraft Paper plugin for creating temporary floating notes using Text Display entities.

## Features
- Create notes with `/note [text]`
- Configurable display settings (billboard, background, transformations, etc.)
- Notes persist for the current session only (cleaned up on chunk load if from a previous session)
- Admin tools to identify note creators and remove nearby notes
- Fully configurable messages and settings

## Commands
- `/note [text]` - Create a note at your current location.
- `/note remove` or `/note delete` - Remove the nearest note.
- `/noteadmin who` - Show the creator of the nearest note.
- `/noteadmin remove [radius]` - Remove the nearest note within the specified radius (defaults to config value).
- `/noteadmin reload` - Reload the plugin configuration.

## Permissions
- `sneakynotes.command.note` - Allows use of `/note` (default: op)
- `sneakynotes.admincommand.noteadmin` - Allows use of `/noteadmin` (default: op)
- `sneakynotes.notespy` - Receive notifications when players create notes (default: op)

## Configuration
The `config.yml` allows you to customize:
- `note-settings`: Billboard type, background color, shadow, see-through, alignment, and opacity.
- `transformations`: Default scale and translation for the notes.
- `remove-radius`: Default radius for the remove command.
- `messages`: All plugin messages with MiniMessage (Adventure) support.

## The admins' record
Notes themselves are gone after a restart, so each one is reported with SneakyUtils' `ChronicleEvent` (needs SneakyUtils
`2026.11.27-07ba26b73cd3` or newer on the server), and SneakyChronicle stores it where that plugin runs. The type id is
a contract for the record's readers: never rename it.

| Type | When | Actor | Text |
|--|--|--|--|
| `sneakynotes.note_placed` | `/note` placed a note | the player | what they typed, as placed: cut to the character limit, without the configured prefix |

The place is where the player stands, which is where the note is. It names no hearers: a note is read later. Removing a
note isn't reported.
