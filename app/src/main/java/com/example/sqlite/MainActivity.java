package com.example.sqlite;

import static android.app.ProgressDialog.show;

import android.app.AlertDialog;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.sqlite.misc.DataHelper;

import java.io.IOException;

public class MainActivity extends AppCompatActivity {
    private DataHelper dbHelper;

//    private String _PREFDATAUSER = "data_pengguna";
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        dbHelper = new DataHelper(this);

        dbHelper.openDataBase();
        ambilDB();

        ListView lst = findViewById(R.id.lst);
        ambilData();


//
//        // Panggil file shared preferences
//        SharedPreferences sharedPref = getSharedPreferences(_PREFDATAUSER,MODE_PRIVATE);
//        // edit shared prefences
//        SharedPreferences.Editor editor = sharedPref.edit();
//
//        // Simpan Data ke sharedprefences
//        editor.putString("nama", "AZAB");
//        editor.putString("alamat", "Brazil");
//        editor.putBoolean("isLogin", true);
//        editor.putInt("umur", 12012093);
//
//        // simpan perubahan
//        editor.apply();
//
//        Button btnAmbil = findViewById(R.id.btnAmbil);
//        btnAmbil.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                tampilkan();
//            }
//        });
    }

    private void ambilDB() {
        try {
            dbHelper.createDatabase();
            dbHelper.openDataBase();
        }catch (IOException unused) {
            throw new Error("database tidak bisa dibuat");
        }
    }

    private void ambilData() {
        Cursor cursor = dbHelper.selectTable("SELECT * FROM mahasiswa");
//        Log.d("DATAAAAA");
    }
    private void tampilkan() {
//        //ini nantiya isiya fungsi tampilkan
//        SharedPreferences sharedPref = getSharedPreferences(_PREFDATAUSER,MODE_PRIVATE);
//
//        //panggil data
//        String nama = sharedPref.getString("nama", "Nama Kosong");
//        String alamat = sharedPref.getString("alamat", "alam");
//        int umur = sharedPref.getInt("umur",-109120394);
//        boolean login = sharedPref.getBoolean("isLogin", false);
//
//        new AlertDialog.Builder(this).setTitle("Panggil Data").setMessage("Nama: "+nama+"\nAlamat: "+alamat+"\nUmur: "+umur).setPositiveButton("OK",null).show();
//

    }
}