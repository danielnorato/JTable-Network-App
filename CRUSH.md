# JTable Network Application CRUSH Commands

## Project Structure
```
src/
├── ClientInfo.java      # Serializable data model for client information
├── ServerGUI.java       # Server application with JTable display
└── ClientGUI.java       # Client application for connecting to server
```

## Build Commands
```bash
# Compile all Java files
javac -d . src/*.java

# Run the Server (GUI)
java ServerGUI

# Run the Client (GUI)
java ClientGUI
```

## Test Commands
```bash
# Manual testing procedure:
# 1. Start the server: java ServerGUI
# 2. Click "Iniciar Servidor" in the server GUI
# 3. Start one or more clients: java ClientGUI
# 4. Enter name and click "Conectar" in each client
# 5. Send messages from clients and observe table updates
# 6. Disconnect clients and verify status changes in table
```

## Lint/Format Commands
```bash
# No specific linter configured
```

## Code Style Guidelines

### Naming Conventions
- Classes: PascalCase (e.g., ServerGUI, ClientInfo)
- Methods/Variables: camelCase (e.g., addClientToTable, isConnected)
- Constants: UPPER_SNAKE_CASE

### Imports
- Import only what's needed
- Group java.awt, javax.swing, java.io, java.net, javax.swing.table packages logically

### JTable Usage
- Use DefaultTableModel for dynamic table data
- Implement non-editable cells for display-only data
- Update table data on EDT (Event Dispatch Thread) using SwingUtilities.invokeLater()
- Handle table selection appropriately

### Network Programming
- Server listens on localhost:50000
- Use TCP sockets for reliable communication
- Object serialization with ObjectOutputStream/ObjectInputStream
- Thread-safe collections for managing multiple clients
- Proper resource cleanup on disconnect

### Error Handling
- Use try-catch blocks for network operations and I/O
- Display user-friendly error messages in GUI dialogs
- Log detailed error information in console/log area
- Handle disconnections gracefully

### Swing GUI Development
- Use appropriate layout managers (BorderLayout, FlowLayout)
- Group related components in panels
- Use proper border titles for sections
- Update UI components on EDT only
- Handle window closing events properly

### Threading
- Use separate threads for accepting clients
- Use separate threads for handling each client
- Use separate threads for listening to server messages
- Update UI components on EDT using SwingUtilities.invokeLater()

### General
- 4 spaces for indentation (no tabs)
- Add @author annotation in comment block at top of each file
- Follow Java naming conventions
- Use meaningful variable and method names
- Comment complex logic

## Key Components

### ClientInfo
- Serializable class with name, status, and data fields
- Constructors, getters, and setters

### ServerGUI
- Main server window with JTable for client display
- Controls for starting/stopping server
- Log area for server events
- ClientHandler for managing each client connection
- Thread-safe operations for multiple clients

### ClientGUI
- Client connection window
- Name input field
- Message composition area
- Chat display area
- Connection controls (Connect/Disconnect)
- Message sending capability

## Execution Flow

### Server Operation
1. Launch ServerGUI application
2. Click "Iniciar Servidor" button
3. Server begins listening on port 50000
4. Table displays connected clients with name, status, and data
5. Log area shows connection/disconnection events
6. Clients appear in table when they connect
7. Client data updates as they send messages
8. Status changes to "Desconectado" when clients disconnect
9. Click "Parar Servidor" to shutdown

### Client Operation
1. Launch ClientGUI application
2. Enter name in text field
3. Click "Conectar" button
4. Client connects to server at localhost:50000
5. Enter messages in text area
6. Click "Enviar" to send messages to server
7. Chat area displays conversation history
8. Click "Desconectar" to terminate connection