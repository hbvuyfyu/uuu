package l;

import android.view.View;
import android.view.ViewConfiguration;
import k.InterfaceC0332C;

/* JADX INFO: renamed from: l.t0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractViewOnTouchListenerC0426t0 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f3338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3340c;
    public final View d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RunnableC0424s0 f3341e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RunnableC0424s0 f3342f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3343g;
    public int h;
    public final int[] i = new int[2];

    public AbstractViewOnTouchListenerC0426t0(View view) {
        this.d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f3338a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f3339b = tapTimeout;
        this.f3340c = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void a() {
        RunnableC0424s0 runnableC0424s0 = this.f3342f;
        View view = this.d;
        if (runnableC0424s0 != null) {
            view.removeCallbacks(runnableC0424s0);
        }
        RunnableC0424s0 runnableC0424s02 = this.f3341e;
        if (runnableC0424s02 != null) {
            view.removeCallbacks(runnableC0424s02);
        }
    }

    public abstract InterfaceC0332C b();

    public abstract boolean c();

    public boolean d() {
        InterfaceC0332C interfaceC0332CB = b();
        if (interfaceC0332CB == null || !interfaceC0332CB.a()) {
            return true;
        }
        interfaceC0332CB.dismiss();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0100  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouch(android.view.View r13, android.view.MotionEvent r14) {
        /*
            Method dump skipped, instruction units count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l.AbstractViewOnTouchListenerC0426t0.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f3343g = false;
        this.h = -1;
        RunnableC0424s0 runnableC0424s0 = this.f3341e;
        if (runnableC0424s0 != null) {
            this.d.removeCallbacks(runnableC0424s0);
        }
    }
}
