package l;

import L.C0182l;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;

/* JADX INFO: renamed from: l.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0417p extends AutoCompleteTextView {
    public static final int[] d = {R.attr.popupBackground};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i0.l f3309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0385Y f3310b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0347E f3311c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0417p(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.camera.com.R.attr.autoCompleteTextViewStyle);
        AbstractC0372Q0.a(context);
        AbstractC0370P0.a(this, getContext());
        C0182l c0182lS = C0182l.s(getContext(), attributeSet, d, com.camera.com.R.attr.autoCompleteTextViewStyle);
        if (((TypedArray) c0182lS.f544c).hasValue(0)) {
            setDropDownBackgroundDrawable(c0182lS.h(0));
        }
        c0182lS.u();
        i0.l lVar = new i0.l(this);
        this.f3309a = lVar;
        lVar.d(attributeSet, com.camera.com.R.attr.autoCompleteTextViewStyle);
        C0385Y c0385y = new C0385Y(this);
        this.f3310b = c0385y;
        c0385y.f(attributeSet, com.camera.com.R.attr.autoCompleteTextViewStyle);
        c0385y.b();
        C0347E c0347e = new C0347E(this);
        this.f3311c = c0347e;
        c0347e.e(attributeSet, com.camera.com.R.attr.autoCompleteTextViewStyle);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean zIsFocusable = super.isFocusable();
        boolean zIsClickable = super.isClickable();
        boolean zIsLongClickable = super.isLongClickable();
        int inputType = super.getInputType();
        KeyListener keyListenerD = c0347e.d(keyListener);
        if (keyListenerD == keyListener) {
            return;
        }
        super.setKeyListener(keyListenerD);
        super.setRawInputType(inputType);
        super.setFocusable(zIsFocusable);
        super.setClickable(zIsClickable);
        super.setLongClickable(zIsLongClickable);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        i0.l lVar = this.f3309a;
        if (lVar != null) {
            lVar.a();
        }
        C0385Y c0385y = this.f3310b;
        if (c0385y != null) {
            c0385y.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return super.getCustomSelectionActionModeCallback();
    }

    public ColorStateList getSupportBackgroundTintList() {
        i0.l lVar = this.f3309a;
        if (lVar != null) {
            return lVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        i0.l lVar = this.f3309a;
        if (lVar != null) {
            return lVar.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f3310b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f3310b.e();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        AbstractC0437z.q(editorInfo, inputConnectionOnCreateInputConnection, this);
        return this.f3311c.f(inputConnectionOnCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        i0.l lVar = this.f3309a;
        if (lVar != null) {
            lVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        i0.l lVar = this.f3309a;
        if (lVar != null) {
            lVar.f(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0385Y c0385y = this.f3310b;
        if (c0385y != null) {
            c0385y.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0385Y c0385y = this.f3310b;
        if (c0385y != null) {
            c0385y.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(U.t.u(getContext(), i));
    }

    public void setEmojiCompatEnabled(boolean z2) {
        this.f3311c.g(z2);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f3311c.d(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        i0.l lVar = this.f3309a;
        if (lVar != null) {
            lVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        i0.l lVar = this.f3309a;
        if (lVar != null) {
            lVar.i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C0385Y c0385y = this.f3310b;
        c0385y.i(colorStateList);
        c0385y.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C0385Y c0385y = this.f3310b;
        c0385y.j(mode);
        c0385y.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C0385Y c0385y = this.f3310b;
        if (c0385y != null) {
            c0385y.g(context, i);
        }
    }
}
