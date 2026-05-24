/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;
import Implemence.ManajemenPersonalDAO;
import Model.*;
import View.FrameLaporan;
import javax.swing.SwingWorker;
import java.util.List;
import java.util.Map;

/**
 *
 * @author jakiin
 */

public class ControllerLaporan {

    private FrameLaporan view;
    private ManajemenPersonalDAO dao;
    private String username;

    public ControllerLaporan(FrameLaporan view) {
        this.view = view;
        this.dao = new ManajemenPersonalDAO();
        this.username = UserSession.getUser().getUsername();
    }

    /**
     * Load laporan berdasarkan jenis yang dipilih.
     * SwingWorker menjalankan query DB di background thread,
     * lalu update UI di Event Dispatch Thread (EDT).
     *
     * @param jenis "bulanan" | "kategori" | "pemasukan"
     */
    public void loadLaporan(String jenis) {
        view.setLoading(true);

        new SwingWorker<LaporanChart, Void>() {

            @Override
            protected LaporanChart doInBackground() throws Exception {
                // ── Berjalan di BACKGROUND THREAD ────────────────
                List<ManajemenPersonal> data = dao.getAllByUsername(username);

                // POLYMORPHISM: pilih child class sesuai jenis
                switch (jenis) {
                    case "bulanan":   return new LaporanBulanan(username, data);
                    case "kategori":  return new LaporanKategori(username, data);
                    case "pemasukan": return new LaporanPemasukan(username, data);
                    default:          return new LaporanBulanan(username, data);
                }
            }

            @Override
            protected void done() {
                // ── Berjalan di EDT (aman untuk update UI) ────────
                try {
                    LaporanChart laporan = get();
                    Map<String, Float> data = laporan.hitungData();

                    view.tampilkanGrafik(laporan.getJudul(), data);
                    view.tampilkanRingkasan(
                        laporan.getTotalPemasukan(),
                        laporan.getTotalPengeluaran(),
                        laporan.getSaldoBersih()
                    );
                    view.setLoading(false);
                } catch (Exception e) {
                    view.setLoading(false);
                    view.tampilkanError("Gagal memuat laporan: " + e.getMessage());
                }
            }

        }.execute(); // jalankan SwingWorker
    }
}