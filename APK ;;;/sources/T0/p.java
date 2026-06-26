package T0;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes2.dex */
public final class p extends r {
    public static final RectF h = new RectF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f915c;
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f916e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f917f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f918g;

    public p(float f2, float f3, float f4, float f5) {
        this.f914b = f2;
        this.f915c = f3;
        this.d = f4;
        this.f916e = f5;
    }

    @Override // T0.r
    public final void a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f921a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        RectF rectF = h;
        rectF.set(this.f914b, this.f915c, this.d, this.f916e);
        path.arcTo(rectF, this.f917f, this.f918g, false);
        path.transform(matrix);
    }
}
