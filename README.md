# NEXUS TOP LYRICS

Transparent top-of-screen lyrics for Android TV (Android 9 / ARMv7).

## Automatic matching
The app reads the active Android MediaSession metadata (track title, artist, album and duration), then searches the public LRCLIB API over HTTPS. It prefers synchronized LRC lyrics and falls back to plain lyrics. Synchronized lines follow the media session playback clock. Track changes trigger a new lookup. A local LRC import remains available as a fallback.

This is metadata-based recognition, not microphone/audio fingerprint recognition. A music player must publish a MediaSession and expose track metadata. Some players, radio streams and DRM apps do not; those cannot be matched automatically by this method. Internet access is required for online lookup.

## TV setup
1. Install the debug APK from the GitHub Actions artifact.
2. Grant Display over other apps.
3. Grant Notification access to NEXUS TOP LYRICS.
4. Start the overlay service, then play music in a MediaSession-compatible player.

Package: com.nexus.toplyrics. Minimum API 23, target API 28.
