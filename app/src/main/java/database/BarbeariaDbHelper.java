package database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class BarbeariaDbHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "barbearia.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_AGENDAMENTOS = "agendamentos";
    public static final String COL_ID = "id";
    public static final String COL_CLIENTE = "cliente";
    public static final String COL_SERVICO = "servico";
    public static final String COL_DATA = "data";
    public static final String COL_HORA = "hora";

    public BarbeariaDbHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String sql = "CREATE TABLE " + TABLE_AGENDAMENTOS + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_CLIENTE + " TEXT NOT NULL, " +
                COL_SERVICO + " TEXT NOT NULL, " +
                COL_DATA + " TEXT NOT NULL, " +
                COL_HORA + " TEXT NOT NULL)";
        db.execSQL(sql);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_AGENDAMENTOS);
        onCreate(db);
    }
}