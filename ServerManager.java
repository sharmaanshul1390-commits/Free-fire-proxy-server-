
package com.ffproxy;

import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONArray;
import org.json.JSONObject;

public class ServerManager {

    private final SharedPreferences prefs;

    public ServerManager(Context context) {
        prefs = context.getSharedPreferences(
            "FF_PROXY_SERVERS",
            Context.MODE_PRIVATE
        );
    }

    public void addServer(
        String name,
        String host,
        int port
    ) {
        try {
            JSONArray servers = getServers();

            JSONObject server = new JSONObject();
            server.put("name", name);
            server.put("host", host);
            server.put("port", port);

            servers.put(server);

            prefs.edit()
                .putString("servers", servers.toString())
                .apply();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public JSONArray getServers() {
        try {
            String data = prefs.getString("servers", "[]");
            return new JSONArray(data);
        } catch (Exception e) {
            return new JSONArray();
        }
    }

    public void deleteAllServers() {
        prefs.edit().remove("servers").apply();
    }
}
