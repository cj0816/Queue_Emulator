/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package queue_emulator;
import javax.swing.*;
import java.awt.*;
import java.util.LinkedList;
import java.util.Queue;
/**
 *
 * @author Carl Joseph
 */
public class QueuePage extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(QueuePage.class.getName());

    private final Queue<String> queue = new LinkedList<>();
    private final DefaultListModel<String> model = new DefaultListModel<>();
    private int maxSize = 10;

    public QueuePage() {
        this(10);
    }

    public QueuePage(int size) {
        this.maxSize = size;
        initUI();
    }

    private void initUI() {
        setTitle("Queue Emulator");
        setSize(900, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        setResizable(false);

        JPanel bg = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(
                        0, 0, new Color(25, 24, 59),
                        getWidth(), getHeight(), new Color(255, 179, 71)
                );
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        bg.setBounds(0, 0, 900, 550);
        bg.setLayout(null);
        add(bg);

        
        JPanel card = new JPanel();
        card.setLayout(null);
        card.setBackground(new Color(255, 255, 255, 230));
        card.setBounds(150, 70, 600, 380);
        bg.add(card);

   
        JLabel title = new JLabel("Queue Simulation", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI Semibold", Font.BOLD, 26));
        title.setForeground(new Color(25, 24, 59));
        title.setBounds(0, 20, 600, 40);
        card.add(title);

        JLabel sizeLabel = new JLabel("Queue Size: " + maxSize, SwingConstants.CENTER);
        sizeLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        sizeLabel.setForeground(new Color(80, 80, 80));
        sizeLabel.setBounds(0, 60, 600, 25);
        card.add(sizeLabel);

        // Queue Display
        JList<String> queueList = new JList<>(model);
        queueList.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        queueList.setFixedCellHeight(35);
        queueList.setBackground(new Color(245, 245, 245));
        queueList.setSelectionBackground(new Color(25, 24, 59));
        queueList.setSelectionForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(queueList);
        scrollPane.setBounds(180, 100, 240, 180);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        card.add(scrollPane);

        // Input Field 
        JTextField inputField = new JTextField();
        inputField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        inputField.setBounds(180, 300, 240, 35);
        card.add(inputField);

        // Enqueue Button
        JButton enqueueBtn = new JButton("Enqueue");
        enqueueBtn.setFont(new Font("Segoe UI Semibold", Font.BOLD, 14));
        enqueueBtn.setBackground(new Color(25, 24, 59));
        enqueueBtn.setForeground(Color.WHITE);
        enqueueBtn.setBounds(60, 300, 100, 35);
        enqueueBtn.setFocusPainted(false);
        enqueueBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        card.add(enqueueBtn);

        // Dequeue Button
        JButton dequeueBtn = new JButton("Dequeue");
        dequeueBtn.setFont(new Font("Segoe UI Semibold", Font.BOLD, 14));
        dequeueBtn.setBackground(new Color(255, 179, 71));
        dequeueBtn.setBounds(440, 300, 100, 35);
        dequeueBtn.setFocusPainted(false);
        dequeueBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        card.add(dequeueBtn);

        // Back Button Return to FrontPage
        JButton backBtn = new JButton("Back");
        backBtn.setFont(new Font("Segoe UI Semibold", Font.BOLD, 13));
        backBtn.setBackground(new Color(230, 230, 230));
        backBtn.setBounds(20, 20, 90, 30);
        backBtn.setFocusPainted(false);
        backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backBtn.setForeground(new Color(25, 24, 59));
        bg.add(backBtn);

        backBtn.addActionListener(e -> {
            dispose(); 
            new FrontPage().setVisible(true); 
        });

        // Status Label
        JLabel status = new JLabel("Ready", SwingConstants.CENTER);
        status.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        status.setForeground(new Color(70, 70, 70));
        status.setBounds(0, 340, 600, 25);
        card.add(status);

        // Enqueue
        enqueueBtn.addActionListener(e -> {
            String value = inputField.getText().trim();
            if (value.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a value!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (queue.size() >= maxSize) {
                status.setForeground(Color.RED);
                status.setText("Queue Overflow! Max size reached.");
                JOptionPane.showMessageDialog(this, "Queue Overflow!", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                queue.add(value);
                model.addElement(value);
                inputField.setText("");
                status.setForeground(new Color(0, 128, 0));
                status.setText("Enqueued: " + value);
            }
        });

        // Dequeue
        dequeueBtn.addActionListener(e -> {
            if (queue.isEmpty()) {
                status.setForeground(Color.RED);
                status.setText("Queue Underflow! No elements left.");
                JOptionPane.showMessageDialog(this, "Queue Underflow!", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                String removed = queue.remove();
                model.remove(0);
                status.setForeground(new Color(0, 128, 0));
                status.setText("Dequeued: " + removed);
            }
        });
    }


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
   public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new QueuePage().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
