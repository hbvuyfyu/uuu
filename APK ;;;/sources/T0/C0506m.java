package t0;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.support.v4.view.ViewCompat;
import java.util.ArrayList;

/* JADX INFO: renamed from: t0.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0506m {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Matrix f4049p = new Matrix();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f4050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f4051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f4052c;
    public Paint d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Paint f4053e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PathMeasure f4054f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0503j f4055g;
    public float h;
    public float i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f4056j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f4057k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4058l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f4059m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Boolean f4060n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final o.f f4061o;

    public C0506m() {
        this.f4052c = new Matrix();
        this.h = 0.0f;
        this.i = 0.0f;
        this.f4056j = 0.0f;
        this.f4057k = 0.0f;
        this.f4058l = 255;
        this.f4059m = null;
        this.f4060n = null;
        this.f4061o = new o.f(0);
        this.f4055g = new C0503j();
        this.f4050a = new Path();
        this.f4051b = new Path();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(C0503j c0503j, Matrix matrix, Canvas canvas, int i, int i2) {
        char c2;
        float f2;
        float f3;
        int i3;
        C0503j c0503j2 = c0503j;
        char c3 = 1;
        c0503j2.f4038a.set(matrix);
        Matrix matrix2 = c0503j2.f4038a;
        matrix2.preConcat(c0503j2.f4044j);
        canvas.save();
        char c4 = 0;
        int i4 = 0;
        while (true) {
            ArrayList arrayList = c0503j2.f4039b;
            if (i4 >= arrayList.size()) {
                canvas.restore();
                return;
            }
            AbstractC0504k abstractC0504k = (AbstractC0504k) arrayList.get(i4);
            if (abstractC0504k instanceof C0503j) {
                a((C0503j) abstractC0504k, matrix2, canvas, i, i2);
            } else if (abstractC0504k instanceof AbstractC0505l) {
                AbstractC0505l abstractC0505l = (AbstractC0505l) abstractC0504k;
                float f4 = i / this.f4056j;
                float f5 = i2 / this.f4057k;
                float fMin = Math.min(f4, f5);
                Matrix matrix3 = this.f4052c;
                matrix3.set(matrix2);
                matrix3.postScale(f4, f5);
                float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
                matrix2.mapVectors(fArr);
                float fHypot = (float) Math.hypot(fArr[c4], fArr[c3]);
                boolean z2 = c3;
                boolean z3 = c4;
                float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
                float f6 = (fArr[z3 ? 1 : 0] * fArr[3]) - (fArr[z2 ? 1 : 0] * fArr[2]);
                float fMax = Math.max(fHypot, fHypot2);
                float fAbs = fMax > 0.0f ? Math.abs(f6) / fMax : 0.0f;
                if (fAbs != 0.0f) {
                    abstractC0505l.getClass();
                    Path path = this.f4050a;
                    path.reset();
                    D.g[] gVarArr = abstractC0505l.f4046a;
                    if (gVarArr != null) {
                        D.g.b(gVarArr, path);
                    }
                    Path path2 = this.f4051b;
                    path2.reset();
                    if (abstractC0505l instanceof C0501h) {
                        path2.setFillType(abstractC0505l.f4048c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                        path2.addPath(path, matrix3);
                        canvas.clipPath(path2);
                    } else {
                        C0502i c0502i = (C0502i) abstractC0505l;
                        float f7 = c0502i.i;
                        if (f7 != 0.0f || c0502i.f4033j != 1.0f) {
                            float f8 = c0502i.f4034k;
                            float f9 = (f7 + f8) % 1.0f;
                            float f10 = (c0502i.f4033j + f8) % 1.0f;
                            if (this.f4054f == null) {
                                this.f4054f = new PathMeasure();
                            }
                            this.f4054f.setPath(path, z3);
                            float length = this.f4054f.getLength();
                            float f11 = f9 * length;
                            float f12 = f10 * length;
                            path.reset();
                            if (f11 > f12) {
                                this.f4054f.getSegment(f11, length, path, z2);
                                f2 = 0.0f;
                                this.f4054f.getSegment(0.0f, f12, path, z2);
                            } else {
                                f2 = 0.0f;
                                this.f4054f.getSegment(f11, f12, path, z2);
                            }
                            path.rLineTo(f2, f2);
                        }
                        path2.addPath(path, matrix3);
                        C.d dVar = c0502i.f4031f;
                        if ((((Shader) dVar.f230b) == null && dVar.f229a == 0) ? false : true) {
                            if (this.f4053e == null) {
                                i3 = ViewCompat.MEASURED_SIZE_MASK;
                                Paint paint = new Paint(1);
                                this.f4053e = paint;
                                paint.setStyle(Paint.Style.FILL);
                            } else {
                                i3 = ViewCompat.MEASURED_SIZE_MASK;
                            }
                            Paint paint2 = this.f4053e;
                            Shader shader = (Shader) dVar.f230b;
                            if (shader != null) {
                                shader.setLocalMatrix(matrix3);
                                paint2.setShader(shader);
                                paint2.setAlpha(Math.round(c0502i.h * 255.0f));
                                f3 = 255.0f;
                            } else {
                                paint2.setShader(null);
                                paint2.setAlpha(255);
                                int i5 = dVar.f229a;
                                float f13 = c0502i.h;
                                PorterDuff.Mode mode = C0509p.f4072j;
                                f3 = 255.0f;
                                paint2.setColor((i5 & i3) | (((int) (Color.alpha(i5) * f13)) << 24));
                            }
                            paint2.setColorFilter(null);
                            path2.setFillType(c0502i.f4048c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                            canvas.drawPath(path2, paint2);
                        } else {
                            f3 = 255.0f;
                            i3 = ViewCompat.MEASURED_SIZE_MASK;
                        }
                        C.d dVar2 = c0502i.d;
                        if (((Shader) dVar2.f230b) != null || dVar2.f229a != 0) {
                            if (this.d == null) {
                                Paint paint3 = new Paint(1);
                                this.d = paint3;
                                paint3.setStyle(Paint.Style.STROKE);
                            }
                            Paint paint4 = this.d;
                            Paint.Join join = c0502i.f4036m;
                            if (join != null) {
                                paint4.setStrokeJoin(join);
                            }
                            Paint.Cap cap = c0502i.f4035l;
                            if (cap != null) {
                                paint4.setStrokeCap(cap);
                            }
                            paint4.setStrokeMiter(c0502i.f4037n);
                            Shader shader2 = (Shader) dVar2.f230b;
                            if (shader2 != null) {
                                shader2.setLocalMatrix(matrix3);
                                paint4.setShader(shader2);
                                paint4.setAlpha(Math.round(c0502i.f4032g * f3));
                            } else {
                                paint4.setShader(null);
                                paint4.setAlpha(255);
                                int i6 = dVar2.f229a;
                                float f14 = c0502i.f4032g;
                                PorterDuff.Mode mode2 = C0509p.f4072j;
                                paint4.setColor((i6 & i3) | (((int) (Color.alpha(i6) * f14)) << 24));
                            }
                            paint4.setColorFilter(null);
                            paint4.setStrokeWidth(c0502i.f4030e * fMin * fAbs);
                            canvas.drawPath(path2, paint4);
                        }
                    }
                }
                c2 = 1;
                i4++;
                c0503j2 = c0503j;
                c3 = c2;
                c4 = 0;
            }
            c2 = c3;
            i4++;
            c0503j2 = c0503j;
            c3 = c2;
            c4 = 0;
        }
    }

    public float getAlpha() {
        return getRootAlpha() / 255.0f;
    }

    public int getRootAlpha() {
        return this.f4058l;
    }

    public void setAlpha(float f2) {
        setRootAlpha((int) (f2 * 255.0f));
    }

    public void setRootAlpha(int i) {
        this.f4058l = i;
    }

    public C0506m(C0506m c0506m) {
        this.f4052c = new Matrix();
        this.h = 0.0f;
        this.i = 0.0f;
        this.f4056j = 0.0f;
        this.f4057k = 0.0f;
        this.f4058l = 255;
        this.f4059m = null;
        this.f4060n = null;
        o.f fVar = new o.f(0);
        this.f4061o = fVar;
        this.f4055g = new C0503j(c0506m.f4055g, fVar);
        this.f4050a = new Path(c0506m.f4050a);
        this.f4051b = new Path(c0506m.f4051b);
        this.h = c0506m.h;
        this.i = c0506m.i;
        this.f4056j = c0506m.f4056j;
        this.f4057k = c0506m.f4057k;
        this.f4058l = c0506m.f4058l;
        this.f4059m = c0506m.f4059m;
        String str = c0506m.f4059m;
        if (str != null) {
            fVar.put(str, this);
        }
        this.f4060n = c0506m.f4060n;
    }
}
