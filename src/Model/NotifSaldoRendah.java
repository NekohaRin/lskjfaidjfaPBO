/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author jakiin
 */

public class NotifSaldoRendah extends Notifikasi {

    private static final float BATAS_AMAN = 500_000f;

    public NotifSaldoRendah(String username, float saldoAktual) {
        super(username, saldoAktual);
    }

    @Override
    public String getPesan() {
        if (nilaiAktual < 0) {
            return String.format(
                "Saldo kamu minus %s! Pengeluaran melebihi pemasukan. Segera tambah pemasukan.",
                formatRupiah(Math.abs(nilaiAktual))
            );
        }
        return String.format(
            "Saldo kamu hanya %s, di bawah batas aman %s. Kurangi pengeluaran!",
            formatRupiah(nilaiAktual),
            formatRupiah(BATAS_AMAN)
        );
    }

    @Override
    public String getJudul() {
        return nilaiAktual < 0 ? "🔴 Saldo Minus!" : "🟡 Saldo Hampir Habis";
    }

    @Override
    public Level getLevel() {
        return nilaiAktual < 0 ? Level.DANGER : Level.WARNING;
    }

    @Override
    public boolean perluDitampilkan() {
        return nilaiAktual < BATAS_AMAN;
    }

    public static float getBatasAman() { return BATAS_AMAN; }
}