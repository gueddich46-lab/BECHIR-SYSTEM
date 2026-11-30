package com.bechir.system;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import java.util.*;
import java.lang.ref.WeakReference;

public class UltraNotifications extends NotificationListenerService {
 static volatile Set<String> packages=Collections.emptySet();
 static WeakReference<UltraNotifications> service=new WeakReference<>(null);
 static WeakReference<MainActivity> activity=new WeakReference<>(null);
 @Override public void onListenerConnected(){super.onListenerConnected();service=new WeakReference<>(this);refresh();}
 @Override public void onListenerDisconnected(){service.clear();publish(Collections.emptySet());super.onListenerDisconnected();}
 @Override public void onNotificationPosted(StatusBarNotification n){refresh();}
 @Override public void onNotificationRemoved(StatusBarNotification n){refresh();}
 void refresh(){Set<String> next=new HashSet<>();if(getSharedPreferences("launcher",0).getBoolean("notificationDots",false)){try{StatusBarNotification[] all=getActiveNotifications();if(all!=null)for(StatusBarNotification n:all)if(n!=null&&!n.isOngoing())next.add(n.getPackageName());}catch(Exception ignored){}}publish(next);}
 static void publish(Set<String> next){if(packages.equals(next))return;packages=Collections.unmodifiableSet(new HashSet<>(next));MainActivity a=activity.get();if(a!=null)a.runOnUiThread(()->{if(activity.get()==a)a.refreshNotificationDots();});}
 static void refreshIfConnected(){UltraNotifications s=service.get();if(s!=null)s.refresh();}
}
