package androidx.lifecycle;

import a.C0228d;
import android.os.Bundle;
import java.util.Arrays;
import java.util.Map;
import l.AbstractC0437z;
import o0.InterfaceC0472c;

/* JADX INFO: loaded from: classes2.dex */
public final class M implements InterfaceC0472c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C.j f1750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f1752c;
    public final i1.f d;

    public M(C.j jVar, W w2) {
        q1.d.e(jVar, "savedStateRegistry");
        this.f1750a = jVar;
        this.d = new i1.f(new C0228d(1, w2));
    }

    @Override // o0.InterfaceC0472c
    public final Bundle a() {
        Bundle bundleF = Z0.i.f((i1.d[]) Arrays.copyOf(new i1.d[0], 0));
        Bundle bundle = this.f1752c;
        if (bundle != null) {
            bundleF.putAll(bundle);
        }
        for (Map.Entry entry : b().f1753b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleA = ((Y.G) ((I) entry.getValue()).f1743a.f443f).a();
            if (!bundleA.isEmpty()) {
                AbstractC0437z.t(bundleF, str, bundleA);
            }
        }
        this.f1751b = false;
        return bundleF;
    }

    public final N b() {
        return (N) this.d.getValue();
    }

    public final void c() {
        if (this.f1751b) {
            return;
        }
        Bundle bundleB = this.f1750a.b("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundleF = Z0.i.f((i1.d[]) Arrays.copyOf(new i1.d[0], 0));
        Bundle bundle = this.f1752c;
        if (bundle != null) {
            bundleF.putAll(bundle);
        }
        if (bundleB != null) {
            bundleF.putAll(bundleB);
        }
        this.f1752c = bundleF;
        this.f1751b = true;
        b();
    }
}
