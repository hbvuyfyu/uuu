package Y;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.lifecycle.EnumC0258o;
import java.util.ArrayList;

/* JADX INFO: renamed from: Y.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0201b implements Parcelable {
    public static final Parcelable.Creator<C0201b> CREATOR = new G0.b(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f1263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f1264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f1265c;
    public final int[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1266e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f1267f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f1268g;
    public final int h;
    public final CharSequence i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f1269j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final CharSequence f1270k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f1271l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f1272m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f1273n;

    public C0201b(C0200a c0200a) {
        int size = c0200a.f1242a.size();
        this.f1263a = new int[size * 6];
        if (!c0200a.f1247g) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f1264b = new ArrayList(size);
        this.f1265c = new int[size];
        this.d = new int[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Z z2 = (Z) c0200a.f1242a.get(i2);
            int i3 = i + 1;
            this.f1263a[i] = z2.f1236a;
            ArrayList arrayList = this.f1264b;
            AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = z2.f1237b;
            arrayList.add(abstractComponentCallbacksC0222x != null ? abstractComponentCallbacksC0222x.f1367e : null);
            int[] iArr = this.f1263a;
            iArr[i3] = z2.f1238c ? 1 : 0;
            iArr[i + 2] = z2.d;
            iArr[i + 3] = z2.f1239e;
            int i4 = i + 5;
            iArr[i + 4] = z2.f1240f;
            i += 6;
            iArr[i4] = z2.f1241g;
            this.f1265c[i2] = z2.h.ordinal();
            this.d[i2] = z2.i.ordinal();
        }
        this.f1266e = c0200a.f1246f;
        this.f1267f = c0200a.i;
        this.f1268g = c0200a.f1257s;
        this.h = c0200a.f1248j;
        this.i = c0200a.f1249k;
        this.f1269j = c0200a.f1250l;
        this.f1270k = c0200a.f1251m;
        this.f1271l = c0200a.f1252n;
        this.f1272m = c0200a.f1253o;
        this.f1273n = c0200a.f1254p;
    }

    public final void a(C0200a c0200a) {
        int i = 0;
        int i2 = 0;
        while (true) {
            int[] iArr = this.f1263a;
            boolean z2 = true;
            if (i >= iArr.length) {
                c0200a.f1246f = this.f1266e;
                c0200a.i = this.f1267f;
                c0200a.f1247g = true;
                c0200a.f1248j = this.h;
                c0200a.f1249k = this.i;
                c0200a.f1250l = this.f1269j;
                c0200a.f1251m = this.f1270k;
                c0200a.f1252n = this.f1271l;
                c0200a.f1253o = this.f1272m;
                c0200a.f1254p = this.f1273n;
                return;
            }
            Z z3 = new Z();
            int i3 = i + 1;
            z3.f1236a = iArr[i];
            if (S.H(2)) {
                Log.v("FragmentManager", "Instantiate " + c0200a + " op #" + i2 + " base fragment #" + iArr[i3]);
            }
            z3.h = EnumC0258o.values()[this.f1265c[i2]];
            z3.i = EnumC0258o.values()[this.d[i2]];
            int i4 = i + 2;
            if (iArr[i3] == 0) {
                z2 = false;
            }
            z3.f1238c = z2;
            int i5 = iArr[i4];
            z3.d = i5;
            int i6 = iArr[i + 3];
            z3.f1239e = i6;
            int i7 = i + 5;
            int i8 = iArr[i + 4];
            z3.f1240f = i8;
            i += 6;
            int i9 = iArr[i7];
            z3.f1241g = i9;
            c0200a.f1243b = i5;
            c0200a.f1244c = i6;
            c0200a.d = i8;
            c0200a.f1245e = i9;
            c0200a.b(z3);
            i2++;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.f1263a);
        parcel.writeStringList(this.f1264b);
        parcel.writeIntArray(this.f1265c);
        parcel.writeIntArray(this.d);
        parcel.writeInt(this.f1266e);
        parcel.writeString(this.f1267f);
        parcel.writeInt(this.f1268g);
        parcel.writeInt(this.h);
        TextUtils.writeToParcel(this.i, parcel, 0);
        parcel.writeInt(this.f1269j);
        TextUtils.writeToParcel(this.f1270k, parcel, 0);
        parcel.writeStringList(this.f1271l);
        parcel.writeStringList(this.f1272m);
        parcel.writeInt(this.f1273n ? 1 : 0);
    }

    public C0201b(Parcel parcel) {
        this.f1263a = parcel.createIntArray();
        this.f1264b = parcel.createStringArrayList();
        this.f1265c = parcel.createIntArray();
        this.d = parcel.createIntArray();
        this.f1266e = parcel.readInt();
        this.f1267f = parcel.readString();
        this.f1268g = parcel.readInt();
        this.h = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.i = (CharSequence) creator.createFromParcel(parcel);
        this.f1269j = parcel.readInt();
        this.f1270k = (CharSequence) creator.createFromParcel(parcel);
        this.f1271l = parcel.createStringArrayList();
        this.f1272m = parcel.createStringArrayList();
        this.f1273n = parcel.readInt() != 0;
    }
}
