/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;
import java.util.*;

/**
 *
 * @author jakiin
 */

public class LaporanKategori extends LaporanChart {

    public LaporanKategori(String username, List<ManajemenPersonal> dataTransaksi) {
        super(username, dataTransaksi);
    }

    @Override
    public Map<String, Float> hitungData() {
        Map<String, Float> hasil = new LinkedHashMap<>();

        for (ManajemenPersonal t : dataTransaksi) {
            if ("pengeluaran".equalsIgnoreCase(t.getJenis())) {
                hasil.merge(t.getKategori(), t.getNominal(), Float::sum);
            }
        }

        List<Map.Entry<String, Float>> entries = new ArrayList<>(hasil.entrySet());
        entries.sort((a, b) -> Float.compare(b.getValue(), a.getValue()));

        Map<String, Float> sorted = new LinkedHashMap<>();
        for (Map.Entry<String, Float> e : entries) sorted.put(e.getKey(), e.getValue());
        return sorted;
    }

    @Override
    public String getJudul() {
        return "Laporan Pengeluaran per Kategori";
    }

    @Override
    public String[] getLabelSumbu() {
        return new String[]{"Kategori", "Total Pengeluaran (Rp)"};
    }
}