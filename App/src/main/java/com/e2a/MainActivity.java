
package com.e2a;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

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

        TextView info = new TextView(this);
        info.setText(
            "Welcome to E2A!\n\n" +
            "EXE to APK Android Edition\n\n" +
            "Die Android-Oberfläche ist installiert.\n" +
            "Die E2A-Engine muss noch integriert werden."
        );
        info.setTextSize(17);
        info.setTextColor(Color.WHITE);
        info.setGravity(Gravity.CENTER);

        Button button = new Button(this);
        button.setText("E2A");
        button.setEnabled(false);

        layout.addView(title);
        layout.addView(info);
        layout.addView(button);

        setContentView(layout);
    }
          }
