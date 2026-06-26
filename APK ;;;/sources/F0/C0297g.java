package f0;

import android.os.Bundle;
import l.AbstractC0437z;

/* JADX INFO: renamed from: f0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0297g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0284A f2490b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f2491c = null;

    public C0297g(int i) {
        this.f2489a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0297g)) {
            return false;
        }
        C0297g c0297g = (C0297g) obj;
        if (this.f2489a != c0297g.f2489a || !q1.d.a(this.f2490b, c0297g.f2490b)) {
            return false;
        }
        Bundle bundle = this.f2491c;
        Bundle bundle2 = c0297g.f2491c;
        if (q1.d.a(bundle, bundle2)) {
            return true;
        }
        return (bundle == null || bundle2 == null || !AbstractC0437z.g(bundle, bundle2)) ? false : true;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f2489a) * 31;
        C0284A c0284a = this.f2490b;
        int iHashCode2 = iHashCode + (c0284a != null ? c0284a.hashCode() : 0);
        Bundle bundle = this.f2491c;
        if (bundle != null) {
            return AbstractC0437z.h(bundle) + (iHashCode2 * 31);
        }
        return iHashCode2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(C0297g.class.getSimpleName());
        sb.append("(0x");
        sb.append(Integer.toHexString(this.f2489a));
        sb.append(")");
        if (this.f2490b != null) {
            sb.append(" navOptions=");
            sb.append(this.f2490b);
        }
        String string = sb.toString();
        q1.d.d(string, "toString(...)");
        return string;
    }
}
