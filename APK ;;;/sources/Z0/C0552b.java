package z0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* JADX INFO: renamed from: z0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0552b implements Parcelable {
    public static final Parcelable.Creator<C0552b> CREATOR = new G0.b(19);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public Integer f4429A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public Integer f4430B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public Integer f4431C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public Boolean f4432D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Integer f4434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Integer f4435c;
    public Integer d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Integer f4436e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Integer f4437f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Integer f4438g;
    public Integer h;
    public int i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f4439j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4440k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4441l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4442m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Locale f4443n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f4444o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f4445p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4446q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4447r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Integer f4448s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Boolean f4449t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Integer f4450u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Integer f4451v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Integer f4452w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Integer f4453x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Integer f4454y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Integer f4455z;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f4433a);
        parcel.writeSerializable(this.f4434b);
        parcel.writeSerializable(this.f4435c);
        parcel.writeSerializable(this.d);
        parcel.writeSerializable(this.f4436e);
        parcel.writeSerializable(this.f4437f);
        parcel.writeSerializable(this.f4438g);
        parcel.writeSerializable(this.h);
        parcel.writeInt(this.i);
        parcel.writeString(this.f4439j);
        parcel.writeInt(this.f4440k);
        parcel.writeInt(this.f4441l);
        parcel.writeInt(this.f4442m);
        String str = this.f4444o;
        parcel.writeString(str != null ? str.toString() : null);
        CharSequence charSequence = this.f4445p;
        parcel.writeString(charSequence != null ? charSequence.toString() : null);
        parcel.writeInt(this.f4446q);
        parcel.writeSerializable(this.f4448s);
        parcel.writeSerializable(this.f4450u);
        parcel.writeSerializable(this.f4451v);
        parcel.writeSerializable(this.f4452w);
        parcel.writeSerializable(this.f4453x);
        parcel.writeSerializable(this.f4454y);
        parcel.writeSerializable(this.f4455z);
        parcel.writeSerializable(this.f4431C);
        parcel.writeSerializable(this.f4429A);
        parcel.writeSerializable(this.f4430B);
        parcel.writeSerializable(this.f4449t);
        parcel.writeSerializable(this.f4443n);
        parcel.writeSerializable(this.f4432D);
    }
}
