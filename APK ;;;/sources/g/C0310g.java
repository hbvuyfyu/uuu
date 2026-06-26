package g;

import android.os.Bundle;
import com.xiaomi.vlive.MainActivity;
import java.util.Arrays;
import java.util.LinkedHashSet;
import l.AbstractC0437z;
import o0.InterfaceC0472c;

/* JADX INFO: renamed from: g.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0310g implements InterfaceC0472c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2722a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2723b;

    public C0310g(C.j jVar) {
        q1.d.e(jVar, "registry");
        this.f2723b = new LinkedHashSet();
        jVar.I("androidx.savedstate.Restarter", this);
    }

    @Override // o0.InterfaceC0472c
    public final Bundle a() {
        switch (this.f2722a) {
            case 0:
                Bundle bundle = new Bundle();
                ((MainActivity) this.f2723b).l().getClass();
                return bundle;
            default:
                Bundle bundleF = Z0.i.f((i1.d[]) Arrays.copyOf(new i1.d[0], 0));
                AbstractC0437z.u(bundleF, "classes_to_restore", j1.j.y0((LinkedHashSet) this.f2723b));
                return bundleF;
        }
    }

    public C0310g(MainActivity mainActivity) {
        this.f2723b = mainActivity;
    }
}
