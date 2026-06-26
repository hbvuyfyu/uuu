package A0;

import L.Z;
import W0.k;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.res.ColorStateList;
import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import java.util.ArrayList;
import s0.l;
import t0.C0499f;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f208b;

    public /* synthetic */ a(int i, Object obj) {
        this.f207a = i;
        this.f208b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f207a) {
            case 1:
                ((Z) this.f208b).b();
                break;
            case 2:
            default:
                super.onAnimationCancel(animator);
                break;
            case 3:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f208b;
                actionBarOverlayLayout.f1581w = null;
                actionBarOverlayLayout.f1568j = false;
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f207a) {
            case 0:
                ((HideBottomViewOnScrollBehavior) this.f208b).h = null;
                break;
            case 1:
                ((Z) this.f208b).a();
                break;
            case 2:
                k kVar = (k) this.f208b;
                kVar.q();
                kVar.f1052r.start();
                break;
            case 3:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f208b;
                actionBarOverlayLayout.f1581w = null;
                actionBarOverlayLayout.f1568j = false;
                break;
            case 4:
                ((l) this.f208b).m();
                animator.removeListener(this);
                break;
            default:
                C0499f c0499f = (C0499f) this.f208b;
                ArrayList arrayList = new ArrayList(c0499f.f4027e);
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ColorStateList colorStateList = ((G0.a) arrayList.get(i)).f341b.f356o;
                    if (colorStateList != null) {
                        E.a.h(c0499f, colorStateList);
                    }
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f207a) {
            case 1:
                ((Z) this.f208b).c();
                break;
            case 5:
                C0499f c0499f = (C0499f) this.f208b;
                ArrayList arrayList = new ArrayList(c0499f.f4027e);
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    G0.d dVar = ((G0.a) arrayList.get(i)).f341b;
                    ColorStateList colorStateList = dVar.f356o;
                    if (colorStateList != null) {
                        E.a.g(c0499f, colorStateList.getColorForState(dVar.f360s, colorStateList.getDefaultColor()));
                    }
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public a(Z z2, View view) {
        this.f207a = 1;
        this.f208b = z2;
    }
}
