package u1;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends a {
    public static final c d = new c(1, 0, 1);

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        if (isEmpty() && ((c) obj).isEmpty()) {
            return true;
        }
        c cVar = (c) obj;
        if (this.f4129a == cVar.f4129a) {
            return this.f4130b == cVar.f4130b;
        }
        return false;
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f4129a * 31) + this.f4130b;
    }

    public final boolean isEmpty() {
        return this.f4129a > this.f4130b;
    }

    public final String toString() {
        return this.f4129a + ".." + this.f4130b;
    }
}
