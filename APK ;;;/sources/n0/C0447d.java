package n0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: renamed from: n0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0447d extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3524a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ W f3525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f3526c;
    public final /* synthetic */ ViewPropertyAnimator d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0452i f3527e;

    public C0447d(C0452i c0452i, W w2, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f3527e = c0452i;
        this.f3525b = w2;
        this.d = viewPropertyAnimator;
        this.f3526c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f3524a) {
            case 1:
                this.f3526c.setAlpha(1.0f);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f3524a) {
            case 0:
                this.d.setListener(null);
                this.f3526c.setAlpha(1.0f);
                C0452i c0452i = this.f3527e;
                W w2 = this.f3525b;
                c0452i.c(w2);
                c0452i.f3575q.remove(w2);
                c0452i.i();
                break;
            default:
                this.d.setListener(null);
                C0452i c0452i2 = this.f3527e;
                W w3 = this.f3525b;
                c0452i2.c(w3);
                c0452i2.f3573o.remove(w3);
                c0452i2.i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f3524a) {
            case 0:
                this.f3527e.getClass();
                break;
            default:
                this.f3527e.getClass();
                break;
        }
    }

    public C0447d(C0452i c0452i, W w2, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.f3527e = c0452i;
        this.f3525b = w2;
        this.f3526c = view;
        this.d = viewPropertyAnimator;
    }
}
