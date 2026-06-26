package androidx.lifecycle;

/* JADX INFO: loaded from: classes2.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B f1798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1800c = -1;
    public final /* synthetic */ A d;

    public z(A a2, B b2) {
        this.d = a2;
        this.f1798a = b2;
    }

    public final void b(boolean z2) {
        if (z2 == this.f1799b) {
            return;
        }
        this.f1799b = z2;
        int i = z2 ? 1 : -1;
        A a2 = this.d;
        int i2 = a2.f1732c;
        a2.f1732c = i + i2;
        if (!a2.d) {
            a2.d = true;
            while (true) {
                try {
                    int i3 = a2.f1732c;
                    if (i2 == i3) {
                        break;
                    } else {
                        i2 = i3;
                    }
                } finally {
                    a2.d = false;
                }
            }
        }
        if (this.f1799b) {
            a2.c(this);
        }
    }

    public void c() {
    }

    public boolean d(InterfaceC0262t interfaceC0262t) {
        return false;
    }

    public abstract boolean e();
}
