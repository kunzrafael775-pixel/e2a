
package com.e2a;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;

import com.chaquo.python.Python;
import com.chaquo.python.android.AndroidPlatform;

public class MainActivity extends Activity {

    private TextView info;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Python starten
        initializePython();

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 50, 30, 30);
        layout.setGravity(Gravity.CENTER);
        layout.setBackgroundColor(Color.rgb(25, 25, 35));

        TextView title = new TextView(this);
        title.setText("E2A - EXE to APK");
        title.setTextSize(28);
        title.setTextColor(Color.WHITE);
        title.setGravity(Gravity.CENTER);

        info = new TextView(this);
        info.setText(
            "Welcome to E2A!\n\n" +
            "EXE to APK Android Edition\n\n" +
            "Chaquopy wird gestartet."
        );
        info.setTextSize(17);
        info.setTextColor(Color.WHITE);
        info.setGravity(Gravity.CENTER);

        Button button = new Button(this);
        button.setText("Python Engine testen");
        button.setEnabled(true);

        button.setOnClickListener(v -> {
            try {
                String result = Python.getInstance()
                    .getModule("main")
                    .callAttr("get_status")
                    .toString();

                info.setText(
                    "E2A - EXE to APK\n\n" +
                    "Python Engine:\n" + result
                );

            } catch (Exception e) {
                info.setText(
                    "Python Fehler:\n" + e.getMessage()
                );
            }
        });

        layout.addView(title);
        layout.addView(info);
        layout.addView(button);

        setContentView(layout);
    }

    private void initializePython() {
        if (!Python.isStarted()) {
            Python.start(new AndroidPlatform(this));
        }
    }
}
