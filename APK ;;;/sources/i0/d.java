package i0;

import a.C0228d;
import android.os.Bundle;
import androidx.lifecycle.C0264v;
import androidx.lifecycle.EnumC0258o;
import androidx.lifecycle.L;
import androidx.lifecycle.O;
import c0.C0279d;
import f0.C0291a;
import f0.C0299i;
import f0.o;
import f0.v;
import java.util.Arrays;
import p0.C0475a;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0299i f2802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f2803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f2804c;
    public EnumC0258o d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o f2805e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f2806f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bundle f2807g;
    public final C.j h;
    public boolean i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0264v f2808j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public EnumC0258o f2809k;

    public d(C0299i c0299i) {
        this.f2802a = c0299i;
        this.f2803b = c0299i.f2496b;
        this.f2804c = c0299i.f2497c;
        this.d = c0299i.d;
        this.f2805e = c0299i.f2498e;
        this.f2806f = c0299i.f2499f;
        this.f2807g = c0299i.f2500g;
        this.h = new C.j(new C0475a(c0299i, new C0228d(4, c0299i)), 15);
        final int i = 0;
        i1.f fVar = new i1.f(new p1.a() { // from class: i0.b
            @Override // p1.a
            public final Object a() {
                switch (i) {
                    case 0:
                        return new O();
                    default:
                        C0279d c0279d = new C0279d(0);
                        c0279d.a(q1.i.a(c.class), new C0291a(8));
                        return c0279d.b();
                }
            }
        });
        this.f2808j = new C0264v(c0299i);
        this.f2809k = EnumC0258o.f1781b;
        final int i2 = 1;
        new i1.f(new p1.a() { // from class: i0.b
            @Override // p1.a
            public final Object a() {
                switch (i2) {
                    case 0:
                        return new O();
                    default:
                        C0279d c0279d = new C0279d(0);
                        c0279d.a(q1.i.a(c.class), new C0291a(8));
                        return c0279d.b();
                }
            }
        });
    }

    public final Bundle a() {
        Bundle bundle = this.f2804c;
        if (bundle == null) {
            return null;
        }
        Bundle bundleF = Z0.i.f((i1.d[]) Arrays.copyOf(new i1.d[0], 0));
        bundleF.putAll(bundle);
        return bundleF;
    }

    public final void b() {
        if (!this.i) {
            C.j jVar = this.h;
            ((C0475a) jVar.f241b).a();
            this.i = true;
            if (this.f2805e != null) {
                L.d(this.f2802a);
            }
            jVar.F(this.f2807g);
        }
        int iOrdinal = this.d.ordinal();
        int iOrdinal2 = this.f2809k.ordinal();
        C0264v c0264v = this.f2808j;
        if (iOrdinal < iOrdinal2) {
            c0264v.g(this.d);
        } else {
            c0264v.g(this.f2809k);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(q1.i.a(C0299i.class).b());
        sb.append("(" + this.f2806f + ')');
        sb.append(" destination=");
        sb.append(this.f2803b);
        String string = sb.toString();
        q1.d.d(string, "toString(...)");
        return string;
    }
}
