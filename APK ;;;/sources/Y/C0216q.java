package Y;

import c.AbstractC0270c;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Y.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0216q extends AbstractC0270c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f1328a;

    public C0216q(AtomicReference atomicReference) {
        this.f1328a = atomicReference;
    }

    @Override // c.AbstractC0270c
    public final void a(Object obj) {
        AbstractC0270c abstractC0270c = (AbstractC0270c) this.f1328a.get();
        if (abstractC0270c == null) {
            throw new IllegalStateException("Operation cannot be started before fragment is in created state");
        }
        abstractC0270c.a(obj);
    }
}
