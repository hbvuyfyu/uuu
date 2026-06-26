package Y;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: renamed from: Y.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0202c implements Parcelable {
    public static final Parcelable.Creator<C0202c> CREATOR = new G0.b(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f1277b;

    public C0202c(ArrayList arrayList, ArrayList arrayList2) {
        this.f1276a = arrayList;
        this.f1277b = arrayList2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.f1276a);
        parcel.writeTypedList(this.f1277b);
    }

    public C0202c(Parcel parcel) {
        this.f1276a = parcel.createStringArrayList();
        this.f1277b = parcel.createTypedArrayList(C0201b.CREATOR);
    }
}
