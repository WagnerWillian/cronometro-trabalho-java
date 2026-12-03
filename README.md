
# ⏱️ Cronômetro de Trabalho — Java

Aplicação de console desenvolvida em Java para controlar e contabilizar o tempo dedicado a atividades profissionais.

O projeto surgiu da necessidade de acompanhar o tempo gasto na execução de tarefas, especialmente em trabalhos freelancer, permitindo medir com maior precisão a duração das atividades.

Além de sua finalidade prática, o projeto tem como objetivo consolidar conhecimentos de **Java, Programação Orientada a Objetos (POO), lógica de programação e organização de código**.

## 🚀 Funcionalidades

- **Iniciar cronômetro:** inicia a contagem do tempo.
- **Identificação da sessão:** permite informar o nome da atividade realizada.
- **Pausar cronômetro:** interrompe temporariamente a contagem.
- **Retomar cronômetro:** continua a contagem sem contabilizar o período pausado.
- **Encerrar sessão:** finaliza a contagem, apresenta o tempo total e registra a atividade.
- **Histórico de sessões:** permite consultar as atividades concluídas e seus respectivos tempos.
- **Formatação da duração:** apresenta o tempo no formato `HH:mm:ss`, com suporte a durações superiores a 24 horas.
- **Validação de operações:** impede ações incompatíveis com o estado atual do cronômetro.
- **Validação de entradas:** impede nomes vazios e trata opções inválidas do menu.
- **Confirmação de saída:** evita o encerramento acidental da aplicação durante uma sessão ativa.
- **Execução automatizada no Windows:** permite compilar e executar a aplicação utilizando um arquivo `.bat`, sem a necessidade de digitar comandos manualmente.

## 🛠️ Tecnologias utilizadas

- Java 21
- IntelliJ IDEA
- Git e GitHub
- Windows Batch Script (`.bat`)

## 🧠 Conceitos aplicados

- Programação Orientada a Objetos (POO)
- Classes, objetos e métodos
- Encapsulamento e separação de responsabilidades
- Estruturas condicionais e de repetição
- Validação de regras de negócio
- Controle de estados da aplicação com `enum`
- Transições de estado e refatoração de código
- Escopo de variáveis
- Métodos com retorno
- Java Collections (`List` e `ArrayList`)
- Records
- Inferência de tipos com `var`
- Divisão inteira e operador módulo (`%`)
- Conversão de unidades de tempo
- Formatação de informações com `printf()` e `String.format()`
- Extração e reutilização de métodos
- Medição de intervalos utilizando `System.nanoTime()`
- Compilação e execução de aplicações Java pelo terminal
- Automação de compilação e execução utilizando scripts Batch

## ⚙️ Como funciona

O cronômetro utiliza `System.nanoTime()` para medir intervalos de tempo, permitindo controlar a duração das atividades sem depender do horário do sistema.

Durante a execução, o usuário pode iniciar, pausar, retomar e encerrar o cronômetro.

O tempo transcorrido durante as pausas não é contabilizado no resultado final.

### Controle de estados

O enum `EstadoCronometro` representa os três estados possíveis da sessão: `INATIVO`, `EM_EXECUCAO` e `PAUSADO`. Ele substitui os dois atributos booleanos utilizados anteriormente, centralizando a representação do estado atual na classe `Cronometro`.

| Estado atual | Iniciar | Pausar | Retomar | Encerrar |
|---|:---:|:---:|:---:|:---:|
| `INATIVO` | Sim | Não | Não | Não |
| `EM_EXECUCAO` | Não | Sim | Não | Sim |
| `PAUSADO` | Não | Não | Sim | Sim |

As validações e transições são controladas pela classe `Cronometro`, preservando o contrato dos métodos públicos e o comportamento da aplicação sem exigir alterações na classe `Main`.

### Registro e apresentação das sessões

Ao encerrar uma sessão, seu nome e tempo acumulado são armazenados em uma lista, permitindo a consulta posterior pelo menu de histórico.

Internamente, a duração das sessões é armazenada em nanossegundos utilizando o tipo `long`. Para apresentação ao usuário, o tempo é convertido para segundos inteiros e formatado em horas, minutos e segundos (`HH:mm:ss`).

A conversão é centralizada em um único método, reutilizado na pausa, no encerramento e na apresentação do histórico.

A aplicação também realiza validações para evitar operações inválidas, como tentar pausar um cronômetro que ainda não foi iniciado.

> **Nota:** nesta versão, os registros são armazenados apenas em memória. O histórico é perdido ao encerrar a aplicação.

## 📦 Instalação e execução

### Pré-requisitos

- JDK 21 instalado e configurado na variável de ambiente `PATH`.
- Git instalado, caso utilize a clonagem do repositório.

Para verificar a instalação do Java, execute no terminal:

```bash
java -version
javac -version
```

### 1. Obter o projeto

Clone o repositório utilizando o Git:

```bash
git clone https://github.com/WagnerWillian/cronometro-trabalho-java.git
cd cronometro-trabalho-java
```

Também é possível baixar o projeto diretamente pelo GitHub:

1. Clique no botão **Code**.
2. Selecione **Download ZIP**.
3. Extraia os arquivos para uma pasta de sua preferência.

