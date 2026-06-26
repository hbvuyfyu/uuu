package n0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: renamed from: n0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0448e extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ W f3535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f3536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f3537c;
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f3538e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0452i f3539f;

    public C0448e(C0452i c0452i, W w2, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator) {
        this.f3539f = c0452i;
        this.f3535a = w2;
        this.f3536b = i;
        this.f3537c = view;
        this.d = i2;
        this.f3538e = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i = this.f3536b;
        View view = this.f3537c;
        if (i != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.d != 0) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f3538e.setListener(null);
        C0452i c0452i = this.f3539f;
        W w2 = this.f3535a;
        c0452i.c(w2);
        c0452i.f3574p.remove(w2);
        c0452i.i();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f3539f.getClass();
    }
}
