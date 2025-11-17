package com.example.s70315_lab3_task1;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    private EditText edtName;
    private TextView txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtName = findViewById(R.id.edtName);
        txtResult = findViewById(R.id.txtResult);
    }

    // Method linked to the XML button "Say Hello"
    public void sayHello(View view) {
        String name = edtName.getText().toString().trim();
        if (name.isEmpty()) {
            Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show();
        } else {
            txtResult.setText("Hello, " + name + "!");
        }
    }

    // Exercise 1c: Implementation of clearText
    public void clearText(View view) {
        // i. Clear edtname
        edtName.setText("");
        // ii. Clear txtResult
        txtResult.setText("");
        // iii. Called Toast with message "Cleared"
        Toast.makeText(this, "Cleared", Toast.LENGTH_SHORT).show();
    }
}