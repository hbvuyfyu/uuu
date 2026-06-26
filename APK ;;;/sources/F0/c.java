package F0;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.google.android.material.carousel.CarouselLayoutManager;
import n0.C0464v;
import n0.C0466x;
import n0.Q;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends C0464v {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f331q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f332r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(Object obj, Context context, int i) {
        super(context);
        this.f331q = i;
        this.f332r = obj;
    }

    @Override // n0.C0464v
    public int b(View view, int i) {
        switch (this.f331q) {
            case 0:
                ((CarouselLayoutManager) this.f332r).getClass();
                return 0;
            default:
                return super.b(view, i);
        }
    }

    @Override // n0.C0464v
    public int c(View view, int i) {
        switch (this.f331q) {
            case 0:
                ((CarouselLayoutManager) this.f332r).getClass();
                return 0;
            default:
                return super.c(view, i);
        }
    }

    @Override // n0.C0464v
    public float d(DisplayMetrics displayMetrics) {
        switch (this.f331q) {
            case 1:
                return 100.0f / displayMetrics.densityDpi;
            default:
                return super.d(displayMetrics);
        }
    }

    @Override // n0.C0464v
    public int e(int i) {
        switch (this.f331q) {
            case 1:
                return Math.min(100, super.e(i));
            default:
                return super.e(i);
        }
    }

    @Override // n0.C0464v
    public PointF f(int i) {
        switch (this.f331q) {
            case 0:
                ((CarouselLayoutManager) this.f332r).getClass();
                return null;
            default:
                return super.f(i);
        }
    }

    @Override // n0.C0464v
    public void h(View view, Q q2) {
        switch (this.f331q) {
            case 1:
                C0466x c0466x = (C0466x) this.f332r;
                int[] iArrA = c0466x.a(c0466x.f3659a.getLayoutManager(), view);
                int i = iArrA[0];
                int i2 = iArrA[1];
                int iCeil = (int) Math.ceil(((double) e(Math.max(Math.abs(i), Math.abs(i2)))) / 0.3356d);
                if (iCeil > 0) {
                    DecelerateInterpolator decelerateInterpolator = this.f3652j;
                    q2.f3463a = i;
                    q2.f3464b = i2;
                    q2.f3465c = iCeil;
                    q2.f3466e = decelerateInterpolator;
                    q2.f3467f = true;
                }
                break;
            default:
                super.h(view, q2);
                break;
        }
    }
}
