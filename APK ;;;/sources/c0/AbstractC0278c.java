package c0;

import java.util.LinkedHashMap;

/* JADX INFO: renamed from: c0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0278c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f1931a = new LinkedHashMap();

    public abstract Object a(InterfaceC0277b interfaceC0277b);

    public final boolean equals(Object obj) {
        return (obj instanceof AbstractC0278c) && q1.d.a(this.f1931a, ((AbstractC0278c) obj).f1931a);
    }

    public final int hashCode() {
        return this.f1931a.hashCode();
    }

    public final String toString() {
        return "CreationExtras(extras=" + this.f1931a + ')';
    }
}
