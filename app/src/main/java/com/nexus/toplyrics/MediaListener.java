package com.nexus.toplyrics;

import android.app.Notification;
import android.os.Bundle;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.media.MediaMetadata;

/**
 * System-wide media notification fallback.
 * MediaSession remains the preferred source; transport notifications cover
 * players that publish a media notification but expose incomplete sessions.
 */
public class MediaListener extends NotificationListenerService {
    @Override public void onListenerConnected() {
        super.onListenerConnected();
        LyricsService.refreshMedia(this);
    }

    @Override public void onNotificationPosted(StatusBarNotification sbn) {
        readMediaNotification(sbn);
        LyricsService.refreshMedia(this);
    }

    @Override public void onNotificationRemoved(StatusBarNotification sbn) {
        if (sbn != null && sbn.getPackageName().equals(MainActivity.notificationPackage)) {
            MainActivity.notificationMetadata = null;
            MainActivity.notificationPackage = null;
        }
        LyricsService.refreshMedia(this);
    }

    private void readMediaNotification(StatusBarNotification sbn) {
        if (sbn == null || sbn.getNotification() == null) return;
        Notification n = sbn.getNotification();
        if (!Notification.CATEGORY_TRANSPORT.equals(n.category)) return;
        Bundle e = n.extras;
        if (e == null) return;

        CharSequence title = e.getCharSequence(Notification.EXTRA_TITLE);
        CharSequence artist = e.getCharSequence(Notification.EXTRA_TEXT);
        CharSequence album = e.getCharSequence(Notification.EXTRA_SUB_TEXT);
        if (title == null || title.toString().trim().isEmpty()) return;

        MediaMetadata.Builder b = new MediaMetadata.Builder()
                .putText(MediaMetadata.METADATA_KEY_TITLE, title);
        if (artist != null) b.putText(MediaMetadata.METADATA_KEY_ARTIST, artist);
        if (album != null) b.putText(MediaMetadata.METADATA_KEY_ALBUM, album);
        MainActivity.notificationMetadata = b.build();
        MainActivity.notificationPackage = sbn.getPackageName();
    }
}
