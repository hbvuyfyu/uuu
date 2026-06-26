package m;

import java.util.concurrent.Executors;
import l.AbstractC0437z;

/* JADX INFO: renamed from: m.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0440a extends AbstractC0437z {
    public static volatile C0440a d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f3409c;

    public C0440a(int i) {
        switch (i) {
            case 1:
                this.f3409c = new Object();
                Executors.newFixedThreadPool(4, new ThreadFactoryC0441b());
                break;
            default:
                this.f3409c = new C0440a(1);
                break;
        }
    }

    public static C0440a x() {
        if (d != null) {
            return d;
        }
        synchronized (C0440a.class) {
            try {
                if (d == null) {
                    d = new C0440a(0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return d;
    }
}
