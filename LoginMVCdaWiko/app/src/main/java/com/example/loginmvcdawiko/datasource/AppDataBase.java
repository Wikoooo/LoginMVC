package com.example.loginmvcdawiko.datasource;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import com.example.loginmvcdawiko.datamodel.UsuarioDataModel;

public class AppDataBase extends SQLiteOpenHelper {
    SQLiteDatabase sqLiteDataBase;
    public static final String DB_NAME = "MVC.sqlite";
    public static int version =1;
    public AppDataBase( Context context) {
        super(context, DB_NAME,null, version);
        sqLiteDataBase = getWritableDatabase();
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDataBase) {
        sqLiteDataBase.execSQL(UsuarioDataModel.criarTabela());

    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {

    }
}
