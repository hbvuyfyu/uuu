package l;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import com.camera.com.R;
import java.util.ArrayList;
import k.InterfaceC0330A;

/* JADX INFO: renamed from: l.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0409l implements k.y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f3278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k.m f3279c;
    public final LayoutInflater d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public k.x f3280e;
    public InterfaceC0330A h;
    public int i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C0405j f3283j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Drawable f3284k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3285l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f3286m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f3287n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f3288o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3289p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f3290q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3291r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public C0399g f3293t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public C0399g f3294u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public RunnableC0403i f3295v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public C0401h f3296w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f3298y;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3281f = R.layout.abc_action_menu_layout;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f3282g = R.layout.abc_action_menu_item_layout;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final SparseBooleanArray f3292s = new SparseBooleanArray();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final A0.c f3297x = new A0.c(23, this);

    public C0409l(Context context) {
        this.f3277a = context;
        this.d = LayoutInflater.from(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View a(k.o oVar, View view, ViewGroup viewGroup) {
        View actionView = oVar.getActionView();
        if (actionView == null || oVar.e()) {
            k.z zVar = view instanceof k.z ? (k.z) view : (k.z) this.d.inflate(this.f3282g, viewGroup, false);
            zVar.a(oVar);
            ActionMenuItemView actionMenuItemView = (ActionMenuItemView) zVar;
            actionMenuItemView.setItemInvoker((ActionMenuView) this.h);
            if (this.f3296w == null) {
                this.f3296w = new C0401h(this);
            }
            actionMenuItemView.setPopupCallback(this.f3296w);
            actionView = (View) zVar;
        }
        actionView.setVisibility(oVar.f3054C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof C0413n)) {
            actionView.setLayoutParams(ActionMenuView.k(layoutParams));
        }
        return actionView;
    }

    @Override // k.y
    public final void b(k.m mVar, boolean z2) {
        e();
        C0399g c0399g = this.f3294u;
        if (c0399g != null && c0399g.b()) {
            c0399g.i.dismiss();
        }
        k.x xVar = this.f3280e;
        if (xVar != null) {
            xVar.b(mVar, z2);
        }
    }

    @Override // k.y
    public final int c() {
        return this.i;
    }

    @Override // k.y
    public final boolean d(k.o oVar) {
        return false;
    }

    public final boolean e() {
        Object obj;
        RunnableC0403i runnableC0403i = this.f3295v;
        if (runnableC0403i != null && (obj = this.h) != null) {
            ((View) obj).removeCallbacks(runnableC0403i);
            this.f3295v = null;
            return true;
        }
        C0399g c0399g = this.f3293t;
        if (c0399g == null) {
            return false;
        }
        if (c0399g.b()) {
            c0399g.i.dismiss();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // k.y
    public final boolean f(k.E e2) {
        boolean z2;
        if (e2.hasVisibleItems()) {
            k.E e3 = e2;
            while (true) {
                k.m mVar = e3.f2969z;
                if (mVar == this.f3279c) {
                    break;
                }
                e3 = (k.E) mVar;
            }
            ViewGroup viewGroup = (ViewGroup) this.h;
            View view = null;
            view = null;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = viewGroup.getChildAt(i);
                    if ((childAt instanceof k.z) && ((k.z) childAt).getItemData() == e3.f2968A) {
                        view = childAt;
                        break;
                    }
                    i++;
                }
            }
            if (view != null) {
                this.f3298y = e2.f2968A.f3055a;
                int size = e2.f3032f.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        z2 = false;
                        break;
                    }
                    MenuItem item = e2.getItem(i2);
                    if (item.isVisible() && item.getIcon() != null) {
                        z2 = true;
                        break;
                    }
                    i2++;
                }
                C0399g c0399g = new C0399g(this, this.f3278b, e2, view);
                this.f3294u = c0399g;
                c0399g.f3094g = z2;
                k.u uVar = c0399g.i;
                if (uVar != null) {
                    uVar.q(z2);
                }
                C0399g c0399g2 = this.f3294u;
                if (!c0399g2.b()) {
                    if (c0399g2.f3092e == null) {
                        throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
                    }
                    c0399g2.d(0, 0, false, false);
                }
                k.x xVar = this.f3280e;
                if (xVar != null) {
                    xVar.g(e2);
                }
                return true;
            }
        }
        return false;
    }

    @Override // k.y
    public final void g(k.x xVar) {
        throw null;
    }

    @Override // k.y
    public final boolean h(k.o oVar) {
        return false;
    }

    @Override // k.y
    public final void i(Context context, k.m mVar) {
        this.f3278b = context;
        LayoutInflater.from(context);
        this.f3279c = mVar;
        Resources resources = context.getResources();
        if (!this.f3287n) {
            this.f3286m = true;
        }
        int i = 2;
        this.f3288o = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i2 = configuration.screenWidthDp;
        int i3 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
            i = 5;
        } else if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
            i = 4;
        } else if (i2 >= 360) {
            i = 3;
        }
        this.f3290q = i;
        int measuredWidth = this.f3288o;
        if (this.f3286m) {
            if (this.f3283j == null) {
                C0405j c0405j = new C0405j(this, this.f3277a);
                this.f3283j = c0405j;
                if (this.f3285l) {
                    c0405j.setImageDrawable(this.f3284k);
                    this.f3284k = null;
                    this.f3285l = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f3283j.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f3283j.getMeasuredWidth();
        } else {
            this.f3283j = null;
        }
        this.f3289p = measuredWidth;
        float f2 = resources.getDisplayMetrics().density;
    }

    @Override // k.y
    public final boolean j() {
        int size;
        ArrayList arrayListL;
        int i;
        boolean z2;
        C0409l c0409l = this;
        k.m mVar = c0409l.f3279c;
        if (mVar != null) {
            arrayListL = mVar.l();
            size = arrayListL.size();
        } else {
            size = 0;
            arrayListL = null;
        }
        int i2 = c0409l.f3290q;
        int i3 = c0409l.f3289p;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) c0409l.h;
        int i4 = 0;
        boolean z3 = false;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            i = 2;
            z2 = true;
            if (i4 >= size) {
                break;
            }
            k.o oVar = (k.o) arrayListL.get(i4);
            int i7 = oVar.f3076y;
            if ((i7 & 2) == 2) {
                i5++;
            } else if ((i7 & 1) == 1) {
                i6++;
            } else {
                z3 = true;
            }
            if (c0409l.f3291r && oVar.f3054C) {
                i2 = 0;
            }
            i4++;
        }
        if (c0409l.f3286m && (z3 || i6 + i5 > i2)) {
            i2--;
        }
        int i8 = i2 - i5;
        SparseBooleanArray sparseBooleanArray = c0409l.f3292s;
        sparseBooleanArray.clear();
        int i9 = 0;
        int i10 = 0;
        while (i9 < size) {
            k.o oVar2 = (k.o) arrayListL.get(i9);
            int i11 = oVar2.f3076y;
            boolean z4 = (i11 & 2) == i ? z2 : false;
            int i12 = oVar2.f3056b;
            if (z4) {
                View viewA = c0409l.a(oVar2, null, viewGroup);
                viewA.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewA.getMeasuredWidth();
                i3 -= measuredWidth;
                if (i10 == 0) {
                    i10 = measuredWidth;
                }
                if (i12 != 0) {
                    sparseBooleanArray.put(i12, z2);
                }
                oVar2.g(z2);
            } else if ((i11 & 1) == z2) {
                boolean z5 = sparseBooleanArray.get(i12);
                boolean z6 = ((i8 > 0 || z5) && i3 > 0) ? z2 : false;
                if (z6) {
                    View viewA2 = c0409l.a(oVar2, null, viewGroup);
                    viewA2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    int measuredWidth2 = viewA2.getMeasuredWidth();
                    i3 -= measuredWidth2;
                    if (i10 == 0) {
                        i10 = measuredWidth2;
                    }
                    z6 &= i3 + i10 > 0;
                }
                if (z6 && i12 != 0) {
                    sparseBooleanArray.put(i12, true);
                } else if (z5) {
                    sparseBooleanArray.put(i12, false);
                    for (int i13 = 0; i13 < i9; i13++) {
                        k.o oVar3 = (k.o) arrayListL.get(i13);
                        if (oVar3.f3056b == i12) {
                            if ((oVar3.f3075x & 32) == 32) {
                                i8++;
                            }
                            oVar3.g(false);
                        }
                    }
                }
                if (z6) {
                    i8--;
                }
                oVar2.g(z6);
            } else {
                oVar2.g(false);
                i9++;
                i = 2;
                c0409l = this;
                z2 = true;
            }
            i9++;
            i = 2;
            c0409l = this;
            z2 = true;
        }
        return z2;
    }

    @Override // k.y
    public final Parcelable k() {
        C0407k c0407k = new C0407k();
        c0407k.f3274a = this.f3298y;
        return c0407k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // k.y
    public final void l(boolean z2) {
        int i;
        ViewGroup viewGroup = (ViewGroup) this.h;
        ArrayList arrayList = null;
        boolean z3 = false;
        if (viewGroup != null) {
            k.m mVar = this.f3279c;
            if (mVar != null) {
                mVar.i();
                ArrayList arrayListL = this.f3279c.l();
                int size = arrayListL.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    k.o oVar = (k.o) arrayListL.get(i2);
                    if ((oVar.f3075x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i);
                        k.o itemData = childAt instanceof k.z ? ((k.z) childAt).getItemData() : null;
                        View viewA = a(oVar, childAt, viewGroup);
                        if (oVar != itemData) {
                            viewA.setPressed(false);
                            viewA.jumpDrawablesToCurrentState();
                        }
                        if (viewA != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) viewA.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(viewA);
                            }
                            ((ViewGroup) this.h).addView(viewA, i);
                        }
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            while (i < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i) == this.f3283j) {
                    i++;
                } else {
                    viewGroup.removeViewAt(i);
                }
            }
        }
        ((View) this.h).requestLayout();
        k.m mVar2 = this.f3279c;
        if (mVar2 != null) {
            mVar2.i();
            ArrayList arrayList2 = mVar2.i;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                k.p pVar = ((k.o) arrayList2.get(i3)).f3052A;
            }
        }
        k.m mVar3 = this.f3279c;
        if (mVar3 != null) {
            mVar3.i();
            arrayList = mVar3.f3034j;
        }
        if (this.f3286m && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z3 = !((k.o) arrayList.get(0)).f3054C;
            } else if (size3 > 0) {
                z3 = true;
            }
        }
        if (z3) {
            if (this.f3283j == null) {
                this.f3283j = new C0405j(this, this.f3277a);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.f3283j.getParent();
            if (viewGroup3 != this.h) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.f3283j);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.h;
                C0405j c0405j = this.f3283j;
                actionMenuView.getClass();
                C0413n c0413nJ = ActionMenuView.j();
                c0413nJ.f3302a = true;
                actionMenuView.addView(c0405j, c0413nJ);
            }
        } else {
            C0405j c0405j2 = this.f3283j;
            if (c0405j2 != null) {
                Object parent = c0405j2.getParent();
                Object obj = this.h;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f3283j);
                }
            }
        }
        ((ActionMenuView) this.h).setOverflowReserved(this.f3286m);
    }

    @Override // k.y
    public final void m(Parcelable parcelable) {
        int i;
        MenuItem menuItemFindItem;
        if ((parcelable instanceof C0407k) && (i = ((C0407k) parcelable).f3274a) > 0 && (menuItemFindItem = this.f3279c.findItem(i)) != null) {
            f((k.E) menuItemFindItem.getSubMenu());
        }
    }

    public final boolean n() {
        C0399g c0399g = this.f3293t;
        return c0399g != null && c0399g.b();
    }

    public final boolean o() {
        k.m mVar;
        if (!this.f3286m || n() || (mVar = this.f3279c) == null || this.h == null || this.f3295v != null) {
            return false;
        }
        mVar.i();
        if (mVar.f3034j.isEmpty()) {
            return false;
        }
        RunnableC0403i runnableC0403i = new RunnableC0403i(this, new C0399g(this, this.f3278b, this.f3279c, this.f3283j));
        this.f3295v = runnableC0403i;
        ((View) this.h).post(runnableC0403i);
        return true;
    }
}
