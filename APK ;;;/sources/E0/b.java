package E0;

import D0.g;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends S.b {
    public static final Parcelable.Creator<b> CREATOR = new g(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f304c;

    public b(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        if (classLoader == null) {
            b.class.getClassLoader();
        }
        this.f304c = parcel.readInt() == 1;
    }

    @Override // S.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f304c ? 1 : 0);
    }
}
