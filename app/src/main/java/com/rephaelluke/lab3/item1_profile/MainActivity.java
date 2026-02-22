package com.rephaelluke.lab3.item1_profile;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etName, etEmail, etBio;
    private Button btnPreview;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etBio = findViewById(R.id.etBio);
        btnPreview = findViewById(R.id.btnPreview);

        TextWatcher watcher = new TextWatcher() {
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                validateForm();
            }
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void afterTextChanged(Editable s) {}
        };

        etName.addTextChangedListener(watcher);
        etEmail.addTextChangedListener(watcher);
        etBio.addTextChangedListener(watcher);

        btnPreview.setOnClickListener(v -> {
            UserProfile profile = new UserProfile(
                    etName.getText().toString(),
                    etEmail.getText().toString(),
                    etBio.getText().toString()
            );

            Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
            intent.putExtra("profile", profile);
            startActivity(intent);
        });
    }

    private void validateForm() {
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String bio = etBio.getText().toString().trim();

        boolean valid = !name.isEmpty()
                && email.contains("@")
                && !bio.isEmpty()
                && bio.length() <= 140;

        btnPreview.setEnabled(valid);
    }
}