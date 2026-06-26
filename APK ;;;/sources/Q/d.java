package q;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import l.AbstractC0437z;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends AbstractC0437z {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f3709c;
    public final AtomicReferenceFieldUpdater d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f3710e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f3711f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f3712g;

    public d(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f3709c = atomicReferenceFieldUpdater;
        this.d = atomicReferenceFieldUpdater2;
        this.f3710e = atomicReferenceFieldUpdater3;
        this.f3711f = atomicReferenceFieldUpdater4;
        this.f3712g = atomicReferenceFieldUpdater5;
    }

    @Override // l.AbstractC0437z
    public final boolean a(g gVar, C0478c c0478c) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        C0478c c0478c2 = C0478c.f3707b;
        do {
            atomicReferenceFieldUpdater = this.f3711f;
            if (atomicReferenceFieldUpdater.compareAndSet(gVar, c0478c, c0478c2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(gVar) == c0478c);
        return false;
    }

    @Override // l.AbstractC0437z
    public final boolean b(g gVar, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f3712g;
            if (atomicReferenceFieldUpdater.compareAndSet(gVar, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(gVar) == obj);
        return false;
    }

    @Override // l.AbstractC0437z
    public final boolean c(g gVar, f fVar, f fVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f3710e;
            if (atomicReferenceFieldUpdater.compareAndSet(gVar, fVar, fVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(gVar) == fVar);
        return false;
    }

    @Override // l.AbstractC0437z
    public final void r(f fVar, f fVar2) {
        this.d.lazySet(fVar, fVar2);
    }

    @Override // l.AbstractC0437z
    public final void v(f fVar, Thread thread) {
        this.f3709c.lazySet(fVar, thread);
    }
}
