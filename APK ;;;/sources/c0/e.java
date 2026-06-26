package c0;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends AbstractC0278c {
    public e(AbstractC0278c abstractC0278c) {
        q1.d.e(abstractC0278c, "initialExtras");
        LinkedHashMap linkedHashMap = abstractC0278c.f1931a;
        q1.d.e(linkedHashMap, "initialExtras");
        this.f1931a.putAll(linkedHashMap);
    }

    @Override // c0.AbstractC0278c
    public final Object a(InterfaceC0277b interfaceC0277b) {
        return this.f1931a.get(interfaceC0277b);
    }

    public /* synthetic */ e(int i) {
        this(C0276a.f1930b);
    }
}
