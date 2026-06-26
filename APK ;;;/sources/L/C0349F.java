package l;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import com.camera.com.R;

/* JADX INFO: renamed from: l.F, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0349F extends RadioButton implements R.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0425t f3154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i0.l f3155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0385Y f3156c;
    public C0435y d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0349F(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.radioButtonStyle);
        AbstractC0372Q0.a(context);
        AbstractC0370P0.a(this, getContext());
        C0425t c0425t = new C0425t(this);
        this.f3154a = c0425t;
        c0425t.c(attributeSet, R.attr.radioButtonStyle);
        i0.l lVar = new i0.l(this);
        this.f3155b = lVar;
        lVar.d(attributeSet, R.attr.radioButtonStyle);
        C0385Y c0385y = new C0385Y(this);
        this.f3156c = c0385y;
        c0385y.f(attributeSet, R.attr.radioButtonStyle);
        getEmojiTextViewHelper().a(attributeSet, R.attr.radioButtonStyle);
    }

    private C0435y getEmojiTextViewHelper() {
        if (this.d == null) {
            this.d = new C0435y(this);
        }
        return this.d;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        i0.l lVar = this.f3155b;
        if (lVar != null) {
            lVar.a();
        }
        C0385Y c0385y = this.f3156c;
        if (c0385y != null) {
            c0385y.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        i0.l lVar = this.f3155b;
        if (lVar != null) {
            return lVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        i0.l lVar = this.f3155b;
        if (lVar != null) {
            return lVar.c();
        }
        return null;
    }

    @Override // R.q
    public ColorStateList getSupportButtonTintList() {
        C0425t c0425t = this.f3154a;
        if (c0425t != null) {
            return c0425t.f3333a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        C0425t c0425t = this.f3154a;
        if (c0425t != null) {
            return c0425t.f3334b;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f3156c.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f3156c.e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z2) {
        super.setAllCaps(z2);
        getEmojiTextViewHelper().b(z2);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        i0.l lVar = this.f3155b;
        if (lVar != null) {
            lVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        i0.l lVar = this.f3155b;
        if (lVar != null) {
            lVar.f(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C0425t c0425t = this.f3154a;
        if (c0425t != null) {
            if (c0425t.f3336e) {
                c0425t.f3336e = false;
            } else {
                c0425t.f3336e = true;
                c0425t.a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0385Y c0385y = this.f3156c;
        if (c0385y != null) {
            c0385y.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0385Y c0385y = this.f3156c;
        if (c0385y != null) {
            c0385y.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z2) {
        getEmojiTextViewHelper().c(z2);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((U.t) getEmojiTextViewHelper().f3371b.f213b).w(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        i0.l lVar = this.f3155b;
        if (lVar != null) {
            lVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        i0.l lVar = this.f3155b;
        if (lVar != null) {
            lVar.i(mode);
        }
    }

    @Override // R.q
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        C0425t c0425t = this.f3154a;
        if (c0425t != null) {
            c0425t.f3333a = colorStateList;
            c0425t.f3335c = true;
            c0425t.a();
        }
    }

    @Override // R.q
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        C0425t c0425t = this.f3154a;
        if (c0425t != null) {
            c0425t.f3334b = mode;
            c0425t.d = true;
            c0425t.a();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C0385Y c0385y = this.f3156c;
        c0385y.i(colorStateList);
        c0385y.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C0385Y c0385y = this.f3156c;
        c0385y.j(mode);
        c0385y.b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(U.t.u(getContext(), i));
    }
}
