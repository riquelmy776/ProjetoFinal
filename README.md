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

## Matriz de Rastreabilidade

| Requisito | Classe(s) Implementada(s) | Classe / Método de Teste |
| :--- | :--- | :--- |
| **RF01** | `database.AgendamentoDAO`, `br.senai.appbarbearia.FormularioActivity`, `model.Agendamento` | `AgendamentoValidatorTest#deveAceitarAgendamentoValido_RF01_RF06` |
| **RF02** | `database.AgendamentoDAO` (`listarTodos`), `adapter.AgendamentoAdapter`, `br.senai.appbarbearia.MainActivity` | Validação integrada via listagem no `RecyclerView` |
| **RF03** | `database.AgendamentoDAO` (`buscarPorId`), `br.senai.appbarbearia.FormularioActivity` | Validação integrada ao selecionar item para edição |
| **RF04** | `database.AgendamentoDAO` (`atualizar`), `br.senai.appbarbearia.FormularioActivity` | `AgendamentoValidatorTest#deveAceitarAgendamentoValido_RF01_RF06` |
| **RF05** | `database.AgendamentoDAO` (`excluir`), `br.senai.appbarbearia.MainActivity` | Validação integrada via `AlertDialog` de confirmação |
| **RF06** | `validator.AgendamentoValidator`, `exception.AgendamentoInvalidoException` | `AgendamentoValidatorTest#deveRejeitarNomeCurto_RF06`, `deveRejeitarDataFormatoIncorreto_RF06`, `deveRejeitarHoraFormatoIncorreto_RF06` |

## Arquitetura do Projeto

O aplicativo foi desenvolvido em Java com layouts XML e persistência local em SQLite, organizado nos seguintes pacotes:
- `br.senai.appbarbearia`: Telas do aplicativo (`MainActivity` e `FormularioActivity`).
- `model`: Classe de domínio (`Agendamento`).
- `database`: Gerenciamento do banco SQLite (`BarbeariaDbHelper`) e operações CRUD seguras sem concatenação de SQL (`AgendamentoDAO`).
- `validator`: Regras de negócio e validação (`AgendamentoValidator`).
- `exception`: Exceção customizada para dados inválidos (`AgendamentoInvalidoException`).
- `adapter`: Adaptador para exibição dinâmica da lista (`AgendamentoAdapter`).

## Defeito Encontrado e Corrigido com o Depurador
Sintoma: Ao clicar em um agendamento já cadastrado na MainActivity para editá-lo, a FormularioActivity abria com todos os campos em branco e, ao salvar, criava um novo registro duplicado em vez de atualizar o existente.

Onde estava o problema: Na classe br.senai.appbarbearia.FormularioActivity, dentro do método onCreate(), na leitura do parâmetro da Intent (getIntent().getIntExtra(...)).

Como foi corrigido: Foi inserido um breakpoint na linha de verificação do ID_AGENDAMENTO durante a execução em modo Debug. Ao inspecionar as variáveis, observou-se que a chave recuperada na FormularioActivity estava divergente da chave enviada pela MainActivity, mantendo a variável idEdicao com o valor padrão -1. Após padronizar a chave como "ID_AGENDAMENTO" em ambas as Activities, o método dao.buscarPorId(idEdicao) passou a carregar os dados corretamente.

