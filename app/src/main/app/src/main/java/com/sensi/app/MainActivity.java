
package com.sensi.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {

    LinearLayout main;
    LinearLayout messages;
    EditText input;

    TextView makeText(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER);
        return t;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setPadding(20, 30, 20, 15);
        main.setBackgroundColor(Color.rgb(5, 12, 25));

        main.addView(makeText("A U R O N", 30, Color.CYAN));
        main.addView(makeText("YOUR PERSONAL AI", 13, Color.WHITE));
        main.addView(makeText("◉", 100, Color.CYAN));
        main.addView(makeText("AI CORE READY", 16, Color.CYAN));

        messages = new LinearLayout(this);
        messages.setOrientation(LinearLayout.VERTICAL);

        ScrollView scroll = new ScrollView(this);
        scroll.addView(messages);

        main.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1));

        addMessage("AURON", "Hello! I am AURON. How can I help?");

        LinearLayout bar = new LinearLayout(this);

        input = new EditText(this);
        input.setHint("Message AURON");
        input.setSingleLine(true);
        input.setTextColor(Color.WHITE);
        input.setHintTextColor(Color.GRAY);

        bar.addView(input, new LinearLayout.LayoutParams(0, 55, 1));

        Button send = new Button(this);
        send.setText("SEND");
        bar.addView(send);

        send.setOnClickListener(v -> {
            String msg = input.getText().toString().trim();

            if (!msg.isEmpty()) {
                addMessage("YOU", msg);
                addMessage("AURON", "Message received!");
                input.setText("");
            }
        });

        main.addView(bar);
        setContentView(main);
    }

    void addMessage(String sender, String message) {
        TextView t = new TextView(this);
        t.setText(sender + "\n" + message);
        t.setTextColor(Color.WHITE);
        t.setTextSize(15);
        t.setPadding(15, 15, 15, 15);
        messages.addView(t);
    }
}
