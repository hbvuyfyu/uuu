package L;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: renamed from: L.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewTreeObserverOnPreDrawListenerC0190u implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewTreeObserver f568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Runnable f569c;

    public ViewTreeObserverOnPreDrawListenerC0190u(View view, Runnable runnable) {
        this.f567a = view;
        this.f568b = view.getViewTreeObserver();
        this.f569c = runnable;
    }

    public static void a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        ViewTreeObserverOnPreDrawListenerC0190u viewTreeObserverOnPreDrawListenerC0190u = new ViewTreeObserverOnPreDrawListenerC0190u(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0190u);
        view.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC0190u);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean zIsAlive = this.f568b.isAlive();
        View view = this.f567a;
        if (zIsAlive) {
            this.f568b.removeOnPreDrawListener(this);
        } else {
            view.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view.removeOnAttachStateChangeListener(this);
        this.f569c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f568b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean zIsAlive = this.f568b.isAlive();
        View view2 = this.f567a;
        if (zIsAlive) {
            this.f568b.removeOnPreDrawListener(this);
        } else {
            view2.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view2.removeOnAttachStateChangeListener(this);
    }
}
