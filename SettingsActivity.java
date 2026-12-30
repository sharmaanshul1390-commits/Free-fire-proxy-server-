
package com.ffproxy;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.widget.*;
import android.view.ViewGroup;

public class SettingsActivity extends Activity {

    LinearLayout root;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(25,35,25,25);
        root.setBackgroundColor(Color.rgb(8,11,22));

        TextView title = new TextView(this);
        title.setText("⚙ FF PROXY SETTINGS");
        title.setTextColor(Color.CYAN);
        title.setTextSize(24);

        root.addView(title);

        addSetting("🌐 Server Management",
            "Manage your private server list");

        addSetting("🔐 Privacy",
            "Use trusted servers only");

        addSetting("🎨 App Theme",
            "Gaming dark theme");

        addSetting("📡 Network Status",
            "View connection information");

        addSetting("ℹ About FF PROXY",
            "All-in-one network dashboard");

        Button back = new Button(this);
        back.setText("BACK");

        root.addView(back);
        setContentView(root);

        back.setOnClickListener(v -> finish());
    }

    private void addSetting(String heading, String detail) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(15,18,15,18);
        card.setBackgroundColor(Color.rgb(25,34,52));

        TextView h = new TextView(this);
        h.setText(heading);
        h.setTextColor(Color.WHITE);
        h.setTextSize(18);

        TextView d = new TextView(this);
        d.setText(detail);
        d.setTextColor(Color.LTGRAY);
        d.setTextSize(13);

        card.addView(h);
        card.addView(d);

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            );

        params.setMargins(0,15,0,0);
        root.addView(card,params);
    }
}
