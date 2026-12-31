package com.apkcim.yuzde;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.apkcim.uikit.Ui;

/**
 * Yüzde Hesaplama — bir sayının yüzdesi, zam/artış, indirim ve yüzde oranı.
 * APKCIM, com.apkcim.yuzde. Çevrimdışı, reklamsız, izin yok.
 */
public class MainActivity extends Activity {
    private static final int C1 = 0xFFD62839, C2 = 0xFFF0544F;
    private static final int DARK = 0xFF102A33, GOLD = 0xFFFFC857;

    private Ui ui;
    private EditText a, b;
    private final TextView[] chips = new TextView[4];
    private final String[] labels = {"% hesapla", "Zam / artış", "İndirim", "A, B'nin % kaçı"};
    private int mode = 0;
    private LinearLayout out;

    @Override
    protected void onCreate(Bundle s) {
        super.onCreate(s);
        ui = new Ui(this);
        ui.statusBar(C1);
        LinearLayout root = ui.col();
        root.addView(ui.hero("APKCIM · Pratik hesap", "Yüzde Hesaplama",
                "Bir tutarın yüzdesini, zam veya indirim sonrası fiyatı ve iki sayı arasındaki yüzde oranını saniyede bul.", C1, C2));
        LinearLayout body = ui.body();
        root.addView(body);

        LinearLayout form = ui.card();
        form.addView(ui.tv("Hesaplama türü", 13, ui.muted, false));
        LinearLayout r1 = ui.row(), r2 = ui.row();
        for (int i = 0; i < 4; i++) {
            final int idx = i;
            TextView c = ui.chip(labels[i], i == 0, ui.kirmizi);
            c.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { mode = idx; paint(); } });
            chips[i] = c;
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            lp.rightMargin = ui.dp(8); lp.topMargin = ui.dp(8);
            if (i < 2) r1.addView(c, lp); else r2.addView(c, lp);
        }
        form.addView(r1); form.addView(r2);

        form.addView(ui.tv("Değer (A)", 13, ui.muted, false), ui.match(12));
        a = (EditText) ui.input("Ör: 1.800", false);
        form.addView(a, ui.match(6));

        form.addView(ui.tv("Yüzde (%) veya değer (B)", 13, ui.muted, false), ui.match(12));
        b = (EditText) ui.input("Ör: 15", false);
        form.addView(b, ui.match(6));
        body.addView(form);

        TextView calc = ui.button("Hesapla", C1, C2);
        calc.setOnClickListener(new View.OnClickListener() { public void onClick(View v) { calc(); } });
        body.addView(calc);

        out = ui.col();
        body.addView(out);

        LinearLayout tip = ui.card();
        tip.addView(ui.tv("Nasıl kullanılır?", 16, ui.ink, true));
        tip.addView(ui.kv("% hesapla", "A × B ÷ 100", ui.ink, true));
        tip.addView(ui.kv("Zam / artış", "A × (1 + B ÷ 100)", ui.ink, true));
        tip.addView(ui.kv("İndirim", "A × (1 − B ÷ 100)", ui.ink, true));
        tip.addView(ui.kv("A, B'nin % kaçı", "A ÷ B × 100", ui.ink, true));
        tip.addView(ui.tv("Sonuçlar iki ondalık basamağa yuvarlanır. KDV için ayrıca KDV Hesaplama uygulamasına bakabilirsiniz.", 12.5f, ui.muted, false), ui.match(10));
        body.addView(tip);

        setContentView(ui.scroll(root));
        paint();
    }

    private void paint() {
        for (int i = 0; i < 4; i++) {
            boolean on = i == mode;
            chips[i].setTextColor(on ? 0xFFFFFFFF : ui.ink);
            chips[i].setBackground(on ? ui.rd(ui.kirmizi, 20) : ui.rdStroke(ui.card, 20, ui.line, 1.2f));
            chips[i].setTypeface(on ? Ui.heavy() : android.graphics.Typeface.DEFAULT);
        }
        b.setHint(mode == 3 ? "Toplam (B) — ör. 15.000" : (mode == 0 ? "Ör: 15" : "Ör: 15"));
    }

    private void kv(LinearLayout box, String k, String v, int col, boolean bold) {
        LinearLayout r = ui.row();
        r.setPadding(0, ui.dp(6), 0, ui.dp(6));
        r.addView(ui.tv(k, 13.5f, 0xFFB9CBD0, false), ui.weight(1f));
        TextView c = ui.tv(v, 14.5f, col, bold);
        c.setGravity(android.view.Gravity.END);
        r.addView(c);
        box.addView(r);
    }

    private void calc() {
        out.removeAllViews();
        double x = Ui.parse(a.getText().toString());
        double y = Ui.parse(b.getText().toString());
        if (Double.isNaN(x)) { ui.toast("Geçerli bir değer girin (A)"); return; }
        if (Double.isNaN(y)) { ui.toast("Geçerli bir yüzde / değer girin (B)"); return; }
        LinearLayout panel = ui.panel(DARK, 26, 18);
        panel.setLayoutParams(ui.match(16));
        if (mode == 0) {
            double sonuc = x * y / 100.0;
            panel.addView(ui.tv("SONUÇ", 11.5f, 0xFFB9CBD0, true));
            panel.addView(ui.tv(Ui.num(sonuc, 2), 34, GOLD, true));
            panel.addView(ui.divider());
            kv(panel, Ui.num(x, 2) + " sayısının %" + Ui.num(y, 2) + "'si", Ui.num(sonuc, 2), 0xFFFFFFFF, true);
            kv(panel, "Kalanı", Ui.num(x - sonuc, 2), 0xFFFFFFFF, false);
        } else if (mode == 1) {
            double fark = x * y / 100.0, yeni = x + fark;
            panel.addView(ui.tv("YENİ DEĞER", 11.5f, 0xFFB9CBD0, true));
            panel.addView(ui.tv(Ui.num(yeni, 2), 34, GOLD, true));
            panel.addView(ui.divider());
            kv(panel, "Eski değer", Ui.num(x, 2), 0xFFFFFFFF, false);
            kv(panel, "Artış (+%" + Ui.num(y, 2) + ")", "+" + Ui.num(fark, 2), 0xFFFFFFFF, true);
            kv(panel, "Yeni değer", Ui.num(yeni, 2), GOLD, true);
        } else if (mode == 2) {
            double fark = x * y / 100.0, yeni = x - fark;
            panel.addView(ui.tv("İNDİRİMLİ FİYAT", 11.5f, 0xFFB9CBD0, true));
            panel.addView(ui.tv(Ui.num(yeni, 2), 34, GOLD, true));
            panel.addView(ui.divider());
            kv(panel, "İlk fiyat", Ui.num(x, 2), 0xFFFFFFFF, false);
            kv(panel, "İndirim (−%" + Ui.num(y, 2) + ")", "−" + Ui.num(fark, 2), 0xFFFFFFFF, true);
            kv(panel, "Ödenecek", Ui.num(yeni, 2), GOLD, true);
        } else {
            if (y == 0) { ui.toast("B sıfır olamaz"); return; }
            double oran = x / y * 100.0;
            panel.addView(ui.tv("A, B'NİN YÜZDE KAÇI", 11.5f, 0xFFB9CBD0, true));
            panel.addView(ui.tv("%" + Ui.num(oran, 2), 34, GOLD, true));
            panel.addView(ui.divider());
            kv(panel, "A (pay)", Ui.num(x, 2), 0xFFFFFFFF, false);
            kv(panel, "B (toplam)", Ui.num(y, 2), 0xFFFFFFFF, false);
            kv(panel, "Oran", "%" + Ui.num(oran, 2), GOLD, true);
        }
        out.addView(panel);

        if (mode == 1 || mode == 2) {
            LinearLayout tc = ui.card();
            tc.addView(ui.tv(mode == 1 ? "Farklı zam oranlarıyla" : "Farklı indirim oranlarıyla", 15.5f, ui.ink, true));
            int[] os = {5, 10, 20, 25, 50};
            for (int o : os) {
                double nv = mode == 1 ? x * (1 + o / 100.0) : x * (1 - o / 100.0);
                tc.addView(ui.kv("%" + o, Ui.num(nv, 2), ui.ink, false));
            }
            out.addView(tc);
        }
        out.requestFocus();
    }
}
