package gui;

import crypto.CryptoUtils;
import exception.CryptoException;
import exception.ValidationException;
import service.FileEncryptionService;
import utility.InputValidator;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.event.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/**
 * EncryptionFrame - Main GUI window for the Encryption Decryption Tool.
 * Features a modern dark theme with gradient styling.
 */
public class EncryptionFrame extends JFrame {

    // Color scheme - Dark modern theme
    private static final Color BG_DARK = new Color(15, 23, 42);
    private static final Color BG_CARD = new Color(30, 41, 59);
    private static final Color BORDER_COLOR = new Color(51, 65, 85);
    private static final Color TEXT_PRIMARY = new Color(226, 232, 240);
    private static final Color TEXT_SECONDARY = new Color(148, 163, 184);
    private static final Color ACCENT_PURPLE = new Color(124, 58, 237);
    private static final Color ACCENT_GREEN = new Color(5, 150, 105);
    private static final Color ACCENT_BLUE = new Color(3, 105, 161);
    private static final Color ACCENT_ORANGE = new Color(180, 83, 9);
    private static final Color ACCENT_RED = new Color(220, 38, 38);
    private static final Color SUCCESS_COLOR = new Color(34, 197, 94);
    private static final Color ERROR_COLOR = new Color(248, 113, 113);

    // Components
    private JTextArea inputTextArea;
    private JTextArea outputTextArea;
    private JPasswordField passwordField;
    private JCheckBox showPasswordCheckBox;
    private JLabel statusLabel;
    private JLabel fileLabel;
    private File selectedFile;
    private FileEncryptionService fileService;

    public EncryptionFrame() {
        setTitle("Encryption Decryption Tool - Secure Data Protection");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 750);
        setMinimumSize(new Dimension(900, 650));
        setLocationRelativeTo(null);

        // Initialize file service with absolute path
        File outputDir = new File(System.getProperty("user.dir"), "encrypted_files");
        if (!outputDir.exists()) outputDir.mkdirs();
        File decryptDir = new File(System.getProperty("user.dir"), "decrypted_files");
        if (!decryptDir.exists()) decryptDir.mkdirs();
        fileService = new FileEncryptionService(outputDir);

