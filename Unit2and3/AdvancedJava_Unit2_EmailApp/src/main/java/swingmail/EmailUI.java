package swingmail;

import swingmail.DBConnection;
import swingmail.EmailService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class EmailUI extends JFrame {

    private JTextField txtTo;

    private JTextField txtSubject;

    private JTextArea txtMessage;

    private JLabel lblAttachment;

    private String attachmentPath = "";

    private JTable table;

    private DefaultTableModel model;

    public EmailUI() {

        setTitle("Email Sender Application");

        setSize(900, 600);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        initComponents();

        loadEmails();

        setVisible(true);
    }

    private void initComponents() {

        JPanel formPanel = new JPanel();

        formPanel.setLayout(
                new GridLayout(5, 2, 10, 10)
        );

        txtTo = new JTextField();

        txtSubject = new JTextField();

        txtMessage = new JTextArea();

        lblAttachment =
                new JLabel("No file selected");

        JButton btnChoose =
                new JButton("Choose File");

        JButton btnSend =
                new JButton("Send Email");

        formPanel.add(new JLabel("Recipient"));

        formPanel.add(txtTo);

        formPanel.add(new JLabel("Subject"));

        formPanel.add(txtSubject);

        formPanel.add(new JLabel("Message"));

        formPanel.add(new JScrollPane(txtMessage));

        formPanel.add(lblAttachment);

        formPanel.add(btnChoose);

        formPanel.add(new JLabel(""));

        formPanel.add(btnSend);

        add(formPanel, BorderLayout.NORTH);

        String[] columns = {
                "ID",
                "Recipient",
                "Subject",
                "Attachment",
                "Time"
        };

        model = new DefaultTableModel(
                columns,
                0
        );

        table = new JTable(model);

        JScrollPane scrollPane =
                new JScrollPane(table);

        add(scrollPane, BorderLayout.CENTER);

        btnChoose.addActionListener(
                e -> chooseFile()
        );

        btnSend.addActionListener(
                e -> sendEmail()
        );
    }

    private void chooseFile() {

        JFileChooser chooser =
                new JFileChooser();

        int result =
                chooser.showOpenDialog(this);

        if (result ==
                JFileChooser.APPROVE_OPTION) {

            File file =
                    chooser.getSelectedFile();

            attachmentPath =
                    file.getAbsolutePath();

            lblAttachment.setText(
                    file.getName()
            );
        }
    }

    private void sendEmail() {

        String to =
                txtTo.getText();

        String subject =
                txtSubject.getText();

        String message =
                txtMessage.getText();

        boolean success =
                EmailService.sendEmail(
                        to,
                        subject,
                        message,
                        attachmentPath
                );

        if (success) {

            saveEmailToDatabase(
                    to,
                    subject,
                    message,
                    attachmentPath
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Email Sent Successfully"
            );

            clearFields();

            loadEmails();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Failed to Send Email"
            );
        }
    }

    private void saveEmailToDatabase(
            String to,
            String subject,
            String message,
            String attachment
    ) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String sql =
                    "INSERT INTO sent_emails " +
                            "(recipient,subject,message,attachment) " +
                            "VALUES (?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, to);

            ps.setString(2, subject);

            ps.setString(3, message);

            ps.setString(4, attachment);

            ps.executeUpdate();

            con.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    private void loadEmails() {

        try {

            model.setRowCount(0);

            Connection con =
                    DBConnection.getConnection();

            Statement st =
                    con.createStatement();

            ResultSet rs =
                    st.executeQuery(
                            "SELECT * FROM sent_emails " +
                                    "ORDER BY id DESC"
                    );

            while (rs.next()) {

                model.addRow(new Object[]{

                        rs.getInt("id"),

                        rs.getString("recipient"),

                        rs.getString("subject"),

                        rs.getString("attachment"),

                        rs.getTimestamp("sent_time")
                });
            }

            con.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    private void clearFields() {

        txtTo.setText("");

        txtSubject.setText("");

        txtMessage.setText("");

        lblAttachment.setText(
                "No file selected"
        );

        attachmentPath = "";
    }
}