package com.example.ac_api_13112025;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.ac_api_13112025.models.HistorialItem;
import com.example.ac_api_13112025.models.MisRegistro;
import com.example.ac_api_13112025.models.Precio;

import java.util.ArrayList;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "fipe.db";
    private static final int DB_VERSION = 2;

    public DBHelper(Context context){
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL(
                "CREATE TABLE historial(" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "marca TEXT," +
                        "modelo TEXT," +
                        "ano INTEGER," +
                        "combustivel TEXT," +
                        "valor TEXT," +
                        "referencia TEXT," +
                        "fecha TEXT)"
        );

        db.execSQL(
                "CREATE TABLE mis_registros(" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "nombre TEXT," +
                        "modelo TEXT," +
                        "ano INTEGER," +
                        "combustible TEXT," +
                        "valor TEXT," +
                        "referencia TEXT)"
        );
    }


    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS mis_registros");
        db.execSQL("DROP TABLE IF EXISTS historial");
        onCreate(db);
    }


    public void insertarHistorial(Precio p){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put("marca", p.getMarca());
        cv.put("modelo", p.getModelo());
        cv.put("ano", p.getAno());
        cv.put("combustivel", p.getCombustivel());
        cv.put("valor", p.getValor());
        cv.put("referencia", p.getReferencia());
        cv.put("fecha", String.valueOf(System.currentTimeMillis()));

        db.insert("historial", null, cv);
    }

    public ArrayList<HistorialItem> obtenerHistorial(){
        ArrayList<HistorialItem> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM historial ORDER BY id DESC", null);

        if(cursor.moveToFirst()){
            do {
                lista.add(new HistorialItem(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getInt(3),
                        cursor.getString(4),
                        cursor.getString(5),
                        cursor.getString(6),
                        cursor.getString(7)
                ));
            } while (cursor.moveToNext());
        }

        return lista;
    }

    // Insertar
    public void insertarMiRegistro(String nombre, String modelo, int ano, String combustible, String valor, String referencia){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("nombre", nombre);
        cv.put("modelo", modelo);
        cv.put("ano", ano);
        cv.put("combustible", combustible);
        cv.put("valor", valor);
        cv.put("referencia", referencia);
        db.insert("mis_registros", null, cv);
    }

    // Listar
    public ArrayList<MisRegistro> obtenerMisRegistros(){
        ArrayList<MisRegistro> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM mis_registros ORDER BY id DESC", null);

        if(cursor.moveToFirst()){
            do{
                lista.add(new MisRegistro(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getInt(3),
                        cursor.getString(4),
                        cursor.getString(5),
                        cursor.getString(6)
                ));
            } while(cursor.moveToNext());
        }
        return lista;
    }

    // Obtener uno
    public MisRegistro obtenerRegistroPorId(int id){
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM mis_registros WHERE id = ?", new String[]{String.valueOf(id)});
        if(c.moveToFirst()){
            return new MisRegistro(
                    c.getInt(0),
                    c.getString(1),
                    c.getString(2),
                    c.getInt(3),
                    c.getString(4),
                    c.getString(5),
                    c.getString(6)
            );
        }
        return null;
    }

    // Actualizar
    public void actualizarRegistro(int id, String nombre, String modelo, int ano, String combustible, String valor, String referencia){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("nombre", nombre);
        cv.put("modelo", modelo);
        cv.put("ano", ano);
        cv.put("combustible", combustible);
        cv.put("valor", valor);
        cv.put("referencia", referencia);
        db.update("mis_registros", cv, "id = ?", new String[]{String.valueOf(id)});
    }

    // Eliminar
    public void eliminarRegistro(int id){
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("mis_registros", "id = ?", new String[]{String.valueOf(id)});
    }

}
