package k;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import com.camera.com.R;
import java.util.ArrayList;
import java.util.Iterator;
import l.AbstractC0350F0;
import l.C0356I0;
import l.C0420q0;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends u implements View.OnKeyListener, PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f2993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2994c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f2995e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Handler f2996f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public View f3002n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View f3003o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3004p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f3005q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3006r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f3007s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f3008t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f3010v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public x f3011w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ViewTreeObserver f3012x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public v f3013y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f3014z;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f2997g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ViewTreeObserverOnGlobalLayoutListenerC0336d i = new ViewTreeObserverOnGlobalLayoutListenerC0336d(0, this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final W0.n f2998j = new W0.n(2, this);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final A0.c f2999k = new A0.c(21, this);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3000l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3001m = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f3009u = false;

    public g(Context context, View view, int i, boolean z2) {
        this.f2993b = context;
        this.f3002n = view;
        this.d = i;
        this.f2995e = z2;
        this.f3004p = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.f2994c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f2996f = new Handler();
    }

    @Override // k.InterfaceC0332C
    public final boolean a() {
        ArrayList arrayList = this.h;
        return arrayList.size() > 0 && ((f) arrayList.get(0)).f2990a.f3150z.isShowing();
    }

    @Override // k.y
    public final void b(m mVar, boolean z2) {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (mVar == ((f) arrayList.get(i)).f2991b) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            return;
        }
        int i2 = i + 1;
        if (i2 < arrayList.size()) {
            ((f) arrayList.get(i2)).f2991b.c(false);
        }
        f fVar = (f) arrayList.remove(i);
        fVar.f2991b.r(this);
        boolean z3 = this.f3014z;
        C0356I0 c0356i0 = fVar.f2990a;
        if (z3) {
            AbstractC0350F0.b(c0356i0.f3150z, null);
            c0356i0.f3150z.setAnimationStyle(0);
        }
        c0356i0.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.f3004p = ((f) arrayList.get(size2 - 1)).f2992c;
        } else {
            this.f3004p = this.f3002n.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z2) {
                ((f) arrayList.get(0)).f2991b.c(false);
                return;
            }
            return;
        }
        dismiss();
        x xVar = this.f3011w;
        if (xVar != null) {
            xVar.b(mVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.f3012x;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f3012x.removeGlobalOnLayoutListener(this.i);
            }
            this.f3012x = null;
        }
        this.f3003o.removeOnAttachStateChangeListener(this.f2998j);
        this.f3013y.onDismiss();
    }

    @Override // k.InterfaceC0332C
    public final void dismiss() {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        if (size > 0) {
            f[] fVarArr = (f[]) arrayList.toArray(new f[size]);
            for (int i = size - 1; i >= 0; i--) {
                f fVar = fVarArr[i];
                if (fVar.f2990a.f3150z.isShowing()) {
                    fVar.f2990a.dismiss();
                }
            }
        }
    }

    @Override // k.InterfaceC0332C
    public final C0420q0 e() {
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((f) arrayList.get(arrayList.size() - 1)).f2990a.f3130c;
    }

    @Override // k.y
    public final boolean f(E e2) {
        for (f fVar : this.h) {
            if (e2 == fVar.f2991b) {
                fVar.f2990a.f3130c.requestFocus();
                return true;
            }
        }
        if (!e2.hasVisibleItems()) {
            return false;
        }
        n(e2);
        x xVar = this.f3011w;
        if (xVar != null) {
            xVar.g(e2);
        }
        return true;
    }

    @Override // k.y
    public final void g(x xVar) {
        this.f3011w = xVar;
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
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((f) it.next()).f2990a.f3130c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((j) adapter).notifyDataSetChanged();
        }
    }

    @Override // k.y
    public final void m(Parcelable parcelable) {
    }

    @Override // k.u
    public final void n(m mVar) {
        mVar.b(this, this.f2993b);
        if (a()) {
            x(mVar);
        } else {
            this.f2997g.add(mVar);
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        f fVar;
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                fVar = null;
                break;
            }
            fVar = (f) arrayList.get(i);
            if (!fVar.f2990a.f3150z.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (fVar != null) {
            fVar.f2991b.c(false);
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
        if (this.f3002n != view) {
            this.f3002n = view;
            this.f3001m = Gravity.getAbsoluteGravity(this.f3000l, view.getLayoutDirection());
        }
    }

    @Override // k.u
    public final void q(boolean z2) {
        this.f3009u = z2;
    }

    @Override // k.u
    public final void r(int i) {
        if (this.f3000l != i) {
            this.f3000l = i;
            this.f3001m = Gravity.getAbsoluteGravity(i, this.f3002n.getLayoutDirection());
        }
    }

    @Override // k.u
    public final void s(int i) {
        this.f3005q = true;
        this.f3007s = i;
    }

    @Override // k.InterfaceC0332C
    public final void show() {
        if (a()) {
            return;
        }
        ArrayList arrayList = this.f2997g;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            x((m) it.next());
        }
        arrayList.clear();
        View view = this.f3002n;
        this.f3003o = view;
        if (view != null) {
            boolean z2 = this.f3012x == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f3012x = viewTreeObserver;
            if (z2) {
                viewTreeObserver.addOnGlobalLayoutListener(this.i);
            }
            this.f3003o.addOnAttachStateChangeListener(this.f2998j);
        }
    }

    @Override // k.u
    public final void t(PopupWindow.OnDismissListener onDismissListener) {
        this.f3013y = (v) onDismissListener;
    }

    @Override // k.u
    public final void u(boolean z2) {
        this.f3010v = z2;
    }

    @Override // k.u
    public final void v(int i) {
        this.f3006r = true;
        this.f3008t = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0165  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void x(k.m r18) {
        /*
            Method dump skipped, instruction units count: 449
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k.g.x(k.m):void");
    }
}
