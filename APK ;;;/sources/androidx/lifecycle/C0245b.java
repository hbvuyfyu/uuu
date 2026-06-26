package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.lifecycle.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0245b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f1766a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f1767b;

    public C0245b(HashMap map) {
        this.f1767b = map;
        for (Map.Entry entry : map.entrySet()) {
            EnumC0257n enumC0257n = (EnumC0257n) entry.getValue();
            List arrayList = (List) this.f1766a.get(enumC0257n);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f1766a.put(enumC0257n, arrayList);
            }
            arrayList.add((C0246c) entry.getKey());
        }
    }

    public static void a(List list, InterfaceC0262t interfaceC0262t, EnumC0257n enumC0257n, InterfaceC0261s interfaceC0261s) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                C0246c c0246c = (C0246c) list.get(size);
                c0246c.getClass();
                try {
                    int i = c0246c.f1768a;
                    Method method = c0246c.f1769b;
                    if (i == 0) {
                        method.invoke(interfaceC0261s, new Object[0]);
                    } else if (i == 1) {
                        method.invoke(interfaceC0261s, interfaceC0262t);
                    } else if (i == 2) {
                        method.invoke(interfaceC0261s, interfaceC0262t, enumC0257n);
                    }
                } catch (IllegalAccessException e2) {
                    throw new RuntimeException(e2);
                } catch (InvocationTargetException e3) {
                    throw new RuntimeException("Failed to call observer method", e3.getCause());
                }
            }
        }
    }
}
