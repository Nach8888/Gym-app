package com.gym.app;

import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.media.AudioAttributes;
import android.provider.Settings;

/* Fin del descanso con la app en segundo plano o cerrada: lo avisa Android, como el temporizador del reloj. */
public class RestAlarm extends BroadcastReceiver {
  static final int COUNTDOWN = 1, DONE = 2;
  private static final String STOP = "stop";

  /* end: hora de fin en ms; 0 = sin descanso */
  static void set(Context c, long end) {
    AlarmManager am = c.getSystemService(AlarmManager.class);
    NotificationManager nm = c.getSystemService(NotificationManager.class);
    PendingIntent fire = broadcast(c, null);
    long left = end - System.currentTimeMillis();
    if (left <= 0) { am.cancel(fire); nm.cancel(COUNTDOWN); return; }
    try { am.setAlarmClock(new AlarmManager.AlarmClockInfo(end, open(c)), fire); }
    catch (SecurityException e) { am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, end, fire); } // Android 12 con las alarmas exactas quitadas a mano
    nm.createNotificationChannel(new NotificationChannel("cuenta", "Cuenta atrás del descanso", NotificationManager.IMPORTANCE_LOW));
    nm.notify(COUNTDOWN, base(c, "cuenta").setContentTitle("Descanso").setOngoing(true).setOnlyAlertOnce(true)
        .setWhen(end).setShowWhen(true).setUsesChronometer(true).setChronometerCountDown(true).setTimeoutAfter(left).build());
  }

  @Override public void onReceive(Context c, Intent i) {
    NotificationManager nm = c.getSystemService(NotificationManager.class);
    if (STOP.equals(i.getAction())) { nm.cancel(DONE); return; }
    nm.cancel(COUNTDOWN);
    if (MainActivity.visible) return; // con la app delante ya avisa la página
    NotificationChannel ch = new NotificationChannel("fin", "Fin del descanso", NotificationManager.IMPORTANCE_HIGH);
    ch.setSound(Settings.System.DEFAULT_ALARM_ALERT_URI, new AudioAttributes.Builder()
        .setUsage(AudioAttributes.USAGE_ALARM).setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION).build());
    ch.setVibrationPattern(new long[]{0, 400, 200, 400, 600});
    ch.setLockscreenVisibility(Notification.VISIBILITY_PUBLIC);
    nm.createNotificationChannel(ch);
    Notification n = base(c, "fin").setContentTitle("¡Descanso terminado!").setContentText("Siguiente serie")
        .setAutoCancel(true).setTimeoutAfter(60000)
        .addAction(new Notification.Action.Builder(null, "Parar", broadcast(c, STOP)).build()).build();
    n.flags |= Notification.FLAG_INSISTENT; // suena hasta que la paras (máximo 1 min)
    nm.notify(DONE, n);
  }

  private static Notification.Builder base(Context c, String channel) {
    return new Notification.Builder(c, channel).setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
        .setCategory(Notification.CATEGORY_ALARM).setVisibility(Notification.VISIBILITY_PUBLIC).setContentIntent(open(c));
  }
  private static PendingIntent broadcast(Context c, String action) {
    return PendingIntent.getBroadcast(c, 0, new Intent(c, RestAlarm.class).setAction(action), PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
  }
  private static PendingIntent open(Context c) {
    return PendingIntent.getActivity(c, 0, c.getPackageManager().getLaunchIntentForPackage(c.getPackageName()), PendingIntent.FLAG_IMMUTABLE);
  }
}
