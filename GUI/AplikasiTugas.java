package GUI; // folder github
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class AplikasiTugas extends JFrame implements ActionListener {

    // Atomic Components
    private JTextField txtNamaTugas;
    private JComboBox<String> cmbMatkul, cmbPrioritas;
    private JCheckBox chkKelompok;
    private JButton btnTambah, btnHapusTerpilih, btnHapusSemua;
    private JTable tabelTugas;
    private DefaultTableModel tableModel;
    private JLabel lblStatus;

    public AplikasiTugas() {
        // 1. FRAME
        setTitle("Pengelola Tugas Kuliah");
        setSize(600, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10)); // 4. LAYOUT (BorderLayout)

        // --- BAGIAN ATAS: Form Input ---
        JPanel panelUtara = new JPanel(new BorderLayout(5, 5)); // 2. INTERMEDIATE
        panelUtara.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));

        JLabel lblJudul = new JLabel("INPUT TUGAS BARU", SwingConstants.CENTER);
        lblJudul.setFont(new Font("SansSerif", Font.BOLD, 16));
        panelUtara.add(lblJudul, BorderLayout.NORTH);

        JPanel panelForm = new JPanel(new GridLayout(4, 2, 8, 8)); // GridLayout

        panelForm.add(new JLabel("Nama Tugas:"));
        txtNamaTugas = new JTextField();
        txtNamaTugas.addActionListener(this); // Tekan Enter = Tambah
        panelForm.add(txtNamaTugas);

        panelForm.add(new JLabel("Mata Kuliah:"));
        String[] daftarMatkul = {"PBO", "Basis Data", "Jaringan Komputer", "IMK"};
        cmbMatkul = new JComboBox<>(daftarMatkul);
        panelForm.add(cmbMatkul);

        panelForm.add(new JLabel("Prioritas:"));
        String[] tingkatPrioritas = {"Tinggi", "Sedang", "Rendah"};
        cmbPrioritas = new JComboBox<>(tingkatPrioritas);
        panelForm.add(cmbPrioritas);

        panelForm.add(new JLabel("Jenis Tugas:"));
        chkKelompok = new JCheckBox("Tugas Kelompok");
        panelForm.add(chkKelompok);

        panelUtara.add(panelForm, BorderLayout.CENTER);

        JPanel panelTombolAtas = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnTambah = new JButton("Tambah Tugas");
        btnTambah.addActionListener(this);
        panelTombolAtas.add(btnTambah);
        panelUtara.add(panelTombolAtas, BorderLayout.SOUTH);

        add(panelUtara, BorderLayout.NORTH);

        // --- BAGIAN TENGAH: Tabel Daftar Tugas dengan Checklist ---
        String[] kolom = {"Selesai", "Prioritas", "Nama Tugas", "Mata Kuliah", "Jenis"};
        tableModel = new DefaultTableModel(kolom, 0) {
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                return columnIndex == 0 ? Boolean.class : String.class;
            }

            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 0;
            }
        };

        // 5. EVENT LISTENER tambahan: Deteksi otomatis saat checkbox dicentang
        tableModel.addTableModelListener(e -> perbaruiStatus());

        tabelTugas = new JTable(tableModel);
        tabelTugas.setRowHeight(25);
        tabelTugas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabelTugas.getColumnModel().getColumn(0).setMaxWidth(60);
        tabelTugas.getColumnModel().getColumn(1).setMaxWidth(80);

        JScrollPane scrollPane = new JScrollPane(tabelTugas);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Daftar Tugas (Otomatis Urut Prioritas)"));
        add(scrollPane, BorderLayout.CENTER);

        // --- BAGIAN BAWAH: Tombol Aksi & Status ---
        JPanel panelBawah = new JPanel(new BorderLayout());
        panelBawah.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

        JPanel panelAksi = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
        btnHapusTerpilih = new JButton("Hapus Terpilih");
        btnHapusSemua = new JButton("Hapus Semua");

        btnHapusTerpilih.addActionListener(this);
        btnHapusSemua.addActionListener(this);

        panelAksi.add(btnHapusTerpilih);
        panelAksi.add(btnHapusSemua);

        lblStatus = new JLabel("Total: 0 | Selesai: 0");
        lblStatus.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 5));

        panelBawah.add(panelAksi, BorderLayout.NORTH);
        panelBawah.add(lblStatus, BorderLayout.SOUTH);
        add(panelBawah, BorderLayout.SOUTH);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object sumber = e.getSource();
        if (sumber == btnTambah || sumber == txtNamaTugas) {
            tambahTugas();
        } else if (sumber == btnHapusTerpilih) {
            hapusTerpilih();
        } else if (sumber == btnHapusSemua) {
            hapusSemua();
        }
    }

    // Memberi angka bobot agar prioritas bisa dibandingkan
    private int getBobotPrioritas(String prioritas) {
        switch (prioritas) {
            case "Tinggi": return 1;
            case "Sedang": return 2;
            default: return 3; // Rendah
        }
    }

    private void tambahTugas() {
        String nama = txtNamaTugas.getText().trim();
        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama tugas tidak boleh kosong!",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String matkul = (String) cmbMatkul.getSelectedItem();
        String prioritas = (String) cmbPrioritas.getSelectedItem();
        String jenis = chkKelompok.isSelected() ? "Kelompok" : "Individu";

        // Cari posisi baris yang tepat berdasarkan bobot prioritas
        int bobotBaru = getBobotPrioritas(prioritas);
        int posisiSisip = tableModel.getRowCount();

        for (int i = 0; i < tableModel.getRowCount(); i++) {
            String prioritasBaris = (String) tableModel.getValueAt(i, 1);
            if (bobotBaru < getBobotPrioritas(prioritasBaris)) {
                posisiSisip = i;
                break;
            }
        }

        // Sisipkan baris tepat di posisi prioritasnya
        tableModel.insertRow(posisiSisip, new Object[]{false, prioritas, nama, matkul, jenis});

        txtNamaTugas.setText("");
        chkKelompok.setSelected(false);
        txtNamaTugas.requestFocus();
    }

    private void hapusTerpilih() {
        int baris = tabelTugas.getSelectedRow();
        if (baris == -1) {
            JOptionPane.showMessageDialog(this, "Pilih baris tugas yang ingin dihapus!");
            return;
        }
        tableModel.removeRow(baris);
    }

    private void hapusSemua() {
        if (tableModel.getRowCount() == 0) return;
        int konfirmasi = JOptionPane.showConfirmDialog(this,
                "Yakin ingin menghapus semua tugas?", "Konfirmasi",
                JOptionPane.YES_NO_OPTION);
        if (konfirmasi == JOptionPane.YES_OPTION) {
            tableModel.setRowCount(0);
        }
    }

    private void perbaruiStatus() {
        int total = tableModel.getRowCount();
        int selesai = 0;
        for (int i = 0; i < total; i++) {
            Boolean isSelesai = (Boolean) tableModel.getValueAt(i, 0);
            if (Boolean.TRUE.equals(isSelesai)) {
                selesai++;
            }
        }
        lblStatus.setText("Total: " + total + " | Selesai: " + selesai);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AplikasiTugas().setVisible(true));
    }
}