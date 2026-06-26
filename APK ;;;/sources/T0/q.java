package T0;

import android.graphics.Matrix;
import android.graphics.Path;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f920c;

    @Override // T0.r
    public final void a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f921a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        path.lineTo(this.f919b, this.f920c);
        path.transform(matrix);
    }
}