### 2. Execução automatizada — Windows (recomendada)

O projeto disponibiliza o arquivo `executar.bat`, responsável por automatizar a compilação e a execução da aplicação.

Para utilizá-lo:

1. Certifique-se de que o JDK 21 está instalado e configurado.
2. Abra a pasta raiz do projeto.
3. Localize o arquivo `executar.bat`.
4. Clique duas vezes sobre o arquivo.

O script realizará automaticamente a compilação das classes Java e iniciará a aplicação no terminal.

Também é possível executar o script pelo PowerShell:

```powershell
.\executar.bat
```

> **Nota:** o script é destinado ao sistema operacional Windows. Não é necessário instalar o IntelliJ IDEA para executar a aplicação.

### 3. Compilação e execução manual

Para executar a aplicação manualmente, abra um terminal na pasta raiz do projeto.

Compile os arquivos Java:

```bash
javac -encoding UTF-8 -d out src/com/wagner/cronometro/*.java
```

Os arquivos compilados serão armazenados na pasta `out`.

Em seguida, execute a classe principal:

```bash
java -cp out com.wagner.cronometro.Main
```

Essa alternativa permite executar a aplicação sem utilizar o script Batch.

### 4. Executar pelo IntelliJ IDEA

1. Abra o IntelliJ IDEA.
2. Selecione a opção **Open**.
3. Selecione a pasta do projeto.
4. Configure o JDK 21.
5. Localize a classe `Main.java`.
6. Execute o método `main()`.

## 📖 Como utilizar

Ao executar a aplicação, será apresentado o seguinte menu:

```text
====CRONOMETRO====
=                =
= 1 - INICIAR    =
= 2 - PAUSAR     =
= 3 - RETOMAR    =
= 4 - ENCERRAR   =
= 5 - HISTÓRICO  =
= 0 - SAIR       =
=                =
==================
```

| Opção | Descrição |
|:---:|---|
| 1 | Informar o nome da atividade e iniciar a contagem. |
| 2 | Pausar a contagem do tempo. |
| 3 | Retomar uma sessão pausada. |
| 4 | Encerrar e registrar a sessão atual. |
| 5 | Consultar o histórico de sessões concluídas. |
| 0 | Encerrar a aplicação. |

O histórico pode ser consultado durante uma sessão ativa ou pausada, sem interferir na contagem do tempo.

### Exemplo de histórico

```text
===============Histórico===============
  Modelagem         Tempo:02:04:05
  Textura           Tempo:01:32:18
  Estudos           Tempo:00:45:30
=======================================
```

A duração é apresentada no formato `HH:mm:ss`, facilitando a leitura do tempo dedicado a cada atividade.

## 🧪 Testes

Foram realizados testes manuais para verificar o comportamento das principais funcionalidades, incluindo:

- Início da contagem.
- Pausa e retomada.
- Encerramento da sessão.
- Cálculo do tempo acumulado.
- Tentativas de executar operações inválidas.
- Validação de nomes de sessões.
- Registro e consulta do histórico.
- Consulta do histórico vazio.
- Confirmação e cancelamento da saída.
- Tratamento de entradas inválidas.
- Conversão de nanossegundos para segundos inteiros.
- Formatação da duração em horas, minutos e segundos.
- Descarte das frações de segundo na apresentação.
- Suporte a durações superiores a 24 horas.
- Integração da formatação com a pausa, o encerramento e o histórico.
- Testes de regressão das 12 combinações entre estados e operações do cronômetro após a refatoração com `enum`.

### Exemplos de conversão

| Tempo em segundos | Resultado esperado |
|---:|:---:|
| 0 | `00:00:00` |
| 5 | `00:00:05` |
| 59 | `00:00:59` |
| 60 | `00:01:00` |
| 125 | `00:02:05` |
| 3600 | `01:00:00` |
| 7445 | `02:04:05` |
| 86400 | `24:00:00` |
| 90000 | `25:00:00` |
| 1,9 | `00:00:01` |

A lógica de conversão foi desenvolvida e testada isoladamente antes de ser integrada à aplicação principal.

## 📌 Roadmap

### Funcionalidades implementadas

- [x] Controle de início, pausa, retomada e encerramento.
- [x] Validação de operações e entradas.
- [x] Cadastro do nome da tarefa.
- [x] Registro das sessões realizadas.
- [x] Histórico de atividades e tempos registrados.
- [x] Confirmação de saída.
- [x] Formatação do tempo em horas, minutos e segundos (`HH:mm:ss`).
- [x] Refatoração do controle de estados utilizando `enum`.
- [x] Automação da compilação e execução no Windows utilizando script Batch.

### Próximas melhorias

- [ ] Persistência dos dados.
- [ ] Recuperação do histórico ao iniciar a aplicação.
- [ ] Implementação de testes automatizados com JUnit.
- [ ] Distribuição da aplicação como arquivo JAR executável.
- [ ] Desenvolvimento de interface gráfica.

## 📚 Sobre o projeto

Este projeto faz parte dos meus estudos de desenvolvimento de software com Java e está em evolução contínua.

Seu desenvolvimento busca aplicar conceitos aprendidos em situações práticas, com foco na organização do código, implementação de regras de negócio, resolução de problemas e facilidade de utilização da aplicação.
