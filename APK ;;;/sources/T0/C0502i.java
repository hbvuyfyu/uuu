package t0;

import android.graphics.Paint;

/* JADX INFO: renamed from: t0.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0502i extends AbstractC0505l {
    public C.d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f4030e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C.d f4031f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f4032g;
    public float h;
    public float i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f4033j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f4034k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Paint.Cap f4035l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Paint.Join f4036m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f4037n;

    @Override // t0.AbstractC0504k
    public final boolean a() {
        return this.f4031f.c() || this.d.c();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    @Override // t0.AbstractC0504k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b(int[] r6) {
        /*
            r5 = this;
            C.d r0 = r5.f4031f
            boolean r1 = r0.c()
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L1e
            java.lang.Object r1 = r0.f231c
            android.content.res.ColorStateList r1 = (android.content.res.ColorStateList) r1
            int r4 = r1.getDefaultColor()
            int r1 = r1.getColorForState(r6, r4)
            int r4 = r0.f229a
            if (r1 == r4) goto L1e
            r0.f229a = r1
            r0 = r3
            goto L1f
        L1e:
            r0 = r2
        L1f:
            C.d r5 = r5.d
            boolean r1 = r5.c()
            if (r1 == 0) goto L3a
            java.lang.Object r1 = r5.f231c
            android.content.res.ColorStateList r1 = (android.content.res.ColorStateList) r1
            int r4 = r1.getDefaultColor()
            int r6 = r1.getColorForState(r6, r4)
            int r1 = r5.f229a
            if (r6 == r1) goto L3a
            r5.f229a = r6
            r2 = r3
        L3a:
            r5 = r0 | r2
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: t0.C0502i.b(int[]):boolean");
    }

    public float getFillAlpha() {
        return this.h;
    }

    public int getFillColor() {
        return this.f4031f.f229a;
    }

    public float getStrokeAlpha() {
        return this.f4032g;
    }

    public int getStrokeColor() {
        return this.d.f229a;
    }

    public float getStrokeWidth() {
        return this.f4030e;
    }

    public float getTrimPathEnd() {
        return this.f4033j;
    }

    public float getTrimPathOffset() {
        return this.f4034k;
    }

    public float getTrimPathStart() {
        return this.i;
    }

    public void setFillAlpha(float f2) {
        this.h = f2;
    }

    public void setFillColor(int i) {
        this.f4031f.f229a = i;
    }

    public void setStrokeAlpha(float f2) {
        this.f4032g = f2;
    }

    public void setStrokeColor(int i) {
        this.d.f229a = i;
    }

    public void setStrokeWidth(float f2) {
        this.f4030e = f2;
    }

    public void setTrimPathEnd(float f2) {
        this.f4033j = f2;
    }

    public void setTrimPathOffset(float f2) {
        this.f4034k = f2;
    }

    public void setTrimPathStart(float f2) {
        this.i = f2;
    }
}
