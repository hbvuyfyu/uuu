package L;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class c0 extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f507a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f509c;

    public c0(i0 i0Var, View view) {
        this.f508b = i0Var;
        this.f509c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f507a) {
            case 0:
                ((i0) this.f508b).f535a.d(1.0f);
                e0.e((View) this.f509c);
                break;
            default:
                ((o.f) this.f508b).remove(animator);
                ((s0.l) this.f509c).f3818n.remove(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f507a) {
            case 1:
                ((s0.l) this.f509c).f3818n.add(animator);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public c0(s0.l lVar, o.f fVar) {
        this.f509c = lVar;
        this.f508b = fVar;
    }
}
