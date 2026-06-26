package c1;

import android.animation.Animator;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Animator.AnimatorListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f1936a;

    public b(c cVar) {
        this.f1936a = cVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        c cVar = this.f1936a;
        boolean z2 = cVar.d;
        cVar.d = !z2;
        if (z2) {
            return;
        }
        cVar.f1943f = (cVar.f1943f + 60.0f) % 360.0f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
