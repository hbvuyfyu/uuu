package l;

import L.C0182l;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import com.camera.com.R;
import f.AbstractC0283a;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: l.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0423s extends CheckedTextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0425t f3328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i0.l f3329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0385Y f3330c;
    public C0435y d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0423s(Context context, AttributeSet attributeSet) {
        int resourceId;
        int resourceId2;
        super(context, attributeSet, R.attr.checkedTextViewStyle);
        AbstractC0372Q0.a(context);
        AbstractC0370P0.a(this, getContext());
        C0385Y c0385y = new C0385Y(this);
        this.f3330c = c0385y;
        c0385y.f(attributeSet, R.attr.checkedTextViewStyle);
        c0385y.b();
        i0.l lVar = new i0.l(this);
        this.f3329b = lVar;
        lVar.d(attributeSet, R.attr.checkedTextViewStyle);
        this.f3328a = new C0425t(this);
        Context context2 = getContext();
        int[] iArr = AbstractC0283a.f2433l;
        C0182l c0182lS = C0182l.s(context2, attributeSet, iArr, R.attr.checkedTextViewStyle);
        TypedArray typedArray = (TypedArray) c0182lS.f544c;
        Context context3 = getContext();
        WeakHashMap weakHashMap = L.S.f493a;
        L.M.d(this, context3, iArr, attributeSet, (TypedArray) c0182lS.f544c, R.attr.checkedTextViewStyle, 0);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    setCheckMarkDrawable(U.t.u(getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (typedArray.hasValue(0)) {
                        setCheckMarkDrawable(U.t.u(getContext(), resourceId));
                    }
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                setCheckMarkDrawable(U.t.u(getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                setCheckMarkTintList(c0182lS.g(2));
            }
            if (typedArray.hasValue(3)) {
                setCheckMarkTintMode(AbstractC0408k0.b(typedArray.getInt(3, -1), null));
            }
            c0182lS.u();
            getEmojiTextViewHelper().a(attributeSet, R.attr.checkedTextViewStyle);
        } catch (Throwable th) {
            c0182lS.u();
            throw th;
        }
    }

    private C0435y getEmojiTextViewHelper() {
        if (this.d == null) {
            this.d = new C0435y(this);
        }
        return this.d;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0385Y c0385y = this.f3330c;
        if (c0385y != null) {
            c0385y.b();
        }
        i0.l lVar = this.f3329b;
        if (lVar != null) {
            lVar.a();
        }
        C0425t c0425t = this.f3328a;
        if (c0425t != null) {
            c0425t.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return super.getCustomSelectionActionModeCallback();
    }

    public ColorStateList getSupportBackgroundTintList() {
        i0.l lVar = this.f3329b;
        if (lVar != null) {
            return lVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        i0.l lVar = this.f3329b;
        if (lVar != null) {
            return lVar.c();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        C0425t c0425t = this.f3328a;
        if (c0425t != null) {
            return c0425t.f3333a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        C0425t c0425t = this.f3328a;
        if (c0425t != null) {
            return c0425t.f3334b;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f3330c.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f3330c.e();
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        AbstractC0437z.q(editorInfo, inputConnectionOnCreateInputConnection, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z2) {
        super.setAllCaps(z2);
        getEmojiTextViewHelper().b(z2);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        i0.l lVar = this.f3329b;
        if (lVar != null) {
            lVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        i0.l lVar = this.f3329b;
        if (lVar != null) {
            lVar.f(i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        C0425t c0425t = this.f3328a;
        if (c0425t != null) {
            if (c0425t.f3336e) {
                c0425t.f3336e = false;
            } else {
                c0425t.f3336e = true;
                c0425t.b();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0385Y c0385y = this.f3330c;
        if (c0385y != null) {
            c0385y.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0385Y c0385y = this.f3330c;
        if (c0385y != null) {
            c0385y.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    public void setEmojiCompatEnabled(boolean z2) {
        getEmojiTextViewHelper().c(z2);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        i0.l lVar = this.f3329b;
        if (lVar != null) {
            lVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        i0.l lVar = this.f3329b;
        if (lVar != null) {
            lVar.i(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        C0425t c0425t = this.f3328a;
        if (c0425t != null) {
            c0425t.f3333a = colorStateList;
            c0425t.f3335c = true;
            c0425t.b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        C0425t c0425t = this.f3328a;
        if (c0425t != null) {
            c0425t.f3334b = mode;
            c0425t.d = true;
            c0425t.b();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C0385Y c0385y = this.f3330c;
        c0385y.i(colorStateList);
        c0385y.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C0385Y c0385y = this.f3330c;
        c0385y.j(mode);
        c0385y.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C0385Y c0385y = this.f3330c;
        if (c0385y != null) {
            c0385y.g(context, i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(U.t.u(getContext(), i));
    }
}
