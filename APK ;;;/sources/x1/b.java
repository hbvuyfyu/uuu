package x1;

import L.C0182l;
import j1.q;
import java.util.Iterator;
import java.util.regex.Matcher;
import l.AbstractC0437z;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends j1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0182l f4390a;

    public b(C0182l c0182l) {
        this.f4390a = c0182l;
    }

    @Override // j1.b
    public final int a() {
        return ((Matcher) this.f4390a.f543b).groupCount() + 1;
    }

    public final a b(int i) {
        C0182l c0182l = this.f4390a;
        Matcher matcher = (Matcher) c0182l.f543b;
        u1.c cVarW = AbstractC0437z.w(matcher.start(i), matcher.end(i));
        if (cVarW.f4129a < 0) {
            return null;
        }
        String strGroup = ((Matcher) c0182l.f543b).group(i);
        q1.d.d(strGroup, "group(...)");
        return new a(strGroup, cVarW);
    }

    @Override // j1.b, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof a) {
            return super.contains((a) obj);
        }
        return false;
    }

    @Override // j1.b, java.util.Collection
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new w1.i(new w1.h(new q(0, new u1.c(0, a() - 1, 1)), new j1.a(this, 1), 1));
    }
}
