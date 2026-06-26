package n0;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: n0.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0463u implements Parcelable {
    public static final Parcelable.Creator<C0463u> CREATOR = new G0.b(15);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3645c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f3643a);
        parcel.writeInt(this.f3644b);
        parcel.writeInt(this.f3645c ? 1 : 0);
    }
}
