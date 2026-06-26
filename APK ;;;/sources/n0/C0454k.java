package n0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: renamed from: n0.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0454k extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3578a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0455l f3579b;

    public C0454k(C0455l c0455l) {
        this.f3579b = c0455l;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f3578a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.f3578a) {
            this.f3578a = false;
            return;
        }
        C0455l c0455l = this.f3579b;
        if (((Float) c0455l.f3606z.getAnimatedValue()).floatValue() == 0.0f) {
            c0455l.f3582A = 0;
            c0455l.f(0);
        } else {
            c0455l.f3582A = 2;
            c0455l.f3599s.invalidate();
        }
    }
}
