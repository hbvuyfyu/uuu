package a;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class u implements p1.a, q1.c, Serializable, i1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient u f1485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f1487c = false;
    public final int d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1488e;

    public u(int i, Object obj) {
        this.f1488e = i;
        this.f1486b = obj;
    }

    @Override // p1.a
    public final Object a() {
        switch (this.f1488e) {
            case 0:
                ((v) this.f1486b).c();
                break;
            default:
                ((v) this.f1486b).c();
                break;
        }
        return i1.g.f2869c;
    }

    @Override // q1.c
    public final int b() {
        return 0;
    }

    public final q1.a d() {
        if (!this.f1487c) {
            return q1.i.a(v.class);
        }
        q1.i.f3733a.getClass();
        return new q1.f();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u) {
            u uVar = (u) obj;
            uVar.getClass();
            return this.d == uVar.d && this.f1486b.equals(uVar.f1486b) && d().equals(uVar.d());
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar2 = this.f1485a;
        if (uVar2 == null) {
            q1.i.f3733a.getClass();
            this.f1485a = this;
        } else {
            this = uVar2;
        }
        return obj.equals(this);
    }

    public final int hashCode() {
        d();
        return (((d().hashCode() * 31) + 986734966) * 31) + 1065238079;
    }

    public final String toString() {
        u uVar = this.f1485a;
        if (uVar == null) {
            q1.i.f3733a.getClass();
            this.f1485a = this;
            uVar = this;
        }
        return uVar != this ? uVar.toString() : "function updateEnabledCallbacks (Kotlin reflection is not available)";
    }
}
