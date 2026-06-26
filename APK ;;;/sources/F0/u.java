package f0;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public final class u implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f2542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f2543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f2544c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f2545e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2546f;

    public u(v vVar, Bundle bundle, boolean z2, int i, boolean z3, int i2) {
        q1.d.e(vVar, "destination");
        this.f2542a = vVar;
        this.f2543b = bundle;
        this.f2544c = z2;
        this.d = i;
        this.f2545e = z3;
        this.f2546f = i2;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(u uVar) {
        q1.d.e(uVar, "other");
        boolean z2 = uVar.f2544c;
        boolean z3 = this.f2544c;
        if (z3 && !z2) {
            return 1;
        }
        if (!z3 && z2) {
            return -1;
        }
        int i = this.d - uVar.d;
        if (i > 0) {
            return 1;
        }
        if (i < 0) {
            return -1;
        }
        Bundle bundle = uVar.f2543b;
        Bundle bundle2 = this.f2543b;
        if (bundle2 != null && bundle == null) {
            return 1;
        }
        if (bundle2 == null && bundle != null) {
            return -1;
        }
        if (bundle2 != null) {
            q1.d.e(bundle2, "source");
            int size = bundle2.size();
            q1.d.b(bundle);
            int size2 = size - bundle.size();
            if (size2 > 0) {
                return 1;
            }
            if (size2 < 0) {
                return -1;
            }
        }
        boolean z4 = uVar.f2545e;
        boolean z5 = this.f2545e;
        if (z5 && !z4) {
            return 1;
        }
        if (z5 || !z4) {
            return this.f2546f - uVar.f2546f;
        }
        return -1;
    }
}
