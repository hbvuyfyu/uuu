package f0;

import android.os.Bundle;

/* JADX INFO: renamed from: f0.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0300j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i0.e f2501a;

    public C0300j(C0299i c0299i) {
        q1.d.e(c0299i, "entry");
        this.f2501a = new i0.e(c0299i, c0299i.f2496b.f2549b.f2850a);
    }

    public C0300j(Bundle bundle) {
        q1.d.e(bundle, "state");
        bundle.setClassLoader(C0300j.class.getClassLoader());
        this.f2501a = new i0.e(bundle);
    }
}
