package M0;

import android.support.v7.widget.ActivityChooserView;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextPaint f665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f666c;
    public int d;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f670j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Layout.Alignment f667e = Layout.Alignment.ALIGN_NORMAL;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f668f = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f669g = 1.0f;
    public int h = 1;
    public boolean i = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public TextUtils.TruncateAt f671k = null;

    public h(CharSequence charSequence, TextPaint textPaint, int i) {
        this.f664a = charSequence;
        this.f665b = textPaint;
        this.f666c = i;
        this.d = charSequence.length();
    }

    public final StaticLayout a() {
        if (this.f664a == null) {
            this.f664a = "";
        }
        int iMax = Math.max(0, this.f666c);
        CharSequence charSequenceEllipsize = this.f664a;
        int i = this.f668f;
        TextPaint textPaint = this.f665b;
        if (i == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint, iMax, this.f671k);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.d);
        this.d = iMin;
        if (this.f670j && this.f668f == 1) {
            this.f667e = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, 0, iMin, textPaint, iMax);
        builderObtain.setAlignment(this.f667e);
        builderObtain.setIncludePad(this.i);
        builderObtain.setTextDirection(this.f670j ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f671k;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.f668f);
        float f2 = this.f669g;
        if (f2 != 1.0f) {
            builderObtain.setLineSpacing(0.0f, f2);
        }
        if (this.f668f > 1) {
            builderObtain.setHyphenationFrequency(this.h);
        }
        return builderObtain.build();
    }
}
