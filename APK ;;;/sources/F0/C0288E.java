package f0;

import android.os.Bundle;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: renamed from: f0.E, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0288E extends H {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Class f2460r;

    public C0288E(Class cls) {
        super(true);
        if (Parcelable.class.isAssignableFrom(cls) || Serializable.class.isAssignableFrom(cls)) {
            this.f2460r = cls;
            return;
        }
        throw new IllegalArgumentException((cls + " does not implement Parcelable or Serializable.").toString());
    }

    @Override // f0.H
    public final Object a(Bundle bundle, String str) {
        q1.d.e(bundle, "bundle");
        return bundle.get(str);
    }

    @Override // f0.H
    public final String b() {
        return this.f2460r.getName();
    }

    @Override // f0.H
    public final Object d(String str) {
        q1.d.e(str, "value");
        throw new UnsupportedOperationException("Parcelables don't support default values.");
    }

    @Override // f0.H
    public final void e(Bundle bundle, String str, Object obj) {
        q1.d.e(str, "key");
        this.f2460r.cast(obj);
        if (obj == null || (obj instanceof Parcelable)) {
            bundle.putParcelable(str, (Parcelable) obj);
        } else if (obj instanceof Serializable) {
            bundle.putSerializable(str, (Serializable) obj);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C0288E.class.equals(obj.getClass())) {
            return false;
        }
        return q1.d.a(this.f2460r, ((C0288E) obj).f2460r);
    }

    public final int hashCode() {
        return this.f2460r.hashCode();
    }
}
