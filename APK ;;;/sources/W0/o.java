package W0;

import L.C0182l;
import android.content.res.TypedArray;
import android.util.SparseArray;

/* JADX INFO: loaded from: classes2.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray f1057a = new SparseArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f1058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1059c;
    public final int d;

    public o(p pVar, C0182l c0182l) {
        this.f1058b = pVar;
        TypedArray typedArray = (TypedArray) c0182l.f544c;
        this.f1059c = typedArray.getResourceId(28, 0);
        this.d = typedArray.getResourceId(52, 0);
    }
}
