package androidx.lifecycle;

import java.lang.reflect.Method;

/* JADX INFO: renamed from: androidx.lifecycle.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0246c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Method f1769b;

    public C0246c(int i, Method method) {
        this.f1768a = i;
        this.f1769b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0246c)) {
            return false;
        }
        C0246c c0246c = (C0246c) obj;
        return this.f1768a == c0246c.f1768a && this.f1769b.getName().equals(c0246c.f1769b.getName());
    }

    public final int hashCode() {
        return this.f1769b.getName().hashCode() + (this.f1768a * 31);
    }
}
