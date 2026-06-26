package androidx.lifecycle;

import Y.C0220v;
import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: androidx.lifecycle.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0250g implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1776a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1778c;

    public C0250g(U.j jVar, r rVar) {
        q1.d.e(jVar, "defaultLifecycleObserver");
        this.f1777b = jVar;
        this.f1778c = rVar;
    }

    @Override // androidx.lifecycle.r
    public final void a(InterfaceC0262t interfaceC0262t, EnumC0257n enumC0257n) {
        switch (this.f1776a) {
            case 0:
                int i = AbstractC0249f.f1775a[enumC0257n.ordinal()];
                U.j jVar = (U.j) this.f1777b;
                switch (i) {
                    case 1:
                        jVar.getClass();
                        break;
                    case 2:
                        jVar.getClass();
                        break;
                    case 3:
                        EmojiCompatInitializer emojiCompatInitializer = jVar.f949b;
                        U.b.a(Looper.getMainLooper()).postDelayed(new U.n(), 500L);
                        jVar.f948a.f(jVar);
                        break;
                    case 4:
                        jVar.getClass();
                        break;
                    case 5:
                        jVar.getClass();
                        break;
                    case 6:
                        jVar.getClass();
                        break;
                    case 7:
                        throw new IllegalArgumentException("ON_ANY must not been send by anybody");
                    default:
                        throw new C0220v();
                }
                r rVar = (r) this.f1778c;
                if (rVar != null) {
                    rVar.a(interfaceC0262t, enumC0257n);
                    return;
                }
                return;
            case 1:
                if (enumC0257n == EnumC0257n.ON_START) {
                    ((C0264v) this.f1777b).f(this);
                    ((C.j) this.f1778c).L();
                    return;
                }
                return;
            default:
                HashMap map = ((C0245b) this.f1778c).f1766a;
                List list = (List) map.get(enumC0257n);
                InterfaceC0261s interfaceC0261s = (InterfaceC0261s) this.f1777b;
                C0245b.a(list, interfaceC0262t, enumC0257n, interfaceC0261s);
                C0245b.a((List) map.get(EnumC0257n.ON_ANY), interfaceC0262t, enumC0257n, interfaceC0261s);
                return;
        }
    }

    public C0250g(InterfaceC0261s interfaceC0261s) {
        this.f1777b = interfaceC0261s;
        C0247d c0247d = C0247d.f1770c;
        Class<?> cls = interfaceC0261s.getClass();
        C0245b c0245b = (C0245b) c0247d.f1771a.get(cls);
        this.f1778c = c0245b == null ? c0247d.a(cls, null) : c0245b;
    }

    public C0250g(C.j jVar, C0264v c0264v) {
        this.f1777b = c0264v;
        this.f1778c = jVar;
    }
}
