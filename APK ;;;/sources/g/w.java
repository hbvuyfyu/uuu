package g;

import L.S;
import L.Y;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.PopupWindow;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ViewStubCompat;
import com.camera.com.R;
import j.AbstractC0322a;
import j.C0324c;
import j.C0325d;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class w implements Window.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Window.Callback f2748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2750c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ B f2751e;

    public w(B b2, Window.Callback callback) {
        this.f2751e = b2;
        if (callback == null) {
            throw new IllegalArgumentException("Window callback may not be null");
        }
        this.f2748a = callback;
    }

    public final void a(Window.Callback callback) {
        try {
            this.f2749b = true;
            callback.onContentChanged();
        } finally {
            this.f2749b = false;
        }
    }

    public final boolean b(int i, Menu menu) {
        return this.f2748a.onMenuOpened(i, menu);
    }

    public final void c(int i, Menu menu) {
        this.f2748a.onPanelClosed(i, menu);
    }

    public final void d(List list, Menu menu, int i) {
        j.l.a(this.f2748a, list, menu, i);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.f2748a.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z2 = this.f2750c;
        Window.Callback callback = this.f2748a;
        return z2 ? callback.dispatchKeyEvent(keyEvent) : this.f2751e.t(keyEvent) || callback.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006e A[RETURN] */
    @Override // android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean dispatchKeyShortcutEvent(android.view.KeyEvent r6) {
        /*
            r5 = this;
            android.view.Window$Callback r0 = r5.f2748a
            boolean r0 = r0.dispatchKeyShortcutEvent(r6)
            r1 = 1
            if (r0 != 0) goto L6f
            int r0 = r6.getKeyCode()
            g.B r5 = r5.f2751e
            r5.z()
            g.L r2 = r5.f2634o
            r3 = 0
            if (r2 == 0) goto L3d
            g.K r2 = r2.f2676m
            if (r2 != 0) goto L1d
        L1b:
            r0 = r3
            goto L39
        L1d:
            k.m r2 = r2.d
            if (r2 == 0) goto L1b
            int r4 = r6.getDeviceId()
            android.view.KeyCharacterMap r4 = android.view.KeyCharacterMap.load(r4)
            int r4 = r4.getKeyboardType()
            if (r4 == r1) goto L31
            r4 = r1
            goto L32
        L31:
            r4 = r3
        L32:
            r2.setQwertyMode(r4)
            boolean r0 = r2.performShortcut(r0, r6, r3)
        L39:
            if (r0 == 0) goto L3d
        L3b:
            r5 = r1
            goto L6b
        L3d:
            g.A r0 = r5.f2609M
            if (r0 == 0) goto L52
            int r2 = r6.getKeyCode()
            boolean r0 = r5.E(r0, r2, r6)
            if (r0 == 0) goto L52
            g.A r5 = r5.f2609M
            if (r5 == 0) goto L3b
            r5.f2590l = r1
            goto L3b
        L52:
            g.A r0 = r5.f2609M
            if (r0 != 0) goto L6a
            g.A r0 = r5.y(r3)
            r5.F(r0, r6)
            int r2 = r6.getKeyCode()
            boolean r5 = r5.E(r0, r2, r6)
            r0.f2589k = r3
            if (r5 == 0) goto L6a
            goto L3b
        L6a:
            r5 = r3
        L6b:
            if (r5 == 0) goto L6e
            goto L6f
        L6e:
            return r3
        L6f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: g.w.dispatchKeyShortcutEvent(android.view.KeyEvent):boolean");
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.f2748a.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.f2748a.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.f2748a.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        this.f2748a.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        this.f2748a.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.f2748a.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        if (this.f2749b) {
            this.f2748a.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0 || (menu instanceof k.m)) {
            return this.f2748a.onCreatePanelMenu(i, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i) {
        return this.f2748a.onCreatePanelView(i);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.f2748a.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        return this.f2748a.onMenuItemSelected(i, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i, Menu menu) {
        b(i, menu);
        B b2 = this.f2751e;
        if (i != 108) {
            b2.getClass();
            return true;
        }
        b2.z();
        L l2 = b2.f2634o;
        if (l2 != null && true != l2.f2679p) {
            l2.f2679p = true;
            ArrayList arrayList = l2.f2680q;
            if (arrayList.size() > 0) {
                arrayList.get(0).getClass();
                throw new ClassCastException();
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        if (this.d) {
            this.f2748a.onPanelClosed(i, menu);
            return;
        }
        c(i, menu);
        B b2 = this.f2751e;
        if (i != 108) {
            if (i != 0) {
                b2.getClass();
                return;
            }
            A aY = b2.y(i);
            if (aY.f2591m) {
                b2.r(aY, false);
                return;
            }
            return;
        }
        b2.z();
        L l2 = b2.f2634o;
        if (l2 == null || !l2.f2679p) {
            return;
        }
        l2.f2679p = false;
        ArrayList arrayList = l2.f2680q;
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z2) {
        j.m.a(this.f2748a, z2);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        k.m mVar = menu instanceof k.m ? (k.m) menu : null;
        if (i == 0 && mVar == null) {
            return false;
        }
        if (mVar != null) {
            mVar.f3048x = true;
        }
        boolean zOnPreparePanel = this.f2748a.onPreparePanel(i, view, menu);
        if (mVar != null) {
            mVar.f3048x = false;
        }
        return zOnPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        k.m mVar = this.f2751e.y(0).h;
        if (mVar != null) {
            d(list, mVar, i);
        } else {
            d(list, menu, i);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return j.k.a(this.f2748a, searchEvent);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.f2748a.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z2) {
        this.f2748a.onWindowFocusChanged(z2);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
        ViewGroup viewGroup;
        B b2 = this.f2751e;
        b2.getClass();
        if (i != 0) {
            return j.k.b(this.f2748a, callback, i);
        }
        U.v vVar = new U.v(b2.f2630k, callback);
        AbstractC0322a abstractC0322a = b2.f2640u;
        if (abstractC0322a != null) {
            abstractC0322a.a();
        }
        C.j jVar = new C.j(b2, vVar);
        b2.z();
        L l2 = b2.f2634o;
        if (l2 != null) {
            K k2 = l2.f2676m;
            if (k2 != null) {
                k2.a();
            }
            l2.f2672g.setHideOnContentScrollEnabled(false);
            l2.f2673j.e();
            K k3 = new K(l2, l2.f2673j.getContext(), jVar);
            k.m mVar = k3.d;
            mVar.w();
            try {
                if (((U.v) k3.f2663e.f241b).m(k3, mVar)) {
                    l2.f2676m = k3;
                    k3.g();
                    l2.f2673j.c(k3);
                    l2.h0(true);
                } else {
                    k3 = null;
                }
                b2.f2640u = k3;
            } finally {
                mVar.v();
            }
        }
        if (b2.f2640u == null) {
            Y y2 = b2.f2644y;
            if (y2 != null) {
                y2.b();
            }
            AbstractC0322a abstractC0322a2 = b2.f2640u;
            if (abstractC0322a2 != null) {
                abstractC0322a2.a();
            }
            if (b2.f2641v == null) {
                boolean z2 = b2.f2605I;
                Context context = b2.f2630k;
                if (z2) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = context.getTheme();
                    theme.resolveAttribute(R.attr.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = context.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        C0324c c0324c = new C0324c(context, 0);
                        c0324c.getTheme().setTo(themeNewTheme);
                        context = c0324c;
                    }
                    b2.f2641v = new ActionBarContextView(context, null);
                    PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, R.attr.actionModePopupWindowStyle);
                    b2.f2642w = popupWindow;
                    R.l.d(popupWindow, 2);
                    b2.f2642w.setContentView(b2.f2641v);
                    b2.f2642w.setWidth(-1);
                    context.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true);
                    b2.f2641v.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                    b2.f2642w.setHeight(-2);
                    b2.f2643x = new q(b2, 1);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) b2.f2598A.findViewById(R.id.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        b2.z();
                        L l3 = b2.f2634o;
                        Context contextI0 = l3 != null ? l3.i0() : null;
                        if (contextI0 != null) {
                            context = contextI0;
                        }
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(context));
                        b2.f2641v = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (b2.f2641v != null) {
                Y y3 = b2.f2644y;
                if (y3 != null) {
                    y3.b();
                }
                b2.f2641v.e();
                Context context2 = b2.f2641v.getContext();
                ActionBarContextView actionBarContextView = b2.f2641v;
                C0325d c0325d = new C0325d();
                c0325d.f2880c = context2;
                c0325d.d = actionBarContextView;
                c0325d.f2881e = jVar;
                k.m mVar2 = new k.m(actionBarContextView.getContext());
                mVar2.f3036l = 1;
                c0325d.h = mVar2;
                mVar2.f3031e = c0325d;
                if (((U.v) jVar.f241b).m(c0325d, mVar2)) {
                    c0325d.g();
                    b2.f2641v.c(c0325d);
                    b2.f2640u = c0325d;
                    if (b2.f2645z && (viewGroup = b2.f2598A) != null && viewGroup.isLaidOut()) {
                        b2.f2641v.setAlpha(0.0f);
                        Y yA = S.a(b2.f2641v);
                        yA.a(1.0f);
                        b2.f2644y = yA;
                        yA.d(new s(1, b2));
                    } else {
                        b2.f2641v.setAlpha(1.0f);
                        b2.f2641v.setVisibility(0);
                        if (b2.f2641v.getParent() instanceof View) {
                            View view = (View) b2.f2641v.getParent();
                            WeakHashMap weakHashMap = S.f493a;
                            L.E.c(view);
                        }
                    }
                    if (b2.f2642w != null) {
                        b2.f2631l.getDecorView().post(b2.f2643x);
                    }
                } else {
                    b2.f2640u = null;
                }
            }
            b2.H();
            b2.f2640u = b2.f2640u;
        }
        b2.H();
        AbstractC0322a abstractC0322a3 = b2.f2640u;
        if (abstractC0322a3 != null) {
            return vVar.e(abstractC0322a3);
        }
        return null;
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.f2748a.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }
}
