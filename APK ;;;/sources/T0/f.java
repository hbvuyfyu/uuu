package T0;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes2.dex */
public class f extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public L0.a f852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ColorStateList f853c;
    public ColorStateList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f854e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PorterDuff.Mode f855f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Rect f856g;
    public final float h;
    public float i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f857j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f858k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f859l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f860m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f861n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f862o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Paint.Style f863p;

    public f(k kVar) {
        this.f853c = null;
        this.d = null;
        this.f854e = null;
        this.f855f = PorterDuff.Mode.SRC_IN;
        this.f856g = null;
        this.h = 1.0f;
        this.i = 1.0f;
        this.f858k = 255;
        this.f859l = 0.0f;
        this.f860m = 0.0f;
        this.f861n = 0;
        this.f862o = 0;
        this.f863p = Paint.Style.FILL_AND_STROKE;
        this.f851a = kVar;
        this.f852b = null;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        g gVar = new g(this);
        gVar.f868e = true;
        return gVar;
    }

    public f(f fVar) {
        this.f853c = null;
        this.d = null;
        this.f854e = null;
        this.f855f = PorterDuff.Mode.SRC_IN;
        this.f856g = null;
        this.h = 1.0f;
        this.i = 1.0f;
        this.f858k = 255;
        this.f859l = 0.0f;
        this.f860m = 0.0f;
        this.f861n = 0;
        this.f862o = 0;
        this.f863p = Paint.Style.FILL_AND_STROKE;
        this.f851a = fVar.f851a;
        this.f852b = fVar.f852b;
        this.f857j = fVar.f857j;
        this.f853c = fVar.f853c;
        this.d = fVar.d;
        this.f855f = fVar.f855f;
        this.f854e = fVar.f854e;
        this.f858k = fVar.f858k;
        this.h = fVar.h;
        this.f862o = fVar.f862o;
        this.i = fVar.i;
        this.f859l = fVar.f859l;
        this.f860m = fVar.f860m;
        this.f861n = fVar.f861n;
        this.f863p = fVar.f863p;
        if (fVar.f856g != null) {
            this.f856g = new Rect(fVar.f856g);
        }
    }
}
