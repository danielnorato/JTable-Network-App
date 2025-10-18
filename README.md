# Projeto Cliente e Servidor com JTable

Este projeto implementa um sistema cliente-servidor em Java que utiliza TCP sockets para comunicação e exibe informações dos clientes conectados em uma tabela JTable.

## Funcionalidades

### Servidor
- Interface gráfica com JTable para exibir clientes conectados
- Colunas: Nome, Status (Conectado/Desconectado) e Dados
- Log de eventos em tempo real
- Controles para iniciar e parar o servidor
- Gerenciamento automático de conexões de clientes

### Cliente
- Interface gráfica para conexão ao servidor
- Campo para informar nome do usuário
- Área para digitar mensagens
- Área de chat para visualizar conversas
- Controles para conectar, desconectar e enviar mensagens

## Estrutura do Projeto

```
src/
├── ClientInfo.java      # Modelo de dados para informações do cliente
├── ServerGUI.java       # Aplicação servidor com interface gráfica
└── ClientGUI.java       # Aplicação cliente com interface gráfica
```

## Requisitos

- Java 8 ou superior
- IDE com suporte a Swing (Opcional)

## Como Compilar

```bash
javac -d . src/*.java
```

## Como Executar

1. Iniciar o Servidor:
   ```bash
   java ServerGUI
   ```
   - Clique no botão "Iniciar Servidor"

2. Iniciar Clientes:
   ```bash
   java ClientGUI
   ```
   - Informe um nome
   - Clique no botão "Conectar"
   - Digite mensagens e clique em "Enviar"

## Protocolo de Comunicação

- O servidor escuta na porta 50000
- O cliente se conecta ao servidor em localhost:50000
- Após conexão, o cliente envia seu nome
- O servidor adiciona o cliente à tabela com status "Conectado"
- O cliente pode enviar mensagens que aparecem na coluna "Dados" da tabela
- Ao desconectar, o status do cliente muda para "Desconectado"

## Observações

- O servidor pode gerenciar múltiplos clientes simultaneamente
- A interface é atualizada em tempo real conforme clientes se conectam/desconectam
- As mensagens dos clientes são exibidas na tabela
- Todos os recursos são liberados adequadamente ao desconectar