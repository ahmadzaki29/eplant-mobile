package com.uas.daftar;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class MainActivity extends AppCompatActivity {

    private FirebaseAuth mAuth;

    private DatabaseReference databaseReference;

    EditText username, password, email;
    Button login, daftar;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        FirebaseApp.initializeApp(this);

        // Sisa kode Anda...
        username = findViewById(R.id.username);
        password = findViewById(R.id.password);
        email = findViewById(R.id.email);
        daftar = findViewById(R.id.btn_login);
        login = findViewById(R.id.login);

        mAuth = FirebaseAuth.getInstance();

        daftar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String emailText = email.getText().toString().trim();
                String passwordText = password.getText().toString().trim();
                String usernameText = username.getText().toString().trim();

                // Validasi input
                if (emailText.isEmpty() || passwordText.isEmpty() || usernameText.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Mohon lengkapi semua kolom yang tersedia", Toast.LENGTH_SHORT).show();
                } else {
                    registerAndNavigateToLogin(emailText, passwordText, usernameText);
                }
            }
        });

        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, LoginActivity.class);
                startActivity(intent);
            }
        });
    }

    private void saveUserDataToDatabase(String userId, String username, String email, String password) {
        this.databaseReference = FirebaseDatabase.getInstance().getReference("users");
        User user = new User(userId, username, email, password);

        // Simpan data pengguna ke Firebase Database
        this.databaseReference.child(userId).setValue(user)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        Toast.makeText(MainActivity.this, "Pendaftaran berhasil", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(MainActivity.this, "Pendaftaran gagal. " + task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                    }
                })
                .addOnSuccessListener(aVoid -> Log.d("Firebase", "Data pengguna berhasil disimpan: " + user.toString()))
                .addOnFailureListener(e -> Log.e("Firebase", "Gagal menyimpan data pengguna", e));
    }

// ...

    private void registerAndNavigateToLogin(String email, String password, String username) {
        mAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, task -> {
                    if (task.isSuccessful()) {
                        FirebaseUser currentUser = mAuth.getCurrentUser();
                        if (currentUser != null) {
                            String userId = currentUser.getUid();
                            saveUserDataToDatabase(userId, username, email, password);
                        }
                        Toast.makeText(MainActivity.this, "Pendaftaran berhasil", Toast.LENGTH_SHORT).show();

                        startActivity(new Intent(MainActivity.this, LoginActivity.class));
                    } else {
                        Toast.makeText(MainActivity.this, "Pendaftaran gagal. " + task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
    }
}