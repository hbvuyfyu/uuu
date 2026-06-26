package c;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: c.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0268a implements Parcelable {
    public static final Parcelable.Creator<C0268a> CREATOR = new G0.b(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Intent f1916b;

    public C0268a(int i, Intent intent) {
        this.f1915a = i;
        this.f1916b = intent;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActivityResult{resultCode=");
        int i = this.f1915a;
        sb.append(i != -1 ? i != 0 ? String.valueOf(i) : "RESULT_CANCELED" : "RESULT_OK");
        sb.append(", data=");
        sb.append(this.f1916b);
        sb.append('}');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f1915a);
        Intent intent = this.f1916b;
        parcel.writeInt(intent == null ? 0 : 1);
        if (intent != null) {
            intent.writeToParcel(parcel, i);
        }
    }

    public C0268a(Parcel parcel) {
        this.f1915a = parcel.readInt();
        this.f1916b = parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel);
    }
}
