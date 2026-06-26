package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import com.camera.com.R;
import w0.AbstractC0539a;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z0.f f2073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z0.f f2074b;

    public c(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Z0.i.d0(R.attr.materialCalendarStyle, context, j.class.getCanonicalName()).data, AbstractC0539a.f4350n);
        Z0.f.d(context, typedArrayObtainStyledAttributes.getResourceId(4, 0));
        Z0.f.d(context, typedArrayObtainStyledAttributes.getResourceId(2, 0));
        Z0.f.d(context, typedArrayObtainStyledAttributes.getResourceId(3, 0));
        Z0.f.d(context, typedArrayObtainStyledAttributes.getResourceId(5, 0));
        ColorStateList colorStateListX = Z0.i.x(context, typedArrayObtainStyledAttributes, 7);
        this.f2073a = Z0.f.d(context, typedArrayObtainStyledAttributes.getResourceId(9, 0));
        Z0.f.d(context, typedArrayObtainStyledAttributes.getResourceId(8, 0));
        this.f2074b = Z0.f.d(context, typedArrayObtainStyledAttributes.getResourceId(10, 0));
        new Paint().setColor(colorStateListX.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
