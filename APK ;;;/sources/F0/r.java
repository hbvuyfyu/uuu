package f0;

import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.EnumC0257n;
import androidx.lifecycle.InterfaceC0262t;
import f0.C0299i;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r implements p1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2520b;

    public /* synthetic */ r(int i, Object obj) {
        this.f2519a = i;
        this.f2520b = obj;
    }

    @Override // p1.l
    public final Object c(Object obj) {
        switch (this.f2519a) {
            case 0:
                q1.d.e((String) obj, "argName");
                q1.d.e((Bundle) this.f2520b, "source");
                return Boolean.valueOf(!r1.containsKey(r2));
            case 1:
                q1.d.e((String) obj, "key");
                q1.d.e((Bundle) this.f2520b, "source");
                return Boolean.valueOf(!r1.containsKey(r2));
            default:
                final C0299i c0299i = (C0299i) obj;
                q1.d.e(c0299i, "entry");
                final h0.j jVar = (h0.j) this.f2520b;
                return new androidx.lifecycle.r() { // from class: h0.f
                    @Override // androidx.lifecycle.r
                    public final void a(InterfaceC0262t interfaceC0262t, EnumC0257n enumC0257n) {
                        EnumC0257n enumC0257n2 = EnumC0257n.ON_RESUME;
                        j jVar2 = jVar;
                        C0299i c0299i2 = c0299i;
                        if (enumC0257n == enumC0257n2 && ((List) ((y1.c) ((y1.a) jVar2.b().f2512e.f213b)).a()).contains(c0299i2)) {
                            if (j.n()) {
                                Log.v("FragmentNavigator", "Marking transition complete for entry " + c0299i2 + " due to fragment " + interfaceC0262t + " view lifecycle reaching RESUMED");
                            }
                            jVar2.b().c(c0299i2);
                        }
                        if (enumC0257n == EnumC0257n.ON_DESTROY) {
                            jVar2.getClass();
                            if (j.n()) {
                                Log.v("FragmentNavigator", "Marking transition complete for entry " + c0299i2 + " due to fragment " + interfaceC0262t + " view lifecycle reaching DESTROYED");
                            }
                            jVar2.b().c(c0299i2);
                        }
                    }
                };
        }
    }
}
