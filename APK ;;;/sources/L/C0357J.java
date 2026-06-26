package l;

import L.C0182l;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.camera.com.R;
import f.AbstractC0283a;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: l.J, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0357J extends C0347E {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0355I f3164e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f3165f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f3166g;
    public PorterDuff.Mode h;
    public boolean i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3167j;

    public C0357J(C0355I c0355i) {
        super(c0355i);
        this.f3166g = null;
        this.h = null;
        this.i = false;
        this.f3167j = false;
        this.f3164e = c0355i;
    }

    @Override // l.C0347E
    public final void e(AttributeSet attributeSet, int i) {
        super.e(attributeSet, R.attr.seekBarStyle);
        C0355I c0355i = this.f3164e;
        Context context = c0355i.getContext();
        int[] iArr = AbstractC0283a.f2430g;
        C0182l c0182lS = C0182l.s(context, attributeSet, iArr, R.attr.seekBarStyle);
        Context context2 = c0355i.getContext();
        WeakHashMap weakHashMap = L.S.f493a;
        L.M.d(c0355i, context2, iArr, attributeSet, (TypedArray) c0182lS.f544c, R.attr.seekBarStyle, 0);
        Drawable drawableI = c0182lS.i(0);
        if (drawableI != null) {
            c0355i.setThumb(drawableI);
        }
        Drawable drawableH = c0182lS.h(1);
        Drawable drawable = this.f3165f;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.f3165f = drawableH;
        if (drawableH != null) {
            drawableH.setCallback(c0355i);
            E.b.b(drawableH, c0355i.getLayoutDirection());
            if (drawableH.isStateful()) {
                drawableH.setState(c0355i.getDrawableState());
            }
            i();
        }
        c0355i.invalidate();
        TypedArray typedArray = (TypedArray) c0182lS.f544c;
        if (typedArray.hasValue(3)) {
            this.h = AbstractC0408k0.b(typedArray.getInt(3, -1), this.h);
            this.f3167j = true;
        }
        if (typedArray.hasValue(2)) {
            this.f3166g = c0182lS.g(2);
            this.i = true;
        }
        c0182lS.u();
        i();
    }

    public final void i() {
        Drawable drawable = this.f3165f;
        if (drawable != null) {
            if (this.i || this.f3167j) {
                Drawable drawableMutate = drawable.mutate();
                this.f3165f = drawableMutate;
                if (this.i) {
                    E.a.h(drawableMutate, this.f3166g);
                }
                if (this.f3167j) {
                    E.a.i(this.f3165f, this.h);
                }
                if (this.f3165f.isStateful()) {
                    this.f3165f.setState(this.f3164e.getDrawableState());
                }
            }
        }
    }

    public final void j(Canvas canvas) {
        if (this.f3165f != null) {
            int max = this.f3164e.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f3165f.getIntrinsicWidth();
                int intrinsicHeight = this.f3165f.getIntrinsicHeight();
                int i = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i2 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f3165f.setBounds(-i, -i2, i, i2);
                float width = ((r0.getWidth() - r0.getPaddingLeft()) - r0.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(r0.getPaddingLeft(), r0.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.f3165f.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }
}
