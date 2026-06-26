package U;

import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

/* JADX INFO: loaded from: classes2.dex */
public final class A implements Spannable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f928a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Spannable f929b;

    public A(Spannable spannable) {
        this.f929b = spannable;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.f929b.charAt(i);
    }

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return this.f929b.chars();
    }

    @Override // java.lang.CharSequence
    public final IntStream codePoints() {
        return this.f929b.codePoints();
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.f929b.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.f929b.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.f929b.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final Object[] getSpans(int i, int i2, Class cls) {
        return this.f929b.getSpans(i, i2, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f929b.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i, int i2, Class cls) {
        return this.f929b.nextSpanTransition(i, i2, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        Spannable spannable = this.f929b;
        if (!this.f928a && (spannable instanceof PrecomputedText)) {
            this.f929b = new SpannableString(spannable);
        }
        this.f928a = true;
        this.f929b.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i, int i2, int i3) {
        Spannable spannable = this.f929b;
        if (!this.f928a && (spannable instanceof PrecomputedText)) {
            this.f929b = new SpannableString(spannable);
        }
        this.f928a = true;
        this.f929b.setSpan(obj, i, i2, i3);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return this.f929b.subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f929b.toString();
    }
}
