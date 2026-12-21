# NEXUS TOP LYRICS

Transparent top-of-screen lyrics for Android TV (Android 9 / ARMv7).

## Broad player compatibility

The app does not use a player package-name whitelist. It monitors all active Android MediaSessions exposed to the system, prioritizes sessions that are playing and have a track title, and reads title, artist, album and duration. When a player publishes a standard Android transport/media notification but its MediaSession metadata is incomplete, the notification listener provides a secondary title/artist/album fallback.

The app searches the public LRCLIB API over HTTPS, prefers synchronized LRC lyrics, falls back to plain lyrics, and follows the MediaSession playback clock when one is available. A local LRC import remains available.

**Compatibility limitation:** Android does not provide a universal way to inspect every app's audio. A player that exposes neither a readable MediaSession nor a standard transport notification cannot be identified by this method. Notification-only fallback can identify the song but may not provide accurate playback timing. Microphone/audio fingerprint recognition is not included. Internet access is required for online lookup.

## TV setup

1. Install the debug APK from the GitHub Actions artifact.
2. Grant Display over other apps.
3. Grant Notification access to NEXUS TOP LYRICS.
4. Start the overlay service, then play music in the target player.

Package: com.nexus.toplyrics. Minimum API 23, target API 28.
