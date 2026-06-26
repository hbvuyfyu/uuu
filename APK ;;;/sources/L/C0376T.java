package l;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import k.ViewTreeObserverOnGlobalLayoutListenerC0336d;

/* JADX INFO: renamed from: l.T, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0376T extends Spinner {
    public static final int[] i = {R.attr.spinnerMode};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i0.l f3205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f3206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0359K f3207c;
    public SpinnerAdapter d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3208e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final InterfaceC0374S f3209f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3210g;
    public final Rect h;

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C0376T(android.content.Context r13, android.util.AttributeSet r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l.C0376T.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public final int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i2 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i2) {
                view = null;
                i2 = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        Rect rect = this.h;
        drawable.getPadding(rect);
        return rect.left + rect.right + iMax2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        i0.l lVar = this.f3205a;
        if (lVar != null) {
            lVar.a();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        InterfaceC0374S interfaceC0374S = this.f3209f;
        return interfaceC0374S != null ? interfaceC0374S.d() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        InterfaceC0374S interfaceC0374S = this.f3209f;
        return interfaceC0374S != null ? interfaceC0374S.i() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f3209f != null ? this.f3210g : super.getDropDownWidth();
    }

    public final InterfaceC0374S getInternalPopup() {
        return this.f3209f;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        InterfaceC0374S interfaceC0374S = this.f3209f;
        return interfaceC0374S != null ? interfaceC0374S.l() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f3206b;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        InterfaceC0374S interfaceC0374S = this.f3209f;
        return interfaceC0374S != null ? interfaceC0374S.b() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        i0.l lVar = this.f3205a;
        if (lVar != null) {
            return lVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        i0.l lVar = this.f3205a;
        if (lVar != null) {
            return lVar.c();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC0374S interfaceC0374S = this.f3209f;
        if (interfaceC0374S == null || !interfaceC0374S.a()) {
            return;
        }
        interfaceC0374S.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (this.f3209f == null || View.MeasureSpec.getMode(i2) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i2)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        C0371Q c0371q = (C0371Q) parcelable;
        super.onRestoreInstanceState(c0371q.getSuperState());
        if (!c0371q.f3200a || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC0336d(2, this));
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final Parcelable onSaveInstanceState() {
        C0371Q c0371q = new C0371Q(super.onSaveInstanceState());
        InterfaceC0374S interfaceC0374S = this.f3209f;
        c0371q.f3200a = interfaceC0374S != null && interfaceC0374S.a();
        return c0371q;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C0359K c0359k = this.f3207c;
        if (c0359k == null || !c0359k.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean performClick() {
        InterfaceC0374S interfaceC0374S = this.f3209f;
        if (interfaceC0374S == null) {
            return super.performClick();
        }
        if (interfaceC0374S.a()) {
            return true;
        }
        this.f3209f.g(getTextDirection(), getTextAlignment());
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        i0.l lVar = this.f3205a;
        if (lVar != null) {
            lVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i2) {
        super.setBackgroundResource(i2);
        i0.l lVar = this.f3205a;
        if (lVar != null) {
            lVar.f(i2);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i2) {
        InterfaceC0374S interfaceC0374S = this.f3209f;
        if (interfaceC0374S == null) {
            super.setDropDownHorizontalOffset(i2);
        } else {
            interfaceC0374S.n(i2);
            interfaceC0374S.c(i2);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i2) {
        InterfaceC0374S interfaceC0374S = this.f3209f;
        if (interfaceC0374S != null) {
            interfaceC0374S.k(i2);
        } else {
            super.setDropDownVerticalOffset(i2);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i2) {
        if (this.f3209f != null) {
            this.f3210g = i2;
        } else {
            super.setDropDownWidth(i2);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        InterfaceC0374S interfaceC0374S = this.f3209f;
        if (interfaceC0374S != null) {
            interfaceC0374S.j(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i2) {
        setPopupBackgroundDrawable(U.t.u(getPopupContext(), i2));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        InterfaceC0374S interfaceC0374S = this.f3209f;
        if (interfaceC0374S != null) {
            interfaceC0374S.h(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        i0.l lVar = this.f3205a;
        if (lVar != null) {
            lVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        i0.l lVar = this.f3205a;
        if (lVar != null) {
            lVar.i(mode);
        }
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f3208e) {
            this.d = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        InterfaceC0374S interfaceC0374S = this.f3209f;
        if (interfaceC0374S != null) {
            Context context = this.f3206b;
            if (context == null) {
                context = getContext();
            }
            Resources.Theme theme = context.getTheme();
            C0365N c0365n = new C0365N();
            c0365n.f3185a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                c0365n.f3186b = (ListAdapter) spinnerAdapter;
            }
            if (theme != null && (spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                AbstractC0361L.a((ThemedSpinnerAdapter) spinnerAdapter, theme);
            }
            interfaceC0374S.m(c0365n);
        }
    }
}
