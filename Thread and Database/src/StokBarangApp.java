import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class StokBarangApp extends JFrame {
    private final BarangDAO dao = new BarangDAO();
    private int selectedId = -1;

    private final JTextField txtNama = new JTextField();
    private final JTextField txtHarga = new JTextField();
    private final JTextField txtStok = new JTextField();

    private final JButton btnSimpan = new JButton("Simpan");
    private final JButton btnUbah = new JButton("Ubah");
    private final JButton btnHapus = new JButton("Hapus");
    private final JButton btnRefresh = new JButton("Refresh");

    private final DefaultTableModel tableModel = new DefaultTableModel(
            new String[]{"ID", "Nama Barang", "Harga (Rp)", "Stok"}, 0) {
        @Override
        public boolean isCellEditable(int row, int col) {
            return false;
        }
    };
    private final JTable table = new JTable(tableModel);
    private final JLabel lblStatus = new JLabel("Status: Siap");

    public StokBarangApp() {
        setTitle("Manajemen Stok Barang - Java Thread & Database");
        setSize(700, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Panel Form Input (Atas)
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 8, 8));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));
        formPanel.add(new JLabel("Nama Barang:"));
        formPanel.add(txtNama);
        formPanel.add(new JLabel("Harga (Rp):"));
        formPanel.add(txtHarga);
        formPanel.add(new JLabel("Stok:"));
        formPanel.add(txtStok);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        btnPanel.add(btnSimpan);
        btnPanel.add(btnUbah);
        btnPanel.add(btnHapus);
        btnPanel.add(btnRefresh);

        formPanel.add(new JLabel("Aksi:"));
        formPanel.add(btnPanel);
        add(formPanel, BorderLayout.NORTH);

        // Tabel Data (Tengah)
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (!e.getValueIsAdjusting() && row != -1) {
                selectedId = (int) tableModel.getValueAt(row, 0);
                txtNama.setText(tableModel.getValueAt(row, 1).toString());
                txtHarga.setText(tableModel.getValueAt(row, 2).toString());
                txtStok.setText(tableModel.getValueAt(row, 3).toString());
            }
        });
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Status Bar (Bawah)
        lblStatus.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));
        add(lblStatus, BorderLayout.SOUTH);

        // Event Tombol
        btnSimpan.addActionListener(e -> simpanData());
        btnUbah.addActionListener(e -> ubahData());
        btnHapus.addActionListener(e -> hapusData());
        btnRefresh.addActionListener(e -> loadDataAsync());

        loadDataAsync();
    }

    private void setTombolAktif(boolean aktif) {
        btnSimpan.setEnabled(aktif);
        btnUbah.setEnabled(aktif);
        btnHapus.setEnabled(aktif);
        btnRefresh.setEnabled(aktif);
    }

    private void resetForm() {
        selectedId = -1;
        txtNama.setText("");
        txtHarga.setText("");
        txtStok.setText("");
        table.clearSelection();
    }

    private void updateTabel(List<Barang> list) {
        tableModel.setRowCount(0);
        for (Barang b : list) {
            tableModel.addRow(new Object[]{b.getId(), b.getNamaBarang(), b.getHarga(), b.getStok()});
        }
    }

    // Click Handler -> Disable Button -> Show Status -> DB on Thread -> invokeLater -> Update GUI
    private void loadDataAsync() {
        setTombolAktif(false);
        lblStatus.setText("Loading...");

        new Thread(() -> {
            try {
                Thread.sleep(300);
                List<Barang> data = dao.getAllBarang();
                SwingUtilities.invokeLater(() -> {
                    updateTabel(data);
                    setTombolAktif(true);
                    lblStatus.setText("Status: Data dimuat (" + data.size() + " barang)");
                });
            } catch (Exception ex) {
                SwingUtilities.invokeLater(() -> {
                    setTombolAktif(true);
                    lblStatus.setText("Status: Gagal memuat data");
                    JOptionPane.showMessageDialog(this, "Error DB: " + ex.getMessage());
                });
            }
        }).start();
    }

    private void simpanData() {
        String nama = txtNama.getText().trim();
        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama barang tidak boleh kosong!");
            return;
        }

        int harga, stok;
        try {
            harga = Integer.parseInt(txtHarga.getText().trim());
            stok = Integer.parseInt(txtStok.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Harga dan stok harus berupa angka!");
            return;
        }

        setTombolAktif(false);
        lblStatus.setText("Saving...");

        new Thread(() -> {
            try {
                Thread.sleep(5000);
                dao.tambahBarang(new Barang(nama, harga, stok));
                List<Barang> data = dao.getAllBarang();
                SwingUtilities.invokeLater(() -> {
                    updateTabel(data);
                    resetForm();
                    setTombolAktif(true);
                    lblStatus.setText("Status: Data berhasil disimpan");
                });
            } catch (Exception ex) {
                SwingUtilities.invokeLater(() -> {
                    setTombolAktif(true);
                    lblStatus.setText("Status: Gagal menyimpan data");
                    JOptionPane.showMessageDialog(this, "Error DB: " + ex.getMessage());
                });
            }
        }).start();
    }

    private void ubahData() {
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data di tabel yang ingin diubah!");
            return;
        }

        String nama = txtNama.getText().trim();
        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama barang tidak boleh kosong!");
            return;
        }

        int harga, stok;
        try {
            harga = Integer.parseInt(txtHarga.getText().trim());
            stok = Integer.parseInt(txtStok.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Harga dan stok harus berupa angka!");
            return;
        }

        int idTarget = selectedId;
        setTombolAktif(false);
        lblStatus.setText("Updating...");

        new Thread(() -> {
            try {
                Thread.sleep(5000);
                dao.ubahBarang(new Barang(idTarget, nama, harga, stok));
                List<Barang> data = dao.getAllBarang();
                SwingUtilities.invokeLater(() -> {
                    updateTabel(data);
                    resetForm();
                    setTombolAktif(true);
                    lblStatus.setText("Status: Data berhasil diubah");
                });
            } catch (Exception ex) {
                SwingUtilities.invokeLater(() -> {
                    setTombolAktif(true);
                    lblStatus.setText("Status: Gagal mengubah data");
                    JOptionPane.showMessageDialog(this, "Error DB: " + ex.getMessage());
                });
            }
        }).start();
    }

    private void hapusData() {
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data di tabel yang ingin dihapus!");
            return;
        }

        int idTarget = selectedId;
        setTombolAktif(false);
        lblStatus.setText("Deleting...");

        new Thread(() -> {
            try {
                Thread.sleep(4000);
                dao.hapusBarang(idTarget);
                List<Barang> data = dao.getAllBarang();
                SwingUtilities.invokeLater(() -> {
                    updateTabel(data);
                    resetForm();
                    setTombolAktif(true);
                    lblStatus.setText("Status: Data berhasil dihapus");
                });
            } catch (Exception ex) {
                SwingUtilities.invokeLater(() -> {
                    setTombolAktif(true);
                    lblStatus.setText("Status: Gagal menghapus data");
                    JOptionPane.showMessageDialog(this, "Error DB: " + ex.getMessage());
                });
            }
        }).start();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StokBarangApp().setVisible(true));
    }
}
