package n0;

/* JADX INFO: renamed from: n0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0444a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3508c;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj == null || C0444a.class != obj.getClass()) {
                return false;
            }
            C0444a c0444a = (C0444a) obj;
            int i = this.f3506a;
            if (i != c0444a.f3506a) {
                return false;
            }
            if (i != 8 || Math.abs(this.f3508c - this.f3507b) != 1 || this.f3508c != c0444a.f3507b || this.f3507b != c0444a.f3508c) {
                return this.f3508c == c0444a.f3508c && this.f3507b == c0444a.f3507b;
            }
        }
        return true;
    }

    public final int hashCode() {
        return (((this.f3506a * 31) + this.f3507b) * 31) + this.f3508c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[");
        int i = this.f3506a;
        sb.append(i != 1 ? i != 2 ? i != 4 ? i != 8 ? "??" : "mv" : "up" : "rm" : "add");
        sb.append(",s:");
        sb.append(this.f3507b);
        sb.append("c:");
        sb.append(this.f3508c);
        sb.append(",p:null]");
        return sb.toString();
    }
}
