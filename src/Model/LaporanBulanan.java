/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 *
 * @author jakiin
 */
public class LaporanBulanan extends LaporanChart {

    public LaporanBulanan(String username, List<ManajemenPersonal> dataTransaksi) {
        super(username, dataTransaksi);
    }

    @Override
    public Map<String, Float> hitungData() {
        // Kelompokkan pengeluaran per bulan (format: "Jan", "Feb", dst)
        Map<String, Float> hasil = new LinkedHashMap<>();
        SimpleDateFormat sdf = new SimpleDateFormat("MMM yyyy", new Locale("id", "ID"));

        for (ManajemenPersonal t : dataTransaksi) {
            if (t.getTanggal() == null) continue;
            String bulan = sdf.format(t.getTanggal());
            float nilai = t.getNominal();
            if ("pengeluaran".equalsIgnoreCase(t.getJenis())) {
                hasil.merge(bulan, nilai, Float::sum);
            }
        }
        return hasil;
    }

    @Override
    public String getJudul() {
        return "Laporan Pengeluaran per Bulan";
    }

    @Override
    public String[] getLabelSumbu() {
        return new String[]{"Bulan", "Total Pengeluaran (Rp)"};
    }
}