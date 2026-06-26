package t0;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* JADX INFO: renamed from: t0.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0503j extends AbstractC0504k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f4038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f4039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f4040c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f4041e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f4042f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f4043g;
    public float h;
    public float i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Matrix f4044j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f4045k;

    public C0503j() {
        this.f4038a = new Matrix();
        this.f4039b = new ArrayList();
        this.f4040c = 0.0f;
        this.d = 0.0f;
        this.f4041e = 0.0f;
        this.f4042f = 1.0f;
        this.f4043g = 1.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        this.f4044j = new Matrix();
        this.f4045k = null;
    }

    @Override // t0.AbstractC0504k
    public final boolean a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f4039b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((AbstractC0504k) arrayList.get(i)).a()) {
                return true;
            }
            i++;
        }
    }

    @Override // t0.AbstractC0504k
    public final boolean b(int[] iArr) {
        int i = 0;
        boolean zB = false;
        while (true) {
            ArrayList arrayList = this.f4039b;
            if (i >= arrayList.size()) {
                return zB;
            }
            zB |= ((AbstractC0504k) arrayList.get(i)).b(iArr);
            i++;
        }
    }

    public final void c() {
        Matrix matrix = this.f4044j;
        matrix.reset();
        matrix.postTranslate(-this.d, -this.f4041e);
        matrix.postScale(this.f4042f, this.f4043g);
        matrix.postRotate(this.f4040c, 0.0f, 0.0f);
        matrix.postTranslate(this.h + this.d, this.i + this.f4041e);
    }

    public String getGroupName() {
        return this.f4045k;
    }

    public Matrix getLocalMatrix() {
        return this.f4044j;
    }

    public float getPivotX() {
        return this.d;
    }

    public float getPivotY() {
        return this.f4041e;
    }

    public float getRotation() {
        return this.f4040c;
    }

    public float getScaleX() {
        return this.f4042f;
    }

    public float getScaleY() {
        return this.f4043g;
    }

    public float getTranslateX() {
        return this.h;
    }

    public float getTranslateY() {
        return this.i;
    }

    public void setPivotX(float f2) {
        if (f2 != this.d) {
            this.d = f2;
            c();
        }
    }

    public void setPivotY(float f2) {
        if (f2 != this.f4041e) {
            this.f4041e = f2;
            c();
        }
    }

    public void setRotation(float f2) {
        if (f2 != this.f4040c) {
            this.f4040c = f2;
            c();
        }
    }

    public void setScaleX(float f2) {
        if (f2 != this.f4042f) {
            this.f4042f = f2;
            c();
        }
    }

    public void setScaleY(float f2) {
        if (f2 != this.f4043g) {
            this.f4043g = f2;
            c();
        }
    }

    public void setTranslateX(float f2) {
        if (f2 != this.h) {
            this.h = f2;
            c();
        }
    }

    public void setTranslateY(float f2) {
        if (f2 != this.i) {
            this.i = f2;
            c();
        }
    }

    public C0503j(C0503j c0503j, o.f fVar) {
        AbstractC0505l c0501h;
        this.f4038a = new Matrix();
        this.f4039b = new ArrayList();
        this.f4040c = 0.0f;
        this.d = 0.0f;
        this.f4041e = 0.0f;
        this.f4042f = 1.0f;
        this.f4043g = 1.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        Matrix matrix = new Matrix();
        this.f4044j = matrix;
        this.f4045k = null;
        this.f4040c = c0503j.f4040c;
        this.d = c0503j.d;
        this.f4041e = c0503j.f4041e;
        this.f4042f = c0503j.f4042f;
        this.f4043g = c0503j.f4043g;
        this.h = c0503j.h;
        this.i = c0503j.i;
        String str = c0503j.f4045k;
        this.f4045k = str;
        if (str != null) {
            fVar.put(str, this);
        }
        matrix.set(c0503j.f4044j);
        ArrayList arrayList = c0503j.f4039b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof C0503j) {
                this.f4039b.add(new C0503j((C0503j) obj, fVar));
            } else {
                if (obj instanceof C0502i) {
                    C0502i c0502i = (C0502i) obj;
                    C0502i c0502i2 = new C0502i(c0502i);
                    c0502i2.f4030e = 0.0f;
                    c0502i2.f4032g = 1.0f;
                    c0502i2.h = 1.0f;
                    c0502i2.i = 0.0f;
                    c0502i2.f4033j = 1.0f;
                    c0502i2.f4034k = 0.0f;
                    c0502i2.f4035l = Paint.Cap.BUTT;
                    c0502i2.f4036m = Paint.Join.MITER;
                    c0502i2.f4037n = 4.0f;
                    c0502i2.d = c0502i.d;
                    c0502i2.f4030e = c0502i.f4030e;
                    c0502i2.f4032g = c0502i.f4032g;
                    c0502i2.f4031f = c0502i.f4031f;
                    c0502i2.f4048c = c0502i.f4048c;
                    c0502i2.h = c0502i.h;
                    c0502i2.i = c0502i.i;
                    c0502i2.f4033j = c0502i.f4033j;
                    c0502i2.f4034k = c0502i.f4034k;
                    c0502i2.f4035l = c0502i.f4035l;
                    c0502i2.f4036m = c0502i.f4036m;
                    c0502i2.f4037n = c0502i.f4037n;
                    c0501h = c0502i2;
                } else if (obj instanceof C0501h) {
                    c0501h = new C0501h((C0501h) obj);
                } else {
                    throw new IllegalStateException("Unknown object in the tree!");
                }
                this.f4039b.add(c0501h);
                Object obj2 = c0501h.f4047b;
                if (obj2 != null) {
                    fVar.put(obj2, c0501h);
                }
            }
        }
    }
}
