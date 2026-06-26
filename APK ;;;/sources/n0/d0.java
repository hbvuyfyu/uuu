package n0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class d0 implements Parcelable {
    public static final Parcelable.Creator<d0> CREATOR = new G0.b(17);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3530c;
    public int[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3531e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f3532f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f3533g;
    public boolean h;
    public boolean i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3534j;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f3528a);
        parcel.writeInt(this.f3529b);
        parcel.writeInt(this.f3530c);
        if (this.f3530c > 0) {
            parcel.writeIntArray(this.d);
        }
        parcel.writeInt(this.f3531e);
        if (this.f3531e > 0) {
            parcel.writeIntArray(this.f3532f);
        }
        parcel.writeInt(this.h ? 1 : 0);
        parcel.writeInt(this.i ? 1 : 0);
        parcel.writeInt(this.f3534j ? 1 : 0);
        parcel.writeList(this.f3533g);
    }
}
