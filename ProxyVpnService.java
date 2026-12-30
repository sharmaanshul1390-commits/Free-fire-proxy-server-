
package com.ffproxy;

import android.net.VpnService;
import android.content.Intent;
import android.os.ParcelFileDescriptor;

public class ProxyVpnService extends VpnService {

    private ParcelFileDescriptor vpnInterface;

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {

        try {
            Builder builder = new Builder();

            builder.setSession("FF PROXY");
            builder.addAddress("10.10.0.2", 32);
            builder.addRoute("0.0.0.0", 0);
            builder.addDnsServer("1.1.1.1");

            vpnInterface = builder.establish();

        } catch (Exception e) {
            stopSelf();
        }

        return START_NOT_STICKY;
    }

    @Override
    public void onDestroy() {
        try {
            if (vpnInterface != null) {
                vpnInterface.close();
            }
        } catch (Exception ignored) {}

        super.onDestroy();
    }
}
