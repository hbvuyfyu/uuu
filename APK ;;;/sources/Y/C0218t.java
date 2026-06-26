package Y;

import a.C0229e;
import androidx.lifecycle.C0264v;
import androidx.lifecycle.EnumC0258o;
import c.C0271d;
import c.C0272e;
import c.C0274g;
import c.InterfaceC0269b;
import com.xiaomi.vlive.ui.controller.ControllerFragment;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Y.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0218t extends AbstractC0221w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ A0.c f1331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f1332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ U.t f1333c;
    public final /* synthetic */ InterfaceC0269b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ControllerFragment f1334e;

    public C0218t(ControllerFragment controllerFragment, A0.c cVar, AtomicReference atomicReference, U.t tVar, InterfaceC0269b interfaceC0269b) {
        this.f1334e = controllerFragment;
        this.f1331a = cVar;
        this.f1332b = atomicReference;
        this.f1333c = tVar;
        this.d = interfaceC0269b;
    }

    @Override // Y.AbstractC0221w
    public final void a() {
        StringBuilder sb = new StringBuilder("fragment_");
        ControllerFragment controllerFragment = this.f1334e;
        sb.append(controllerFragment.f1367e);
        sb.append("_rq#");
        sb.append(controllerFragment.f1361S.getAndIncrement());
        String string = sb.toString();
        ControllerFragment controllerFragment2 = (ControllerFragment) this.f1331a.f213b;
        B b2 = controllerFragment2.f1380t;
        C0229e c0229e = (b2 != null ? b2.i : controllerFragment2.G()).f1455j;
        c0229e.getClass();
        C0264v c0264v = controllerFragment.f1356N;
        if (c0264v.f1790c.compareTo(EnumC0258o.d) >= 0) {
            throw new IllegalStateException("LifecycleOwner " + controllerFragment + " is attempting to register while current state is " + c0264v.f1790c + ". LifecycleOwners must call register before they are STARTED.");
        }
        c0229e.d(string);
        HashMap map = c0229e.f1439c;
        C0274g c0274g = (C0274g) map.get(string);
        if (c0274g == null) {
            c0274g = new C0274g(c0264v);
        }
        InterfaceC0269b interfaceC0269b = this.d;
        U.t tVar = this.f1333c;
        C0271d c0271d = new C0271d(c0229e, string, interfaceC0269b, tVar);
        c0274g.f1925a.a(c0271d);
        c0274g.f1926b.add(c0271d);
        map.put(string, c0274g);
        this.f1332b.set(new C0272e(c0229e, string, tVar, 0));
    }
}
