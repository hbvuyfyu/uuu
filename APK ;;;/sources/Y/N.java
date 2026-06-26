package Y;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class N implements Parcelable {
    public static final Parcelable.Creator<N> CREATOR = new G0.b(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f1165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1166b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f1165a);
        parcel.writeInt(this.f1166b);
    }
}
