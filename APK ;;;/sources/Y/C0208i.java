package Y;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: Y.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0208i extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0210k f1297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f1298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f1299c;
    public final /* synthetic */ d0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0205f f1300e;

    public C0208i(C0210k c0210k, View view, boolean z2, d0 d0Var, C0205f c0205f) {
        this.f1297a = c0210k;
        this.f1298b = view;
        this.f1299c = z2;
        this.d = d0Var;
        this.f1300e = c0205f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        q1.d.e(animator, "anim");
        ViewGroup viewGroup = this.f1297a.f1304a;
        View view = this.f1298b;
        viewGroup.endViewTransition(view);
        d0 d0Var = this.d;
        if (this.f1299c) {
            int i = d0Var.f1283a;
            q1.d.d(view, "viewToAnimate");
            D.f.a(view, i);
        }
        this.f1300e.d();
        if (S.H(2)) {
            Log.v("FragmentManager", "Animator from operation " + d0Var + " has ended.");
        }
    }
}
