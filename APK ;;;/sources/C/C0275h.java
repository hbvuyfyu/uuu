package c;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: c.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0275h implements Parcelable {
    public static final Parcelable.Creator<C0275h> CREATOR = new G0.b(9);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IntentSender f1927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Intent f1928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1929c;
    public final int d;

    public C0275h(IntentSender intentSender, Intent intent, int i, int i2) {
        this.f1927a = intentSender;
        this.f1928b = intent;
        this.f1929c = i;
        this.d = i2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        q1.d.e(parcel, "dest");
        parcel.writeParcelable(this.f1927a, i);
        parcel.writeParcelable(this.f1928b, i);
        parcel.writeInt(this.f1929c);
        parcel.writeInt(this.d);
    }
}
