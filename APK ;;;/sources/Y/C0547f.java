package y;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;

/* JADX INFO: renamed from: y.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0547f extends S.b {
    public static final Parcelable.Creator<C0547f> CREATOR = new D0.g(10);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SparseArray f4407c;

    public C0547f(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int i = parcel.readInt();
        int[] iArr = new int[i];
        parcel.readIntArray(iArr);
        Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
        this.f4407c = new SparseArray(i);
        for (int i2 = 0; i2 < i; i2++) {
            this.f4407c.append(iArr[i2], parcelableArray[i2]);
        }
    }

    @Override // S.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        SparseArray sparseArray = this.f4407c;
        int size = sparseArray != null ? sparseArray.size() : 0;
        parcel.writeInt(size);
        int[] iArr = new int[size];
        Parcelable[] parcelableArr = new Parcelable[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = this.f4407c.keyAt(i2);
            parcelableArr[i2] = (Parcelable) this.f4407c.valueAt(i2);
        }
        parcel.writeIntArray(iArr);
        parcel.writeParcelableArray(parcelableArr, i);
    }
}
