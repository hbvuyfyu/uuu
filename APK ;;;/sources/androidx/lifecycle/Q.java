package androidx.lifecycle;

import d0.C0280a;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0280a f1760a = new C0280a();

    public final void a() {
        C0280a c0280a = this.f1760a;
        if (c0280a != null && !c0280a.d) {
            c0280a.d = true;
            synchronized (c0280a.f2358a) {
                try {
                    Iterator it = c0280a.f2359b.values().iterator();
                    while (it.hasNext()) {
                        C0280a.a((AutoCloseable) it.next());
                    }
                    Iterator it2 = c0280a.f2360c.iterator();
                    while (it2.hasNext()) {
                        C0280a.a((AutoCloseable) it2.next());
                    }
                    c0280a.f2360c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        b();
    }

    public void b() {
    }
}
