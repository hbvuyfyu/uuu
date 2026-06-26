package M0;

import android.content.Context;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f674c;
    public float d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final WeakReference f676f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Q0.d f677g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextPaint f672a = new TextPaint(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H0.a f673b = new H0.a(1, this);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f675e = true;

    public j(i iVar) {
        this.f676f = new WeakReference(null);
        this.f676f = new WeakReference(iVar);
    }

    public final void a(String str) {
        TextPaint textPaint = this.f672a;
        this.f674c = str == null ? 0.0f : textPaint.measureText((CharSequence) str, 0, str.length());
        this.d = str != null ? Math.abs(textPaint.getFontMetrics().ascent) : 0.0f;
        this.f675e = false;
    }

    public final void b(Q0.d dVar, Context context) {
        if (this.f677g != dVar) {
            this.f677g = dVar;
            if (dVar != null) {
                TextPaint textPaint = this.f672a;
                H0.a aVar = this.f673b;
                dVar.f(context, textPaint, aVar);
                i iVar = (i) this.f676f.get();
                if (iVar != null) {
                    textPaint.drawableState = iVar.getState();
                }
                dVar.e(context, textPaint, aVar);
                this.f675e = true;
            }
            i iVar2 = (i) this.f676f.get();
            if (iVar2 != null) {
                iVar2.a();
                iVar2.onStateChange(iVar2.getState());
            }
        }
    }
}
