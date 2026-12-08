package database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import java.util.ArrayList;
import java.util.List;

import model.Agendamento;

/**
 * Classe DAO para operações de CRUD na tabela de agendamentos.
 */
public class AgendamentoDAO {

    private static final String TAG = "AgendamentoDAO";
    private final BarbeariaDbHelper dbHelper;

    public AgendamentoDAO(Context context) {
        this.dbHelper = new BarbeariaDbHelper(context);
    }

    /**
     * Insere um novo agendamento no banco de dados.
     * @param agendamento Objeto preenchido.
     * @return true se inserido com sucesso, false caso ocorra erro.
     */
    public boolean inserir(Agendamento agendamento) {
        try (SQLiteDatabase db = dbHelper.getWritableDatabase()) {
            ContentValues values = preencherContentValues(agendamento);
            long resultado = db.insertOrThrow(BarbeariaDbHelper.TABLE_AGENDAMENTOS, null, values);
            return resultado != -1;
        } catch (SQLException e) {
            Log.e(TAG, "Erro ao inserir agendamento", e);
            return false;
        }
    }

    /**
     * Lista todos os agendamentos cadastrados.
     * @return Lista de objetos Agendamento.
     */
    public List<Agendamento> listarTodos() {
        List<Agendamento> lista = new ArrayList<>();
        String sql = "SELECT * FROM " + BarbeariaDbHelper.TABLE_AGENDAMENTOS + " ORDER BY data, hora";

        try (SQLiteDatabase db = dbHelper.getReadableDatabase();
             Cursor cursor = db.rawQuery(sql, null)) {
            while (cursor.moveToNext()) {
                lista.add(cursorParaAgendamento(cursor));
            }
        } catch (SQLException e) {
            Log.e(TAG, "Erro ao listar agendamentos", e);
        }
        return lista;
    }

    /**
     * Busca um agendamento específico pelo ID.
     * @param id Identificador do registro.
     * @return Objeto Agendamento ou null se não encontrado.
     */
    public Agendamento buscarPorId(int id) {
        String selection = BarbeariaDbHelper.COL_ID + " = ?";
        String[] selectionArgs = { String.valueOf(id) };

        try (SQLiteDatabase db = dbHelper.getReadableDatabase();
             Cursor cursor = db.query(BarbeariaDbHelper.TABLE_AGENDAMENTOS, null, selection, selectionArgs, null, null, null)) {
            if (cursor.moveToFirst()) {
                return cursorParaAgendamento(cursor);
            }
        } catch (SQLException e) {
            Log.e(TAG, "Erro ao buscar agendamento por ID: " + id, e);
        }
        return null;
    }

    /**
     * Atualiza os dados de um agendamento existente.
     * @param agendamento Objeto com ID e novos dados.
     * @return true se atualizado com sucesso.
     */
    public boolean atualizar(Agendamento agendamento) {
        String whereClause = BarbeariaDbHelper.COL_ID + " = ?";
        String[] whereArgs = { String.valueOf(agendamento.getId()) };

        try (SQLiteDatabase db = dbHelper.getWritableDatabase()) {
            ContentValues values = preencherContentValues(agendamento);
            int linhas = db.update(BarbeariaDbHelper.TABLE_AGENDAMENTOS, values, whereClause, whereArgs);
            return linhas > 0;
        } catch (SQLException e) {
            Log.e(TAG, "Erro ao atualizar agendamento", e);
            return false;
        }
    }

    /**
     * Exclui um agendamento pelo ID.
     * @param id Identificador do agendamento.
     * @return true se excluído com sucesso.
     */
    public boolean excluir(int id) {
        String whereClause = BarbeariaDbHelper.COL_ID + " = ?";
        String[] whereArgs = { String.valueOf(id) };

        try (SQLiteDatabase db = dbHelper.getWritableDatabase()) {
            int linhas = db.delete(BarbeariaDbHelper.TABLE_AGENDAMENTOS, whereClause, whereArgs);
            return linhas > 0;
        } catch (SQLException e) {
            Log.e(TAG, "Erro ao excluir agendamento", e);
            return false;
        }
    }

    private ContentValues preencherContentValues(Agendamento agendamento) {
        ContentValues values = new ContentValues();
        values.put(BarbeariaDbHelper.COL_CLIENTE, agendamento.getCliente());
        values.put(BarbeariaDbHelper.COL_SERVICO, agendamento.getServico());
        values.put(BarbeariaDbHelper.COL_DATA, agendamento.getData());
        values.put(BarbeariaDbHelper.COL_HORA, agendamento.getHora());
        return values;
    }

    private Agendamento cursorParaAgendamento(Cursor cursor) {
        Agendamento a = new Agendamento();
        a.setId(cursor.getInt(cursor.getColumnIndexOrThrow(BarbeariaDbHelper.COL_ID)));
        a.setCliente(cursor.getString(cursor.getColumnIndexOrThrow(BarbeariaDbHelper.COL_CLIENTE)));
        a.setServico(cursor.getString(cursor.getColumnIndexOrThrow(BarbeariaDbHelper.COL_SERVICO)));
        a.setData(cursor.getString(cursor.getColumnIndexOrThrow(BarbeariaDbHelper.COL_DATA)));
        a.setHora(cursor.getString(cursor.getColumnIndexOrThrow(BarbeariaDbHelper.COL_HORA)));
        return a;
    }
}