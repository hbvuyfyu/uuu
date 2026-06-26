package c;

import U.t;
import a.C0229e;
import android.os.Bundle;
import androidx.lifecycle.EnumC0257n;
import androidx.lifecycle.InterfaceC0262t;
import androidx.lifecycle.r;
import java.util.HashMap;

/* JADX INFO: renamed from: c.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0271d implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f1917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0269b f1918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t f1919c;
    public final /* synthetic */ C0229e d;

    public C0271d(C0229e c0229e, String str, InterfaceC0269b interfaceC0269b, t tVar) {
        this.d = c0229e;
        this.f1917a = str;
        this.f1918b = interfaceC0269b;
        this.f1919c = tVar;
    }

    @Override // androidx.lifecycle.r
    public final void a(InterfaceC0262t interfaceC0262t, EnumC0257n enumC0257n) {
        boolean zEquals = EnumC0257n.ON_START.equals(enumC0257n);
        C0229e c0229e = this.d;
        String str = this.f1917a;
        HashMap map = c0229e.f1440e;
        if (!zEquals) {
            if (EnumC0257n.ON_STOP.equals(enumC0257n)) {
                map.remove(str);
                return;
            } else {
                if (EnumC0257n.ON_DESTROY.equals(enumC0257n)) {
                    c0229e.e(str);
                    return;
                }
                return;
            }
        }
        InterfaceC0269b interfaceC0269b = this.f1918b;
        t tVar = this.f1919c;
        map.put(str, new C0273f(tVar, interfaceC0269b));
        HashMap map2 = c0229e.f1441f;
        if (map2.containsKey(str)) {
            Object obj = map2.get(str);
            map2.remove(str);
            interfaceC0269b.b(obj);
        }
        Bundle bundle = c0229e.f1442g;
        C0268a c0268a = (C0268a) bundle.getParcelable(str);
        if (c0268a != null) {
            bundle.remove(str);
            interfaceC0269b.b(tVar.S(c0268a.f1915a, c0268a.f1916b));
        }
    }
}
