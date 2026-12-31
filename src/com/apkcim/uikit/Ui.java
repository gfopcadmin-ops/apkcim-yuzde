package com.apkcim.uikit;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/**
 * APKCIM ortak arayüz kiti (com.apkcim.uikit.Ui).
 * Sade framework görünümleri, AndroidX yok. Görünüm: nane beyazı zemin, beyaz yuvarlak kartlar,
 * kırmızı-turkuaz gradyan başlık, hap şeklinde seçim düğmeleri, koyu "sonuç" panelleri.
 */
public class Ui {
    public final Activity a;
    public final int bg = 0xFFF3F7F6;
    public final int card = 0xFFFFFFFF;
    public final int ink = 0xFF102A33;
    public final int muted = 0xFF5D7681;
    public final int line = 0xFFD6E4E4;
    public final int field = 0xFFEAF3F2;
    public final int ok = 0xFF0E9F6E;
    public final int bad = 0xFFD62839;
    public final int kirmizi = 0xFFD62839;
    public final int turkuaz = 0xFF0E9594;

    public Ui(Activity a) { this.a = a; }

    public int dp(float v) { return Math.round(v * a.getResources().getDisplayMetrics().density); }

    public static Typeface heavy() { return Typeface.create("sans-serif-black", Typeface.NORMAL); }
    public static Typeface medium() { return Typeface.create("sans-serif-medium", Typeface.NORMAL); }

    public GradientDrawable rd(int fill, float radiusDp) {
        GradientDrawable g = new GradientDrawable();
        g.setShape(GradientDrawable.RECTANGLE);
        g.setColor(fill);
        g.setCornerRadius(dp(radiusDp));
        return g;
    }

    public GradientDrawable rdStroke(int fill, float radiusDp, int stroke, float sw) {
        GradientDrawable g = rd(fill, radiusDp);
        g.setStroke(dp(sw), stroke);
        return g;
    }

