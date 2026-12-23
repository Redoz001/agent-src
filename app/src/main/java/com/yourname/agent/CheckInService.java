package com.yourname.agent;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.provider.Settings;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
public class CheckInService extends Service {
    private static final String SERVER = "https://YOUR-TUNNEL-URL.trycloudflare.com/api/checkin";
    private Thread worker; private volatile boolean running = true;
    @Override public IBinder onBind(Intent i) { return null; }
    @Override public int onStartCommand(Intent intent, int flags, int startId) {
        worker = new Thread(() -> {
            while (running) {
                try {
                    String id = Settings.Secure.getString(getContentResolver(), Settings.Secure.ANDROID_ID);
                    String json = "{\"device_id\":\""+id+"\",\"android_version\":\""+Build.VERSION.RELEASE+"\",\"model\":\""+Build.MODEL+"\",\"brand\":\""+Build.BRAND+"\"}";
                    HttpURLConnection c = (HttpURLConnection) new URL(SERVER).openConnection();
                    c.setRequestMethod("POST"); c.setRequestProperty("Content-Type","application/json");
                    c.setDoOutput(true); c.setConnectTimeout(10000);
                    OutputStream os = c.getOutputStream(); os.write(json.getBytes()); os.flush();
                    if (c.getResponseCode() == 200) { /* read response for commands */ }
                    Thread.sleep(30000);
                } catch (Exception e) { try { Thread.sleep(60000); } catch (InterruptedException ie) {} }
            }
        });
        worker.start();
        return START_STICKY;
    }
    @Override public void onDestroy() { running = false; super.onDestroy(); }
}
