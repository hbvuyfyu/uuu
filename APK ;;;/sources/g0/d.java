package G0;

import C.k;
import C.r;
import L.C0182l;
import M0.m;
import U.t;
import Z0.i;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import com.camera.com.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import l.C0421r;
import t0.C0495b;
import t0.C0497d;
import t0.C0498e;
import t0.C0499f;
import w0.AbstractC0539a;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends C0421r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f348e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashSet f349f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f350g;
    public boolean h;
    public boolean i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f351j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f352k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f353l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Drawable f354m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f355n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ColorStateList f356o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ColorStateList f357p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public PorterDuff.Mode f358q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f359r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int[] f360s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f361t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public CharSequence f362u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public CompoundButton.OnCheckedChangeListener f363v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final C0499f f364w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final a f365x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f346y = {R.attr.state_indeterminate};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f347z = {R.attr.state_error};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final int[][] f344A = {new int[]{android.R.attr.state_enabled, R.attr.state_error}, new int[]{android.R.attr.state_enabled, android.R.attr.state_checked}, new int[]{android.R.attr.state_enabled, -16842912}, new int[]{-16842910, android.R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final int f345B = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");

    public d(Context context, AttributeSet attributeSet) {
        super(Y0.a.a(context, attributeSet, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox), attributeSet, R.attr.checkboxStyle);
        this.f348e = new LinkedHashSet();
        this.f349f = new LinkedHashSet();
        Context context2 = getContext();
        C0499f c0499f = new C0499f(context2);
        Resources resources = context2.getResources();
        Resources.Theme theme = context2.getTheme();
        ThreadLocal threadLocal = r.f254a;
        Drawable drawableA = k.a(resources, R.drawable.mtrl_checkbox_button_checked_unchecked, theme);
        c0499f.f4029a = drawableA;
        drawableA.setCallback(c0499f.f4028f);
        new C0498e(c0499f.f4029a.getConstantState());
        this.f364w = c0499f;
        this.f365x = new a(this);
        Context context3 = getContext();
        this.f353l = R.c.a(this);
        this.f356o = getSuperButtonTintList();
        setSupportButtonTintList(null);
        C0182l c0182lH = m.h(context3, attributeSet, AbstractC0539a.f4352p, R.attr.checkboxStyle, R.style.Widget_MaterialComponents_CompoundButton_CheckBox, new int[0]);
        this.f354m = c0182lH.h(2);
        Drawable drawable = this.f353l;
        TypedArray typedArray = (TypedArray) c0182lH.f544c;
        if (drawable != null && i.a0(context3, R.attr.isMaterial3Theme, false)) {
            int resourceId = typedArray.getResourceId(0, 0);
            int resourceId2 = typedArray.getResourceId(1, 0);
            if (resourceId == f345B && resourceId2 == 0) {
                super.setButtonDrawable((Drawable) null);
                this.f353l = t.u(context3, R.drawable.mtrl_checkbox_button);
                this.f355n = true;
                if (this.f354m == null) {
                    this.f354m = t.u(context3, R.drawable.mtrl_checkbox_button_icon);
                }
            }
        }
        this.f357p = i.w(context3, c0182lH, 3);
        this.f358q = m.i(typedArray.getInt(4, -1), PorterDuff.Mode.SRC_IN);
        this.h = typedArray.getBoolean(10, false);
        this.i = typedArray.getBoolean(6, true);
        this.f351j = typedArray.getBoolean(9, false);
        this.f352k = typedArray.getText(8);
        if (typedArray.hasValue(7)) {
            setCheckedState(typedArray.getInt(7, 0));
        }
        c0182lH.u();
        a();
    }

    private String getButtonStateDescription() {
        int i = this.f359r;
        return i == 1 ? getResources().getString(R.string.mtrl_checkbox_state_description_checked) : i == 0 ? getResources().getString(R.string.mtrl_checkbox_state_description_unchecked) : getResources().getString(R.string.mtrl_checkbox_state_description_indeterminate);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f350g == null) {
            int iU = i.u(this, R.attr.colorControlActivated);
            int iU2 = i.u(this, R.attr.colorError);
            int iU3 = i.u(this, R.attr.colorSurface);
            int iU4 = i.u(this, R.attr.colorOnSurface);
            this.f350g = new ColorStateList(f344A, new int[]{i.L(iU3, iU2, 1.0f), i.L(iU3, iU, 1.0f), i.L(iU3, iU4, 0.54f), i.L(iU3, iU4, 0.38f), i.L(iU3, iU4, 0.38f)});
        }
        return this.f350g;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.f356o;
        return colorStateList != null ? colorStateList : super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    public final void a() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        A0.a aVar;
        Drawable drawableMutate = this.f353l;
        ColorStateList colorStateList3 = this.f356o;
        PorterDuff.Mode modeB = R.b.b(this);
        if (drawableMutate == null) {
            drawableMutate = null;
        } else if (colorStateList3 != null) {
            drawableMutate = drawableMutate.mutate();
            if (modeB != null) {
                E.a.i(drawableMutate, modeB);
            }
        }
        this.f353l = drawableMutate;
        Drawable drawableMutate2 = this.f354m;
        ColorStateList colorStateList4 = this.f357p;
        PorterDuff.Mode mode = this.f358q;
        if (drawableMutate2 == null) {
            drawableMutate2 = null;
        } else if (colorStateList4 != null) {
            drawableMutate2 = drawableMutate2.mutate();
            if (mode != null) {
                E.a.i(drawableMutate2, mode);
            }
        }
        this.f354m = drawableMutate2;
        if (this.f355n) {
            C0499f c0499f = this.f364w;
            if (c0499f != null) {
                Drawable drawable = c0499f.f4029a;
                a aVar2 = this.f365x;
                if (drawable != null) {
                    AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
                    if (aVar2.f340a == null) {
                        aVar2.f340a = new C0495b(aVar2);
                    }
                    animatedVectorDrawable.unregisterAnimationCallback(aVar2.f340a);
                }
                ArrayList arrayList = c0499f.f4027e;
                C0497d c0497d = c0499f.f4025b;
                if (arrayList != null && aVar2 != null) {
                    arrayList.remove(aVar2);
                    if (c0499f.f4027e.size() == 0 && (aVar = c0499f.d) != null) {
                        c0497d.f4022b.removeListener(aVar);
                        c0499f.d = null;
                    }
                }
                Drawable drawable2 = c0499f.f4029a;
                if (drawable2 != null) {
                    AnimatedVectorDrawable animatedVectorDrawable2 = (AnimatedVectorDrawable) drawable2;
                    if (aVar2.f340a == null) {
                        aVar2.f340a = new C0495b(aVar2);
                    }
                    animatedVectorDrawable2.registerAnimationCallback(aVar2.f340a);
                } else if (aVar2 != null) {
                    if (c0499f.f4027e == null) {
                        c0499f.f4027e = new ArrayList();
                    }
                    if (!c0499f.f4027e.contains(aVar2)) {
                        c0499f.f4027e.add(aVar2);
                        if (c0499f.d == null) {
                            c0499f.d = new A0.a(5, c0499f);
                        }
                        c0497d.f4022b.addListener(c0499f.d);
                    }
                }
            }
            Drawable drawable3 = this.f353l;
            if ((drawable3 instanceof AnimatedStateListDrawable) && c0499f != null) {
                ((AnimatedStateListDrawable) drawable3).addTransition(R.id.checked, R.id.unchecked, c0499f, false);
                ((AnimatedStateListDrawable) this.f353l).addTransition(R.id.indeterminate, R.id.unchecked, c0499f, false);
            }
        }
        Drawable drawable4 = this.f353l;
        if (drawable4 != null && (colorStateList2 = this.f356o) != null) {
            E.a.h(drawable4, colorStateList2);
        }
        Drawable drawable5 = this.f354m;
        if (drawable5 != null && (colorStateList = this.f357p) != null) {
            E.a.h(drawable5, colorStateList);
        }
        Drawable drawable6 = this.f353l;
        Drawable drawable7 = this.f354m;
        if (drawable6 == null) {
            drawable6 = drawable7;
        } else if (drawable7 != null) {
            int intrinsicWidth = drawable7.getIntrinsicWidth();
            if (intrinsicWidth == -1) {
                intrinsicWidth = drawable6.getIntrinsicWidth();
            }
            int intrinsicHeight = drawable7.getIntrinsicHeight();
            if (intrinsicHeight == -1) {
                intrinsicHeight = drawable6.getIntrinsicHeight();
            }
            if (intrinsicWidth > drawable6.getIntrinsicWidth() || intrinsicHeight > drawable6.getIntrinsicHeight()) {
                float f2 = intrinsicWidth / intrinsicHeight;
                if (f2 >= drawable6.getIntrinsicWidth() / drawable6.getIntrinsicHeight()) {
                    int intrinsicWidth2 = drawable6.getIntrinsicWidth();
                    intrinsicHeight = (int) (intrinsicWidth2 / f2);
                    intrinsicWidth = intrinsicWidth2;
                } else {
                    intrinsicHeight = drawable6.getIntrinsicHeight();
                    intrinsicWidth = (int) (f2 * intrinsicHeight);
                }
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawable6, drawable7});
            layerDrawable.setLayerSize(1, intrinsicWidth, intrinsicHeight);
            layerDrawable.setLayerGravity(1, 17);
            drawable6 = layerDrawable;
        }
        super.setButtonDrawable(drawable6);
        refreshDrawableState();
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.f353l;
    }

    public Drawable getButtonIconDrawable() {
        return this.f354m;
    }

    public ColorStateList getButtonIconTintList() {
        return this.f357p;
    }

    public PorterDuff.Mode getButtonIconTintMode() {
        return this.f358q;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.f356o;
    }

    public int getCheckedState() {
        return this.f359r;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.f352k;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final boolean isChecked() {
        return this.f359r == 1;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.h && this.f356o == null && this.f357p == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrCopyOf;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f346y);
        }
        if (this.f351j) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f347z);
        }
        int i2 = 0;
        while (true) {
            if (i2 >= iArrOnCreateDrawableState.length) {
                iArrCopyOf = Arrays.copyOf(iArrOnCreateDrawableState, iArrOnCreateDrawableState.length + 1);
                iArrCopyOf[iArrOnCreateDrawableState.length] = 16842912;
                break;
            }
            int i3 = iArrOnCreateDrawableState[i2];
            if (i3 == 16842912) {
                iArrCopyOf = iArrOnCreateDrawableState;
                break;
            }
            if (i3 == 0) {
                iArrCopyOf = (int[]) iArrOnCreateDrawableState.clone();
                iArrCopyOf[i2] = 16842912;
                break;
            }
            i2++;
        }
        this.f360s = iArrCopyOf;
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable drawableA;
        if (!this.i || !TextUtils.isEmpty(getText()) || (drawableA = R.c.a(this)) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - drawableA.getIntrinsicWidth()) / 2) * (m.f(this) ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = drawableA.getBounds();
            E.a.f(getBackground(), bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && this.f351j) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.f352k));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        c cVar = (c) parcelable;
        super.onRestoreInstanceState(cVar.getSuperState());
        setCheckedState(cVar.f343a);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        c cVar = new c(super.onSaveInstanceState());
        cVar.f343a = getCheckedState();
        return cVar;
    }

    @Override // l.C0421r, android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(t.u(getContext(), i));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.f354m = drawable;
        a();
    }

    public void setButtonIconDrawableResource(int i) {
        setButtonIconDrawable(t.u(getContext(), i));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.f357p == colorStateList) {
            return;
        }
        this.f357p = colorStateList;
        a();
    }

    public void setButtonIconTintMode(PorterDuff.Mode mode) {
        if (this.f358q == mode) {
            return;
        }
        this.f358q = mode;
        a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.f356o == colorStateList) {
            return;
        }
        this.f356o = colorStateList;
        a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        a();
    }

    public void setCenterIfNoTextEnabled(boolean z2) {
        this.i = z2;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z2) {
        setCheckedState(z2 ? 1 : 0);
    }

    public void setCheckedState(int i) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.f359r != i) {
            this.f359r = i;
            super.setChecked(i == 1);
            refreshDrawableState();
            if (Build.VERSION.SDK_INT >= 30 && this.f362u == null) {
                super.setStateDescription(getButtonStateDescription());
            }
            if (this.f361t) {
                return;
            }
            this.f361t = true;
            LinkedHashSet linkedHashSet = this.f349f;
            if (linkedHashSet != null) {
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    it.next().getClass();
                    throw new ClassCastException();
                }
            }
            if (this.f359r != 2 && (onCheckedChangeListener = this.f363v) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            AutofillManager autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class);
            if (autofillManager != null) {
                autofillManager.notifyValueChanged(this);
            }
            this.f361t = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z2) {
        super.setEnabled(z2);
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.f352k = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i) {
        setErrorAccessibilityLabel(i != 0 ? getResources().getText(i) : null);
    }

    public void setErrorShown(boolean z2) {
        if (this.f351j == z2) {
            return;
        }
        this.f351j = z2;
        refreshDrawableState();
        Iterator it = this.f348e.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f363v = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.f362u = charSequence;
        if (charSequence != null) {
            super.setStateDescription(charSequence);
        } else {
            if (Build.VERSION.SDK_INT < 30 || charSequence != null) {
                return;
            }
            super.setStateDescription(getButtonStateDescription());
        }
    }

    public void setUseMaterialThemeColors(boolean z2) {
        this.h = z2;
        if (z2) {
            R.b.c(this, getMaterialThemeColorsTintList());
        } else {
            R.b.c(this, null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // l.C0421r, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.f353l = drawable;
        this.f355n = false;
        a();
    }
}
