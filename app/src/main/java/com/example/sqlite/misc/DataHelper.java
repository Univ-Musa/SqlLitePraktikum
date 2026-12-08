package com.example.sqlite.misc;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.view.WindowManager;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class DataHelper  {

    private String DB_NAME = "db_mahasiswa.db3";
    private String DB_PATH = "/data/data/com.example.sqlite/databases/";
    private SQLiteOpenHelper SQLiteHelper;

    private final Context myContext;

    public SQLiteDatabase myDataBase;

    public DataHelper(Context context) {
        this.myContext = context;

        try {
            copyDataBase();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        this.SQLiteHelper = new SQLiteOpenHelper(context, this.DB_NAME,null,1) {
            @Override
            public void onCreate(SQLiteDatabase db) {
            }

            @Override
            public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
            }
        };
    }

    private void copyDataBase() throws IOException {
        InputStream mInput = this.myContext.getResources().getAssets().open(this.DB_NAME);
        String outFileName = this.DB_PATH;
        File createOutFile = new File(outFileName);
        if (!createOutFile.exists()) {
            createOutFile.mkdirs();
        }
        String outFileName2 = outFileName + this.DB_NAME;
        File createOutFile2 = new File(outFileName2);
        if ( (!createOutFile2.exists())) {
            createOutFile2.createNewFile();
            OutputStream mOutput = new FileOutputStream(outFileName2);
            byte[] mBuffer = new byte[1024];
            while (true) {
                int read = mInput.read(mBuffer);
                int mLength = read;
                if (read > 0) {
                    mOutput.write(mBuffer,0,mLength);
                } else {
                    mOutput.flush();
                    mOutput.close();
                    mInput.close();
                    return;
                }
            }
        }
    }

    public void createDatabase() throws IOException {
        if (!checkDatabase()) {
            try {
                copyDataBase();
            } catch (Exception e) {
                throw new Error("Error copying database");
            }
        }
    }

    private boolean checkDatabase() {
        SQLiteDatabase checkDB = null;
        try {
            checkDB = SQLiteDatabase.openDatabase(this.DB_PATH + this.DB_NAME,null,SQLiteDatabase.OPEN_READONLY);
        } catch (SQLiteException e) {
        }
        if (checkDB != null) {
            checkDB.close();
        }
        if (checkDB != null) {
            return true;
        }
        return false;
    }

    public void openDataBase() throws SQLException {
        this.myDataBase = SQLiteDatabase.openDatabase(DB_PATH + DB_NAME, null ,SQLiteDatabase.OPEN_READONLY);
    }
    public synchronized void close() {
        SQLiteDatabase sQLiteDatabase = myDataBase;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.close();
        }
        SQLiteHelper.close();
    }

    public void qryExec(String qry) {
        this.myDataBase.execSQL(qry);
    }

    public Cursor selectTable(String s) {
        this.SQLiteHelper.getReadableDatabase();

        return this.myDataBase.rawQuery(s, (String[]) null);
    }
}


