package com.example.lab_1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Button button1 = findViewById(R.id.main_activity_button1);
        Button button2 = findViewById(R.id.main_activity_button2);
        Button button3 = findViewById(R.id.main_activity_button3);
        Button button4 = findViewById(R.id.main_activity_button4);

        Intent intent1 = new Intent(this, MainActivity1.class);
        Intent intent2 = new Intent(this, MainActivity2.class);
//        Intent intent3 = new Intent(this, MainActivity3.class);
//        Intent intent4 = new Intent(this, MainActivity4.class);

        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    startActivity(intent1);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
        });

        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    startActivity(intent2);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
        });

    }

}