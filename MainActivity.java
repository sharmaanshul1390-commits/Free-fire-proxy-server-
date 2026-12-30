
package com.ffproxy;

import android.app.Activity;
import android.content.Intent;
import android.net.VpnService;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.LinearLayout;
import android.view.Gravity;

public class MainActivity extends Activity {

    private static final int VPN_REQUEST = 100;
    private TextView status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 50, 30, 30);
        layout.setGravity(Gravity.CENTER);

        status = new TextView(this);
        status.setText("FF PROXY DISCONNECTED");
        status.setTextSize(22);

        Button connect = new Button(this);
        connect.setText("CONNECT");

        Button disconnect = new Button(this);
        disconnect.setText("DISCONNECT");

        layout.addView(status);
        layout.addView(connect);
        layout.addView(disconnect);

        setContentView(layout);

        connect.setOnClickListener(v -> {
            Intent intent = VpnService.prepare(this);

            if (intent != null) {
                startActivityForResult(intent, VPN_REQUEST);
            } else {
                startProxy();
            }
        });

        disconnect.setOnClickListener(v -> {
            stopService(new Intent(this, ProxyVpnService.class));
            status.setText("DISCONNECTED");
        });
    }

    private void startProxy() {
        Intent service = new Intent(this, ProxyVpnService.class);
        startService(service);
        status.setText("VPN SERVICE REQUESTED");
    }

    @Override
    protected void onActivityResult(
        int requestCode, int resultCode, Intent data) {

        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == VPN_REQUEST) {
            if (resultCode == RESULT_OK) {
                startProxy();
            } else {
                status.setText("VPN PERMISSION DENIED");
            }
        }
    }
}
