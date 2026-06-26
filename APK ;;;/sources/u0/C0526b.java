package u0;

import android.os.Parcel;
import android.util.SparseIntArray;
import o.f;

/* JADX INFO: renamed from: u0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0526b extends AbstractC0525a {
    public final SparseIntArray d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Parcel f4124e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4125f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4126g;
    public final String h;
    public int i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4127j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4128k;

    public C0526b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new f(0), new f(0), new f(0));
    }

    @Override // u0.AbstractC0525a
    public final C0526b a() {
        Parcel parcel = this.f4124e;
        int iDataPosition = parcel.dataPosition();
        int i = this.f4127j;
        if (i == this.f4125f) {
            i = this.f4126g;
        }
        return new C0526b(parcel, iDataPosition, i, this.h + "  ", this.f4121a, this.f4122b, this.f4123c);
    }

    @Override // u0.AbstractC0525a
    public final boolean e(int i) {
        while (this.f4127j < this.f4126g) {
            int i2 = this.f4128k;
            if (i2 == i) {
                return true;
            }
            if (String.valueOf(i2).compareTo(String.valueOf(i)) > 0) {
                return false;
            }
            int i3 = this.f4127j;
            Parcel parcel = this.f4124e;
            parcel.setDataPosition(i3);
            int i4 = parcel.readInt();
            this.f4128k = parcel.readInt();
            this.f4127j += i4;
        }
        return this.f4128k == i;
    }

    @Override // u0.AbstractC0525a
    public final void h(int i) {
        int i2 = this.i;
        SparseIntArray sparseIntArray = this.d;
        Parcel parcel = this.f4124e;
        if (i2 >= 0) {
            int i3 = sparseIntArray.get(i2);
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i3);
            parcel.writeInt(iDataPosition - i3);
            parcel.setDataPosition(iDataPosition);
        }
        this.i = i;
        sparseIntArray.put(i, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i);
    }

    public C0526b(Parcel parcel, int i, int i2, String str, f fVar, f fVar2, f fVar3) {
        super(fVar, fVar2, fVar3);
        this.d = new SparseIntArray();
        this.i = -1;
        this.f4128k = -1;
        this.f4124e = parcel;
        this.f4125f = i;
        this.f4126g = i2;
        this.f4127j = i;
        this.h = str;
    }
}
