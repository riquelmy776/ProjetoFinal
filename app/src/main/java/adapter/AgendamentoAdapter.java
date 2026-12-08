package adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

import br.senai.appbarbearia.R;
import model.Agendamento;

public class AgendamentoAdapter extends RecyclerView.Adapter<AgendamentoAdapter.ViewHolder> {

    public interface OnItemActionListener {
        void onEditarClick(Agendamento agendamento);
        void onExcluirClick(Agendamento agendamento);
    }

    private List<Agendamento> lista;
    private final OnItemActionListener listener;

    public AgendamentoAdapter(List<Agendamento> lista, OnItemActionListener listener) {
        this.lista = lista;
        this.listener = listener;
    }

    public void atualizarLista(List<Agendamento> novaLista) {
        this.lista = novaLista;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_agendamento, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Agendamento item = lista.get(position);
        holder.txtClienteServico.setText(item.getCliente() + " - " + item.getServico());
        holder.txtDataHora.setText(item.getData() + " às " + item.getHora());

        holder.itemView.setOnClickListener(v -> listener.onEditarClick(item));
        holder.btnExcluir.setOnClickListener(v -> listener.onExcluirClick(item));
    }

    @Override
    public int getItemCount() {
        return lista != null ? lista.size() : 0;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtClienteServico, txtDataHora;
        Button btnExcluir;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtClienteServico = itemView.findViewById(R.id.txtClienteServico);
            txtDataHora = itemView.findViewById(R.id.txtDataHora);
            btnExcluir = itemView.findViewById(R.id.btnExcluirItem);
        }
    }
}