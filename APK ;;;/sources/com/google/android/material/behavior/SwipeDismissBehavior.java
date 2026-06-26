package com.google.android.material.behavior;

import A0.b;
import A0.c;
import L.S;
import M.f;
import T.e;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.WeakHashMap;
import y.AbstractC0542a;

/* JADX INFO: loaded from: classes2.dex */
public class SwipeDismissBehavior<V extends View> extends AbstractC0542a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f1964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1966c;
    public int d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f1967e = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f1968f = 0.5f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f1969g = new b(this);

    @Override // y.AbstractC0542a
    public boolean f(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean zO = this.f1965b;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zO = coordinatorLayout.o(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f1965b = zO;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f1965b = false;
        }
        if (zO) {
            if (this.f1964a == null) {
                this.f1964a = new e(coordinatorLayout.getContext(), coordinatorLayout, this.f1969g);
            }
            if (!this.f1966c && this.f1964a.p(motionEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // y.AbstractC0542a
    public final boolean g(CoordinatorLayout coordinatorLayout, View view, int i) {
        WeakHashMap weakHashMap = S.f493a;
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
            S.f(view, 1048576);
            S.d(view, 0);
            if (r(view)) {
                S.g(view, f.f592j, new c(0, this));
            }
        }
        return false;
    }

    @Override // y.AbstractC0542a
    public final boolean q(View view, MotionEvent motionEvent) {
        if (this.f1964a == null) {
            return false;
        }
        if (this.f1966c && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.f1964a.j(motionEvent);
        return true;
    }

    public boolean r(View view) {
        return true;
    }
}
