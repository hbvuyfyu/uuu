package l;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* JADX INFO: renamed from: l.Q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0371Q extends View.BaseSavedState {
    public static final Parcelable.Creator<C0371Q> CREATOR = new G0.b(14);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3200a;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.f3200a ? (byte) 1 : (byte) 0);
    }
}
