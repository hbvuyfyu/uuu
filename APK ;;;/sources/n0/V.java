package n0;

import android.view.animation.BaseInterpolator;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class V implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public OverScroller f3482c;
    public Interpolator d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3483e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3484f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f3485g;

    public V(RecyclerView recyclerView) {
        this.f3485g = recyclerView;
        T.d dVar = RecyclerView.f1829u0;
        this.d = dVar;
        this.f3483e = false;
        this.f3484f = false;
        this.f3482c = new OverScroller(recyclerView.getContext(), dVar);
    }

    public final void a() {
        if (this.f3483e) {
            this.f3484f = true;
            return;
        }
        RecyclerView recyclerView = this.f3485g;
        recyclerView.removeCallbacks(this);
        WeakHashMap weakHashMap = L.S.f493a;
        recyclerView.postOnAnimation(this);
    }

    public final void b(int i, int i2, int i3, BaseInterpolator baseInterpolator) {
        int iRound;
        RecyclerView recyclerView = this.f3485g;
        if (i3 == Integer.MIN_VALUE) {
            int iAbs = Math.abs(i);
            int iAbs2 = Math.abs(i2);
            boolean z2 = iAbs > iAbs2;
            int iSqrt = (int) Math.sqrt(0);
            int iSqrt2 = (int) Math.sqrt((i2 * i2) + (i * i));
            int width = z2 ? recyclerView.getWidth() : recyclerView.getHeight();
            int i4 = width / 2;
            float f2 = width;
            float f3 = i4;
            float fSin = (((float) Math.sin((Math.min(1.0f, (iSqrt2 * 1.0f) / f2) - 0.5f) * 0.47123894f)) * f3) + f3;
            if (iSqrt > 0) {
                iRound = Math.round(Math.abs(fSin / iSqrt) * 1000.0f) * 4;
            } else {
                if (!z2) {
                    iAbs = iAbs2;
                }
                iRound = (int) (((iAbs / f2) + 1.0f) * 300.0f);
            }
            i3 = Math.min(iRound, 2000);
        }
        int i5 = i3;
        Interpolator interpolator = baseInterpolator;
        if (baseInterpolator == null) {
            interpolator = RecyclerView.f1829u0;
        }
        if (this.d != interpolator) {
            this.d = interpolator;
            this.f3482c = new OverScroller(recyclerView.getContext(), interpolator);
        }
        this.f3481b = 0;
        this.f3480a = 0;
        recyclerView.setScrollState(2);
        this.f3482c.startScroll(0, 0, i, i2, i5);
        a();
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        int i3;
        int i4;
        RecyclerView recyclerView = this.f3485g;
        if (recyclerView.f1870l == null) {
            recyclerView.removeCallbacks(this);
            this.f3482c.abortAnimation();
            return;
        }
        this.f3484f = false;
        this.f3483e = true;
        recyclerView.m();
        OverScroller overScroller = this.f3482c;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i5 = currX - this.f3480a;
            int i6 = currY - this.f3481b;
            this.f3480a = currX;
            this.f3481b = currY;
            int[] iArr = recyclerView.f1877o0;
            iArr[0] = 0;
            iArr[1] = 0;
            boolean zR = recyclerView.r(i5, i6, 1, iArr, null);
            int[] iArr2 = recyclerView.f1877o0;
            if (zR) {
                i = i5 - iArr2[0];
                i2 = i6 - iArr2[1];
            } else {
                i = i5;
                i2 = i6;
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.l(i, i2);
            }
            if (recyclerView.f1868k != null) {
                iArr2[0] = 0;
                iArr2[1] = 0;
                recyclerView.X(i, i2, iArr2);
                i3 = iArr2[0];
                i4 = iArr2[1];
                i -= i3;
                i2 -= i4;
                C0464v c0464v = recyclerView.f1870l.f3439e;
                if (c0464v != null && !c0464v.d && c0464v.f3649e) {
                    int iB = recyclerView.f1856c0.b();
                    if (iB == 0) {
                        c0464v.i();
                    } else if (c0464v.f3646a >= iB) {
                        c0464v.f3646a = iB - 1;
                        c0464v.g(i3, i4);
                    } else {
                        c0464v.g(i3, i4);
                    }
                }
            } else {
                i3 = 0;
                i4 = 0;
            }
            if (!recyclerView.f1872m.isEmpty()) {
                recyclerView.invalidate();
            }
            int[] iArr3 = recyclerView.f1877o0;
            iArr3[0] = 0;
            iArr3[1] = 0;
            recyclerView.s(i3, i4, i, i2, null, 1, iArr3);
            int i7 = i - iArr2[0];
            int i8 = i2 - iArr2[1];
            if (i3 != 0 || i4 != 0) {
                recyclerView.t(i3, i4);
            }
            if (!recyclerView.awakenScrollBars()) {
                recyclerView.invalidate();
            }
            boolean z2 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i7 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i8 != 0));
            C0464v c0464v2 = recyclerView.f1870l.f3439e;
            if ((c0464v2 == null || !c0464v2.d) && z2) {
                if (recyclerView.getOverScrollMode() != 2) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    int i9 = i7 < 0 ? -currVelocity : i7 > 0 ? currVelocity : 0;
                    if (i8 < 0) {
                        currVelocity = -currVelocity;
                    } else if (i8 <= 0) {
                        currVelocity = 0;
                    }
                    if (i9 < 0) {
                        recyclerView.v();
                        if (recyclerView.f1833D.isFinished()) {
                            recyclerView.f1833D.onAbsorb(-i9);
                        }
                    } else if (i9 > 0) {
                        recyclerView.w();
                        if (recyclerView.f1835F.isFinished()) {
                            recyclerView.f1835F.onAbsorb(i9);
                        }
                    }
                    if (currVelocity < 0) {
                        recyclerView.x();
                        if (recyclerView.f1834E.isFinished()) {
                            recyclerView.f1834E.onAbsorb(-currVelocity);
                        }
                    } else if (currVelocity > 0) {
                        recyclerView.u();
                        if (recyclerView.G.isFinished()) {
                            recyclerView.G.onAbsorb(currVelocity);
                        }
                    }
                    if (i9 != 0 || currVelocity != 0) {
                        WeakHashMap weakHashMap = L.S.f493a;
                        recyclerView.postInvalidateOnAnimation();
                    }
                }
                C0456m c0456m = recyclerView.b0;
                int[] iArr4 = c0456m.f3609c;
                if (iArr4 != null) {
                    Arrays.fill(iArr4, -1);
                }
                c0456m.d = 0;
            } else {
                a();
                RunnableC0458o runnableC0458o = recyclerView.f1853a0;
                if (runnableC0458o != null) {
                    runnableC0458o.a(recyclerView, i3, i4);
                }
            }
        }
        C0464v c0464v3 = recyclerView.f1870l.f3439e;
        if (c0464v3 != null && c0464v3.d) {
            c0464v3.g(0, 0);
        }
        this.f3483e = false;
        if (!this.f3484f) {
            recyclerView.setScrollState(0);
            recyclerView.c0(1);
        } else {
            recyclerView.removeCallbacks(this);
            WeakHashMap weakHashMap2 = L.S.f493a;
            recyclerView.postOnAnimation(this);
        }
    }
}
