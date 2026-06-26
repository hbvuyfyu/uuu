package com.google.android.material.behavior;

import A0.a;
import Z0.i;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.camera.com.R;
import java.util.Iterator;
import java.util.LinkedHashSet;
import x0.AbstractC0541a;
import y.AbstractC0542a;

/* JADX INFO: loaded from: classes2.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends AbstractC0542a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1960c;
    public TimeInterpolator d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TimeInterpolator f1961e;
    public ViewPropertyAnimator h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f1958a = new LinkedHashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1962f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1963g = 2;

    public HideBottomViewOnScrollBehavior() {
    }

    @Override // y.AbstractC0542a
    public boolean g(CoordinatorLayout coordinatorLayout, View view, int i) {
        this.f1962f = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        this.f1959b = i.b0(view.getContext(), R.attr.motionDurationLong2, 225);
        this.f1960c = i.b0(view.getContext(), R.attr.motionDurationMedium4, 175);
        this.d = i.c0(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, AbstractC0541a.d);
        this.f1961e = i.c0(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, AbstractC0541a.f4381c);
        return false;
    }

    @Override // y.AbstractC0542a
    public final void k(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int[] iArr) {
        LinkedHashSet linkedHashSet = this.f1958a;
        if (i > 0) {
            if (this.f1963g == 1) {
                return;
            }
            ViewPropertyAnimator viewPropertyAnimator = this.h;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                view.clearAnimation();
            }
            this.f1963g = 1;
            Iterator it = linkedHashSet.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                throw new ClassCastException();
            }
            this.h = view.animate().translationY(this.f1962f).setInterpolator(this.f1961e).setDuration(this.f1960c).setListener(new a(0, this));
            return;
        }
        if (i >= 0 || this.f1963g == 2) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator2 = this.h;
        if (viewPropertyAnimator2 != null) {
            viewPropertyAnimator2.cancel();
            view.clearAnimation();
        }
        this.f1963g = 2;
        Iterator it2 = linkedHashSet.iterator();
        if (it2.hasNext()) {
            it2.next().getClass();
            throw new ClassCastException();
        }
        this.h = view.animate().translationY(0).setInterpolator(this.d).setDuration(this.f1959b).setListener(new a(0, this));
    }

    @Override // y.AbstractC0542a
    public boolean o(View view, int i, int i2) {
        return i == 2;
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
    }
}
