package com.google.android.material.theme;

import G0.d;
import M0.m;
import P0.a;
import R.b;
import W0.w;
import Z0.i;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.camera.com.R;
import com.google.android.material.button.MaterialButton;
import g.E;
import l.C0349F;
import l.C0390b0;
import l.C0417p;
import l.C0419q;
import l.C0421r;
import w0.AbstractC0539a;

/* JADX INFO: loaded from: classes2.dex */
public class MaterialComponentsViewInflater extends E {
    @Override // g.E
    public final C0417p a(Context context, AttributeSet attributeSet) {
        return new w(context, attributeSet);
    }

    @Override // g.E
    public final C0419q b(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // g.E
    public final C0421r c(Context context, AttributeSet attributeSet) {
        return new d(context, attributeSet);
    }

    @Override // g.E
    public final C0349F d(Context context, AttributeSet attributeSet) {
        a aVar = new a(Y0.a.a(context, attributeSet, R.attr.radioButtonStyle, R.style.Widget_MaterialComponents_CompoundButton_RadioButton), attributeSet);
        Context context2 = aVar.getContext();
        TypedArray typedArrayG = m.g(context2, attributeSet, AbstractC0539a.f4353q, R.attr.radioButtonStyle, R.style.Widget_MaterialComponents_CompoundButton_RadioButton, new int[0]);
        if (typedArrayG.hasValue(0)) {
            b.c(aVar, i.x(context2, typedArrayG, 0));
        }
        aVar.f764f = typedArrayG.getBoolean(1, false);
        typedArrayG.recycle();
        return aVar;
    }

    @Override // g.E
    public final C0390b0 e(Context context, AttributeSet attributeSet) {
        X0.a aVar = new X0.a(Y0.a.a(context, attributeSet, android.R.attr.textViewStyle, 0), attributeSet, android.R.attr.textViewStyle);
        Context context2 = aVar.getContext();
        if (i.a0(context2, R.attr.textAppearanceLineHeightEnabled, true)) {
            Resources.Theme theme = context2.getTheme();
            int[] iArr = AbstractC0539a.f4356t;
            TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, android.R.attr.textViewStyle, 0);
            int iH = X0.a.h(context2, typedArrayObtainStyledAttributes, 1, 2);
            typedArrayObtainStyledAttributes.recycle();
            if (iH == -1) {
                TypedArray typedArrayObtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSet, iArr, android.R.attr.textViewStyle, 0);
                int resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, -1);
                typedArrayObtainStyledAttributes2.recycle();
                if (resourceId != -1) {
                    TypedArray typedArrayObtainStyledAttributes3 = theme.obtainStyledAttributes(resourceId, AbstractC0539a.f4355s);
                    int iH2 = X0.a.h(aVar.getContext(), typedArrayObtainStyledAttributes3, 1, 2);
                    typedArrayObtainStyledAttributes3.recycle();
                    if (iH2 >= 0) {
                        aVar.setLineHeight(iH2);
                    }
                }
            }
        }
        return aVar;
    }
}
