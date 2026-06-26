package E0;

import L.S;
import T0.g;
import T0.k;
import T0.u;
import Z0.i;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import com.camera.com.R;
import com.google.android.material.button.MaterialButton;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaterialButton f305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k f306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f307c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f308e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f309f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f310g;
    public int h;
    public PorterDuff.Mode i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f311j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f312k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f313l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public g f314m;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f318q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public RippleDrawable f320s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f321t;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f315n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f316o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f317p = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f319r = true;

    public c(MaterialButton materialButton, k kVar) {
        this.f305a = materialButton;
        this.f306b = kVar;
    }

    public final u a() {
        RippleDrawable rippleDrawable = this.f320s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.f320s.getNumberOfLayers() > 2 ? (u) this.f320s.getDrawable(2) : (u) this.f320s.getDrawable(1);
    }

    public final g b(boolean z2) {
        RippleDrawable rippleDrawable = this.f320s;
        if (rippleDrawable == null || rippleDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (g) ((LayerDrawable) ((InsetDrawable) this.f320s.getDrawable(0)).getDrawable()).getDrawable(!z2 ? 1 : 0);
    }

    public final void c(k kVar) {
        this.f306b = kVar;
        if (b(false) != null) {
            b(false).setShapeAppearanceModel(kVar);
        }
        if (b(true) != null) {
            b(true).setShapeAppearanceModel(kVar);
        }
        if (a() != null) {
            a().setShapeAppearanceModel(kVar);
        }
    }

    public final void d(int i, int i2) {
        WeakHashMap weakHashMap = S.f493a;
        MaterialButton materialButton = this.f305a;
        int paddingStart = materialButton.getPaddingStart();
        int paddingTop = materialButton.getPaddingTop();
        int paddingEnd = materialButton.getPaddingEnd();
        int paddingBottom = materialButton.getPaddingBottom();
        int i3 = this.f308e;
        int i4 = this.f309f;
        this.f309f = i2;
        this.f308e = i;
        if (!this.f316o) {
            e();
        }
        materialButton.setPaddingRelative(paddingStart, (paddingTop + i) - i3, paddingEnd, (paddingBottom + i2) - i4);
    }

    public final void e() {
        g gVar = new g(this.f306b);
        MaterialButton materialButton = this.f305a;
        gVar.h(materialButton.getContext());
        E.a.h(gVar, this.f311j);
        PorterDuff.Mode mode = this.i;
        if (mode != null) {
            E.a.i(gVar, mode);
        }
        float f2 = this.h;
        ColorStateList colorStateList = this.f312k;
        gVar.f865a.f857j = f2;
        gVar.invalidateSelf();
        T0.f fVar = gVar.f865a;
        if (fVar.d != colorStateList) {
            fVar.d = colorStateList;
            gVar.onStateChange(gVar.getState());
        }
        g gVar2 = new g(this.f306b);
        gVar2.setTint(0);
        float f3 = this.h;
        int iU = this.f315n ? i.u(materialButton, R.attr.colorSurface) : 0;
        gVar2.f865a.f857j = f3;
        gVar2.invalidateSelf();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iU);
        T0.f fVar2 = gVar2.f865a;
        if (fVar2.d != colorStateListValueOf) {
            fVar2.d = colorStateListValueOf;
            gVar2.onStateChange(gVar2.getState());
        }
        g gVar3 = new g(this.f306b);
        this.f314m = gVar3;
        E.a.g(gVar3, -1);
        RippleDrawable rippleDrawable = new RippleDrawable(R0.a.b(this.f313l), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{gVar2, gVar}), this.f307c, this.f308e, this.d, this.f309f), this.f314m);
        this.f320s = rippleDrawable;
        materialButton.setInternalBackground(rippleDrawable);
        g gVarB = b(false);
        if (gVarB != null) {
            gVarB.i(this.f321t);
            gVarB.setState(materialButton.getDrawableState());
        }
    }

    public final void f() {
        g gVarB = b(false);
        g gVarB2 = b(true);
        if (gVarB != null) {
            float f2 = this.h;
            ColorStateList colorStateList = this.f312k;
            gVarB.f865a.f857j = f2;
            gVarB.invalidateSelf();
            T0.f fVar = gVarB.f865a;
            if (fVar.d != colorStateList) {
                fVar.d = colorStateList;
                gVarB.onStateChange(gVarB.getState());
            }
            if (gVarB2 != null) {
                float f3 = this.h;
                int iU = this.f315n ? i.u(this.f305a, R.attr.colorSurface) : 0;
                gVarB2.f865a.f857j = f3;
                gVarB2.invalidateSelf();
                ColorStateList colorStateListValueOf = ColorStateList.valueOf(iU);
                T0.f fVar2 = gVarB2.f865a;
                if (fVar2.d != colorStateListValueOf) {
                    fVar2.d = colorStateListValueOf;
                    gVarB2.onStateChange(gVarB2.getState());
                }
            }
        }
    }
}
