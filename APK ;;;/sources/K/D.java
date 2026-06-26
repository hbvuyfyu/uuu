package k;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.camera.com.R;
import l.C0356I0;
import l.C0420q0;

/* JADX INFO: loaded from: classes2.dex */
public final class D extends u implements PopupWindow.OnDismissListener, View.OnKeyListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f2952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f2953c;
    public final j d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f2954e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2955f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2956g;
    public final C0356I0 h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public v f2958k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f2959l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public View f2960m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public x f2961n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ViewTreeObserver f2962o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f2963p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f2964q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f2965r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f2967t;
    public final ViewTreeObserverOnGlobalLayoutListenerC0336d i = new ViewTreeObserverOnGlobalLayoutListenerC0336d(1, this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final W0.n f2957j = new W0.n(3, this);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f2966s = 0;

    public D(int i, Context context, View view, m mVar, boolean z2) {
        this.f2952b = context;
        this.f2953c = mVar;
        this.f2954e = z2;
        this.d = new j(mVar, LayoutInflater.from(context), z2, R.layout.abc_popup_menu_item_layout);
        this.f2956g = i;
        Resources resources = context.getResources();
        this.f2955f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f2959l = view;
        this.h = new C0356I0(context, null, i);
        mVar.b(this, context);
    }

    @Override // k.InterfaceC0332C
    public final boolean a() {
        return !this.f2963p && this.h.f3150z.isShowing();
    }

    @Override // k.y
    public final void b(m mVar, boolean z2) {
        if (mVar != this.f2953c) {
            return;
        }
        dismiss();
        x xVar = this.f2961n;
        if (xVar != null) {
            xVar.b(mVar, z2);
        }
    }

    @Override // k.InterfaceC0332C
    public final void dismiss() {
        if (a()) {
            this.h.dismiss();
        }
    }

    @Override // k.InterfaceC0332C
    public final C0420q0 e() {
        return this.h.f3130c;
    }

    @Override // k.y
    public final boolean f(E e2) {
        if (e2.hasVisibleItems()) {
            View view = this.f2960m;
            w wVar = new w(this.f2956g, this.f2952b, view, e2, this.f2954e);
            x xVar = this.f2961n;
            wVar.h = xVar;
            u uVar = wVar.i;
            if (uVar != null) {
                uVar.g(xVar);
            }
            boolean zW = u.w(e2);
            wVar.f3094g = zW;
            u uVar2 = wVar.i;
            if (uVar2 != null) {
                uVar2.q(zW);
            }
            wVar.f3095j = this.f2958k;
            this.f2958k = null;
            this.f2953c.c(false);
            C0356I0 c0356i0 = this.h;
            int width = c0356i0.f3132f;
            int i = c0356i0.i();
            if ((Gravity.getAbsoluteGravity(this.f2966s, this.f2959l.getLayoutDirection()) & 7) == 5) {
                width += this.f2959l.getWidth();
            }
            if (!wVar.b()) {
                if (wVar.f3092e != null) {
                    wVar.d(width, i, true, true);
                }
            }
            x xVar2 = this.f2961n;
            if (xVar2 != null) {
                xVar2.g(e2);
            }
            return true;
        }
        return false;
    }

    @Override // k.y
    public final void g(x xVar) {
        this.f2961n = xVar;
    }

    @Override // k.y
    public final boolean j() {
        return false;
    }

    @Override // k.y
    public final Parcelable k() {
        return null;
    }

    @Override // k.y
    public final void l(boolean z2) {
        this.f2964q = false;
        j jVar = this.d;
        if (jVar != null) {
            jVar.notifyDataSetChanged();
        }
    }

    @Override // k.y
    public final void m(Parcelable parcelable) {
    }

    @Override // k.u
    public final void n(m mVar) {
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f2963p = true;
        this.f2953c.c(true);
        ViewTreeObserver viewTreeObserver = this.f2962o;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f2962o = this.f2960m.getViewTreeObserver();
            }
            this.f2962o.removeGlobalOnLayoutListener(this.i);
            this.f2962o = null;
        }
        this.f2960m.removeOnAttachStateChangeListener(this.f2957j);
        v vVar = this.f2958k;
        if (vVar != null) {
            vVar.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // k.u
    public final void p(View view) {
        this.f2959l = view;
    }

    @Override // k.u
    public final void q(boolean z2) {
        this.d.f3024c = z2;
    }

    @Override // k.u
    public final void r(int i) {
        this.f2966s = i;
    }

    @Override // k.u
    public final void s(int i) {
        this.h.f3132f = i;
    }

    @Override // k.InterfaceC0332C
    public final void show() {
        View view;
        if (a()) {
            return;
        }
        if (this.f2963p || (view = this.f2959l) == null) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
        this.f2960m = view;
        C0356I0 c0356i0 = this.h;
        c0356i0.f3150z.setOnDismissListener(this);
        c0356i0.f3140p = this;
        c0356i0.f3149y = true;
        c0356i0.f3150z.setFocusable(true);
        View view2 = this.f2960m;
        boolean z2 = this.f2962o == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f2962o = viewTreeObserver;
        if (z2) {
            viewTreeObserver.addOnGlobalLayoutListener(this.i);
        }
        view2.addOnAttachStateChangeListener(this.f2957j);
        c0356i0.f3139o = view2;
        c0356i0.f3136l = this.f2966s;
        boolean z3 = this.f2964q;
        Context context = this.f2952b;
        j jVar = this.d;
        if (!z3) {
            this.f2965r = u.o(jVar, context, this.f2955f);
            this.f2964q = true;
        }
        c0356i0.p(this.f2965r);
        c0356i0.f3150z.setInputMethodMode(2);
        Rect rect = this.f3087a;
        c0356i0.f3148x = rect != null ? new Rect(rect) : null;
        c0356i0.show();
        C0420q0 c0420q0 = c0356i0.f3130c;
        c0420q0.setOnKeyListener(this);
        if (this.f2967t) {
            m mVar = this.f2953c;
            if (mVar.f3037m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) c0420q0, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(mVar.f3037m);
                }
                frameLayout.setEnabled(false);
                c0420q0.addHeaderView(frameLayout, null, false);
            }
        }
        c0356i0.m(jVar);
        c0356i0.show();
    }

    @Override // k.u
    public final void t(PopupWindow.OnDismissListener onDismissListener) {
        this.f2958k = (v) onDismissListener;
    }

    @Override // k.u
    public final void u(boolean z2) {
        this.f2967t = z2;
    }

    @Override // k.u
    public final void v(int i) {
        this.h.k(i);
    }
}
