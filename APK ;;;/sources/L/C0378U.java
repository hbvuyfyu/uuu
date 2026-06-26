package l;

import android.graphics.Typeface;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: l.U, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0378U extends C.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3213e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f3214f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WeakReference f3215g;
    public final /* synthetic */ C0385Y h;

    public C0378U(C0385Y c0385y, int i, int i2, WeakReference weakReference) {
        this.h = c0385y;
        this.f3213e = i;
        this.f3214f = i2;
        this.f3215g = weakReference;
    }

    @Override // C.b
    public final void g(int i) {
    }

    @Override // C.b
    public final void h(Typeface typeface) {
        int i = this.f3213e;
        if (i != -1) {
            typeface = AbstractC0384X.a(typeface, i, (this.f3214f & 2) != 0);
        }
        C0385Y c0385y = this.h;
        if (c0385y.f3231m) {
            c0385y.f3230l = typeface;
            TextView textView = (TextView) this.f3215g.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new D0.b(textView, typeface, c0385y.f3228j));
                } else {
                    textView.setTypeface(typeface, c0385y.f3228j);
                }
            }
        }
    }
}
