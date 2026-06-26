package com.google.android.material.datepicker;

import L.u0;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements L.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2100c;

    public k(View view) {
        this.f2098a = view;
    }

    @Override // L.r
    public u0 v(View view, u0 u0Var) {
        int i = u0Var.f571a.f(7).f275b;
        View view2 = (View) this.f2098a;
        int i2 = this.f2099b;
        if (i2 >= 0) {
            view2.getLayoutParams().height = i2 + i;
            view2.setLayoutParams(view2.getLayoutParams());
        }
        view2.setPadding(view2.getPaddingLeft(), this.f2100c + i, view2.getPaddingRight(), view2.getPaddingBottom());
        return u0Var;
    }

    public k(Context context, XmlResourceParser xmlResourceParser) {
        this.f2098a = new ArrayList();
        this.f2100c = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), w.r.h);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == 0) {
                this.f2099b = typedArrayObtainStyledAttributes.getResourceId(index, this.f2099b);
            } else if (index == 1) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f2100c);
                this.f2100c = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    new w.n().b((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public k(View view, int i, int i2) {
        this.f2099b = i;
        this.f2098a = view;
        this.f2100c = i2;
    }
}