        setupLookAndFeel();
        initComponents();
    }

    private void setupLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            // Fallback to default
        }
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout(0, 0));
        mainPanel.setBackground(BG_DARK);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));

        mainPanel.add(createHeaderPanel(), BorderLayout.NORTH);
        mainPanel.add(createCenterPanel(), BorderLayout.CENTER);
        mainPanel.add(createStatusPanel(), BorderLayout.SOUTH);

        setContentPane(mainPanel);
    }

    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG_DARK);
        panel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        JLabel titleLabel = new JLabel("Encryption Decryption Tool");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(new Color(56, 189, 248));
        panel.add(titleLabel, BorderLayout.WEST);

        JLabel subtitleLabel = new JLabel("AES-256-GCM | PBKDF2 | Secure Data Protection");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitleLabel.setForeground(TEXT_SECONDARY);
        panel.add(subtitleLabel, BorderLayout.SOUTH);

        JPanel badgePanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        badgePanel.setBackground(BG_DARK);
        badgePanel.add(createBadge("AES-256 GCM", new Color(167, 139, 250)));
        badgePanel.add(createBadge("PBKDF2", new Color(56, 189, 248)));
        badgePanel.add(createBadge("Authenticated", new Color(52, 211, 153)));
        panel.add(badgePanel, BorderLayout.EAST);

        return panel;
    }

    private JLabel createBadge(String text, Color color) {
        JLabel badge = new JLabel(text);
        badge.setFont(new Font("Segoe UI", Font.BOLD, 11));
        badge.setForeground(color);
        badge.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(color.getRed(), color.getGreen(), color.getBlue(), 80), 1),
            BorderFactory.createEmptyBorder(4, 12, 4, 12)
        ));
        badge.setOpaque(true);
        badge.setBackground(new Color(color.getRed(), color.getGreen(), color.getBlue(), 30));
        return badge;
    }

    private JPanel createCenterPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 2, 16, 0));
        panel.setBackground(BG_DARK);
        panel.add(createInputPanel());
        panel.add(createOutputPanel());
        return panel;
    }

    private JPanel createInputPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.setBackground(BG_DARK);

        JLabel titleLabel = new JLabel("Input");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        titleLabel.setForeground(new Color(167, 139, 250));
        panel.add(titleLabel, BorderLayout.NORTH);

        inputTextArea = new JTextArea();
        inputTextArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        inputTextArea.setLineWrap(true);
        inputTextArea.setWrapStyleWord(true);
        inputTextArea.setBackground(new Color(15, 23, 42));
        inputTextArea.setForeground(TEXT_PRIMARY);
        inputTextArea.setCaretColor(TEXT_PRIMARY);
        inputTextArea.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        inputTextArea.setText("Enter your plaintext here...");
        inputTextArea.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (inputTextArea.getText().equals("Enter your plaintext here...")) {
                    inputTextArea.setText("");
                }
            }
            @Override
            public void focusLost(FocusEvent e) {
                if (inputTextArea.getText().trim().isEmpty()) {
                    inputTextArea.setText("Enter your plaintext here...");
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(inputTextArea);
        scrollPane.setBorder(createCardBorder());
        scrollPane.setBackground(BG_CARD);
        panel.add(scrollPane, BorderLayout.CENTER);

        panel.add(createPasswordFilePanel(), BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createOutputPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.setBackground(BG_DARK);

        JLabel titleLabel = new JLabel("Output");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        titleLabel.setForeground(new Color(52, 211, 153));
        panel.add(titleLabel, BorderLayout.NORTH);

        outputTextArea = new JTextArea();
        outputTextArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        outputTextArea.setLineWrap(true);
        outputTextArea.setWrapStyleWord(true);
        outputTextArea.setBackground(new Color(15, 23, 42));
        outputTextArea.setForeground(TEXT_PRIMARY);
        outputTextArea.setCaretColor(TEXT_PRIMARY);
        outputTextArea.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        outputTextArea.setEditable(false);
        outputTextArea.setText("Encrypted output will appear here...");

        JScrollPane scrollPane = new JScrollPane(outputTextArea);
        scrollPane.setBorder(createCardBorder());
        scrollPane.setBackground(BG_CARD);
        panel.add(scrollPane, BorderLayout.CENTER);

        panel.add(createOutputActionPanel(), BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createPasswordFilePanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(BG_DARK);

        // Password field row
        JPanel passwordPanel = new JPanel(new BorderLayout(8, 0));
        passwordPanel.setBackground(BG_DARK);
        passwordPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        passwordPanel.setPreferredSize(new Dimension(0, 40));

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        passwordLabel.setForeground(TEXT_SECONDARY);
        passwordPanel.add(passwordLabel, BorderLayout.WEST);

        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Consolas", Font.PLAIN, 14));
        passwordField.setBackground(new Color(15, 23, 42));
        passwordField.setForeground(TEXT_PRIMARY);
        passwordField.setCaretColor(TEXT_PRIMARY);
        passwordField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR, 1),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        passwordField.setEchoChar('*');
        passwordPanel.add(passwordField, BorderLayout.CENTER);

        showPasswordCheckBox = new JCheckBox("Show");
        showPasswordCheckBox.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        showPasswordCheckBox.setForeground(TEXT_SECONDARY);
        showPasswordCheckBox.setBackground(BG_DARK);
        showPasswordCheckBox.addActionListener(e -> {
            if (showPasswordCheckBox.isSelected()) {
                passwordField.setEchoChar((char) 0);
            } else {
                passwordField.setEchoChar('*');
            }
        });
        passwordPanel.add(showPasswordCheckBox, BorderLayout.EAST);

        panel.add(passwordPanel);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));

        // File selection row - make it very visible
        JPanel filePanel = new JPanel(new BorderLayout(8, 0));
        filePanel.setBackground(BG_DARK);
        filePanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        filePanel.setPreferredSize(new Dimension(0, 40));

        fileLabel = new JLabel("  No file selected");
        fileLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        fileLabel.setForeground(TEXT_SECONDARY);
        fileLabel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(100, 116, 139), 1),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        fileLabel.setOpaque(true);
        fileLabel.setBackground(new Color(15, 23, 42));
        filePanel.add(fileLabel, BorderLayout.CENTER);

        JButton selectFileBtn = createStyledButton("Select File", new Color(59, 130, 246));
        selectFileBtn.setPreferredSize(new Dimension(120, 40));
        selectFileBtn.addActionListener(e -> selectFile());
        filePanel.add(selectFileBtn, BorderLayout.EAST);

        panel.add(filePanel);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));

        // Main action buttons row
        JPanel actionPanel = new JPanel(new GridLayout(1, 4, 8, 0));
        actionPanel.setBackground(BG_DARK);
        actionPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        actionPanel.setPreferredSize(new Dimension(0, 45));

        JButton encryptTextBtn = createGradientButton("Encrypt Text", ACCENT_PURPLE);
        encryptTextBtn.addActionListener(e -> encryptText());
        actionPanel.add(encryptTextBtn);

        JButton decryptTextBtn = createGradientButton("Decrypt Text", ACCENT_GREEN);
        decryptTextBtn.addActionListener(e -> decryptText());
        actionPanel.add(decryptTextBtn);

        JButton encryptFileBtn = createGradientButton("Encrypt File", ACCENT_BLUE);
        encryptFileBtn.addActionListener(e -> encryptFile());
        actionPanel.add(encryptFileBtn);

        JButton decryptFileBtn = createGradientButton("Decrypt File", ACCENT_ORANGE);
        decryptFileBtn.addActionListener(e -> decryptFile());
        actionPanel.add(decryptFileBtn);

        panel.add(actionPanel);

        return panel;
    }

    private JPanel createOutputActionPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 4, 8, 0));
        panel.setBackground(BG_DARK);

        JButton copyBtn = createStyledButton("Copy Output", new Color(51, 65, 85));
        copyBtn.addActionListener(e -> copyOutput());
        panel.add(copyBtn);

        JButton saveBtn = createStyledButton("Save Output", new Color(51, 65, 85));
        saveBtn.addActionListener(e -> saveOutput());
        panel.add(saveBtn);

        JButton clearBtn = createStyledButton("Clear All", new Color(51, 65, 85));
        clearBtn.addActionListener(e -> clearAll());
        panel.add(clearBtn);

        JButton exitBtn = createStyledButton("Exit", new Color(51, 65, 85));
        exitBtn.addActionListener(e -> exitApplication());
        panel.add(exitBtn);

        return panel;
    }

    private JPanel createStatusPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG_CARD);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, BORDER_COLOR),
            BorderFactory.createEmptyBorder(10, 16, 10, 16)
        ));

        statusLabel = new JLabel("Ready - Enter text or select a file to begin");
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        statusLabel.setForeground(TEXT_SECONDARY);
        panel.add(statusLabel, BorderLayout.WEST);

        JLabel infoLabel = new JLabel("AES-256-GCM | PBKDF2 (65,536 iterations) | Secure Random IV");
        infoLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        infoLabel.setForeground(new Color(100, 116, 139));
        panel.add(infoLabel, BorderLayout.EAST);

        return panel;
    }

    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                g2d.setColor(bgColor);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 6, 6);

                g2d.setColor(TEXT_PRIMARY);
                g2d.setFont(getFont());
                FontMetrics fm = g2d.getFontMetrics();
                int textX = (getWidth() - fm.stringWidth(getText())) / 2;
                int textY = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g2d.drawString(getText(), textX, textY);

                g2d.dispose();
            }
        };
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setForeground(TEXT_PRIMARY);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(0, 36));

        return button;
    }

    private JButton createGradientButton(String text, Color baseColor) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g.create();
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                GradientPaint gradient = new GradientPaint(
                    0, 0, baseColor,
                    0, getHeight(), baseColor.brighter()
                );
                g2d.setPaint(gradient);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);

                g2d.setColor(Color.WHITE);
                g2d.setFont(getFont());
                FontMetrics fm = g2d.getFontMetrics();
                int textX = (getWidth() - fm.stringWidth(getText())) / 2;
                int textY = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g2d.drawString(getText(), textX, textY);

                g2d.dispose();
            }
        };
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(0, 40));

        return button;
    }

    private Border createCardBorder() {
        return BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_COLOR, 1),
            BorderFactory.createEmptyBorder(0, 0, 0, 0)
        );
    }

    // ==================== ACTION HANDLERS ====================

    private void encryptText() {
        try {
            String plaintext = inputTextArea.getText();
            String password = new String(passwordField.getPassword());

            InputValidator.validatePlaintext(plaintext);
            InputValidator.validatePassword(password);

            setStatus("Encrypting...", TEXT_SECONDARY);

            String ciphertext = CryptoUtils.encryptText(plaintext, password);
            outputTextArea.setText(ciphertext);
            outputTextArea.setCaretPosition(0);

            setStatus("Encryption successful! Ciphertext generated with AES-256-GCM.", SUCCESS_COLOR);

        } catch (ValidationException e) {
            setStatus("Validation Error: " + e.getMessage(), ERROR_COLOR);
            JOptionPane.showMessageDialog(this, e.getMessage(), "Validation Error", JOptionPane.WARNING_MESSAGE);
        } catch (CryptoException e) {
            setStatus("Encryption Error: " + e.getMessage(), ERROR_COLOR);
            JOptionPane.showMessageDialog(this, e.getMessage(), "Encryption Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void decryptText() {
        try {
            String ciphertext = inputTextArea.getText();
            String password = new String(passwordField.getPassword());

            InputValidator.validateCiphertext(ciphertext);
            InputValidator.validatePassword(password);

            setStatus("Decrypting...", TEXT_SECONDARY);

            String plaintext = CryptoUtils.decryptText(ciphertext, password);
            outputTextArea.setText(plaintext);
            outputTextArea.setCaretPosition(0);

            setStatus("Decryption successful! Original text restored.", SUCCESS_COLOR);

        } catch (ValidationException e) {
            setStatus("Validation Error: " + e.getMessage(), ERROR_COLOR);
            JOptionPane.showMessageDialog(this, e.getMessage(), "Validation Error", JOptionPane.WARNING_MESSAGE);
        } catch (CryptoException e) {
            setStatus("Decryption Error: " + e.getMessage(), ERROR_COLOR);
            JOptionPane.showMessageDialog(this, e.getMessage(), "Decryption Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void selectFile() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Select a File");
        fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
        fileChooser.setCurrentDirectory(new File(System.getProperty("user.dir")));

        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            selectedFile = fileChooser.getSelectedFile();
            if (selectedFile != null && selectedFile.exists()) {
                fileLabel.setText(selectedFile.getName());
                fileLabel.setForeground(new Color(56, 189, 248));
                setStatus("File selected: " + selectedFile.getAbsolutePath(), TEXT_SECONDARY);
            }
        }
    }

    private void encryptFile() {
        try {
            if (selectedFile == null) {
                setStatus("No file selected. Click Select File first.", ERROR_COLOR);
                JOptionPane.showMessageDialog(this, "Please select a file first using the Select File button.", "No File Selected", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String password = new String(passwordField.getPassword());
            InputValidator.validateFileForEncryption(selectedFile);
            InputValidator.validatePassword(password);

            setStatus("Encrypting file: " + selectedFile.getName() + "...", TEXT_SECONDARY);

            File outputFile = fileService.encryptFile(selectedFile, password, this);

            if (outputFile != null) {
                outputTextArea.setText("File encrypted successfully!\n\n" +
                    "Original: " + selectedFile.getName() + "\n" +
                    "Encrypted: " + outputFile.getName() + "\n" +
                    "Location: " + outputFile.getAbsolutePath() + "\n\n" +
                    "File size: " + selectedFile.length() + " bytes");
                setStatus("File encrypted successfully! Output: " + outputFile.getName(), SUCCESS_COLOR);
            } else {
                setStatus("File encryption cancelled by user.", TEXT_SECONDARY);
            }

        } catch (ValidationException e) {
            setStatus("Validation Error: " + e.getMessage(), ERROR_COLOR);
            JOptionPane.showMessageDialog(this, e.getMessage(), "Validation Error", JOptionPane.WARNING_MESSAGE);
        } catch (CryptoException e) {
            setStatus("Encryption Error: " + e.getMessage(), ERROR_COLOR);
            JOptionPane.showMessageDialog(this, e.getMessage(), "Encryption Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void decryptFile() {
        try {
            if (selectedFile == null) {
                setStatus("No file selected. Click Select File first.", ERROR_COLOR);
                JOptionPane.showMessageDialog(this, "Please select a file first using the Select File button.", "No File Selected", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String password = new String(passwordField.getPassword());
            InputValidator.validateFileForDecryption(selectedFile);
            InputValidator.validatePassword(password);

            setStatus("Decrypting file: " + selectedFile.getName() + "...", TEXT_SECONDARY);

            File outputFile = fileService.decryptFile(selectedFile, password, this);

            if (outputFile != null) {
                outputTextArea.setText("File decrypted successfully!\n\n" +
                    "Encrypted: " + selectedFile.getName() + "\n" +
                    "Decrypted: " + outputFile.getName() + "\n" +
                    "Location: " + outputFile.getAbsolutePath() + "\n\n" +
                    "File size: " + outputFile.length() + " bytes");
                setStatus("File decrypted successfully! Output: " + outputFile.getName(), SUCCESS_COLOR);
            } else {
                setStatus("File decryption cancelled by user.", TEXT_SECONDARY);
            }

        } catch (ValidationException e) {
            setStatus("Validation Error: " + e.getMessage(), ERROR_COLOR);
            JOptionPane.showMessageDialog(this, e.getMessage(), "Validation Error", JOptionPane.WARNING_MESSAGE);
        } catch (CryptoException e) {
            setStatus("Decryption Error: " + e.getMessage(), ERROR_COLOR);
            JOptionPane.showMessageDialog(this, e.getMessage(), "Decryption Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void copyOutput() {
        String output = outputTextArea.getText();
        if (output == null || output.isEmpty() || output.equals("Encrypted output will appear here...")) {
            setStatus("Nothing to copy. Perform an operation first.", ERROR_COLOR);
            return;
        }

        Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
        clipboard.setContents(new StringSelection(output), null);
        setStatus("Output copied to clipboard!", SUCCESS_COLOR);
    }

    private void saveOutput() {
        String output = outputTextArea.getText();
        if (output == null || output.isEmpty() || output.equals("Encrypted output will appear here...")) {
            setStatus("Nothing to save. Perform an operation first.", ERROR_COLOR);
            return;
        }

        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save Output");
        fileChooser.setSelectedFile(new File("output.txt"));
        fileChooser.setCurrentDirectory(new File(System.getProperty("user.dir")));

        int result = fileChooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try (FileWriter writer = new FileWriter(file)) {
                writer.write(output);
                setStatus("Output saved to: " + file.getAbsolutePath(), SUCCESS_COLOR);
            } catch (IOException e) {
                setStatus("Failed to save file: " + e.getMessage(), ERROR_COLOR);
                JOptionPane.showMessageDialog(this, "Failed to save: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void clearAll() {
        inputTextArea.setText("Enter your plaintext here...");
        outputTextArea.setText("Encrypted output will appear here...");
        passwordField.setText("");
        selectedFile = null;
        fileLabel.setText("No file selected");
        fileLabel.setForeground(TEXT_SECONDARY);
        setStatus("All fields cleared. Ready for new operation.", TEXT_SECONDARY);
    }

    private void exitApplication() {
        int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to exit?",
            "Confirm Exit",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );
        if (choice == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    private void setStatus(String message, Color color) {
        statusLabel.setText(message);
        statusLabel.setForeground(color);
    }
}
