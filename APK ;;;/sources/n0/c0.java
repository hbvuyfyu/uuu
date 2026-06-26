package n0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class c0 implements Parcelable {
    public static final Parcelable.Creator<c0> CREATOR = new G0.b(16);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f3523c;
    public boolean d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "FullSpanItem{mPosition=" + this.f3521a + ", mGapDir=" + this.f3522b + ", mHasUnwantedGapAfter=" + this.d + ", mGapPerSpan=" + Arrays.toString(this.f3523c) + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f3521a);
        parcel.writeInt(this.f3522b);
        parcel.writeInt(this.d ? 1 : 0);
        int[] iArr = this.f3523c;
        if (iArr == null || iArr.length <= 0) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(iArr.length);
            parcel.writeIntArray(this.f3523c);
        }
    }
}
