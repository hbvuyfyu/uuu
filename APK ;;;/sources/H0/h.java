package h0;

import Y.AbstractComponentCallbacksC0222x;
import androidx.lifecycle.C0264v;
import androidx.lifecycle.EnumC0258o;
import androidx.lifecycle.InterfaceC0261s;
import androidx.lifecycle.InterfaceC0262t;
import f0.C0299i;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements p1.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f2775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractComponentCallbacksC0222x f2776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0299i f2777c;

    public /* synthetic */ h(j jVar, AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x, C0299i c0299i) {
        this.f2775a = jVar;
        this.f2776b = abstractComponentCallbacksC0222x;
        this.f2777c = c0299i;
    }

    @Override // p1.l
    public final Object c(Object obj) {
        InterfaceC0262t interfaceC0262t = (InterfaceC0262t) obj;
        j jVar = this.f2775a;
        ArrayList arrayList = jVar.f2784g;
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = this.f2776b;
        boolean z2 = false;
        if (arrayList == null || !arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (q1.d.a(((i1.d) it.next()).f2860a, abstractComponentCallbacksC0222x.f1385y)) {
                    z2 = true;
                    break;
                }
            }
        }
        if (interfaceC0262t != null && !z2) {
            C0264v c0264vD = abstractComponentCallbacksC0222x.l().d();
            if (c0264vD.f1790c.compareTo(EnumC0258o.f1782c) >= 0) {
                c0264vD.a((InterfaceC0261s) jVar.i.c(this.f2777c));
            }
        }
        return i1.g.f2869c;
    }
}
