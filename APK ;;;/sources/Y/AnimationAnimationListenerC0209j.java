package Y;

import android.util.Log;
import android.view.View;
import android.view.animation.Animation;

/* JADX INFO: renamed from: Y.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class AnimationAnimationListenerC0209j implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f1301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0210k f1302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f1303c;
    public final /* synthetic */ C0205f d;

    public AnimationAnimationListenerC0209j(C0205f c0205f, C0210k c0210k, d0 d0Var, View view) {
        this.f1301a = d0Var;
        this.f1302b = c0210k;
        this.f1303c = view;
        this.d = c0205f;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        q1.d.e(animation, "animation");
        C0210k c0210k = this.f1302b;
        c0210k.f1304a.post(new U.k(c0210k, this.f1303c, this.d, 2));
        if (S.H(2)) {
            Log.v("FragmentManager", "Animation from operation " + this.f1301a + " has ended.");
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        q1.d.e(animation, "animation");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        q1.d.e(animation, "animation");
        if (S.H(2)) {
            Log.v("FragmentManager", "Animation from operation " + this.f1301a + " has reached onAnimationStart.");
        }
    }
}
