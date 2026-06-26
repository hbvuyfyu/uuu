package O0;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f685a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f686b;

    public a(c cVar, float f2) {
        this.f686b = cVar;
        this.f685a = f2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f686b.e(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.f685a);
    }
}
