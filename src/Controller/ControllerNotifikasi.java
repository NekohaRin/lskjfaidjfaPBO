/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;
import Implemence.AnggaranDAO;
import Implemence.ManajemenPersonalDAO;
import Model.*;
import javax.swing.SwingWorker;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 *
 * @author jakiin
 */

public class ControllerNotifikasi {

    private ManajemenPersonalDAO transaksiDAO;
    private AnggaranDAO anggaranDAO;
    private String username;

    // Callback interface agar View bisa menerima hasil
    public interface NotifikasiCallback {
        void onHasil(List<Notifikasi> daftarNotifikasi);
        void onError(String pesan);
    }

    public ControllerNotifikasi() {
        this.transaksiDAO = new ManajemenPersonalDAO();
        this.anggaranDAO  = new AnggaranDAO();
        this.username = UserSession.getUser().getUsername();
    }

    /**
     * Cek semua kondisi notifikasi di background thread.
     * MULTITHREADING: SwingWorker agar UI tidak freeze.
     */
    public void cekSemuaNotifikasi(NotifikasiCallback callback) {

        new SwingWorker<List<Notifikasi>, Void>() {

            @Override
            protected List<Notifikasi> doInBackground() throws Exception {
                // ── Berjalan di BACKGROUND THREAD ────────────────
                List<Notifikasi> hasil = new ArrayList<>();

                List<ManajemenPersonal> semuaTransaksi = transaksiDAO.getAllByUsername(username);
                List<Anggaran> daftarAnggaran = anggaranDAO.getByUsername(username);

                // 1. Cek saldo rendah (POLYMORPHISM: NotifSaldoRendah extends Notifikasi)
                float saldo = hitungSaldo(semuaTransaksi);
                Notifikasi notifSaldo = new NotifSaldoRendah(username, saldo);
                if (notifSaldo.perluDitampilkan()) hasil.add(notifSaldo);

                // 2. Cek anggaran per kategori (POLYMORPHISM: NotifAnggaranLebih extends Notifikasi)
                Map<String, Float> pengeluaranPerKategori = hitungPengeluaranPerKategori(semuaTransaksi);
                for (Anggaran anggaran : daftarAnggaran) {
                    float aktual = pengeluaranPerKategori.getOrDefault(anggaran.getKategori(), 0f);
                    Notifikasi notifAnggaran = new NotifAnggaranLebih(
                        username, anggaran.getKategori(), aktual, anggaran.getBatas()
                    );
                    if (notifAnggaran.perluDitampilkan()) hasil.add(notifAnggaran);
                }

                // 3. Buat ringkasan bulan ini (POLYMORPHISM: NotifRingkasanBulanan extends Notifikasi)
                String bulanIni = new SimpleDateFormat("MMMM yyyy", new Locale("id","ID")).format(new Date());
                List<ManajemenPersonal> transaksibulanIni = filterBulanIni(semuaTransaksi);
                float pemasukan = hitungTotal(transaksibulanIni, "pemasukan");
                float pengeluaran = hitungTotal(transaksibulanIni, "pengeluaran");
                Notifikasi ringkasan = new NotifRingkasanBulanan(username, bulanIni, pemasukan, pengeluaran);
                hasil.add(ringkasan);

                return hasil;
            }

            @Override
            protected void done() {
                // ── Berjalan di EDT ───────────────────────────────
                try {
                    callback.onHasil(get());
                } catch (Exception e) {
                    callback.onError("Gagal cek notifikasi: " + e.getMessage());
                }
            }

        }.execute();
    }

    // ── Helper methods ────────────────────────────────────────────
    private float hitungSaldo(List<ManajemenPersonal> list) {
        float saldo = 0;
        for (ManajemenPersonal t : list) {
            saldo += "pemasukan".equalsIgnoreCase(t.getJenis()) ? t.getNominal() : -t.getNominal();
        }
        return saldo;
    }

    private Map<String, Float> hitungPengeluaranPerKategori(List<ManajemenPersonal> list) {
        Map<String, Float> map = new HashMap<>();
        for (ManajemenPersonal t : list) {
            if ("pengeluaran".equalsIgnoreCase(t.getJenis())) {
                map.merge(t.getKategori(), t.getNominal(), Float::sum);
            }
        }
        return map;
    }

    private List<ManajemenPersonal> filterBulanIni(List<ManajemenPersonal> list) {
        Calendar now = Calendar.getInstance();
        List<ManajemenPersonal> filtered = new ArrayList<>();
        for (ManajemenPersonal t : list) {
            if (t.getTanggal() == null) continue;
            Calendar cal = Calendar.getInstance();
            cal.setTime(t.getTanggal());
            if (cal.get(Calendar.MONTH) == now.get(Calendar.MONTH) &&
                cal.get(Calendar.YEAR)  == now.get(Calendar.YEAR)) {
                filtered.add(t);
            }
        }
        return filtered;
    }

    private float hitungTotal(List<ManajemenPersonal> list, String jenis) {
        return list.stream()
            .filter(t -> jenis.equalsIgnoreCase(t.getJenis()))
            .map(ManajemenPersonal::getNominal)
            .reduce(0f, Float::sum);
    }
}