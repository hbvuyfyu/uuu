package O0;

import L.S;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.HashSet;
import java.util.WeakHashMap;
import k.InterfaceC0330A;
import k.o;
import s0.C0488a;
import x0.AbstractC0541a;
import z0.C0551a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f extends ViewGroup implements InterfaceC0330A {

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final int[] f722F = {R.attr.state_checked};
    public static final int[] G = {-16842910};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public T0.k f723A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f724B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public ColorStateList f725C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public h f726D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public k.m f727E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0488a f728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final K.c f730c;
    public final SparseArray d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f731e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c[] f732f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f733g;
    public int h;
    public ColorStateList i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f734j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f735k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ColorStateList f736l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f737m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f738n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f739o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Drawable f740p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ColorStateList f741q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f742r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final SparseArray f743s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f744t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f745u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f746v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f747w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f748x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f749y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f750z;

    public f(Context context) {
        super(context);
        this.f730c = new K.c(5);
        this.d = new SparseArray(5);
        int i = 0;
        this.f733g = 0;
        this.h = 0;
        this.f743s = new SparseArray(5);
        this.f744t = -1;
        this.f745u = -1;
        this.f746v = -1;
        this.f724B = false;
        this.f736l = b();
        if (isInEditMode()) {
            this.f728a = null;
        } else {
            C0488a c0488a = new C0488a();
            this.f728a = c0488a;
            c0488a.L(0);
            c0488a.A(Z0.i.b0(getContext(), com.camera.com.R.attr.motionDurationMedium4, getResources().getInteger(com.camera.com.R.integer.material_motion_duration_long_1)));
            c0488a.C(Z0.i.c0(getContext(), com.camera.com.R.attr.motionEasingStandard, AbstractC0541a.f4380b));
            c0488a.I(new M0.k());
        }
        this.f729b = new e(i, (C0.b) this);
        WeakHashMap weakHashMap = S.f493a;
        setImportantForAccessibility(1);
    }

    private c getNewItem() {
        c cVar = (c) this.f730c.a();
        return cVar == null ? new C0.a(getContext()) : cVar;
    }

    private void setBadgeIfNeeded(c cVar) {
        C0551a c0551a;
        int id = cVar.getId();
        if (id == -1 || (c0551a = (C0551a) this.f743s.get(id)) == null) {
            return;
        }
        cVar.setBadge(c0551a);
    }

    public final void a() {
        removeAllViews();
        c[] cVarArr = this.f732f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                if (cVar != null) {
                    this.f730c.c(cVar);
                    cVar.i(cVar.f705n);
                    cVar.f711t = null;
                    cVar.f717z = 0.0f;
                    cVar.f695a = false;
                }
            }
        }
        if (this.f727E.f3032f.size() == 0) {
            this.f733g = 0;
            this.h = 0;
            this.f732f = null;
            return;
        }
        HashSet hashSet = new HashSet();
        for (int i = 0; i < this.f727E.f3032f.size(); i++) {
            hashSet.add(Integer.valueOf(this.f727E.getItem(i).getItemId()));
        }
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.f743s;
            if (i2 >= sparseArray.size()) {
                break;
            }
            int iKeyAt = sparseArray.keyAt(i2);
            if (!hashSet.contains(Integer.valueOf(iKeyAt))) {
                sparseArray.delete(iKeyAt);
            }
            i2++;
        }
        this.f732f = new c[this.f727E.f3032f.size()];
        int i3 = this.f731e;
        boolean z2 = i3 != -1 ? i3 == 0 : this.f727E.l().size() > 3;
        for (int i4 = 0; i4 < this.f727E.f3032f.size(); i4++) {
            this.f726D.f754b = true;
            this.f727E.getItem(i4).setCheckable(true);
            this.f726D.f754b = false;
            c newItem = getNewItem();
            this.f732f[i4] = newItem;
            newItem.setIconTintList(this.i);
            newItem.setIconSize(this.f734j);
            newItem.setTextColor(this.f736l);
            newItem.setTextAppearanceInactive(this.f737m);
            newItem.setTextAppearanceActive(this.f738n);
            newItem.setTextAppearanceActiveBoldEnabled(this.f739o);
            newItem.setTextColor(this.f735k);
            int i5 = this.f744t;
            if (i5 != -1) {
                newItem.setItemPaddingTop(i5);
            }
            int i6 = this.f745u;
            if (i6 != -1) {
                newItem.setItemPaddingBottom(i6);
            }
            int i7 = this.f746v;
            if (i7 != -1) {
                newItem.setActiveIndicatorLabelPadding(i7);
            }
            newItem.setActiveIndicatorWidth(this.f748x);
            newItem.setActiveIndicatorHeight(this.f749y);
            newItem.setActiveIndicatorMarginHorizontal(this.f750z);
            newItem.setActiveIndicatorDrawable(d());
            newItem.setActiveIndicatorResizeable(this.f724B);
            newItem.setActiveIndicatorEnabled(this.f747w);
            Drawable drawable = this.f740p;
            if (drawable != null) {
                newItem.setItemBackground(drawable);
            } else {
                newItem.setItemBackground(this.f742r);
            }
            newItem.setItemRippleColor(this.f741q);
            newItem.setShifting(z2);
            newItem.setLabelVisibilityMode(this.f731e);
            o oVar = (o) this.f727E.getItem(i4);
            newItem.a(oVar);
            newItem.setItemPosition(i4);
            SparseArray sparseArray2 = this.d;
            int i8 = oVar.f3055a;
            newItem.setOnTouchListener((View.OnTouchListener) sparseArray2.get(i8));
            newItem.setOnClickListener(this.f729b);
            int i9 = this.f733g;
            if (i9 != 0 && i8 == i9) {
                this.h = i4;
            }
            setBadgeIfNeeded(newItem);
            addView(newItem);
        }
        int iMin = Math.min(this.f727E.f3032f.size() - 1, this.h);
        this.h = iMin;
        this.f727E.getItem(iMin).setChecked(true);
    }

    public final ColorStateList b() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(R.attr.textColorSecondary, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateListV = Z0.i.v(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(com.camera.com.R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i = typedValue.data;
        int defaultColor = colorStateListV.getDefaultColor();
        int[] iArr = G;
        return new ColorStateList(new int[][]{iArr, f722F, ViewGroup.EMPTY_STATE_SET}, new int[]{colorStateListV.getColorForState(iArr, defaultColor), i, defaultColor});
    }

    @Override // k.InterfaceC0330A
    public final void c(k.m mVar) {
        this.f727E = mVar;
    }

    public final T0.g d() {
        if (this.f723A == null || this.f725C == null) {
            return null;
        }
        T0.g gVar = new T0.g(this.f723A);
        gVar.j(this.f725C);
        return gVar;
    }

    public int getActiveIndicatorLabelPadding() {
        return this.f746v;
    }

    public SparseArray<C0551a> getBadgeDrawables() {
        return this.f743s;
    }

    public ColorStateList getIconTintList() {
        return this.i;
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.f725C;
    }

    public boolean getItemActiveIndicatorEnabled() {
        return this.f747w;
    }

    public int getItemActiveIndicatorHeight() {
        return this.f749y;
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.f750z;
    }

    public T0.k getItemActiveIndicatorShapeAppearance() {
        return this.f723A;
    }

    public int getItemActiveIndicatorWidth() {
        return this.f748x;
    }

    public Drawable getItemBackground() {
        c[] cVarArr = this.f732f;
        return (cVarArr == null || cVarArr.length <= 0) ? this.f740p : cVarArr[0].getBackground();
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.f742r;
    }

    public int getItemIconSize() {
        return this.f734j;
    }

    public int getItemPaddingBottom() {
        return this.f745u;
    }

    public int getItemPaddingTop() {
        return this.f744t;
    }

    public ColorStateList getItemRippleColor() {
        return this.f741q;
    }

    public int getItemTextAppearanceActive() {
        return this.f738n;
    }

    public int getItemTextAppearanceInactive() {
        return this.f737m;
    }

    public ColorStateList getItemTextColor() {
        return this.f735k;
    }

    public int getLabelVisibilityMode() {
        return this.f731e;
    }

    public k.m getMenu() {
        return this.f727E;
    }

    public int getSelectedItemId() {
        return this.f733g;
    }

    public int getSelectedItemPosition() {
        return this.h;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(1, this.f727E.l().size(), false, 1));
    }

    public void setActiveIndicatorLabelPadding(int i) {
        this.f746v = i;
        c[] cVarArr = this.f732f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                cVar.setActiveIndicatorLabelPadding(i);
            }
        }
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.i = colorStateList;
        c[] cVarArr = this.f732f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                cVar.setIconTintList(colorStateList);
            }
        }
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.f725C = colorStateList;
        c[] cVarArr = this.f732f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                cVar.setActiveIndicatorDrawable(d());
            }
        }
    }

    public void setItemActiveIndicatorEnabled(boolean z2) {
        this.f747w = z2;
        c[] cVarArr = this.f732f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                cVar.setActiveIndicatorEnabled(z2);
            }
        }
    }

    public void setItemActiveIndicatorHeight(int i) {
        this.f749y = i;
        c[] cVarArr = this.f732f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                cVar.setActiveIndicatorHeight(i);
            }
        }
    }

    public void setItemActiveIndicatorMarginHorizontal(int i) {
        this.f750z = i;
        c[] cVarArr = this.f732f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                cVar.setActiveIndicatorMarginHorizontal(i);
            }
        }
    }

    public void setItemActiveIndicatorResizeable(boolean z2) {
        this.f724B = z2;
        c[] cVarArr = this.f732f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                cVar.setActiveIndicatorResizeable(z2);
            }
        }
    }

    public void setItemActiveIndicatorShapeAppearance(T0.k kVar) {
        this.f723A = kVar;
        c[] cVarArr = this.f732f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                cVar.setActiveIndicatorDrawable(d());
            }
        }
    }

    public void setItemActiveIndicatorWidth(int i) {
        this.f748x = i;
        c[] cVarArr = this.f732f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                cVar.setActiveIndicatorWidth(i);
            }
        }
    }

    public void setItemBackground(Drawable drawable) {
        this.f740p = drawable;
        c[] cVarArr = this.f732f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                cVar.setItemBackground(drawable);
            }
        }
    }

    public void setItemBackgroundRes(int i) {
        this.f742r = i;
        c[] cVarArr = this.f732f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                cVar.setItemBackground(i);
            }
        }
    }

    public void setItemIconSize(int i) {
        this.f734j = i;
        c[] cVarArr = this.f732f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                cVar.setIconSize(i);
            }
        }
    }

    public void setItemPaddingBottom(int i) {
        this.f745u = i;
        c[] cVarArr = this.f732f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                cVar.setItemPaddingBottom(i);
            }
        }
    }

    public void setItemPaddingTop(int i) {
        this.f744t = i;
        c[] cVarArr = this.f732f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                cVar.setItemPaddingTop(i);
            }
        }
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f741q = colorStateList;
        c[] cVarArr = this.f732f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                cVar.setItemRippleColor(colorStateList);
            }
        }
    }

    public void setItemTextAppearanceActive(int i) {
        this.f738n = i;
        c[] cVarArr = this.f732f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                cVar.setTextAppearanceActive(i);
                ColorStateList colorStateList = this.f735k;
                if (colorStateList != null) {
                    cVar.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z2) {
        this.f739o = z2;
        c[] cVarArr = this.f732f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                cVar.setTextAppearanceActiveBoldEnabled(z2);
            }
        }
    }

    public void setItemTextAppearanceInactive(int i) {
        this.f737m = i;
        c[] cVarArr = this.f732f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                cVar.setTextAppearanceInactive(i);
                ColorStateList colorStateList = this.f735k;
                if (colorStateList != null) {
                    cVar.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f735k = colorStateList;
        c[] cVarArr = this.f732f;
        if (cVarArr != null) {
            for (c cVar : cVarArr) {
                cVar.setTextColor(colorStateList);
            }
        }
    }

    public void setLabelVisibilityMode(int i) {
        this.f731e = i;
    }

    public void setPresenter(h hVar) {
        this.f726D = hVar;
    }
}
