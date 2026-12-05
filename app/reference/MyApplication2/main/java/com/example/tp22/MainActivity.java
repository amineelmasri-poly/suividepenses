package com.example.tp22;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.R;
import com.example.tp22.manager.UserManager;
import com.example.tp22.model.User;

public class MainActivity extends AppCompatActivity {
    Button btn_valider,btn_annuler;
    EditText edit_email,edit_password;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edit_email= findViewById(R.id.register_edit_Email);
        edit_password = findViewById(R.id.register_edit_Password);
        btn_valider= findViewById(R.id.login_btn_Valider);
        btn_annuler= findViewById(R.id.register_btn_Annuler);

        //Init + declar session
        SharedPreferences session = getSharedPreferences("session", MODE_PRIVATE);

        //verif session
        Boolean connected = session.getBoolean("connected", false);
        if (connected){
            Intent i = new Intent(MainActivity.this, DashboardActivity.class);
            startActivity(i);
            finish();
        }





        Intent i =getIntent();
        String email_recu,password_recu;
        email_recu=i.getStringExtra("vemail");
        password_recu=i.getStringExtra("vpassword");

        edit_email.setText(email_recu);
        edit_password.setText(password_recu);

        btn_valider.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email= edit_email.getText().toString().trim();
                String pwd= edit_password.getText().toString().trim();
                if (email.isEmpty()){
                    edit_email.setError("Email est Obligatoire !");
                    edit_email.requestFocus();
                    return;
                }
                if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()){
                    edit_email.setError("Email saisie est Incorrect !");
                    edit_email.requestFocus();
                    return;
                }
                if (pwd.isEmpty()){
                    edit_password.setError("Password est Obligatoire !");
                    edit_password.requestFocus();
                    return;
                }
                if (pwd.length()<8){
                    edit_password.setError("taille de mot de passe > 8 !");
                    edit_password.requestFocus();
                    return;
                }

                UserManager userm = new UserManager(MainActivity.this);
                User user = userm.VerifyLogin(email, pwd);
                if (user != null) {
                    Toast.makeText(MainActivity.this, "Connexion ok ! Bienvenue " + user.getNomprenom(), Toast.LENGTH_SHORT).show();
                } else {

                    // sauvg donnes session
                    SharedPreferences.Editor editor = session.edit();
                    editor.putString("nom", user.getNomprenom());
                    editor.putBoolean("connected",true);
                    editor.apply();


                    Toast.makeText(MainActivity.this, "Email ou mot de passe incorrect", Toast.LENGTH_SHORT).show();
                    Intent i = new Intent(MainActivity.this, DashboardActivity.class);
                    startActivity(i);
                    finish();
                }
            }

        });

        btn_annuler.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, activity_register.class);
                startActivity(intent);
            }
        });




    }
}