import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.*;
import java.net.*;
import java.util.concurrent.CopyOnWriteArrayList;

public class ServerGUI extends JFrame {
    private static final long serialVersionUID = 1L;
    
    private JTable clientTable;
    private DefaultTableModel tableModel;
    private JTextArea logArea;
    private ServerSocket serverSocket;
    private CopyOnWriteArrayList<ClientHandler> clients;
    private boolean isRunning = false;
    
    public ServerGUI() {
        clients = new CopyOnWriteArrayList<>();
        initializeComponents();
        setupLayout();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Servidor JTable");
        setSize(800, 600);
        setLocationRelativeTo(null);
        
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                stopServer();
            }
        });
    }
    
    private void initializeComponents() {
        // Table setup
        String[] columnNames = {"Nome", "Status", "Dados"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            private static final long serialVersionUID = 1L;
            
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        clientTable = new JTable(tableModel);
        clientTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Log area
        logArea = new JTextArea(10, 50);
        logArea.setEditable(false);
        logArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Top panel with controls
        JPanel controlPanel = new JPanel(new FlowLayout());
        JButton startButton = new JButton("Iniciar Servidor");
        JButton stopButton = new JButton("Parar Servidor");
        
        startButton.addActionListener(e -> startServer());
        stopButton.addActionListener(e -> stopServer());
        
        controlPanel.add(startButton);
        controlPanel.add(stopButton);
        
        // Table scroll pane
        JScrollPane tableScrollPane = new JScrollPane(clientTable);
        tableScrollPane.setPreferredSize(new Dimension(780, 300));
        
        // Log scroll pane
        JScrollPane logScrollPane = new JScrollPane(logArea);
        logScrollPane.setPreferredSize(new Dimension(780, 200));
        
        // Add components to frame
        add(controlPanel, BorderLayout.NORTH);
        add(tableScrollPane, BorderLayout.CENTER);
        add(logScrollPane, BorderLayout.SOUTH);
    }
    
    private void startServer() {
        if (isRunning) {
            logMessage("Servidor já está em execução.");
            return;
        }
        
        try {
            serverSocket = new ServerSocket(50000);
            isRunning = true;
            logMessage("Servidor iniciado na porta 50000");
            
            // Start accepting clients in a separate thread
            Thread acceptThread = new Thread(this::acceptClients);
            acceptThread.start();
        } catch (IOException e) {
            logMessage("Erro ao iniciar servidor: " + e.getMessage());
        }
    }
    
    private void stopServer() {
        isRunning = false;
        
        // Close all client connections
        for (ClientHandler client : clients) {
            client.disconnect();
        }
        clients.clear();
        
        // Close server socket
        if (serverSocket != null && !serverSocket.isClosed()) {
            try {
                serverSocket.close();
                logMessage("Servidor parado.");
            } catch (IOException e) {
                logMessage("Erro ao parar servidor: " + e.getMessage());
            }
        }
        
        // Update table to show all clients as disconnected
        updateAllClientsStatus("Desconectado");
    }
    
    private void acceptClients() {
        while (isRunning) {
            try {
                Socket clientSocket = serverSocket.accept();
                ClientHandler clientHandler = new ClientHandler(clientSocket, this);
                clients.add(clientHandler);
                
                // Start client handler thread
                Thread clientThread = new Thread(clientHandler);
                clientThread.start();
                
                logMessage("Novo cliente conectado: " + clientSocket.getInetAddress().getHostAddress());
            } catch (IOException e) {
                if (isRunning) {
                    logMessage("Erro ao aceitar cliente: " + e.getMessage());
                }
                break;
            }
        }
    }
    
    public void addClientToTable(String name) {
        SwingUtilities.invokeLater(() -> {
            tableModel.addRow(new Object[]{name, "Conectado", ""});
        });
    }
    
    public void updateClientData(String name, String data) {
        SwingUtilities.invokeLater(() -> {
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                if (name.equals(tableModel.getValueAt(i, 0))) {
                    tableModel.setValueAt(data, i, 2);
                    break;
                }
            }
        });
    }
    
    public void updateClientStatus(String name, String status) {
        SwingUtilities.invokeLater(() -> {
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                if (name.equals(tableModel.getValueAt(i, 0))) {
                    tableModel.setValueAt(status, i, 1);
                    break;
                }
            }
        });
    }
    
    private void updateAllClientsStatus(String status) {
        SwingUtilities.invokeLater(() -> {
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                tableModel.setValueAt(status, i, 1);
            }
        });
    }
    
    public void removeClient(ClientHandler client) {
        clients.remove(client);
    }
    
    public void logMessage(String message) {
        SwingUtilities.invokeLater(() -> {
            logArea.append("[" + new java.util.Date() + "] " + message + "\n");
            logArea.setCaretPosition(logArea.getDocument().getLength());
        });
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            
            new ServerGUI().setVisible(true);
        });
    }
}

class ClientHandler implements Runnable {
    private Socket socket;
    private ServerGUI serverGUI;
    private ObjectInputStream input;
    private ObjectOutputStream output;
    private String clientName;
    private boolean isConnected = false;
    
    public ClientHandler(Socket socket, ServerGUI serverGUI) {
        this.socket = socket;
        this.serverGUI = serverGUI;
    }
    
    @Override
    public void run() {
        try {
            output = new ObjectOutputStream(socket.getOutputStream());
            input = new ObjectInputStream(socket.getInputStream());
            
            // Read client name
            clientName = (String) input.readObject();
            serverGUI.addClientToTable(clientName);
            isConnected = true;
            
            // Process client messages
            Object obj;
            while ((obj = input.readObject()) != null) {
                if (obj instanceof String) {
                    String message = (String) obj;
                    serverGUI.updateClientData(clientName, message);
                    serverGUI.logMessage("Mensagem de " + clientName + ": " + message);
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            if (isConnected) {
                serverGUI.logMessage("Cliente " + clientName + " desconectado: " + e.getMessage());
                serverGUI.updateClientStatus(clientName, "Desconectado");
            }
        } finally {
            disconnect();
            serverGUI.removeClient(this);
        }
    }
    
    public void disconnect() {
        isConnected = false;
        try {
            if (input != null) input.close();
            if (output != null) output.close();
            if (socket != null) socket.close();
        } catch (IOException e) {
            serverGUI.logMessage("Erro ao fechar conexão com cliente: " + e.getMessage());
        }
    }
    
    public String getClientName() {
        return clientName;
    }
}