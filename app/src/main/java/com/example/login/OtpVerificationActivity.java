package com.example.login;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class OtpVerificationActivity extends AppCompatActivity {

    private EditText editTextOtp;
    private Button buttonVerifyOtp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_otp_verification);

        editTextOtp = findViewById(R.id.editTextOtp);
        buttonVerifyOtp = findViewById(R.id.buttonVerifyOtp);

        int otp = getIntent().getIntExtra("otp", 0);
        String email = getIntent().getStringExtra("email");
        String from = getIntent().getStringExtra("from");

        buttonVerifyOtp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String enteredOtp = editTextOtp.getText().toString().trim();
                if (enteredOtp.isEmpty()) {
                    Toast.makeText(OtpVerificationActivity.this, "Vui lòng nhập mã OTP", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (Integer.parseInt(enteredOtp) == otp) {
                    if ("forgot_password".equals(from)) {
                        Intent intent = new Intent(OtpVerificationActivity.this, ResetPasswordActivity.class);
                        intent.putExtra("email", email);
                        startActivity(intent);
                        finish();
                    } else {
                        Toast.makeText(OtpVerificationActivity.this, "Đăng ký thành công!", Toast.LENGTH_SHORT).show();
                        // Here you would typically save the user's details to your database
                        Intent intent = new Intent(OtpVerificationActivity.this, MainActivity.class);
                        startActivity(intent);
                        finish();
                    }
                } else {
                    Toast.makeText(OtpVerificationActivity.this, "Mã OTP không chính xác", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}