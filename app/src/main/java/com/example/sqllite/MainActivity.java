package com.example.sqllite;

import static android.app.ProgressDialog.show;

import android.app.AlertDialog;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private String _PREFDATAUSER = "data_pengguna";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Panggil file shared preferences
        SharedPreferences sharedPref = getSharedPreferences(_PREFDATAUSER,MODE_PRIVATE);
        // edit shared prefences
        SharedPreferences.Editor editor = sharedPref.edit();

        // Simpan Data ke sharedprefences
        editor.putString("nama", "AZAB");
        editor.putString("alamat", "Brazil");
        editor.putBoolean("isLogin", true);
        editor.putInt("umur", 12012093);

        // simpan perubahan
        editor.apply();

        Button btnAmbil = findViewById(R.id.btnAmbil);
        btnAmbil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tampilkan();
            }
        });
    }

    private void tampilkan() {
        //ini nantiya isiya fungsi tampilkan
        SharedPreferences sharedPref = getSharedPreferences(_PREFDATAUSER,MODE_PRIVATE);

        //panggil data
        String nama = sharedPref.getString("nama", "Nama Kosong");
        String alamat = sharedPref.getString("alamat", "alam");
        int umur = sharedPref.getInt("umur",-109120394);
        boolean login = sharedPref.getBoolean("isLogin", false);

        new AlertDialog.Builder(this).setTitle("Panggil Data").setMessage("Nama: "+nama+"\nAlamat: "+alamat+"\nUmur: "+umur).setPositiveButton("OK",null).show();


    }
}