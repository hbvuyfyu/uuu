package n0;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public U.f f3627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3629c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3630e;

    public r() {
        d();
    }

    public final void a() {
        this.f3629c = this.d ? this.f3627a.g() : this.f3627a.k();
    }

    public final void b(View view, int i) {
        if (this.d) {
            int iB = this.f3627a.b(view);
            U.f fVar = this.f3627a;
            this.f3629c = (Integer.MIN_VALUE == fVar.f937a ? 0 : fVar.l() - fVar.f937a) + iB;
        } else {
            this.f3629c = this.f3627a.e(view);
        }
        this.f3628b = i;
    }

    public final void c(View view, int i) {
        U.f fVar = this.f3627a;
        int iL = Integer.MIN_VALUE == fVar.f937a ? 0 : fVar.l() - fVar.f937a;
        if (iL >= 0) {
            b(view, i);
            return;
        }
        this.f3628b = i;
        if (!this.d) {
            int iE = this.f3627a.e(view);
            int iK = iE - this.f3627a.k();
            this.f3629c = iE;
            if (iK > 0) {
                int iG = (this.f3627a.g() - Math.min(0, (this.f3627a.g() - iL) - this.f3627a.b(view))) - (this.f3627a.c(view) + iE);
                if (iG < 0) {
                    this.f3629c -= Math.min(iK, -iG);
                    return;
                }
                return;
            }
            return;
        }
        int iG2 = (this.f3627a.g() - iL) - this.f3627a.b(view);
        this.f3629c = this.f3627a.g() - iG2;
        if (iG2 > 0) {
            int iC = this.f3629c - this.f3627a.c(view);
            int iK2 = this.f3627a.k();
            int iMin = iC - (Math.min(this.f3627a.e(view) - iK2, 0) + iK2);
            if (iMin < 0) {
                this.f3629c = Math.min(iG2, -iMin) + this.f3629c;
            }
        }
    }

    public final void d() {
        this.f3628b = -1;
        this.f3629c = Integer.MIN_VALUE;
        this.d = false;
        this.f3630e = false;
    }

    public final String toString() {
        return "AnchorInfo{mPosition=" + this.f3628b + ", mCoordinate=" + this.f3629c + ", mLayoutFromEnd=" + this.d + ", mValid=" + this.f3630e + '}';
    }
}
