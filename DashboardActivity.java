
package com.ffproxy;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class DashboardActivity extends Activity {

    LinearLayout root;
    TextView status;
    TextView networkInfo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(25,35,25,25);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setBackgroundColor(Color.rgb(8,11,22));

        TextView title = new TextView(this);
        title.setText("⚡ FF PROXY");
        title.setTextSize(30);
        title.setTextColor(Color.CYAN);

        status = new TextView(this);
        status.setText("● DISCONNECTED");
        status.setTextColor(Color.YELLOW);
        status.setTextSize(19);

        networkInfo = new TextView(this);
        networkInfo.setTextColor(Color.WHITE);
        networkInfo.setTextSize(16);

        Button servers = new Button(this);
        servers.setText("🌐 SERVER LIST");

        Button settings = new Button(this);
        settings.setText("⚙ SETTINGS");

        Button connect = new Button(this);
        connect.setText("CONNECT");

        Button disconnect = new Button(this);
        disconnect.setText("DISCONNECT");

        root.addView(title);
        root.addView(status);
        root.addView(networkInfo);
        root.addView(connect);
        root.addView(disconnect);
        root.addView(servers);
        root.addView(settings);

        setContentView(root);

        NetworkMonitor monitor = new NetworkMonitor(this);

        String type = monitor.getNetworkType();
        boolean online = monitor.isInternetAvailable();

        networkInfo.setText(
            online ? "Internet: " + type : "Offline"
        );

        servers.setOnClickListener(v ->
            startActivity(new Intent(this, ServerActivity.class))
        );

        settings.setOnClickListener(v ->
            startActivity(new Intent(this, SettingsActivity.class))
        );

        connect.setOnClickListener(v -> {
            Intent intent = android.net.VpnService.prepare(this);
            if(intent != null) {
                startActivityForResult(intent,100);
            } else {
                startVPN();
            }
        });

        disconnect.setOnClickListener(v -> {
            stopService(new Intent(this, ProxyVpnService.class));
            status.setText("● DISCONNECTED");
        });
    }

    private void startVPN() {
        startService(new Intent(this, ProxyVpnService.class));
        status.setText("● SERVICE REQUESTED");
    }

    @Override
    protected void onActivityResult(int requestCode,
        int resultCode, Intent data) {

        super.onActivityResult(requestCode,resultCode,data);

        if(requestCode == 100 && resultCode == RESULT_OK) {
            startVPN();
        }
    }
}
