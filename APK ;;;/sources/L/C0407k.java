package l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: l.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0407k implements Parcelable {
    public static final Parcelable.Creator<C0407k> CREATOR = new G0.b(13);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3274a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f3274a);
    }
}
