
package com.ffproxy;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;

public class NetworkMonitor {

    private final ConnectivityManager manager;

    public NetworkMonitor(Context context) {
        manager = (ConnectivityManager)
            context.getSystemService(Context.CONNECTIVITY_SERVICE);
    }

    public boolean isInternetAvailable() {

        if (manager == null) return false;

        android.net.Network network =
            manager.getActiveNetwork();

        if (network == null) return false;

        NetworkCapabilities capabilities =
            manager.getNetworkCapabilities(network);

        return capabilities != null &&
            capabilities.hasCapability(
                NetworkCapabilities.NET_CAPABILITY_INTERNET
            );
    }

    public String getNetworkType() {

        if (manager == null) return "Unknown";

        android.net.Network network =
            manager.getActiveNetwork();

        if (network == null) return "Offline";

        NetworkCapabilities capabilities =
            manager.getNetworkCapabilities(network);

        if (capabilities == null) return "Unknown";

        if (capabilities.hasTransport(
            NetworkCapabilities.TRANSPORT_WIFI))
            return "Wi-Fi";

        if (capabilities.hasTransport(
            NetworkCapabilities.TRANSPORT_CELLULAR))
            return "Mobile Data";

        return "Other";
    }
}
