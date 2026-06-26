package Y;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.lifecycle.EnumC0258o;

/* JADX INFO: loaded from: classes2.dex */
public final class X implements Parcelable {
    public static final Parcelable.Creator<X> CREATOR = new G0.b(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f1223c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1224e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f1225f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f1226g;
    public final boolean h;
    public final boolean i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f1227j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f1228k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f1229l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f1230m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f1231n;

    public X(AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x) {
        this.f1221a = abstractComponentCallbacksC0222x.getClass().getName();
        this.f1222b = abstractComponentCallbacksC0222x.f1367e;
        this.f1223c = abstractComponentCallbacksC0222x.f1374n;
        this.d = abstractComponentCallbacksC0222x.f1383w;
        this.f1224e = abstractComponentCallbacksC0222x.f1384x;
        this.f1225f = abstractComponentCallbacksC0222x.f1385y;
        this.f1226g = abstractComponentCallbacksC0222x.f1345B;
        this.h = abstractComponentCallbacksC0222x.f1372l;
        this.i = abstractComponentCallbacksC0222x.f1344A;
        this.f1227j = abstractComponentCallbacksC0222x.f1386z;
        this.f1228k = abstractComponentCallbacksC0222x.f1355M.ordinal();
        this.f1229l = abstractComponentCallbacksC0222x.h;
        this.f1230m = abstractComponentCallbacksC0222x.i;
        this.f1231n = abstractComponentCallbacksC0222x.f1350H;
    }

    public final AbstractComponentCallbacksC0222x a(K k2) {
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222xA = k2.a(this.f1221a);
        abstractComponentCallbacksC0222xA.f1367e = this.f1222b;
        abstractComponentCallbacksC0222xA.f1374n = this.f1223c;
        abstractComponentCallbacksC0222xA.f1376p = true;
        abstractComponentCallbacksC0222xA.f1383w = this.d;
        abstractComponentCallbacksC0222xA.f1384x = this.f1224e;
        abstractComponentCallbacksC0222xA.f1385y = this.f1225f;
        abstractComponentCallbacksC0222xA.f1345B = this.f1226g;
        abstractComponentCallbacksC0222xA.f1372l = this.h;
        abstractComponentCallbacksC0222xA.f1344A = this.i;
        abstractComponentCallbacksC0222xA.f1386z = this.f1227j;
        abstractComponentCallbacksC0222xA.f1355M = EnumC0258o.values()[this.f1228k];
        abstractComponentCallbacksC0222xA.h = this.f1229l;
        abstractComponentCallbacksC0222xA.i = this.f1230m;
        abstractComponentCallbacksC0222xA.f1350H = this.f1231n;
        return abstractComponentCallbacksC0222xA;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f1221a);
        sb.append(" (");
        sb.append(this.f1222b);
        sb.append(")}:");
        if (this.f1223c) {
            sb.append(" fromLayout");
        }
        int i = this.f1224e;
        if (i != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(i));
        }
        String str = this.f1225f;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(str);
        }
        if (this.f1226g) {
            sb.append(" retainInstance");
        }
        if (this.h) {
            sb.append(" removing");
        }
        if (this.i) {
            sb.append(" detached");
        }
        if (this.f1227j) {
            sb.append(" hidden");
        }
        String str2 = this.f1229l;
        if (str2 != null) {
            sb.append(" targetWho=");
            sb.append(str2);
            sb.append(" targetRequestCode=");
            sb.append(this.f1230m);
        }
        if (this.f1231n) {
            sb.append(" userVisibleHint");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f1221a);
        parcel.writeString(this.f1222b);
        parcel.writeInt(this.f1223c ? 1 : 0);
        parcel.writeInt(this.d);
        parcel.writeInt(this.f1224e);
        parcel.writeString(this.f1225f);
        parcel.writeInt(this.f1226g ? 1 : 0);
        parcel.writeInt(this.h ? 1 : 0);
        parcel.writeInt(this.i ? 1 : 0);
        parcel.writeInt(this.f1227j ? 1 : 0);
        parcel.writeInt(this.f1228k);
        parcel.writeString(this.f1229l);
        parcel.writeInt(this.f1230m);
        parcel.writeInt(this.f1231n ? 1 : 0);
    }

    public X(Parcel parcel) {
        this.f1221a = parcel.readString();
        this.f1222b = parcel.readString();
        this.f1223c = parcel.readInt() != 0;
        this.d = parcel.readInt();
        this.f1224e = parcel.readInt();
        this.f1225f = parcel.readString();
        this.f1226g = parcel.readInt() != 0;
        this.h = parcel.readInt() != 0;
        this.i = parcel.readInt() != 0;
        this.f1227j = parcel.readInt() != 0;
        this.f1228k = parcel.readInt();
        this.f1229l = parcel.readString();
        this.f1230m = parcel.readInt();
        this.f1231n = parcel.readInt() != 0;
    }
}
