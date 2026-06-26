package L;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* JADX INFO: loaded from: classes2.dex */
public final class b0 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u0 f504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u0 f505c;
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f506e;

    public b0(i0 i0Var, u0 u0Var, u0 u0Var2, int i, View view) {
        this.f503a = i0Var;
        this.f504b = u0Var;
        this.f505c = u0Var2;
        this.d = i;
        this.f506e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f2;
        int i;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        i0 i0Var = this.f503a;
        i0Var.f535a.d(animatedFraction);
        float fB = i0Var.f535a.b();
        PathInterpolator pathInterpolator = e0.f517e;
        int i2 = Build.VERSION.SDK_INT;
        u0 u0Var = this.f504b;
        m0 l0Var = i2 >= 30 ? new l0(u0Var) : new k0(u0Var);
        int i3 = 1;
        while (i3 <= 256) {
            int i4 = this.d & i3;
            s0 s0Var = u0Var.f571a;
            if (i4 == 0) {
                l0Var.c(i3, s0Var.f(i3));
                f2 = fB;
                i = 1;
            } else {
                D.c cVarF = s0Var.f(i3);
                D.c cVarF2 = this.f505c.f571a.f(i3);
                float f3 = 1.0f - fB;
                int i5 = (int) (((double) ((cVarF.f274a - cVarF2.f274a) * f3)) + 0.5d);
                int i6 = (int) (((double) ((cVarF.f275b - cVarF2.f275b) * f3)) + 0.5d);
                f2 = fB;
                i = 1;
                int i7 = (int) (((double) ((cVarF.f276c - cVarF2.f276c) * f3)) + 0.5d);
                int i8 = (int) (((double) ((cVarF.d - cVarF2.d) * f3)) + 0.5d);
                int iMax = Math.max(0, cVarF.f274a - i5);
                int iMax2 = Math.max(0, cVarF.f275b - i6);
                int iMax3 = Math.max(0, cVarF.f276c - i7);
                int iMax4 = Math.max(0, cVarF.d - i8);
                if (iMax != i5 || iMax2 != i6 || iMax3 != i7 || iMax4 != i8) {
                    cVarF = D.c.b(iMax, iMax2, iMax3, iMax4);
                }
                l0Var.c(i3, cVarF);
            }
            i3 <<= i;
            fB = f2;
        }
        e0.g(this.f506e, l0Var.b(), Collections.singletonList(i0Var));
    }
}
