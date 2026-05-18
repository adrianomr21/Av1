package br.feevale.ameacasambientais;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "ameacas.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_AMEACAS = "ameacas";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_ENDERECO = "endereco";
    public static final String COLUMN_DATA = "data";
    public static final String COLUMN_DESCRICAO = "descricao";

    private static final String TABLE_CREATE =
            "CREATE TABLE " + TABLE_AMEACAS + " (" +
                    COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_ENDERECO + " TEXT, " +
                    COLUMN_DATA + " TEXT, " +
                    COLUMN_DESCRICAO + " TEXT);";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(TABLE_CREATE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_AMEACAS);
        onCreate(db);
    }

    public long insertAmeaca(Ameaca ameaca) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_ENDERECO, ameaca.getEndereco());
        values.put(COLUMN_DATA, ameaca.getData());
        values.put(COLUMN_DESCRICAO, ameaca.getDescricao());
        long id = db.insert(TABLE_AMEACAS, null, values);
        db.close();
        return id;
    }

    public int updateAmeaca(Ameaca ameaca) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_ENDERECO, ameaca.getEndereco());
        values.put(COLUMN_DATA, ameaca.getData());
        values.put(COLUMN_DESCRICAO, ameaca.getDescricao());
        int count = db.update(TABLE_AMEACAS, values, COLUMN_ID + " = ?", new String[]{String.valueOf(ameaca.getId())});
        db.close();
        return count;
    }

    public void deleteAmeaca(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_AMEACAS, COLUMN_ID + " = ?", new String[]{String.valueOf(id)});
        db.close();
    }

    public List<Ameaca> getAllAmeacas() {
        List<Ameaca> ameacas = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_AMEACAS, null, null, null, null, null, COLUMN_ID + " DESC");

        if (cursor.moveToFirst()) {
            do {
                Ameaca ameaca = new Ameaca();
                ameaca.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
                ameaca.setEndereco(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ENDERECO)));
                ameaca.setData(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DATA)));
                ameaca.setDescricao(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DESCRICAO)));
                ameacas.add(ameaca);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return ameacas;
    }
}
