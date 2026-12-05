package com.example.tp22;

import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.R;

public class OrientationActivity extends AppCompatActivity {

    EditText np, num_gsm;
    Spinner sp;
    Button valider, annuler;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_orientation);

        np = findViewById(R.id.orientation_edt_np);
        num_gsm = findViewById(R.id.orientation_edt_phone);
        sp = findViewById(R.id.orientation_spinner);
        valider = findViewById(R.id.orientation_btn_valider);
        annuler = findViewById(R.id.orientation_btn_annuler);

        valider.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nomp = np.getText().toString().trim();
                String phone = num_gsm.getText().toString().trim();

                if (nomp.isEmpty()) {
                    np.setError("nom et prenom sont obligatoire");
                    np.requestFocus();
                    return;
                }
                if (phone.isEmpty()) {
                    num_gsm.setError("le numero est obligatoire");
                    num_gsm.requestFocus();
                    return;
                }

                int id_parcours_selected = sp.getSelectedItemPosition();
                Log.e("orientation", "id selected " + id_parcours_selected);
                AlertDialog.Builder builder = new AlertDialog.Builder(OrientationActivity.this);
                builder.setTitle("Confirmation");
                builder.setMessage("Est ce que vous confirmez les informations saisies ?");
                builder.setIcon(R.mipmap.ic_launcher);
                builder.setPositiveButton("oui, je confirme", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        String message = "Nom & Prenom = " + nomp + "\nN GSM = " + phone;
                        Toast.makeText(OrientationActivity.this, message, Toast.LENGTH_LONG).show();
                    }
                });
                builder.setNegativeButton("Non", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.cancel();
                    }
                });
                builder.show();
            }
        });
    }
}
