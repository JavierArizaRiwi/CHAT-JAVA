package com.riwi.chat.client.view;

import com.riwi.chat.shared.ChatMessageDto;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Vista MVC. No conoce sockets, JDBC ni reglas de negocio.
 */
public class ChatView extends JFrame {
    private final CardLayout cards = new CardLayout();
    private final JPanel root = new JPanel(cards);

    private final JTextField username = new JTextField();
    private final JPasswordField password = new JPasswordField();
    private final JButton register = new JButton("Registrarme");
    private final JButton login = new JButton("Iniciar sesión");

    private final JTextArea messages = new JTextArea();
    private final DefaultListModel<String> usersModel = new DefaultListModel<>();
    private final JTextField message = new JTextField();
    private final JButton send = new JButton("Enviar");

    public ChatView() {
        setTitle("Riwi LAN Chat");
        setSize(820, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        root.add(loginPanel(), "LOGIN");
        root.add(chatPanel(), "CHAT");
        setContentPane(root);
    }

    private JPanel loginPanel() {
        JPanel wrapper = new JPanel(new GridBagLayout());
        JPanel form = new JPanel(new GridLayout(0, 1, 8, 8));
        form.setBorder(BorderFactory.createTitledBorder("Acceso"));
        form.setPreferredSize(new Dimension(340, 220));

        form.add(new JLabel("Usuario"));
        form.add(username);
        form.add(new JLabel("Contraseña"));
        form.add(password);
        form.add(register);
        form.add(login);

        wrapper.add(form);
        return wrapper;
    }

    private JPanel chatPanel() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        messages.setEditable(false);
        messages.setLineWrap(true);
        messages.setWrapStyleWord(true);

        JList<String> users = new JList<>(usersModel);
        JScrollPane usersScroll = new JScrollPane(users);
        usersScroll.setBorder(BorderFactory.createTitledBorder("Conectados"));
        usersScroll.setPreferredSize(new Dimension(170, 0));

        JPanel composer = new JPanel(new BorderLayout(8, 0));
        composer.add(message, BorderLayout.CENTER);
        composer.add(send, BorderLayout.EAST);

        panel.add(new JScrollPane(messages), BorderLayout.CENTER);
        panel.add(usersScroll, BorderLayout.EAST);
        panel.add(composer, BorderLayout.SOUTH);
        return panel;
    }

    public void onRegister(ActionListener listener) { register.addActionListener(listener); }
    public void onLogin(ActionListener listener) { login.addActionListener(listener); }
    public void onSend(ActionListener listener) {
        send.addActionListener(listener);
        message.addActionListener(listener);
    }

    public String username() { return username.getText().trim(); }
    public String password() { return new String(password.getPassword()); }
    public String message() { return message.getText(); }

    public void showChat() {
        cards.show(root, "CHAT");
        message.requestFocusInWindow();
    }

    public void clearInput() {
        message.setText("");
        message.requestFocusInWindow();
    }

    public void renderHistory(List<ChatMessageDto> history) {
        messages.setText("");
        history.forEach(this::appendMessage);
    }

    public void appendMessage(ChatMessageDto value) {
        String time = value.getSentAt().format(DateTimeFormatter.ofPattern("HH:mm"));
        messages.append("[%s] %s: %s%n".formatted(time, value.getSender(), value.getContent()));
        messages.setCaretPosition(messages.getDocument().getLength());
    }

    public void renderUsers(List<String> values) {
        usersModel.clear();
        values.forEach(usersModel::addElement);
    }

    public void info(String text) {
        JOptionPane.showMessageDialog(this, text, "Información", JOptionPane.INFORMATION_MESSAGE);
    }

    public void error(String text) {
        JOptionPane.showMessageDialog(this, text, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
