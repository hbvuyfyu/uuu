package t;

import java.util.ArrayList;
import u.AbstractC0517h;
import u.C0523n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class i extends C0492d {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public C0492d[] f4012q0 = new C0492d[4];
    public int r0 = 0;

    public final void R(int i, ArrayList arrayList, C0523n c0523n) {
        for (int i2 = 0; i2 < this.r0; i2++) {
            C0492d c0492d = this.f4012q0[i2];
            ArrayList arrayList2 = c0523n.f4110a;
            if (!arrayList2.contains(c0492d)) {
                arrayList2.add(c0492d);
            }
        }
        for (int i3 = 0; i3 < this.r0; i3++) {
            AbstractC0517h.b(this.f4012q0[i3], i, arrayList, c0523n);
        }
    }

    public void S() {
    }
}
