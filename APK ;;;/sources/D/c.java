package D;

import android.graphics.Insets;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f273e = new c(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f276c;
    public final int d;

    public c(int i, int i2, int i3, int i4) {
        this.f274a = i;
        this.f275b = i2;
        this.f276c = i3;
        this.d = i4;
    }

    public static c a(c cVar, c cVar2) {
        return b(Math.max(cVar.f274a, cVar2.f274a), Math.max(cVar.f275b, cVar2.f275b), Math.max(cVar.f276c, cVar2.f276c), Math.max(cVar.d, cVar2.d));
    }

    public static c b(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? f273e : new c(i, i2, i3, i4);
    }

    public static c c(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets d() {
        return b.a(this.f274a, this.f275b, this.f276c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return this.d == cVar.d && this.f274a == cVar.f274a && this.f276c == cVar.f276c && this.f275b == cVar.f275b;
    }

    public final int hashCode() {
        return (((((this.f274a * 31) + this.f275b) * 31) + this.f276c) * 31) + this.d;
    }

    public final String toString() {
        return "Insets{left=" + this.f274a + ", top=" + this.f275b + ", right=" + this.f276c + ", bottom=" + this.d + '}';
    }
}
