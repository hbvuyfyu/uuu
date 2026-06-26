package n0;

import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3511c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3512e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f3513f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ StaggeredGridLayoutManager f3514g;

    public a0(StaggeredGridLayoutManager staggeredGridLayoutManager) {
        this.f3514g = staggeredGridLayoutManager;
        a();
    }

    public final void a() {
        this.f3509a = -1;
        this.f3510b = Integer.MIN_VALUE;
        this.f3511c = false;
        this.d = false;
        this.f3512e = false;
        int[] iArr = this.f3513f;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
    }
}
