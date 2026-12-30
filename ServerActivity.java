
package com.ffproxy;

import android.app.Activity;
import android.os.Bundle;
import android.widget.*;
import android.view.View;
import android.graphics.Color;

public class ServerActivity extends Activity {

    ServerManager manager;
    LinearLayout list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        manager = new ServerManager(this);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(20, 30, 20, 20);
        root.setBackgroundColor(Color.rgb(8,11,22));

        TextView title = new TextView(this);
        title.setText("⚡ FF PROXY SERVERS");
        title.setTextColor(Color.CYAN);
        title.setTextSize(24);

        Button add = new Button(this);
        add.setText("+ ADD SERVER");

        list = new LinearLayout(this);
        list.setOrientation(LinearLayout.VERTICAL);

        ScrollView scroll = new ScrollView(this);
        scroll.addView(list);

        root.addView(title);
        root.addView(add);
        root.addView(scroll);

        setContentView(root);

        add.setOnClickListener(v -> addServerDialog());

        refresh();
    }

    private void addServerDialog() {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(20,10,20,10);

        EditText name = new EditText(this);
        name.setHint("Server Name");

        EditText host = new EditText(this);
        host.setHint("Server Host");

        EditText port = new EditText(this);
        port.setHint("Port");
        port.setInputType(2);

        box.addView(name);
        box.addView(host);
        box.addView(port);

        new android.app.AlertDialog.Builder(this)
            .setTitle("Add Private Server")
            .setView(box)
            .setPositiveButton("SAVE", (d,w) -> {
                try {
                    manager.addServer(
                        name.getText().toString(),
                        host.getText().toString(),
                        Integer.parseInt(port.getText().toString())
                    );
                    refresh();
                } catch(Exception e) {
                    Toast.makeText(this,
                        "Enter valid server details",
                        Toast.LENGTH_SHORT).show();
                }
            })
            .setNegativeButton("CANCEL",null)
            .show();
    }

    private void refresh() {
        list.removeAllViews();

        try {
            org.json.JSONArray servers = manager.getServers();

            for(int i=0;i<servers.length();i++) {
                org.json.JSONObject s = servers.getJSONObject(i);

                TextView item = new TextView(this);
                item.setText(
                    "🌐 " + s.getString("name") +
                    "\n" + s.getString("host") +
                    ":" + s.getInt("port")
                );

                item.setTextColor(Color.WHITE);
                item.setTextSize(17);
                item.setPadding(15,20,15,20);

                list.addView(item);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
