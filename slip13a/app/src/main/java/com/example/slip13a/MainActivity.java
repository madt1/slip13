package com.example.slip13a;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etName, etAddress, etMobile, etAge;
    private Button btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize Views
        etName = findViewById(R.id.etName);
        etAddress = findViewById(R.id.etAddress);
        etMobile = findViewById(R.id.etMobile);
        etAge = findViewById(R.id.etAge);
        btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                validateForm();
            }
        });
    }

    private void validateForm() {
        String name = etName.getText().toString().trim();
        String address = etAddress.getText().toString().trim();
        String mobile = etMobile.getText().toString().trim();
        String ageStr = etAge.getText().toString().trim();

        // 1. Check for empty fields
        if (TextUtils.isEmpty(name)) {
            etName.setError("Name is required");
            return;
        }
        if (TextUtils.isEmpty(address)) {
            etAddress.setError("Address is required");
            return;
        }

        // 2. Mobile Validation (Basic 10 digit check)
        if (mobile.length() != 10) {
            etMobile.setError("Enter a valid 10-digit mobile number");
            return;
        }

        // 3. Age Validation
        if (TextUtils.isEmpty(ageStr)) {
            etAge.setError("Age is required");
            return;
        }

        int age = Integer.parseInt(ageStr);
        if (age < 1 || age > 120) {
            etAge.setError("Enter a valid age (1-120)");
            return;
        }

        // If all validations pass
        Toast.makeText(this, "Registration Successful for " + name, Toast.LENGTH_LONG).show();
    }
}