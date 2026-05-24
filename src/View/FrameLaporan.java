/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;
import Controller.ControllerLaporan;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.text.NumberFormat;
import java.util.*;

/**
 *
 * @author jakiin
 */

public class FrameLaporan extends JFrame {

    private ControllerLaporan controller;
    private JPanel panelGrafik;
    private JLabel lblJudul, lblPemasukan, lblPengeluaran, lblSaldo;
    private JButton btnBulanan, btnKategori, btnPemasukan;
    private JLabel lblLoading;
    private Map<String, Float> currentData = new LinkedHashMap<>();
    private String currentJudul = "";
    private NumberFormat fmt;

    public FrameLaporan() {
        fmt = NumberFormat.getNumberInstance(new Locale("id","ID"));
        setTitle("KeuanganKu — Laporan Keuangan");
        setSize(800, 560);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setMinimumSize(new Dimension(700, 500));

        buildUI();
        controller = new ControllerLaporan(this);
        controller.loadLaporan("bulanan"); // default load
        setVisible(true);
    }

    private void buildUI() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(new Color(15, 17, 23));
        setContentPane(root);

        root.add(buildTopbar(), BorderLayout.NORTH);
        root.add(buildCenter(), BorderLayout.CENTER);
        root.add(buildRingkasan(), BorderLayout.SOUTH);
    }

    // ── TOPBAR ──────────────────────────────────────────────────
    private JPanel buildTopbar() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(new Color(24, 28, 39));
        bar.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0,0,1,0, new Color(42,47,69)),
            BorderFactory.createEmptyBorder(12,20,12,20)
        ));

        JLabel title = new JLabel("Laporan Keuangan");
        title.setFont(new Font("Segoe UI", Font.BOLD, 15));
        title.setForeground(new Color(238,240,248));
        bar.add(title, BorderLayout.WEST);

        // Tombol pilih jenis laporan
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        btnPanel.setBackground(new Color(24,28,39));

        btnBulanan   = buatBtnTab("Per Bulan", true);
        btnKategori  = buatBtnTab("Per Kategori", false);
        btnPemasukan = buatBtnTab("Pemasukan vs Pengeluaran", false);

        btnBulanan.addActionListener(e   -> pilihTab("bulanan", btnBulanan));
        btnKategori.addActionListener(e  -> pilihTab("kategori", btnKategori));
        btnPemasukan.addActionListener(e -> pilihTab("pemasukan", btnPemasukan));

        btnPanel.add(btnBulanan);
        btnPanel.add(btnKategori);
        btnPanel.add(btnPemasukan);

        // Tombol kembali
        JButton btnBack = new JButton("← Kembali");
        btnBack.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        btnBack.setForeground(new Color(139,143,168));
        btnBack.setBackground(new Color(30,34,53));
        btnBack.setBorderPainted(false);
        btnBack.setFocusPainted(false);
        btnBack.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnBack.addActionListener(e -> dispose());
        btnPanel.add(Box.createHorizontalStrut(10));
        btnPanel.add(btnBack);

        bar.add(btnPanel, BorderLayout.EAST);
        return bar;
    }

    private JButton buatBtnTab(String text, boolean active) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        updateTabStyle(btn, active);
        return btn;
    }

    private void updateTabStyle(JButton btn, boolean active) {
        if (active) {
            btn.setBackground(new Color(108, 99, 255));
            btn.setForeground(Color.WHITE);
            btn.setBorder(BorderFactory.createEmptyBorder(6, 14, 6, 14));
        } else {
            btn.setBackground(new Color(30, 34, 53));
            btn.setForeground(new Color(139, 143, 168));
            btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(42,47,69), 1),
                BorderFactory.createEmptyBorder(5, 13, 5, 13)
            ));
        }
    }

    private void pilihTab(String jenis, JButton active) {
        updateTabStyle(btnBulanan, btnBulanan == active);
        updateTabStyle(btnKategori, btnKategori == active);
        updateTabStyle(btnPemasukan, btnPemasukan == active);
        controller.loadLaporan(jenis);
    }

    // ── CENTER (Grafik) ──────────────────────────────────────────
    private JPanel buildCenter() {
        JPanel wrap = new JPanel(new BorderLayout());
        wrap.setBackground(new Color(15,17,23));
        wrap.setBorder(BorderFactory.createEmptyBorder(16,20,8,20));

        lblJudul = new JLabel("Memuat...");
        lblJudul.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblJudul.setForeground(new Color(238,240,248));
        lblJudul.setBorder(BorderFactory.createEmptyBorder(0,0,10,0));

        lblLoading = new JLabel("⏳ Memuat data dari database...");
        lblLoading.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        lblLoading.setForeground(new Color(139,143,168));
        lblLoading.setHorizontalAlignment(SwingConstants.CENTER);
        lblLoading.setVisible(false);

        // Panel grafik custom
        panelGrafik = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                gambarBarChart((Graphics2D) g);
            }
        };
        panelGrafik.setBackground(new Color(26, 31, 50));
        panelGrafik.setBorder(BorderFactory.createLineBorder(new Color(42,47,69), 1));

        wrap.add(lblJudul, BorderLayout.NORTH);
        wrap.add(panelGrafik, BorderLayout.CENTER);
        wrap.add(lblLoading, BorderLayout.SOUTH);
        return wrap;
    }

    /** Gambar bar chart manual menggunakan Graphics2D */
    private void gambarBarChart(Graphics2D g2) {
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        if (currentData.isEmpty()) return;

        int w = panelGrafik.getWidth();
        int h = panelGrafik.getHeight();
        int pad = 50;
        int chartW = w - pad * 2;
        int chartH = h - pad * 2 - 20;

        // Nilai maksimum
        float maxVal = currentData.values().stream().max(Float::compare).orElse(1f);
        if (maxVal <= 0) maxVal = 1f;

        int n = currentData.size();
        int barW = Math.min(60, (chartW / n) - 10);
        int gap = (chartW - barW * n) / (n + 1);

        String[] keys = currentData.keySet().toArray(new String[0]);
        Float[] vals = currentData.values().toArray(new Float[0]);

        // Garis horizontal referensi
        g2.setColor(new Color(42, 47, 69));
        for (int i = 0; i <= 4; i++) {
            int y = pad + (int)(chartH * i / 4f);
            g2.drawLine(pad, y, w - pad, y);
            float label = maxVal * (4 - i) / 4f;
            g2.setColor(new Color(85, 90, 114));
            g2.setFont(new Font("Segoe UI", Font.PLAIN, 9));
            g2.drawString("Rp " + fmt.format((long) label), 2, y + 4);
            g2.setColor(new Color(42, 47, 69));
        }

        // Bar
        Color[] colors = {
            new Color(108, 99, 255), new Color(0, 212, 170),
            new Color(255, 107, 107), new Color(255, 209, 102),
            new Color(85, 170, 255), new Color(200, 100, 200)
        };

        for (int i = 0; i < n; i++) {
            float val = vals[i] < 0 ? Math.abs(vals[i]) : vals[i];
            int barH = (int)(chartH * val / maxVal);
            int x = pad + gap + i * (barW + gap);
            int y = pad + chartH - barH;

            // Warna bar
            Color barColor = colors[i % colors.length];
            g2.setColor(barColor);
            g2.fillRoundRect(x, y, barW, barH, 6, 6);

            // Nilai di atas bar
            g2.setFont(new Font("Consolas", Font.BOLD, 9));
            g2.setColor(new Color(238, 240, 248));
            String valStr = "Rp " + fmt.format((long) vals[i].floatValue());
            FontMetrics fm = g2.getFontMetrics();
            int tx = x + (barW - fm.stringWidth(valStr)) / 2;
            if (tx > 0) g2.drawString(valStr, tx, y - 4);

            // Label di bawah
            g2.setFont(new Font("Segoe UI", Font.PLAIN, 10));
            g2.setColor(new Color(139, 143, 168));
            String key = keys[i].length() > 10 ? keys[i].substring(0, 9) + "." : keys[i];
            int lx = x + (barW - fm.stringWidth(key)) / 2;
            g2.drawString(key, lx, pad + chartH + 16);
        }
    }

    // ── RINGKASAN BAWAH ──────────────────────────────────────────
    private JPanel buildRingkasan() {
        JPanel panel = new JPanel(new GridLayout(1, 3, 12, 0));
        panel.setBackground(new Color(15,17,23));
        panel.setBorder(BorderFactory.createEmptyBorder(8,20,16,20));

        lblPemasukan   = buatStatCard("Total Pemasukan", new Color(0,212,170));
        lblPengeluaran = buatStatCard("Total Pengeluaran", new Color(255,107,107));
        lblSaldo       = buatStatCard("Saldo Bersih", new Color(108,99,255));

        // Ambil panel wrapper lalu tambahkan label ke dalamnya
        panel.add(buatStatPanel("Total Pemasukan", lblPemasukan, new Color(0,212,170)));
        panel.add(buatStatPanel("Total Pengeluaran", lblPengeluaran, new Color(255,107,107)));
        panel.add(buatStatPanel("Saldo Bersih", lblSaldo, new Color(108,99,255)));
        return panel;
    }

    private JLabel buatStatCard(String title, Color color) {
        JLabel lbl = new JLabel("Rp 0");
        lbl.setFont(new Font("Consolas", Font.BOLD, 16));
        lbl.setForeground(color);
        return lbl;
    }

    private JPanel buatStatPanel(String title, JLabel valueLabel, Color color) {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(new Color(26,31,50));
        p.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(42,47,69), 1),
            BorderFactory.createEmptyBorder(12,14,12,14)
        ));

        JPanel dot = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        dot.setBackground(new Color(26,31,50));
        JLabel dotLbl = new JLabel("● ");
        dotLbl.setFont(new Font("Segoe UI", Font.PLAIN, 9));
        dotLbl.setForeground(color);
        JLabel titleLbl = new JLabel(title);
        titleLbl.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        titleLbl.setForeground(new Color(139,143,168));
        dot.add(dotLbl); dot.add(titleLbl);
        dot.setAlignmentX(LEFT_ALIGNMENT);
        valueLabel.setAlignmentX(LEFT_ALIGNMENT);

        p.add(dot);
        p.add(Box.createVerticalStrut(6));
        p.add(valueLabel);
        return p;
    }

    // ── Public methods dipanggil Controller ──────────────────────
    public void setLoading(boolean loading) {
        lblLoading.setVisible(loading);
        panelGrafik.setVisible(!loading);
    }

    public void tampilkanGrafik(String judul, Map<String, Float> data) {
        this.currentJudul = judul;
        this.currentData = data;
        lblJudul.setText(judul);
        panelGrafik.repaint();
    }

    public void tampilkanRingkasan(float pemasukan, float pengeluaran, float saldo) {
        lblPemasukan.setText("Rp " + fmt.format((long) pemasukan));
        lblPengeluaran.setText("Rp " + fmt.format((long) pengeluaran));
        lblSaldo.setText("Rp " + fmt.format((long) saldo));
        lblSaldo.setForeground(saldo >= 0 ? new Color(0,212,170) : new Color(255,107,107));
    }

    public void tampilkanError(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Error", JOptionPane.ERROR_MESSAGE);
    }
}