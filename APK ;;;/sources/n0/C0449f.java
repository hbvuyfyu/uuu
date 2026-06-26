package n0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: renamed from: n0.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0449f extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0450g f3547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f3548c;
    public final /* synthetic */ View d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0452i f3549e;

    public /* synthetic */ C0449f(C0452i c0452i, C0450g c0450g, ViewPropertyAnimator viewPropertyAnimator, View view, int i) {
        this.f3546a = i;
        this.f3549e = c0452i;
        this.f3547b = c0450g;
        this.f3548c = viewPropertyAnimator;
        this.d = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f3546a) {
            case 0:
                this.f3548c.setListener(null);
                View view = this.d;
                view.setAlpha(1.0f);
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                C0450g c0450g = this.f3547b;
                W w2 = c0450g.f3554a;
                C0452i c0452i = this.f3549e;
                c0452i.c(w2);
                c0452i.f3576r.remove(c0450g.f3554a);
                c0452i.i();
                break;
            default:
                this.f3548c.setListener(null);
                View view2 = this.d;
                view2.setAlpha(1.0f);
                view2.setTranslationX(0.0f);
                view2.setTranslationY(0.0f);
                C0450g c0450g2 = this.f3547b;
                W w3 = c0450g2.f3555b;
                C0452i c0452i2 = this.f3549e;
                c0452i2.c(w3);
                c0452i2.f3576r.remove(c0450g2.f3555b);
                c0452i2.i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f3546a) {
            case 0:
                W w2 = this.f3547b.f3554a;
                this.f3549e.getClass();
                break;
            default:
                W w3 = this.f3547b.f3555b;
                this.f3549e.getClass();
                break;
        }
    }
}
