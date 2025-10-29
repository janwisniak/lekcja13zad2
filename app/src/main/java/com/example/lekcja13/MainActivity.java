package com.example.lekcja13;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "MyPrefsFile";
    private static final String SWITCH_KEY = "UserInputSwitch";

    private Switch switch1;
    private Button buttonSave;
    private Button buttonLoad;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        switch1 = findViewById(R.id.switch1);

        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        boolean savedSwitch = prefs.getBoolean(SWITCH_KEY, false);

        switch1.setChecked(savedSwitch);

        Toast.makeText(MainActivity.this, "Dane wczytane!", Toast.LENGTH_SHORT).show();


    }
    @Override
    protected void onStop(){
        super.onStop();
        switch1 = findViewById(R.id.switch1);
                SharedPreferences.Editor editor = getSharedPreferences(PREFS_NAME, MODE_PRIVATE).edit();

                editor.putBoolean(SWITCH_KEY, switch1.isChecked());

                editor.apply();

                Toast.makeText(MainActivity.this, "Dane zapisane!", Toast.LENGTH_SHORT).show();


    }
}