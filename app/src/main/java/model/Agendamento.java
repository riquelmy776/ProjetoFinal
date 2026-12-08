package model;

public class Agendamento {
    private int id;
    private String cliente;
    private String servico;
    private String data;
    private String hora;

    public Agendamento() {}

    public Agendamento(String cliente, String servico, String data, String hora) {
        this.cliente = cliente;
        this.servico = servico;
        this.data = data;
        this.hora = hora;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getCliente() { return cliente; }
    public void setCliente(String cliente) { this.cliente = cliente; }
    public String getServico() { return servico; }
    public void setServico(String servico) { this.servico = servico; }
    public String getData() { return data; }
    public void setData(String data) { this.data = data; }
    public String getHora() { return hora; }
    public void setHora(String hora) { this.hora = hora; }
}