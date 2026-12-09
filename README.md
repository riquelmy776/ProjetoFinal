# App Barbearia - Controle de Horários

- **Nome:** Riquelmy Borges Galvão
- **Turma:** G101662
- **Tema:** Controle de Horários em uma Barbearia

## Requisitos Funcionais

- **RF01:** O app deve cadastrar um novo agendamento contendo nome do cliente, serviço, data e horário.
- **RF02:** O app deve listar todos os agendamentos cadastrados de forma dinâmica na tela inicial.
- **RF03:** O app deve permitir buscar um agendamento específico pelo seu ID para carregar os dados na tela de edição.
- **RF04:** O app deve editar os dados de um agendamento existente no banco de dados.
- **RF05:** O app deve excluir um agendamento mediante confirmação explícita do usuário por meio de caixa de diálogo.
- **RF06:** O app deve validar os campos obrigatórios e o formato de data e hora antes de persistir os dados.
- **RF07:** O app deve permitir pesquisar agendamentos por cliente, serviço ou data, além de filtrar rapidamente a agenda do dia atual.
- **RF08:** O app deve impedir conflitos de horário na mesma data, calcular o faturamento previsto no painel e permitir enviar comprovantes ou programar alarmes nativos.

## Matriz de Rastreabilidade

| Requisito | Classe(s) Implementada(s) | Classe / Método de Teste |
| :--- | :--- | :--- |
| **RF01** | `database.AgendamentoDAO`, `br.senai.appbarbearia.FormularioActivity`, `model.Agendamento` | `AgendamentoValidatorTest#deveAceitarAgendamentoValido_RF01_RF06` |
| **RF02** | `database.AgendamentoDAO` (`listarTodos`), `adapter.AgendamentoAdapter`, `br.senai.appbarbearia.MainActivity` | Validação integrada via listagem no `RecyclerView` |
| **RF03** | `database.AgendamentoDAO` (`buscarPorId`), `br.senai.appbarbearia.FormularioActivity` | Validação integrada ao selecionar item para edição |
| **RF04** | `database.AgendamentoDAO` (`atualizar`), `br.senai.appbarbearia.FormularioActivity` | `AgendamentoValidatorTest#deveAceitarAgendamentoValido_RF01_RF06` |
| **RF05** | `database.AgendamentoDAO` (`excluir`), `br.senai.appbarbearia.MainActivity` | Validação integrada via `AlertDialog` de confirmação |
| **RF06** | `validator.AgendamentoValidator`, `exception.AgendamentoInvalidoException` | `AgendamentoValidatorTest#deveRejeitarNomeCurto_RF06`, `deveRejeitarDataFormatoIncorreto_RF06`, `deveRejeitarHoraFormatoIncorreto_RF06` |
| **RF07** | `database.AgendamentoDAO` (`pesquisar`), `br.senai.appbarbearia.MainActivity` | Validação integrada via barra de busca e botões de filtro ("Hoje" / "Todos") |
| **RF08** | `database.AgendamentoDAO` (`existeConflitoHorario`), `br.senai.appbarbearia.MainActivity`, `br.senai.appbarbearia.FormularioActivity` | Validação integrada via bloqueio de duplicidade, cálculo de receita e `Intents` de compartilhamento/alarme |

## Arquitetura do Projeto

O aplicativo foi desenvolvido em Java com layouts XML e persistência local em SQLite, organizado nos seguintes pacotes:
- `br.senai.appbarbearia`: Telas do aplicativo (`MainActivity` e `FormularioActivity`).
- `model`: Classe de domínio (`Agendamento`).
- `database`: Gerenciamento do banco SQLite (`BarbeariaDbHelper`) e operações CRUD seguras sem concatenação de SQL (`AgendamentoDAO`).
- `validator`: Regras de negócio e validação (`AgendamentoValidator`).
- `exception`: Exceção customizada para dados inválidos (`AgendamentoInvalidoException`).
- `adapter`: Adaptador para exibição dinâmica da lista (`AgendamentoAdapter`).

## Funcionalidades Adicionais Implementadas
- **Painel de Resumo e Faturamento:** Exibe em tempo real a quantidade de horários marcados, o próximo cliente da fila e a soma estimada dos serviços agendados.
- **Seletores Nativos e Catálogo Rápido:** Calendário (`DatePickerDialog`), relógio (`TimePickerDialog`) e botões de preenchimento rápido de serviços com preços na tela de cadastro.
- **Automação de Atendimento:** Bloqueio automático de horários já ocupados no mesmo dia, envio de comprovante por aplicativos de mensagem (`Intent.ACTION_SEND`) e programação de lembrete no despertador do celular (`AlarmClock.ACTION_SET_ALARM`).




