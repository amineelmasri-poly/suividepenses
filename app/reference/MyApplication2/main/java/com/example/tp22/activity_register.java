package com.example.tp22;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import com.example.myapplication.R;
import com.example.tp22.manager.UserManager;
import com.example.tp22.model.User;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.tp22.manager.UserManager;


public class activity_register extends AppCompatActivity {
    EditText np, email, pwd, conf;
    Button inscrire, annuler;
    CheckBox condition;
    Spinner ville;
    RadioGroup rg;
    RadioButton rd;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        np = findViewById(R.id.insc_edt_nom_prenom);
        email = findViewById(R.id.insc_edt_email);
        pwd = findViewById(R.id.insc_edt_password);
        conf = findViewById(R.id.insc_edt_confirm_password);
        inscrire = findViewById(R.id.insc_btn_s_inscrire);
        annuler = findViewById(R.id.insc_btn_annuler);
        condition = findViewById(R.id.insc_cb_conditions);
        rg = findViewById(R.id.insc_rg_genre);
        ville = findViewById(R.id.insc_sp_ville);
        rd = findViewById(R.id.insc_rb_homme);

        inscrire.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nom = np.getText().toString().trim();
                String ema = email.getText().toString().trim();
                String motdepasse = pwd.getText().toString().trim();
                String confir;
                if(motdepasse.isEmpty()){
                    pwd.setError("MOT DE PASSE obligatoire");
                    pwd.requestFocus();
                    return;
                }
                if(motdepasse.length()<8){
                    pwd.setError("Taille incorrect ");
                    pwd.requestFocus();
                    return;
                }
                confir=conf.getText().toString().trim();
                if(confir.isEmpty()){
                    pwd.setError(" pas de Confirmation du mot de passe ! ");
                    pwd.requestFocus();
                    return;
                }
                if(!(motdepasse.equals(confir))) {
                    pwd.setError("Mote de passe et confirmationMp different !");
                    pwd.requestFocus();
                    return;
                }
                int selectedId= rg.getCheckedRadioButtonId();
                if (selectedId==-1){
                    Toast.makeText(
                            activity_register.this,
                            "Veuillez selection une option ",
                            Toast.LENGTH_SHORT).show();
                    return;
                }
                rd=findViewById(selectedId);
                String genre=rd.getText().toString();
                if(ville.getSelectedItemPosition()==0){
                    Toast.makeText(
                            activity_register.this,
                            "Veuillez selection une ville ",
                            Toast.LENGTH_SHORT).show();
                    return;
                }
                User u = new User();
                UserManager userm= new UserManager(activity_register.this);
                u.setNomprenom(nom);
                u.setEmail(ema);
                u.setPassword(motdepasse);
                u.setGenre(genre);

                if (userm.add(u) == -1) {
                    Toast.makeText(activity_register.this, "Erreur d'insertion", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(activity_register.this, "Insertion ok", Toast.LENGTH_SHORT).show();
                    Intent i = new Intent(activity_register.this, MainActivity.class);
                    i.putExtra("vemail", ema);
                    i.putExtra("vpassword", motdepasse);
                    startActivity(i);
                    finish();
                }
            }
        });



    }
}