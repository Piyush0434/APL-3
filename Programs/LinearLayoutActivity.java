package com.androidlab;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.telephony.TelephonyManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class LinearLayoutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.linearlayout);

        EditText etPhone = findViewById(R.id.etPhone);
        Button btnLogin = findViewById(R.id.btnLogin);
        Button btnMessage = findViewById(R.id.btnMessage);
        TextView tvNetwork = findViewById(R.id.tvNetwork);

        String phoneNo = getIntent().getStringExtra("PHONE_NUMBER");
        etPhone.setText(phoneNo);

        btnLogin.setOnClickListener(v -> {
            String phone = etPhone.getText().toString();
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:" + phone));
            startActivity(intent);
        });

        btnMessage.setOnClickListener(v -> {
            String phone = etPhone.getText().toString();
            Intent intent = new Intent(Intent.ACTION_SENDTO);
            intent.setData(Uri.parse("smsto:" + phone));
            startActivity(intent);
        });

        // Network details
        TelephonyManager tm = (TelephonyManager) getSystemService(TELEPHONY_SERVICE);
        String networkName = tm.getNetworkOperatorName();
        tvNetwork.setText("Network : " + networkName);
    }
}
