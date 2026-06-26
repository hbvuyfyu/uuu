package androidx.lifecycle;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: androidx.lifecycle.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0247d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0247d f1770c = new C0247d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f1771a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f1772b = new HashMap();

    public static void b(HashMap map, C0246c c0246c, EnumC0257n enumC0257n, Class cls) {
        EnumC0257n enumC0257n2 = (EnumC0257n) map.get(c0246c);
        if (enumC0257n2 == null || enumC0257n == enumC0257n2) {
            if (enumC0257n2 == null) {
                map.put(c0246c, enumC0257n);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + c0246c.f1769b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + enumC0257n2 + ", new value " + enumC0257n);
    }

    public final C0245b a(Class cls, Method[] methodArr) {
        int i;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        HashMap map2 = this.f1771a;
        if (superclass != null) {
            C0245b c0245bA = (C0245b) map2.get(superclass);
            if (c0245bA == null) {
                c0245bA = a(superclass, null);
            }
            map.putAll(c0245bA.f1767b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            C0245b c0245bA2 = (C0245b) map2.get(cls2);
            if (c0245bA2 == null) {
                c0245bA2 = a(cls2, null);
            }
            for (Map.Entry entry : c0245bA2.f1767b.entrySet()) {
                b(map, (C0246c) entry.getKey(), (EnumC0257n) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e2) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e2);
            }
        }
        boolean z2 = false;
        for (Method method : methodArr) {
            C c2 = (C) method.getAnnotation(C.class);
            if (c2 != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!InterfaceC0262t.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i = 1;
                }
                EnumC0257n enumC0257nValue = c2.value();
                if (parameterTypes.length > 1) {
                    if (!EnumC0257n.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (enumC0257nValue != EnumC0257n.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                b(map, new C0246c(i, method), enumC0257nValue, cls);
                z2 = true;
            }
        }
        C0245b c0245b = new C0245b(map);
        map2.put(cls, c0245b);
        this.f1772b.put(cls, Boolean.valueOf(z2));
        return c0245b;
    }
}
