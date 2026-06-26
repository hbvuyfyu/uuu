package w1;

import java.util.Iterator;
import p1.l;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f4373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f4374c;

    public /* synthetic */ h(Object obj, l lVar, int i) {
        this.f4372a = i;
        this.f4373b = obj;
        this.f4374c = lVar;
    }

    @Override // w1.e
    public final Iterator iterator() {
        switch (this.f4372a) {
            case 0:
                return new c(this);
            case 1:
                return new i(this);
            default:
                return new d(this);
        }
    }
}
