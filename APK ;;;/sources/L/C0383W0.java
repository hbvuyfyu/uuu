package l;

import android.content.Context;
import android.os.Parcelable;
import android.support.design.R;
import android.support.v4.view.GravityCompat;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import j.InterfaceC0323b;
import java.util.ArrayList;

/* JADX INFO: renamed from: l.W0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0383W0 implements k.y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k.m f3217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k.o f3218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Toolbar f3219c;

    public C0383W0(Toolbar toolbar) {
        this.f3219c = toolbar;
    }

    @Override // k.y
    public final void b(k.m mVar, boolean z2) {
    }

    @Override // k.y
    public final int c() {
        return 0;
    }

    @Override // k.y
    public final boolean d(k.o oVar) {
        Toolbar toolbar = this.f3219c;
        toolbar.c();
        ViewParent parent = toolbar.h.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.h);
            }
            toolbar.addView(toolbar.h);
        }
        View actionView = oVar.getActionView();
        toolbar.i = actionView;
        this.f3218b = oVar;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.i);
            }
            X0 x0H = Toolbar.h();
            x0H.f3220a = (toolbar.f1635n & R.styleable.AppCompatTheme_windowActionBarOverlay) | GravityCompat.START;
            x0H.f3221b = 2;
            toolbar.i.setLayoutParams(x0H);
            toolbar.addView(toolbar.i);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((X0) childAt.getLayoutParams()).f3221b != 2 && childAt != toolbar.f1625a) {
                toolbar.removeViewAt(childCount);
                toolbar.f1613E.add(childAt);
            }
        }
        toolbar.requestLayout();
        oVar.f3054C = true;
        oVar.f3065n.p(false);
        KeyEvent.Callback callback = toolbar.i;
        if (callback instanceof InterfaceC0323b) {
            ((k.q) ((InterfaceC0323b) callback)).f3081a.onActionViewExpanded();
        }
        toolbar.u();
        return true;
    }

    @Override // k.y
    public final boolean f(k.E e2) {
        return false;
    }

    @Override // k.y
    public final boolean h(k.o oVar) {
        Toolbar toolbar = this.f3219c;
        KeyEvent.Callback callback = toolbar.i;
        if (callback instanceof InterfaceC0323b) {
            ((k.q) ((InterfaceC0323b) callback)).f3081a.onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.i);
        toolbar.removeView(toolbar.h);
        toolbar.i = null;
        ArrayList arrayList = toolbar.f1613E;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.f3218b = null;
        toolbar.requestLayout();
        oVar.f3054C = false;
        oVar.f3065n.p(false);
        toolbar.u();
        return true;
    }

    @Override // k.y
    public final void i(Context context, k.m mVar) {
        k.o oVar;
        k.m mVar2 = this.f3217a;
        if (mVar2 != null && (oVar = this.f3218b) != null) {
            mVar2.d(oVar);
        }
        this.f3217a = mVar;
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
        if (this.f3218b != null) {
            k.m mVar = this.f3217a;
            if (mVar != null) {
                int size = mVar.f3032f.size();
                for (int i = 0; i < size; i++) {
                    if (this.f3217a.getItem(i) == this.f3218b) {
                        return;
                    }
                }
            }
            h(this.f3218b);
        }
    }

    @Override // k.y
    public final void m(Parcelable parcelable) {
    }
}
