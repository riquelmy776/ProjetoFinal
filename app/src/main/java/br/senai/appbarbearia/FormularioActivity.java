package br.senai.appbarbearia;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import database.AgendamentoDAO;
import exception.AgendamentoInvalidoException;
import model.Agendamento;
import validator.AgendamentoValidator;

public class FormularioActivity extends AppCompatActivity {

    private EditText edtCliente, edtServico, edtData, edtHora;
    private AgendamentoDAO dao;
    private int idEdicao = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_formulario);

        dao = new AgendamentoDAO(this);
        TextView txtTitulo = findViewById(R.id.txtTituloFormulario);
        edtCliente = findViewById(R.id.edtCliente);
        edtServico = findViewById(R.id.edtServico);
        edtData = findViewById(R.id.edtData);
        edtHora = findViewById(R.id.edtHora);
        Button btnSalvar = findViewById(R.id.btnSalvar);

        if (getIntent().hasExtra("ID_AGENDAMENTO")) {
            idEdicao = getIntent().getIntExtra("ID_AGENDAMENTO", -1);
            Agendamento existente = dao.buscarPorId(idEdicao);
            if (existente != null) {
                txtTitulo.setText("Editar Agendamento");
                edtCliente.setText(existente.getCliente());
                edtServico.setText(existente.getServico());
                edtData.setText(existente.getData());
                edtHora.setText(existente.getHora());
            }
        }

        btnSalvar.setOnClickListener(v -> salvar());
    }

    private void salvar() {
        Agendamento agendamento = new Agendamento(
                edtCliente.getText().toString(),
                edtServico.getText().toString(),
                edtData.getText().toString(),
                edtHora.getText().toString()
        );

        try {
            AgendamentoValidator.validar(agendamento);

            boolean sucesso;
            if (idEdicao != -1) {
                agendamento.setId(idEdicao);
                sucesso = dao.atualizar(agendamento);
            } else {
                sucesso = dao.inserir(agendamento);
            }

            if (sucesso) {
                Toast.makeText(this, "Salvo com sucesso!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Falha ao salvar no banco de dados.", Toast.LENGTH_LONG).show();
            }

        } catch (AgendamentoInvalidoException e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}