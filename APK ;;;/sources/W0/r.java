package W0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;
import l.C0390b0;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextView f1083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f1084c;
    public final /* synthetic */ TextView d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f1085e;

    public r(t tVar, int i, TextView textView, int i2, TextView textView2) {
        this.f1085e = tVar;
        this.f1082a = i;
        this.f1083b = textView;
        this.f1084c = i2;
        this.d = textView2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        C0390b0 c0390b0;
        int i = this.f1082a;
        t tVar = this.f1085e;
        tVar.f1099n = i;
        tVar.f1097l = null;
        TextView textView = this.f1083b;
        if (textView != null) {
            textView.setVisibility(4);
            if (this.f1084c == 1 && (c0390b0 = tVar.f1103r) != null) {
                c0390b0.setText((CharSequence) null);
            }
        }
        TextView textView2 = this.d;
        if (textView2 != null) {
            textView2.setTranslationY(0.0f);
            textView2.setAlpha(1.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        TextView textView = this.d;
        if (textView != null) {
            textView.setVisibility(0);
            textView.setAlpha(0.0f);
        }
    }
}
