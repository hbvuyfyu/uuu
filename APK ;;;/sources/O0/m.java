package O0;

import L.C0182l;
import L.S;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.FrameLayout;
import com.camera.com.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import k.InterfaceC0330A;
import k.y;
import w0.AbstractC0539a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class m extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0.b f759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f760c;
    public j.h d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public k f761e;

    public m(Context context, AttributeSet attributeSet) {
        super(Y0.a.a(context, attributeSet, R.attr.bottomNavigationStyle, R.style.Widget_Design_BottomNavigationView), attributeSet, R.attr.bottomNavigationStyle);
        h hVar = new h();
        hVar.f754b = false;
        this.f760c = hVar;
        Context context2 = getContext();
        C0182l c0182lH = M0.m.h(context2, attributeSet, AbstractC0539a.f4359w, R.attr.bottomNavigationStyle, R.style.Widget_Design_BottomNavigationView, 12, 10);
        d dVar = new d(context2, getClass(), getMaxItemCount());
        this.f758a = dVar;
        C0.b bVar = new C0.b(context2);
        this.f759b = bVar;
        hVar.f753a = bVar;
        hVar.f755c = 1;
        bVar.setPresenter(hVar);
        dVar.b(hVar, dVar.f3028a);
        getContext();
        hVar.f753a.f727E = dVar;
        TypedArray typedArray = (TypedArray) c0182lH.f544c;
        if (typedArray.hasValue(6)) {
            bVar.setIconTintList(c0182lH.g(6));
        } else {
            bVar.setIconTintList(bVar.b());
        }
        setItemIconSize(typedArray.getDimensionPixelSize(5, getResources().getDimensionPixelSize(R.dimen.mtrl_navigation_bar_item_default_icon_size)));
        if (typedArray.hasValue(12)) {
            setItemTextAppearanceInactive(typedArray.getResourceId(12, 0));
        }
        if (typedArray.hasValue(10)) {
            setItemTextAppearanceActive(typedArray.getResourceId(10, 0));
        }
        setItemTextAppearanceActiveBoldEnabled(typedArray.getBoolean(11, true));
        if (typedArray.hasValue(13)) {
            setItemTextColor(c0182lH.g(13));
        }
        Drawable background = getBackground();
        ColorStateList colorStateListY = Z0.i.y(background);
        if (background == null || colorStateListY != null) {
            T0.g gVar = new T0.g(T0.k.b(context2, attributeSet, R.attr.bottomNavigationStyle, R.style.Widget_Design_BottomNavigationView).a());
            if (colorStateListY != null) {
                gVar.j(colorStateListY);
            }
            gVar.h(context2);
            WeakHashMap weakHashMap = S.f493a;
            setBackground(gVar);
        }
        if (typedArray.hasValue(8)) {
            setItemPaddingTop(typedArray.getDimensionPixelSize(8, 0));
        }
        if (typedArray.hasValue(7)) {
            setItemPaddingBottom(typedArray.getDimensionPixelSize(7, 0));
        }
        if (typedArray.hasValue(0)) {
            setActiveIndicatorLabelPadding(typedArray.getDimensionPixelSize(0, 0));
        }
        if (typedArray.hasValue(2)) {
            setElevation(typedArray.getDimensionPixelSize(2, 0));
        }
        E.a.h(getBackground().mutate(), Z0.i.w(context2, c0182lH, 1));
        setLabelVisibilityMode(typedArray.getInteger(14, -1));
        int resourceId = typedArray.getResourceId(4, 0);
        if (resourceId != 0) {
            bVar.setItemBackgroundRes(resourceId);
        } else {
            setItemRippleColor(Z0.i.w(context2, c0182lH, 9));
        }
        int resourceId2 = typedArray.getResourceId(3, 0);
        if (resourceId2 != 0) {
            setItemActiveIndicatorEnabled(true);
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(resourceId2, AbstractC0539a.f4358v);
            setItemActiveIndicatorWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0));
            setItemActiveIndicatorHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0));
            setItemActiveIndicatorMarginHorizontal(typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0));
            setItemActiveIndicatorColor(Z0.i.x(context2, typedArrayObtainStyledAttributes, 2));
            setItemActiveIndicatorShapeAppearance(T0.k.a(context2, typedArrayObtainStyledAttributes.getResourceId(4, 0), 0, new T0.a(0)).a());
            typedArrayObtainStyledAttributes.recycle();
        }
        if (typedArray.hasValue(15)) {
            int resourceId3 = typedArray.getResourceId(15, 0);
            hVar.f754b = true;
            getMenuInflater().inflate(resourceId3, dVar);
            hVar.f754b = false;
            hVar.l(true);
        }
        c0182lH.u();
        addView(bVar);
        dVar.f3031e = new i((BottomNavigationView) this);
    }

    private MenuInflater getMenuInflater() {
        if (this.d == null) {
            this.d = new j.h(getContext());
        }
        return this.d;
    }

    public int getActiveIndicatorLabelPadding() {
        return this.f759b.getActiveIndicatorLabelPadding();
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.f759b.getItemActiveIndicatorColor();
    }

    public int getItemActiveIndicatorHeight() {
        return this.f759b.getItemActiveIndicatorHeight();
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.f759b.getItemActiveIndicatorMarginHorizontal();
    }

    public T0.k getItemActiveIndicatorShapeAppearance() {
        return this.f759b.getItemActiveIndicatorShapeAppearance();
    }

    public int getItemActiveIndicatorWidth() {
        return this.f759b.getItemActiveIndicatorWidth();
    }

    public Drawable getItemBackground() {
        return this.f759b.getItemBackground();
    }

    @Deprecated
    public int getItemBackgroundResource() {
        return this.f759b.getItemBackgroundRes();
    }

    public int getItemIconSize() {
        return this.f759b.getItemIconSize();
    }

    public ColorStateList getItemIconTintList() {
        return this.f759b.getIconTintList();
    }

    public int getItemPaddingBottom() {
        return this.f759b.getItemPaddingBottom();
    }

    public int getItemPaddingTop() {
        return this.f759b.getItemPaddingTop();
    }

    public ColorStateList getItemRippleColor() {
        return this.f759b.getItemRippleColor();
    }

    public int getItemTextAppearanceActive() {
        return this.f759b.getItemTextAppearanceActive();
    }

    public int getItemTextAppearanceInactive() {
        return this.f759b.getItemTextAppearanceInactive();
    }

    public ColorStateList getItemTextColor() {
        return this.f759b.getItemTextColor();
    }

    public int getLabelVisibilityMode() {
        return this.f759b.getLabelVisibilityMode();
    }

    public abstract int getMaxItemCount();

    public Menu getMenu() {
        return this.f758a;
    }

    public InterfaceC0330A getMenuView() {
        return this.f759b;
    }

    public h getPresenter() {
        return this.f760c;
    }

    public int getSelectedItemId() {
        return this.f759b.getSelectedItemId();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof T0.g) {
            Z0.i.h0(this, (T0.g) background);
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof l)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        l lVar = (l) parcelable;
        super.onRestoreInstanceState(lVar.f810a);
        Bundle bundle = lVar.f757c;
        d dVar = this.f758a;
        dVar.getClass();
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray != null) {
            CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = dVar.f3045u;
            if (copyOnWriteArrayList.isEmpty()) {
                return;
            }
            for (WeakReference weakReference : copyOnWriteArrayList) {
                y yVar = (y) weakReference.get();
                if (yVar == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    int iC = yVar.c();
                    if (iC > 0 && (parcelable2 = (Parcelable) sparseParcelableArray.get(iC)) != null) {
                        yVar.m(parcelable2);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableK;
        l lVar = new l(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        lVar.f757c = bundle;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.f758a.f3045u;
        if (copyOnWriteArrayList.isEmpty()) {
            return lVar;
        }
        SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            y yVar = (y) weakReference.get();
            if (yVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                int iC = yVar.c();
                if (iC > 0 && (parcelableK = yVar.k()) != null) {
                    sparseArray.put(iC, parcelableK);
                }
            }
        }
        bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
        return lVar;
    }

    public void setActiveIndicatorLabelPadding(int i) {
        this.f759b.setActiveIndicatorLabelPadding(i);
    }

    @Override // android.view.View
    public void setElevation(float f2) {
        super.setElevation(f2);
        Drawable background = getBackground();
        if (background instanceof T0.g) {
            ((T0.g) background).i(f2);
        }
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.f759b.setItemActiveIndicatorColor(colorStateList);
    }

    public void setItemActiveIndicatorEnabled(boolean z2) {
        this.f759b.setItemActiveIndicatorEnabled(z2);
    }

    public void setItemActiveIndicatorHeight(int i) {
        this.f759b.setItemActiveIndicatorHeight(i);
    }

    public void setItemActiveIndicatorMarginHorizontal(int i) {
        this.f759b.setItemActiveIndicatorMarginHorizontal(i);
    }

    public void setItemActiveIndicatorShapeAppearance(T0.k kVar) {
        this.f759b.setItemActiveIndicatorShapeAppearance(kVar);
    }

    public void setItemActiveIndicatorWidth(int i) {
        this.f759b.setItemActiveIndicatorWidth(i);
    }

    public void setItemBackground(Drawable drawable) {
        this.f759b.setItemBackground(drawable);
    }

    public void setItemBackgroundResource(int i) {
        this.f759b.setItemBackgroundRes(i);
    }

    public void setItemIconSize(int i) {
        this.f759b.setItemIconSize(i);
    }

    public void setItemIconSizeRes(int i) {
        setItemIconSize(getResources().getDimensionPixelSize(i));
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.f759b.setIconTintList(colorStateList);
    }

    public void setItemPaddingBottom(int i) {
        this.f759b.setItemPaddingBottom(i);
    }

    public void setItemPaddingTop(int i) {
        this.f759b.setItemPaddingTop(i);
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f759b.setItemRippleColor(colorStateList);
    }

    public void setItemTextAppearanceActive(int i) {
        this.f759b.setItemTextAppearanceActive(i);
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z2) {
        this.f759b.setItemTextAppearanceActiveBoldEnabled(z2);
    }

    public void setItemTextAppearanceInactive(int i) {
        this.f759b.setItemTextAppearanceInactive(i);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f759b.setItemTextColor(colorStateList);
    }

    public void setLabelVisibilityMode(int i) {
        C0.b bVar = this.f759b;
        if (bVar.getLabelVisibilityMode() != i) {
            bVar.setLabelVisibilityMode(i);
            this.f760c.l(false);
        }
    }

    public void setOnItemReselectedListener(j jVar) {
    }

    public void setOnItemSelectedListener(k kVar) {
        this.f761e = kVar;
    }

    public void setSelectedItemId(int i) {
        d dVar = this.f758a;
        MenuItem menuItemFindItem = dVar.findItem(i);
        if (menuItemFindItem == null || dVar.q(menuItemFindItem, this.f760c, 0)) {
            return;
        }
        menuItemFindItem.setChecked(true);
    }
}