    public GradientDrawable grad(int c1, int c2, float radiusDp) {
        GradientDrawable g = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{c1, c2});
        g.setShape(GradientDrawable.RECTANGLE);
        g.setCornerRadius(dp(radiusDp));
        return g;
    }

    /** Yalnızca alt köşeleri yuvarlatılmış gradyan (üst başlık). */
    public GradientDrawable gradBottom(int c1, int c2, float radiusDp) {
        GradientDrawable g = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{c1, c2});
        float r = dp(radiusDp);
        g.setShape(GradientDrawable.RECTANGLE);
        g.setCornerRadii(new float[]{0, 0, 0, 0, r, r, r, r});
        return g;
    }

    public LinearLayout col() {
        LinearLayout l = new LinearLayout(a);
        l.setOrientation(LinearLayout.VERTICAL);
        return l;
    }

    public LinearLayout row() {
        LinearLayout l = new LinearLayout(a);
        l.setOrientation(LinearLayout.HORIZONTAL);
        l.setGravity(Gravity.CENTER_VERTICAL);
        return l;
    }

    public LinearLayout.LayoutParams match(int top) {
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.topMargin = dp(top);
        return lp;
    }

    public LinearLayout.LayoutParams wrap(int top) {
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.topMargin = dp(top);
        return lp;
    }

    public LinearLayout.LayoutParams weight(float w) {
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, w);
        return lp;
    }

    public TextView tv(String s, float sp, int color, boolean bold) {
        TextView t = new TextView(a);
        t.setText(s);
        t.setTextColor(color);
        t.setTextSize(sp);
        t.setTypeface(bold ? heavy() : Typeface.DEFAULT);
        t.setLineSpacing(dp(2), 1f);
        return t;
    }

    /** Üst başlık: degrade zemin + başlık + alt yazı. */
    public LinearLayout hero(String kicker, String title, String sub, int c1, int c2) {
        LinearLayout h = col();
        h.setBackground(gradBottom(c1, c2, 28));
        h.setPadding(dp(22), dp(26), dp(22), dp(26));
        if (kicker != null && kicker.length() > 0) {
            TextView k = tv(kicker.toUpperCase(), 11, 0xE6FFFFFF, true);
            k.setLetterSpacing(0.14f);
            h.addView(k);
        }
        TextView tt = tv(title, 25, Color.WHITE, true);
        tt.setLineSpacing(0, 0.95f);
        h.addView(tt, match(kicker != null && kicker.length() > 0 ? 6 : 0));
        if (sub != null && sub.length() > 0) {
            TextView ss = tv(sub, 13.5f, 0xCCFFFFFF, false);
            h.addView(ss, match(6));
        }
        return h;
    }

    public LinearLayout card() {
        LinearLayout c = col();
        c.setBackground(rd(card, 22));
        c.setPadding(dp(16), dp(16), dp(16), dp(16));
        c.setElevation(dp(1.5f));
        c.setLayoutParams(match(14));
        return c;
    }

    public LinearLayout panel(int fill, float radius, float pad) {
        LinearLayout c = col();
        c.setBackground(rd(fill, radius));
        c.setPadding(dp(pad), dp(pad), dp(pad), dp(pad));
        return c;
    }

    public TextView input(String hint, boolean numeric) {
        EditText e = new EditText(a);
        e.setHint(hint);
        e.setTextColor(ink);
        e.setHintTextColor(0xFF9BB0B6);
        e.setTextSize(16);
        e.setSingleLine(true);
        e.setBackground(rdStroke(field, 14, line, 1.2f));
        e.setPadding(dp(14), dp(12), dp(14), dp(12));
        e.setInputType(numeric ? InputType.TYPE_CLASS_NUMBER : InputType.TYPE_CLASS_TEXT);
        e.setLayoutParams(match(0));
        return e;
    }

    public TextView button(String s, int c1, int c2) {
        TextView b = tv(s, 16, Color.WHITE, true);
        b.setGravity(Gravity.CENTER);
        b.setBackground(grad(c1, c2, 16));
        b.setPadding(dp(10), dp(15), dp(10), dp(15));
        b.setElevation(dp(2));
        b.setLayoutParams(match(14));
        b.setClickable(true);
        return b;
    }

    public TextView chip(String s, boolean on, int accent) {
        TextView t = tv(s, 13.5f, on ? Color.WHITE : ink, on);
        t.setGravity(Gravity.CENTER);
        t.setPadding(dp(14), dp(9), dp(14), dp(9));
        t.setBackground(on ? rd(accent, 20) : rdStroke(card, 20, line, 1.2f));
        return t;
    }

    /** Sonuç dökümlerinde etiket + değer satırı. */
    public LinearLayout kv(String k, String v, int vColor, boolean vBold) {
        LinearLayout r = row();
        r.setPadding(0, dp(5), 0, dp(5));
        TextView a1 = tv(k, 14, muted, false);
        r.addView(a1, weight(1f));
        TextView a2 = tv(v, 14.5f, vColor, vBold);
        a2.setGravity(Gravity.END);
        r.addView(a2);
        return r;
    }

    public View divider() {
        View v = new View(a);
        v.setBackgroundColor(line);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(1));
        lp.topMargin = dp(10);
        lp.bottomMargin = dp(4);
        v.setLayoutParams(lp);
        return v;
    }

    public ScrollView scroll(LinearLayout content) {
        ScrollView s = new ScrollView(a);
        s.setBackgroundColor(bg);
        s.setFillViewport(true);
        s.addView(content, new ScrollView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        return s;
    }

    public void statusBar(int color) {
        try { a.getWindow().setStatusBarColor(color); } catch (Throwable ignored) {}
        try { a.getWindow().setNavigationBarColor(bg); } catch (Throwable ignored) {}
    }

    /** Ana gövde: 16dp yatay boşluk. */
    public LinearLayout body() {
        LinearLayout b = col();
        b.setPadding(dp(16), dp(4), dp(16), dp(28));
        return b;
    }

    public void toast(String s) {
        android.widget.Toast.makeText(a, s, android.widget.Toast.LENGTH_SHORT).show();
    }

    /** Türk lirası biçimi: 1234.5 -> "₺1.234,50". */
    public static String money(double v) {
        boolean neg = v < 0;
        return (neg ? "-₺" : "₺") + num(Math.abs(v), 2);
    }

    /** Türk sayı biçimi: 1234.5 -> "1.234,50". */
    public static String num(double v, int dec) {
        String s = String.format(java.util.Locale.US, "%," + "." + dec + "f", v);
        return s.replace(',', 'X').replace('.', ',').replace('X', '.');
    }

    /** "1.234,56", "1234,56", "1234.56" ve "1234" biçimlerini kabul eder. */
    public static double parse(String s) {
        if (s == null) return Double.NaN;
        s = s.replace("₺", "").replace("$", "").replace(" ", "").replace("\u00A0", "").trim();
        if (s.length() == 0) return Double.NaN;
        if (s.indexOf(',') >= 0) s = s.replace(".", "").replace(',', '.');
        try { return Double.parseDouble(s); } catch (Exception e) { return Double.NaN; }
    }
}
