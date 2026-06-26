package com.google.android.material.internal;

import C.k;
import C.r;
import E.a;
import E0.e;
import L.S;
import M0.d;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.WeakHashMap;
import k.o;
import k.z;
import l.C0428u0;
import l.c1;

/* JADX INFO: loaded from: classes2.dex */
public class NavigationMenuItemView extends d implements z {
    public static final int[] G = {R.attr.state_checked};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public FrameLayout f2148A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public o f2149B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public ColorStateList f2150C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f2151D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public Drawable f2152E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final e f2153F;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f2154v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f2155w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f2156x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f2157y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final CheckedTextView f2158z;

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2157y = true;
        e eVar = new e(2, this);
        this.f2153F = eVar;
        setOrientation(0);
        LayoutInflater.from(context).inflate(com.camera.com.R.layout.design_navigation_menu_item, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(com.camera.com.R.dimen.design_navigation_icon_size));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(com.camera.com.R.id.design_menu_item_text);
        this.f2158z = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        S.h(checkedTextView, eVar);
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.f2148A == null) {
                this.f2148A = (FrameLayout) ((ViewStub) findViewById(com.camera.com.R.id.design_menu_item_action_area_stub)).inflate();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            this.f2148A.removeAllViews();
            this.f2148A.addView(view);
        }
    }

    @Override // k.z
    public final void a(o oVar) {
        StateListDrawable stateListDrawable;
        this.f2149B = oVar;
        int i = oVar.f3055a;
        if (i > 0) {
            setId(i);
        }
        setVisibility(oVar.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            TypedValue typedValue = new TypedValue();
            if (getContext().getTheme().resolveAttribute(com.camera.com.R.attr.colorControlHighlight, typedValue, true)) {
                stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(G, new ColorDrawable(typedValue.data));
                stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
            } else {
                stateListDrawable = null;
            }
            WeakHashMap weakHashMap = S.f493a;
            setBackground(stateListDrawable);
        }
        setCheckable(oVar.isCheckable());
        setChecked(oVar.isChecked());
        setEnabled(oVar.isEnabled());
        setTitle(oVar.f3058e);
        setIcon(oVar.getIcon());
        setActionView(oVar.getActionView());
        setContentDescription(oVar.f3068q);
        c1.a(this, oVar.f3069r);
        o oVar2 = this.f2149B;
        CharSequence charSequence = oVar2.f3058e;
        CheckedTextView checkedTextView = this.f2158z;
        if (charSequence == null && oVar2.getIcon() == null && this.f2149B.getActionView() != null) {
            checkedTextView.setVisibility(8);
            FrameLayout frameLayout = this.f2148A;
            if (frameLayout != null) {
                C0428u0 c0428u0 = (C0428u0) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) c0428u0).width = -1;
                this.f2148A.setLayoutParams(c0428u0);
                return;
            }
            return;
        }
        checkedTextView.setVisibility(0);
        FrameLayout frameLayout2 = this.f2148A;
        if (frameLayout2 != null) {
            C0428u0 c0428u02 = (C0428u0) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) c0428u02).width = -2;
            this.f2148A.setLayoutParams(c0428u02);
        }
    }

    @Override // k.z
    public o getItemData() {
        return this.f2149B;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        o oVar = this.f2149B;
        if (oVar != null && oVar.isCheckable() && this.f2149B.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, G);
        }
        return iArrOnCreateDrawableState;
    }

    public void setCheckable(boolean z2) {
        refreshDrawableState();
        if (this.f2156x != z2) {
            this.f2156x = z2;
            this.f2153F.h(this.f2158z, 2048);
        }
    }

    public void setChecked(boolean z2) {
        refreshDrawableState();
        CheckedTextView checkedTextView = this.f2158z;
        checkedTextView.setChecked(z2);
        checkedTextView.setTypeface(checkedTextView.getTypeface(), (z2 && this.f2157y) ? 1 : 0);
    }

    public void setHorizontalPadding(int i) {
        setPadding(i, getPaddingTop(), i, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.f2151D) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = drawable.mutate();
                a.h(drawable, this.f2150C);
            }
            int i = this.f2154v;
            drawable.setBounds(0, 0, i, i);
        } else if (this.f2155w) {
            if (this.f2152E == null) {
                Resources resources = getResources();
                Resources.Theme theme = getContext().getTheme();
                ThreadLocal threadLocal = r.f254a;
                Drawable drawableA = k.a(resources, com.camera.com.R.drawable.navigation_empty_icon, theme);
                this.f2152E = drawableA;
                if (drawableA != null) {
                    int i2 = this.f2154v;
                    drawableA.setBounds(0, 0, i2, i2);
                }
            }
            drawable = this.f2152E;
        }
        this.f2158z.setCompoundDrawablesRelative(drawable, null, null, null);
    }

    public void setIconPadding(int i) {
        this.f2158z.setCompoundDrawablePadding(i);
    }

    public void setIconSize(int i) {
        this.f2154v = i;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f2150C = colorStateList;
        this.f2151D = colorStateList != null;
        o oVar = this.f2149B;
        if (oVar != null) {
            setIcon(oVar.getIcon());
        }
    }

    public void setMaxLines(int i) {
        this.f2158z.setMaxLines(i);
    }

    public void setNeedsEmptyIcon(boolean z2) {
        this.f2155w = z2;
    }

    public void setTextAppearance(int i) {
        this.f2158z.setTextAppearance(i);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f2158z.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.f2158z.setText(charSequence);
    }
}
