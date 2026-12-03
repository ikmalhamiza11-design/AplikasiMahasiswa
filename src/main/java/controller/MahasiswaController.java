package controller;

import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.ModelMahasiswa;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import service.MahasiswaService;
import view.MahasiswaView;

public class MahasiswaController {

    private MahasiswaView view;
    private MahasiswaService service;
    private List<ModelMahasiswa> daftarMahasiswa;

    private int selectedId = -1;

    public MahasiswaController(MahasiswaView view) {
        this.view = view;

        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        this.service = (MahasiswaService) context.getBean("mahasiswaService");

        initController();
        muatData();
    }

    private void initController() {

        view.btnSimpan.addActionListener(e -> simpanMahasiswa());
        view.btnUbah.addActionListener(e -> ubahMahasiswa());
        view.btnHapus.addActionListener(e -> hapusMahasiswa());

        view.tblMahasiswa.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                int selectedRow = view.tblMahasiswa.getSelectedRow();

                if (selectedRow != -1) {

                    int modelRow = view.tblMahasiswa.convertRowIndexToModel(selectedRow);

                    if (modelRow >= 0 && modelRow < daftarMahasiswa.size()) {

                        ModelMahasiswa mhs = daftarMahasiswa.get(modelRow);

                        selectedId = mhs.getId();

                        view.txtNpm.setText(mhs.getNpm());
                        view.txtNama.setText(mhs.getNama());
                        view.txtKelas.setText(mhs.getKelas());
                    }
                }
            }
        });
    }

    private void muatData() {

        daftarMahasiswa = service.getAll();

        tampilkanData();
    }

    private void tampilkanData() {

        DefaultTableModel model = new DefaultTableModel();

        model.addColumn("NPM");
        model.addColumn("Nama");
        model.addColumn("Kelas");

        if (daftarMahasiswa != null) {

            for (ModelMahasiswa mhs : daftarMahasiswa) {

                Object[] data = {
                    mhs.getNpm(),
                    mhs.getNama(),
                    mhs.getKelas()
                };

                model.addRow(data);
            }
        }

        view.tblMahasiswa.setModel(model);
    }

    private void simpanMahasiswa() {

        String npm = view.txtNpm.getText().trim();
        String nama = view.txtNama.getText().trim();
        String kelas = view.txtKelas.getText().trim();

        if (npm.isEmpty() || nama.isEmpty() || kelas.isEmpty()) {

            JOptionPane.showMessageDialog(view, "Semua data harus diisi!");
            return;
        }

        ModelMahasiswa mahasiswa = new ModelMahasiswa(npm, nama, kelas);

        service.simpan(mahasiswa);

        muatData();
        bersihkanForm();

        JOptionPane.showMessageDialog(view,
                "Data berhasil disimpan via Spring Service!");
    }

    private void ubahMahasiswa() {

        if (selectedId == -1) {

            JOptionPane.showMessageDialog(view,
                    "Pilih baris pada tabel terlebih dahulu yang ingin diubah!");
            return;
        }

        String npm = view.txtNpm.getText().trim();
        String nama = view.txtNama.getText().trim();
        String kelas = view.txtKelas.getText().trim();

        if (npm.isEmpty() || nama.isEmpty() || kelas.isEmpty()) {

            JOptionPane.showMessageDialog(view, "Semua data harus diisi!");
            return;
        }

        ModelMahasiswa mahasiswa = new ModelMahasiswa(npm, nama, kelas);

        mahasiswa.setId(selectedId);

        service.update(mahasiswa);

        muatData();
        bersihkanForm();

        JOptionPane.showMessageDialog(view,
                "Data berhasil diperbarui via Spring Service!");
    }

    private void hapusMahasiswa() {

        int selectedRow = view.tblMahasiswa.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(view,
                    "Pilih baris pada tabel yang ingin dihapus!");
            return;
        }

        int modelRow = view.tblMahasiswa.convertRowIndexToModel(selectedRow);

        ModelMahasiswa mhsDipilih = daftarMahasiswa.get(modelRow);

        int konfirmasi = JOptionPane.showConfirmDialog(
                view,
                "Apakah kamu yakin ingin menghapus data mahasiswa ini?",
                "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {

            service.hapus(mhsDipilih.getId());

            muatData();
            bersihkanForm();

            JOptionPane.showMessageDialog(view,
                    "Data berhasil dihapus via Spring Service!");
        }
    }

    private void bersihkanForm() {

        selectedId = -1;

        view.txtNpm.setText("");
        view.txtNama.setText("");
        view.txtKelas.setText("");

        view.tblMahasiswa.clearSelection();
    }
}