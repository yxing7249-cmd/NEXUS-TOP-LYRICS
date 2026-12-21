package com.nexus.toplyrics;
import android.service.notification.NotificationListenerService;import android.service.notification.StatusBarNotification;
public class MediaListener extends NotificationListenerService{
 @Override public void onListenerConnected(){super.onListenerConnected();LyricsService.refreshMedia(this);}
 @Override public void onNotificationPosted(StatusBarNotification s){LyricsService.refreshMedia(this);}
 @Override public void onNotificationRemoved(StatusBarNotification s){LyricsService.refreshMedia(this);}
}
