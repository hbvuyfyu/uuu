package f0;

import android.os.Bundle;
import android.os.Parcelable;

/* JADX INFO: renamed from: f0.D, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0287D extends H {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Class f2459r;

    public C0287D(Class cls) {
        super(true);
        if (!Parcelable.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException((cls + " does not implement Parcelable.").toString());
        }
        try {
            this.f2459r = Class.forName("[L" + cls.getName() + ';');
        } catch (ClassNotFoundException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // f0.H
    public final Object a(Bundle bundle, String str) {
        q1.d.e(bundle, "bundle");
        return (Parcelable[]) bundle.get(str);
    }

    @Override // f0.H
    public final String b() {
        return this.f2459r.getName();
    }

    @Override // f0.H
    public final Object d(String str) {
        q1.d.e(str, "value");
        throw new UnsupportedOperationException("Arrays don't support default values.");
    }

    @Override // f0.H
    public final void e(Bundle bundle, String str, Object obj) {
        Parcelable[] parcelableArr = (Parcelable[]) obj;
        q1.d.e(str, "key");
        this.f2459r.cast(parcelableArr);
        bundle.putParcelableArray(str, parcelableArr);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C0287D.class.equals(obj.getClass())) {
            return false;
        }
        return q1.d.a(this.f2459r, ((C0287D) obj).f2459r);
    }

    public final int hashCode() {
        return this.f2459r.hashCode();
    }
}
