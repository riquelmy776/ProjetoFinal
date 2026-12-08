package br.senai.appbarbearia;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

import adapter.AgendamentoAdapter;
import database.AgendamentoDAO;
import model.Agendamento;

public class MainActivity extends AppCompatActivity {

    private AgendamentoDAO dao;
    private AgendamentoAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dao = new AgendamentoDAO(this);

        RecyclerView recyclerView = findViewById(R.id.recyclerAgendamentos);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new AgendamentoAdapter(new ArrayList<>(), new AgendamentoAdapter.OnItemActionListener() {
            @Override
            public void onEditarClick(Agendamento agendamento) {
                Intent intent = new Intent(MainActivity.this, FormularioActivity.class);
                intent.putExtra("ID_AGENDAMENTO", agendamento.getId());
                startActivity(intent);
            }

            @Override
            public void onExcluirClick(Agendamento agendamento) {
                confirmarExclusao(agendamento);
            }
        });
        recyclerView.setAdapter(adapter);

        Button btnNovo = findViewById(R.id.btnNovoAgendamento);
        btnNovo.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, FormularioActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        carregarLista();
    }

    private void carregarLista() {
        adapter.atualizarLista(dao.listarTodos());
    }

    private void confirmarExclusao(Agendamento agendamento) {
        new AlertDialog.Builder(this)
                .setTitle("Confirmar Exclusão")
                .setMessage("Deseja realmente cancelar o horário de " + agendamento.getCliente() + "?")
                .setPositiveButton("Sim", (dialog, which) -> {
                    if (dao.excluir(agendamento.getId())) {
                        Toast.makeText(this, "Horário excluído!", Toast.LENGTH_SHORT).show();
                        carregarLista();
                    } else {
                        Toast.makeText(this, "Erro ao excluir do banco.", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Não", null)
                .show();
    }
}