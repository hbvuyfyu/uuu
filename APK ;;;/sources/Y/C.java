package Y;

import L.ViewTreeObserverOnPreDrawListenerC0190u;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;

/* JADX INFO: loaded from: classes2.dex */
public final class C extends AnimationSet implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f1143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f1144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1145c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1146e;

    public C(Animation animation, ViewGroup viewGroup, View view) {
        super(false);
        this.f1146e = true;
        this.f1143a = viewGroup;
        this.f1144b = view;
        addAnimation(animation);
        viewGroup.post(this);
    }

    @Override // android.view.animation.AnimationSet, android.view.animation.Animation
    public final boolean getTransformation(long j2, Transformation transformation) {
        this.f1146e = true;
        if (this.f1145c) {
            return !this.d;
        }
        if (!super.getTransformation(j2, transformation)) {
            this.f1145c = true;
            ViewTreeObserverOnPreDrawListenerC0190u.a(this.f1143a, this);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z2 = this.f1145c;
        ViewGroup viewGroup = this.f1143a;
        if (z2 || !this.f1146e) {
            viewGroup.endViewTransition(this.f1144b);
            this.d = true;
        } else {
            this.f1146e = false;
            viewGroup.post(this);
        }
    }

    @Override // android.view.animation.Animation
    public final boolean getTransformation(long j2, Transformation transformation, float f2) {
        this.f1146e = true;
        if (this.f1145c) {
            return !this.d;
        }
        if (!super.getTransformation(j2, transformation, f2)) {
            this.f1145c = true;
            ViewTreeObserverOnPreDrawListenerC0190u.a(this.f1143a, this);
        }
        return true;
    }
}
