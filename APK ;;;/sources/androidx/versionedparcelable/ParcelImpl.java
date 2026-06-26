package androidx.versionedparcelable;

import G0.b;
import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import u0.C0526b;
import u0.InterfaceC0527c;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"BanParcelableUsage"})
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new b(18);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0527c f1912a;

    public ParcelImpl(Parcel parcel) {
        this.f1912a = new C0526b(parcel).g();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        new C0526b(parcel).i(this.f1912a);
    }
}
