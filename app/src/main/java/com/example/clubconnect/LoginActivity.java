package com.example.clubconnect;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

public class LoginActivity extends AppCompatActivity {

    private EditText emailLogin, passwordLogin;
    private Button btnLog;
    private TextView RegLink;

    private FirebaseAuth auth;
    private FirebaseFirestore firestore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        emailLogin = findViewById(R.id.edtEmail);
        passwordLogin = findViewById(R.id.edtPassword);
        btnLog = findViewById(R.id.btnLogin);
        RegLink = findViewById(R.id.txtRegister);

        auth = FirebaseAuth.getInstance();
        firestore = FirebaseFirestore.getInstance();

        btnLog.setOnClickListener(v -> loginUser());

        RegLink.setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class))
        );
    }

    private void loginUser() {

        String email = emailLogin.getText().toString().trim();
        String password = passwordLogin.getText().toString().trim();

        if (email.isEmpty()) {
            emailLogin.setError("Enter email");
            return;
        }

        if (password.isEmpty()) {
            passwordLogin.setError("Enter password");
            return;
        }

        auth.signInWithEmailAndPassword(email, password)
                .addOnSuccessListener(authResult -> {

                    String userId = auth.getCurrentUser().getUid();

                    firestore.collection("users")
                            .document(userId)
                            .get()
                            .addOnSuccessListener(doc -> {

                                String role = doc.getString("role");

                                if ("admin".equals(role)) {
                                    startActivity(new Intent(this, AdminDashboardActivity.class));
                                } else {
                                    startActivity(new Intent(this, UserDashboardActivity.class));
                                }

                                finish();
                            });
                })
                .addOnFailureListener(e ->
                        Toast.makeText(this, "Failed login, please try again" +e.getMessage(), Toast.LENGTH_SHORT).show()
                );}}
