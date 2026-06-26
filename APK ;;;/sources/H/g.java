package H;

import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f370b = new g(new h(f.a(new Locale[0])));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f371a;

    public g(h hVar) {
        this.f371a = hVar;
    }

    public static g a(String str) {
        if (str == null || str.isEmpty()) {
            return f370b;
        }
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            localeArr[i] = e.a(strArrSplit[i]);
        }
        return new g(new h(f.a(localeArr)));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.f371a.equals(((g) obj).f371a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f371a.f372a.hashCode();
    }

    public final String toString() {
        return this.f371a.f372a.toString();
    }
}
