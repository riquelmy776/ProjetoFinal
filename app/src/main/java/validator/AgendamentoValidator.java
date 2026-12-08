package validator;

import exception.AgendamentoInvalidoException;
import model.Agendamento;

/**
 * Classe responsável por validar as regras de negócio de um Agendamento.
 */
public class AgendamentoValidator {

    /**
     * Valida os campos obrigatórios e formatos básicos do agendamento.
     * @param agendamento Objeto a ser validado.
     * @throws AgendamentoInvalidoException Caso algum dado esteja inválido.
     */
    public static void validar(Agendamento agendamento) throws AgendamentoInvalidoException {
        if (agendamento == null) {
            throw new AgendamentoInvalidoException("Agendamento não pode ser nulo.");
        }
        if (agendamento.getCliente() == null || agendamento.getCliente().trim().length() < 3) {
            throw new AgendamentoInvalidoException("O nome do cliente deve ter pelo menos 3 caracteres.");
        }
        if (agendamento.getServico() == null || agendamento.getServico().trim().isEmpty()) {
            throw new AgendamentoInvalidoException("Informe o serviço desejado.");
        }
        if (agendamento.getData() == null || !agendamento.getData().matches("\\d{2}/\\d{2}/\\d{4}")) {
            throw new AgendamentoInvalidoException("Data inválida. Use o formato DD/MM/AAAA.");
        }
        if (agendamento.getHora() == null || !agendamento.getHora().matches("\\d{2}:\\d{2}")) {
            throw new AgendamentoInvalidoException("Horário inválido. Use o formato HH:MM.");
        }
    }
}