import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.*;
import java.net.Socket;

public class ClientGUI extends JFrame {
    private static final long serialVersionUID = 1L;
    
    private JTextField nameField;
    private JTextArea messageArea;
    private JTextArea chatArea;
    private JButton connectButton;
    private JButton sendButton;
    private JButton disconnectButton;
    
    private Socket socket;
    private ObjectOutputStream output;
    private ObjectInputStream input;
    private boolean isConnected = false;
    
    public ClientGUI() {
        initializeComponents();
        setupLayout();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Cliente JTable");
        setSize(600, 500);
        setLocationRelativeTo(null);
        
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                disconnect();
            }
        });
    }
    
    private void initializeComponents() {
        nameField = new JTextField(20);
        messageArea = new JTextArea(5, 40);
        chatArea = new JTextArea(15, 40);
        chatArea.setEditable(false);
        chatArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        
        connectButton = new JButton("Conectar");
        sendButton = new JButton("Enviar");
        disconnectButton = new JButton("Desconectar");
        
        sendButton.setEnabled(false);
        disconnectButton.setEnabled(false);
        
        // Add action listeners
        connectButton.addActionListener(new ConnectAction());
        sendButton.addActionListener(new SendAction());
        disconnectButton.addActionListener(e -> disconnect());
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        
        // Top panel with name input
        JPanel topPanel = new JPanel(new FlowLayout());
        topPanel.add(new JLabel("Nome:"));
        topPanel.add(nameField);
        topPanel.add(connectButton);
        topPanel.add(disconnectButton);
        
        // Center panel with message input
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBorder(BorderFactory.createTitledBorder("Mensagem"));
        centerPanel.add(new JScrollPane(messageArea), BorderLayout.CENTER);
        centerPanel.add(sendButton, BorderLayout.SOUTH);
        
        // Bottom panel with chat display
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBorder(BorderFactory.createTitledBorder("Chat"));
        bottomPanel.add(new JScrollPane(chatArea), BorderLayout.CENTER);
        
        // Add panels to frame
        add(topPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }
    
    private class ConnectAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String name = nameField.getText().trim();
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(ClientGUI.this, "Por favor, informe seu nome.", 
                                            "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            connect(name);
        }
    }
    
    private void connect(String name) {
        try {
            socket = new Socket("localhost", 50000);
            output = new ObjectOutputStream(socket.getOutputStream());
            input = new ObjectInputStream(socket.getInputStream());
            
            // Send client name to server
            output.writeObject(name);
            output.flush();
            
            isConnected = true;
            connectButton.setEnabled(false);
            sendButton.setEnabled(true);
            disconnectButton.setEnabled(true);
            nameField.setEditable(false);
            
            logMessage("Conectado ao servidor como: " + name);
            
            // Start listening for messages in a separate thread
            Thread listenThread = new Thread(this::listenForMessages);
            listenThread.start();
            
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(ClientGUI.this, "Não foi possível conectar ao servidor: " + ex.getMessage(), 
                                        "Erro de Conexão", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void listenForMessages() {
        try {
            Object obj;
            while (isConnected && (obj = input.readObject()) != null) {
                if (obj instanceof String) {
                    String message = (String) obj;
                    logMessage("Servidor: " + message);
                }
            }
        } catch (IOException | ClassNotFoundException ex) {
            if (isConnected) {
                logMessage("Conexão perdida com o servidor.");
            }
        }
    }
    
    private class SendAction implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            sendMessage();
        }
    }
    
    private void sendMessage() {
        if (!isConnected) return;
        
        String message = messageArea.getText().trim();
        if (message.isEmpty()) return;
        
        try {
            output.writeObject(message);
            output.flush();
            logMessage("Você: " + message);
            messageArea.setText("");
        } catch (IOException ex) {
            logMessage("Erro ao enviar mensagem: " + ex.getMessage());
            disconnect();
        }
    }
    
    private void disconnect() {
        isConnected = false;
        
        try {
            if (output != null) output.close();
            if (input != null) input.close();
            if (socket != null) socket.close();
        } catch (IOException ex) {
            logMessage("Erro ao fechar conexão: " + ex.getMessage());
        }
        
        connectButton.setEnabled(true);
        sendButton.setEnabled(false);
        disconnectButton.setEnabled(false);
        nameField.setEditable(true);
        
        logMessage("Desconectado do servidor.");
    }
    
    private void logMessage(String message) {
        SwingUtilities.invokeLater(() -> {
            chatArea.append("[" + new java.util.Date() + "] " + message + "\n");
            chatArea.setCaretPosition(chatArea.getDocument().getLength());
        });
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            
            new ClientGUI().setVisible(true);
        });
    }
}