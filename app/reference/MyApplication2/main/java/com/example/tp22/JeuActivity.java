package com.example.tp22;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Random;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.myapplication.R;




public class JeuActivity extends AppCompatActivity {

    int nbressai = 1;
    int randomnum ;
    Button btn_jouer,btn_rejouer;
    EditText essai_joueur;
    TextView txt_nbr_tentative;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_jeu);
        txt_nbr_tentative=findViewById(R.id.Txt_nbr_essai);
        btn_jouer=findViewById(R.id.Btn_jouer);
        btn_rejouer=findViewById(R.id.Btn_rejouer);
        essai_joueur=findViewById(R.id.Edt_nombre_user);
        Random rand = new Random();
        randomnum = rand.nextInt(900) + 100;
        if (savedInstanceState!=null){
            nbressai=savedInstanceState.getInt("nbressai");
            randomnum=savedInstanceState.getInt("randomnum");
        }
        txt_nbr_tentative.setText("Tentative " + nbressai + "/10");
        btn_rejouer.setEnabled(false);
        btn_jouer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String tenat = essai_joueur.getText().toString().trim();
                if (tenat.length() != 3) {
                    Toast.makeText(JeuActivity.this, "Please enter a number",
                            Toast.LENGTH_SHORT).show();
                    return;
                }
                int num = Integer.valueOf(tenat);
                if (num > randomnum) {
                    Toast.makeText(JeuActivity.this, "LESS ",
                            Toast.LENGTH_SHORT).show();
                } else if (num < randomnum) {
                    Toast.makeText(JeuActivity.this, "ADD MORE",
                            Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(JeuActivity.this, " Good Job le nomber est " + randomnum,
                            Toast.LENGTH_SHORT).show();
                    btn_jouer.setEnabled(false);

                }
                if(nbressai<10){
                    nbressai++;
                    txt_nbr_tentative.setText("Tentative " + nbressai + "/10");
                }else{
                    Toast.makeText(JeuActivity.this, "GAME OVER - The number was " + randomnum,
                            Toast.LENGTH_SHORT).show();
                    btn_jouer.setEnabled(false);
                    btn_rejouer.setEnabled(true);
                }
                essai_joueur.setText("");

            }
        });
        btn_rejouer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v){
                nbressai=1;
                txt_nbr_tentative.setText("Tentative"+ nbressai +"/10");
                randomnum = rand.nextInt(900) + 100;
                btn_jouer.setEnabled(true);
                btn_rejouer.setEnabled(false);

            }
        });
        // verification de la random avec le nomber tentative , verification de tentative <10 ou nn
        //affichage de resultat plus ou moins ou resultat vrai , prendre valeur de eidt / creation valeur random

    }
    //appele a chaque changement de l'etat de l'activite
    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("nbressai",nbressai);
        outState.putInt("randomnum",randomnum);
    }
}
