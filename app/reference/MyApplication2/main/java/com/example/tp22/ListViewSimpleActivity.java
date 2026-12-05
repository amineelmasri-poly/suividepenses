package com.example.tp22;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.R;

public class ListViewSimpleActivity extends AppCompatActivity {

    ListView list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_view_simple);

        list = findViewById(R.id.listview1);
        String[] villes = {"Tunis", "Sousse", "Monastir", "Sfax", "Bizerte"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                ListViewSimpleActivity.this,
                android.R.layout.simple_list_item_1,
                android.R.id.text1,
                villes
        );
        list.setAdapter(adapter);

        list.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String itemValue = (String) list.getItemAtPosition(position);
                Toast.makeText(
                        getApplicationContext(),
                        "Position : " + position + " Element : " + itemValue,
                        Toast.LENGTH_LONG
                ).show();
            }
        });
    }
}
