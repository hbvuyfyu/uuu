package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import f.AbstractC0283a;
import k.AbstractC0335c;
import k.C0334b;
import k.l;
import k.m;
import k.o;
import k.z;
import l.C0390b0;
import l.InterfaceC0411m;
import l.c1;

/* JADX INFO: loaded from: classes2.dex */
public class ActionMenuItemView extends C0390b0 implements z, View.OnClickListener, InterfaceC0411m {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public o f1509g;
    public CharSequence h;
    public Drawable i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public l f1510j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C0334b f1511k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AbstractC0335c f1512l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1513m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f1514n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f1515o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1516p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f1517q;

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        this.f1513m = h();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0283a.f2427c, 0, 0);
        this.f1515o = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f1517q = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f1516p = -1;
        setSaveEnabled(false);
    }

    @Override // k.z
    public final void a(o oVar) {
        this.f1509g = oVar;
        setIcon(oVar.getIcon());
        setTitle(oVar.getTitleCondensed());
        setId(oVar.f3055a);
        setVisibility(oVar.isVisible() ? 0 : 8);
        setEnabled(oVar.isEnabled());
        if (oVar.hasSubMenu() && this.f1511k == null) {
            this.f1511k = new C0334b(this);
        }
    }

    @Override // l.InterfaceC0411m
    public final boolean b() {
        return !TextUtils.isEmpty(getText()) && this.f1509g.getIcon() == null;
    }

    @Override // l.InterfaceC0411m
    public final boolean c() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // k.z
    public o getItemData() {
        return this.f1509g;
    }

    public final boolean h() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        int i2 = configuration.screenHeightDp;
        if (i < 480) {
            return (i >= 640 && i2 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    public final void i() {
        boolean z2 = true;
        boolean z3 = !TextUtils.isEmpty(this.h);
        if (this.i != null && ((this.f1509g.f3076y & 4) != 4 || (!this.f1513m && !this.f1514n))) {
            z2 = false;
        }
        boolean z4 = z3 & z2;
        setText(z4 ? this.h : null);
        CharSequence charSequence = this.f1509g.f3068q;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(z4 ? null : this.f1509g.f3058e);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.f1509g.f3069r;
        if (TextUtils.isEmpty(charSequence2)) {
            c1.a(this, z4 ? null : this.f1509g.f3058e);
        } else {
            c1.a(this, charSequence2);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        l lVar = this.f1510j;
        if (lVar != null) {
            lVar.b(this.f1509g);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f1513m = h();
        i();
    }

    @Override // l.C0390b0, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        boolean zIsEmpty = TextUtils.isEmpty(getText());
        if (!zIsEmpty && (i3 = this.f1516p) >= 0) {
            super.setPadding(i3, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int measuredWidth = getMeasuredWidth();
        int i4 = this.f1515o;
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, i4) : i4;
        if (mode != 1073741824 && i4 > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i2);
        }
        if (!zIsEmpty || this.i == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.i.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C0334b c0334b;
        if (this.f1509g.hasSubMenu() && (c0334b = this.f1511k) != null && c0334b.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z2) {
    }

    public void setChecked(boolean z2) {
    }

    public void setExpandedFormat(boolean z2) {
        if (this.f1514n != z2) {
            this.f1514n = z2;
            o oVar = this.f1509g;
            if (oVar != null) {
                m mVar = oVar.f3065n;
                mVar.f3035k = true;
                mVar.p(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.i = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i = this.f1517q;
            if (intrinsicWidth > i) {
                intrinsicHeight = (int) (intrinsicHeight * (i / intrinsicWidth));
                intrinsicWidth = i;
            }
            if (intrinsicHeight > i) {
                intrinsicWidth = (int) (intrinsicWidth * (i / intrinsicHeight));
            } else {
                i = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i);
        }
        setCompoundDrawables(drawable, null, null, null);
        i();
    }

    public void setItemInvoker(l lVar) {
        this.f1510j = lVar;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.f1516p = i;
        super.setPadding(i, i2, i3, i4);
    }

    public void setPopupCallback(AbstractC0335c abstractC0335c) {
        this.f1512l = abstractC0335c;
    }

    public void setTitle(CharSequence charSequence) {
        this.h = charSequence;
        i();
    }
}
