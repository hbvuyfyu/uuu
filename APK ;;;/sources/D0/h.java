package D0;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.AbsSavedState;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends S.b {
    public static final Parcelable.Creator<h> CREATOR = new g(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f294c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f295e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f296f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f297g;

    public h(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f294c = parcel.readInt();
        this.d = parcel.readInt();
        this.f295e = parcel.readInt() == 1;
        this.f296f = parcel.readInt() == 1;
        this.f297g = parcel.readInt() == 1;
    }

    @Override // S.b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f294c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.f295e ? 1 : 0);
        parcel.writeInt(this.f296f ? 1 : 0);
        parcel.writeInt(this.f297g ? 1 : 0);
    }

    public h(BottomSheetBehavior bottomSheetBehavior) {
        super(AbsSavedState.EMPTY_STATE);
        this.f294c = bottomSheetBehavior.f1980L;
        this.d = bottomSheetBehavior.f2001e;
        this.f295e = bottomSheetBehavior.f1997b;
        this.f296f = bottomSheetBehavior.f1977I;
        this.f297g = bottomSheetBehavior.f1978J;
    }
}
