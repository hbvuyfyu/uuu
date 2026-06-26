package n0;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: n0.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0464v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3646a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RecyclerView f3647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public H f3648c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3649e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f3650f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Q f3651g;
    public boolean h;
    public final LinearInterpolator i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final DecelerateInterpolator f3652j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PointF f3653k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final DisplayMetrics f3654l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f3655m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f3656n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f3657o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3658p;

    public C0464v(Context context) {
        Q q2 = new Q();
        q2.d = -1;
        q2.f3467f = false;
        q2.f3468g = 0;
        q2.f3463a = 0;
        q2.f3464b = 0;
        q2.f3465c = Integer.MIN_VALUE;
        q2.f3466e = null;
        this.f3651g = q2;
        this.i = new LinearInterpolator();
        this.f3652j = new DecelerateInterpolator();
        this.f3655m = false;
        this.f3657o = 0;
        this.f3658p = 0;
        this.f3654l = context.getResources().getDisplayMetrics();
    }

    public static int a(int i, int i2, int i3, int i4, int i5) {
        if (i5 == -1) {
            return i3 - i;
        }
        if (i5 != 0) {
            if (i5 == 1) {
                return i4 - i2;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i6 = i3 - i;
        if (i6 > 0) {
            return i6;
        }
        int i7 = i4 - i2;
        if (i7 < 0) {
            return i7;
        }
        return 0;
    }

    public int b(View view, int i) {
        H h = this.f3648c;
        if (h == null || !h.d()) {
            return 0;
        }
        I i2 = (I) view.getLayoutParams();
        return a((view.getLeft() - ((I) view.getLayoutParams()).f3449b.left) - ((ViewGroup.MarginLayoutParams) i2).leftMargin, view.getRight() + ((I) view.getLayoutParams()).f3449b.right + ((ViewGroup.MarginLayoutParams) i2).rightMargin, h.E(), h.f3446n - h.F(), i);
    }

    public int c(View view, int i) {
        H h = this.f3648c;
        if (h == null || !h.e()) {
            return 0;
        }
        I i2 = (I) view.getLayoutParams();
        return a((view.getTop() - ((I) view.getLayoutParams()).f3449b.top) - ((ViewGroup.MarginLayoutParams) i2).topMargin, view.getBottom() + ((I) view.getLayoutParams()).f3449b.bottom + ((ViewGroup.MarginLayoutParams) i2).bottomMargin, h.G(), h.f3447o - h.D(), i);
    }

    public float d(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    public int e(int i) {
        float fAbs = Math.abs(i);
        if (!this.f3655m) {
            this.f3656n = d(this.f3654l);
            this.f3655m = true;
        }
        return (int) Math.ceil(fAbs * this.f3656n);
    }

    public PointF f(int i) {
        Object obj = this.f3648c;
        if (obj instanceof S) {
            return ((S) obj).a(i);
        }
        Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + S.class.getCanonicalName());
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(int r9, int r10) {
        /*
            Method dump skipped, instruction units count: 277
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.C0464v.g(int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(android.view.View r7, n0.Q r8) {
        /*
            r6 = this;
            android.graphics.PointF r0 = r6.f3653k
            r1 = 1
            r2 = 0
            r3 = -1
            r4 = 0
            if (r0 == 0) goto L15
            float r0 = r0.x
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto Lf
            goto L15
        Lf:
            if (r0 <= 0) goto L13
            r0 = r1
            goto L16
        L13:
            r0 = r3
            goto L16
        L15:
            r0 = r2
        L16:
            int r0 = r6.b(r7, r0)
            android.graphics.PointF r5 = r6.f3653k
            if (r5 == 0) goto L2a
            float r5 = r5.y
            int r4 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r4 != 0) goto L25
            goto L2a
        L25:
            if (r4 <= 0) goto L29
            r2 = r1
            goto L2a
        L29:
            r2 = r3
        L2a:
            int r7 = r6.c(r7, r2)
            int r2 = r0 * r0
            int r3 = r7 * r7
            int r3 = r3 + r2
            double r2 = (double) r3
            double r2 = java.lang.Math.sqrt(r2)
            int r2 = (int) r2
            int r2 = r6.e(r2)
            double r2 = (double) r2
            r4 = 4599717252057688074(0x3fd57a786c22680a, double:0.3356)
            double r2 = r2 / r4
            double r2 = java.lang.Math.ceil(r2)
            int r2 = (int) r2
            if (r2 <= 0) goto L59
            int r0 = -r0
            int r7 = -r7
            android.view.animation.DecelerateInterpolator r6 = r6.f3652j
            r8.f3463a = r0
            r8.f3464b = r7
            r8.f3465c = r2
            r8.f3466e = r6
            r8.f3467f = r1
        L59:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.C0464v.h(android.view.View, n0.Q):void");
    }

    public final void i() {
        if (this.f3649e) {
            this.f3649e = false;
            this.f3658p = 0;
            this.f3657o = 0;
            this.f3653k = null;
            this.f3647b.f1856c0.f3469a = -1;
            this.f3650f = null;
            this.f3646a = -1;
            this.d = false;
            H h = this.f3648c;
            if (h.f3439e == this) {
                h.f3439e = null;
            }
            this.f3648c = null;
            this.f3647b = null;
        }
    }
}
