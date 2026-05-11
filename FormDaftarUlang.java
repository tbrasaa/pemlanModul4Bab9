import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

public class FormDaftarUlang extends JFrame {

    private JTextField txtNama, txtTglLahir, txtNoPendaftaran, txtNoTelp, txtEmail;
    private JTextArea txtAlamat;

    public FormDaftarUlang() {
        setTitle("Formulir Data Diri");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(520, 650);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(179, 205, 224));

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(new Color(179, 205, 224));
        formPanel.setBorder(new EmptyBorder(20, 30, 10, 30));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(6, 5, 6, 5);

        txtNama = buatTextField(20);
        txtTglLahir = buatTextField(20);
        txtTglLahir.setToolTipText("Contoh: 30 Desember 2006");
        txtNoPendaftaran = buatTextField(20);
        txtNoTelp = buatTextField(20);
        txtEmail = buatTextField(20);
        txtAlamat = new JTextArea(3, 20);
        txtAlamat.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtAlamat.setLineWrap(true);
        txtAlamat.setWrapStyleWord(true);
        txtAlamat.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(100, 151, 177), 1, true),
                new EmptyBorder(5, 8, 5, 8)));

        int row = 0;
        tambahBaris(formPanel, gbc, row++, "Nama Lengkap ", txtNama);
        tambahBaris(formPanel, gbc, row++, "Tanggal Lahir ", txtTglLahir);
        tambahBaris(formPanel, gbc, row++, "Nomor Pendaftaran ", txtNoPendaftaran);
        tambahBaris(formPanel, gbc, row++, "Nomor Telepon ", txtNoTelp);
        tambahBarisComponent(formPanel, gbc, row++, "Alamat ", new JScrollPane(txtAlamat));
        tambahBaris(formPanel, gbc, row++, "E-mail ", txtEmail);

        JButton btnSubmit = new JButton("SUBMIT");
        btnSubmit.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnSubmit.setBackground(new Color(0, 91, 150));
        btnSubmit.setForeground(Color.WHITE);
        btnSubmit.setFocusPainted(false);
        btnSubmit.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnSubmit.setBorder(new EmptyBorder(10, 30, 10, 30));
        btnSubmit.addActionListener(e -> prosesSubmit());

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        btnPanel.setBackground(new Color(179, 205, 224));
        btnPanel.add(btnSubmit);

        JLabel lblWajib = new JLabel("* Semua kolom wajib diisi", SwingConstants.CENTER);
        lblWajib.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        lblWajib.setForeground(new Color(1, 31, 75));

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(new Color(179, 205, 224));
        bottomPanel.add(lblWajib, BorderLayout.NORTH);
        bottomPanel.add(btnPanel, BorderLayout.CENTER);

        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }

    private JTextField buatTextField(int cols) {
        JTextField tf = new JTextField(cols);
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tf.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(100, 151, 177), 1, true),
                new EmptyBorder(5, 8, 5, 8)));
        return tf;
    }

    private void tambahBaris(JPanel panel, GridBagConstraints gbc, int row, String label, JComponent field) {
        tambahBarisComponent(panel, gbc, row, label, field);
    }

    private void tambahBarisComponent(JPanel panel, GridBagConstraints gbc, int row, String label, JComponent field) {
        gbc.gridx = 0; gbc.gridy = row; gbc.weightx = 0.35;
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lbl.setForeground(new Color(1, 31, 75));
        panel.add(lbl, gbc);

        gbc.gridx = 1; gbc.weightx = 0.65;
        panel.add(field, gbc);
    }

    private void prosesSubmit() {
        String nama = txtNama.getText().trim();
        String tglLahir = txtTglLahir.getText().trim();
        String noPendaftaran = txtNoPendaftaran.getText().trim();
        String noTelp = txtNoTelp.getText().trim();
        String alamat = txtAlamat.getText().trim();
        String email = txtEmail.getText().trim();

        if (nama.isEmpty() || tglLahir.isEmpty() || noPendaftaran.isEmpty() ||
                noTelp.isEmpty() || alamat.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Semua kolom wajib diisi!\nMohon lengkapi data Anda.",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Object[] options = {"OK", "Cancel"};
        int konfirmasi = JOptionPane.showOptionDialog(this,
                "Apakah anda yakin data yang Anda isi sudah benar?",
                "Konfirmasi Data", JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.QUESTION_MESSAGE, null, options, options[0]);

        if (konfirmasi == 0) {
            tampilkanHasil(nama, tglLahir, noPendaftaran, noTelp, alamat, email);
        }
    }

    private void tampilkanHasil(String nama, String tglLahir, String noPendaftaran,
                                 String noTelp, String alamat, String email) {
        JFrame hasilFrame = new JFrame("Data Berhasil Disimpan");
        hasilFrame.setSize(480, 420);
        hasilFrame.setLocationRelativeTo(this);
        hasilFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(179, 205, 224));

        JPanel headerHasil = new JPanel();
        headerHasil.setBackground(new Color(3, 57, 108));
        headerHasil.setBorder(new EmptyBorder(15, 20, 15, 20));
        JLabel lblOk = new JLabel("Data Mahasiswa", SwingConstants.CENTER);
        lblOk.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblOk.setForeground(Color.WHITE);
        headerHasil.add(lblOk);

        JPanel dataPanel = new JPanel(new GridBagLayout());
        dataPanel.setBackground(new Color(179, 205, 224));
        dataPanel.setBorder(new EmptyBorder(20, 30, 20, 30));

        GridBagConstraints g = new GridBagConstraints();
        g.fill = GridBagConstraints.HORIZONTAL;
        g.insets = new Insets(7, 5, 7, 5);

        String[][] data = {
                {"Nama Lengkap", nama},
                {"Tanggal Lahir", tglLahir},
                {"No. Pendaftaran", noPendaftaran},
                {"No. Telepon", noTelp},
                {"Alamat", alamat},
                {"E-mail", email}
        };

        for (int i = 0; i < data.length; i++) {
            g.gridx = 0; g.gridy = i; g.weightx = 0.4;
            JLabel key = new JLabel(data[i][0]);
            key.setFont(new Font("Segoe UI", Font.BOLD, 13));
            key.setForeground(new Color(1, 31, 75));
            dataPanel.add(key, g);

            g.gridx = 1; g.weightx = 0.6;
            JLabel val = new JLabel(data[i][1]);
            val.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            dataPanel.add(val, g);
        }

        JButton btnTutup = new JButton("Tutup");
        btnTutup.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnTutup.setBackground(new Color(0, 91, 150));
        btnTutup.setForeground(Color.WHITE);
        btnTutup.setFocusPainted(false);
        btnTutup.setBorder(new EmptyBorder(8, 25, 8, 25));
        btnTutup.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnTutup.addActionListener(e -> hasilFrame.dispose());

        JPanel btnP = new JPanel();
        btnP.setBackground(new Color(179, 205, 224));
        btnP.setBorder(new EmptyBorder(0, 0, 15, 0));
        btnP.add(btnTutup);

        panel.add(headerHasil, BorderLayout.NORTH);
        panel.add(dataPanel, BorderLayout.CENTER);
        panel.add(btnP, BorderLayout.SOUTH);

        hasilFrame.add(panel);
        hasilFrame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(FormDaftarUlang::new);
    }
}