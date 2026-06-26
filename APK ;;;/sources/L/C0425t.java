package l;

import L.C0182l;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import android.widget.TextView;
import f.AbstractC0283a;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: l.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0425t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ColorStateList f3333a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PorterDuff.Mode f3334b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3335c = false;
    public boolean d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3336e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextView f3337f;

    public /* synthetic */ C0425t(TextView textView) {
        this.f3337f = textView;
    }

    public void a() {
        CompoundButton compoundButton = (CompoundButton) this.f3337f;
        Drawable drawableA = R.c.a(compoundButton);
        if (drawableA != null) {
            if (this.f3335c || this.d) {
                Drawable drawableMutate = drawableA.mutate();
                if (this.f3335c) {
                    E.a.h(drawableMutate, this.f3333a);
                }
                if (this.d) {
                    E.a.i(drawableMutate, this.f3334b);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(compoundButton.getDrawableState());
                }
                compoundButton.setButtonDrawable(drawableMutate);
            }
        }
    }

    public void b() {
        C0423s c0423s = (C0423s) this.f3337f;
        Drawable checkMarkDrawable = c0423s.getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.f3335c || this.d) {
                Drawable drawableMutate = checkMarkDrawable.mutate();
                if (this.f3335c) {
                    E.a.h(drawableMutate, this.f3333a);
                }
                if (this.d) {
                    E.a.i(drawableMutate, this.f3334b);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(c0423s.getDrawableState());
                }
                c0423s.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    public void c(AttributeSet attributeSet, int i) {
        int resourceId;
        int resourceId2;
        CompoundButton compoundButton = (CompoundButton) this.f3337f;
        Context context = compoundButton.getContext();
        int[] iArr = AbstractC0283a.f2434m;
        C0182l c0182lS = C0182l.s(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) c0182lS.f544c;
        Context context2 = compoundButton.getContext();
        WeakHashMap weakHashMap = L.S.f493a;
        L.M.d(compoundButton, context2, iArr, attributeSet, (TypedArray) c0182lS.f544c, i, 0);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(U.t.u(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (typedArray.hasValue(0)) {
                        compoundButton.setButtonDrawable(U.t.u(compoundButton.getContext(), resourceId));
                    }
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(U.t.u(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                R.b.c(compoundButton, c0182lS.g(2));
            }
            if (typedArray.hasValue(3)) {
                R.b.d(compoundButton, AbstractC0408k0.b(typedArray.getInt(3, -1), null));
            }
            c0182lS.u();
        } catch (Throwable th) {
            c0182lS.u();
            throw th;
        }
    }
}
