package Y;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class T implements Parcelable {
    public static final Parcelable.Creator<T> CREATOR = new G0.b(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f1209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f1210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0201b[] f1211c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f1212e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f1213f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f1214g;
    public ArrayList h;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.f1209a);
        parcel.writeStringList(this.f1210b);
        parcel.writeTypedArray(this.f1211c, i);
        parcel.writeInt(this.d);
        parcel.writeString(this.f1212e);
        parcel.writeStringList(this.f1213f);
        parcel.writeTypedList(this.f1214g);
        parcel.writeTypedList(this.h);
    }
}
