package com.uas.daftar;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class LoginActivity extends AppCompatActivity {

    private FirebaseAuth mAuth;
    private EditText loginEmailOrUsername, loginPassword;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        mAuth = FirebaseAuth.getInstance();

        loginEmailOrUsername = findViewById(R.id.login_email_or_username);
        loginPassword = findViewById(R.id.login_password);
    }

    public void loginUser(View view) {
        String emailOrUsername = loginEmailOrUsername.getText().toString().trim();
        String password = loginPassword.getText().toString().trim();

        // Validasi input
        if (TextUtils.isEmpty(emailOrUsername) || TextUtils.isEmpty(password)) {
            Toast.makeText(LoginActivity.this, "Mohon lengkapi semua kolom yang tersedia", Toast.LENGTH_SHORT).show();
        } else {
            // Cek apakah input adalah email atau username
            if (emailOrUsername.contains("@")) {
                // Jika mengandung "@" maka diasumsikan sebagai email
                loginUserWithEmail(emailOrUsername, password);
            } else {
                // Jika tidak mengandung "@" maka diasumsikan sebagai username
                loginUserWithUsername(emailOrUsername, password);
            }
        }
    }

    private void loginUserWithEmail(String email, String password) {
        mAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, task -> {
                    if (task.isSuccessful()) {
                        // Login berhasil, pindah ke HomeActivity
                        Toast.makeText(LoginActivity.this, "Login Berhasil", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(this, Main2Activity.class);
                        startActivity(intent);
                        finish(); // Tutup LoginActivity agar tidak dapat diakses kembali
                    } else {
                        // Gagal login, tampilkan pesan atau lakukan aksi yang sesuai
                        Toast.makeText(LoginActivity.this, "Email atau Password Salah", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void loginUserWithUsername(String username, String password) {
        DatabaseReference usersRef = FirebaseDatabase.getInstance().getReference("users");

        usersRef.orderByChild("username").equalTo(username).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                if (dataSnapshot.exists()) {
                    for (DataSnapshot userSnapshot : dataSnapshot.getChildren()) {
                        // Periksa apakah "password" dan "username" ada di dalam snapshot
                        if (userSnapshot.hasChild("password") && userSnapshot.hasChild("username")) {
                            String storedPassword = userSnapshot.child("password").getValue(String.class);

                            // Verifikasi password
                            if (TextUtils.equals(password, storedPassword)) {
                                // Login berhasil
                                Toast.makeText(LoginActivity.this, "Login Berhasil", Toast.LENGTH_SHORT).show();
                                Intent intent = new Intent(LoginActivity.this, Main2Activity.class);
                                startActivity(intent);
                                finish();
                            } else {
                                // Password tidak sesuai
                                Toast.makeText(LoginActivity.this, "Password Salah", Toast.LENGTH_SHORT).show();
                            }
                        }
                    }
                } else {
                    // Pengguna dengan username tidak ditemukan
                    Toast.makeText(LoginActivity.this, "Username tidak ditemukan", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {
                // Handle kegagalan query
                Toast.makeText(LoginActivity.this, "Terjadi kesalahan. Silakan coba lagi.", Toast.LENGTH_SHORT).show();
            }
        });
    }

    public void gotoRegistration(View view) {
        // Pindah ke aktivitas pendaftaran
        startActivity(new Intent(this, MainActivity.class));
    }
}
