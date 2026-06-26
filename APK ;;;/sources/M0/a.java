package M0;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends S.b {
    public static final Parcelable.Creator<a> CREATOR = new D0.g(2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f602c;

    public a(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f602c = parcel.readInt() == 1;
    }

    @Override // S.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f602c ? 1 : 0);
    }
}
