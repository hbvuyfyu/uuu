package G0;

import M0.f;
import O0.g;
import R.k;
import Y.C0201b;
import Y.C0202c;
import Y.N;
import Y.T;
import Y.X;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;
import c.C0268a;
import c.C0275h;
import com.google.android.material.datepicker.n;
import java.util.ArrayList;
import java.util.Locale;
import l.C0371Q;
import l.C0407k;
import n0.C0463u;
import n0.c0;
import n0.d0;
import z0.C0552b;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f342a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f342a) {
            case 0:
                c cVar = new c(parcel);
                cVar.f343a = ((Integer) parcel.readValue(c.class.getClassLoader())).intValue();
                return cVar;
            case 1:
                g gVar = new g();
                gVar.f751a = parcel.readInt();
                gVar.f752b = (f) parcel.readParcelable(g.class.getClassLoader());
                return gVar;
            case 2:
                k kVar = new k(parcel);
                kVar.f805a = parcel.readInt();
                return kVar;
            case 3:
                return new C0201b(parcel);
            case 4:
                return new C0202c(parcel);
            case 5:
                N n2 = new N();
                n2.f1165a = parcel.readString();
                n2.f1166b = parcel.readInt();
                return n2;
            case 6:
                T t2 = new T();
                t2.f1212e = null;
                t2.f1213f = new ArrayList();
                t2.f1214g = new ArrayList();
                t2.f1209a = parcel.createStringArrayList();
                t2.f1210b = parcel.createStringArrayList();
                t2.f1211c = (C0201b[]) parcel.createTypedArray(C0201b.CREATOR);
                t2.d = parcel.readInt();
                t2.f1212e = parcel.readString();
                t2.f1213f = parcel.createStringArrayList();
                t2.f1214g = parcel.createTypedArrayList(C0202c.CREATOR);
                t2.h = parcel.createTypedArrayList(N.CREATOR);
                return t2;
            case 7:
                return new X(parcel);
            case 8:
                return new C0268a(parcel);
            case 9:
                q1.d.e(parcel, "inParcel");
                Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                q1.d.b(parcelable);
                return new C0275h((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 10:
                return new com.google.android.material.datepicker.b((n) parcel.readParcelable(n.class.getClassLoader()), (n) parcel.readParcelable(n.class.getClassLoader()), (com.google.android.material.datepicker.d) parcel.readParcelable(com.google.android.material.datepicker.d.class.getClassLoader()), (n) parcel.readParcelable(n.class.getClassLoader()), parcel.readInt());
            case 11:
                return new com.google.android.material.datepicker.d(parcel.readLong());
            case 12:
                return n.a(parcel.readInt(), parcel.readInt());
            case 13:
                C0407k c0407k = new C0407k();
                c0407k.f3274a = parcel.readInt();
                return c0407k;
            case 14:
                C0371Q c0371q = new C0371Q(parcel);
                c0371q.f3200a = parcel.readByte() != 0;
                return c0371q;
            case 15:
                C0463u c0463u = new C0463u();
                c0463u.f3643a = parcel.readInt();
                c0463u.f3644b = parcel.readInt();
                c0463u.f3645c = parcel.readInt() == 1;
                return c0463u;
            case 16:
                c0 c0Var = new c0();
                c0Var.f3521a = parcel.readInt();
                c0Var.f3522b = parcel.readInt();
                c0Var.d = parcel.readInt() == 1;
                int i = parcel.readInt();
                if (i > 0) {
                    int[] iArr = new int[i];
                    c0Var.f3523c = iArr;
                    parcel.readIntArray(iArr);
                }
                return c0Var;
            case 17:
                d0 d0Var = new d0();
                d0Var.f3528a = parcel.readInt();
                d0Var.f3529b = parcel.readInt();
                int i2 = parcel.readInt();
                d0Var.f3530c = i2;
                if (i2 > 0) {
                    int[] iArr2 = new int[i2];
                    d0Var.d = iArr2;
                    parcel.readIntArray(iArr2);
                }
                int i3 = parcel.readInt();
                d0Var.f3531e = i3;
                if (i3 > 0) {
                    int[] iArr3 = new int[i3];
                    d0Var.f3532f = iArr3;
                    parcel.readIntArray(iArr3);
                }
                d0Var.h = parcel.readInt() == 1;
                d0Var.i = parcel.readInt() == 1;
                d0Var.f3534j = parcel.readInt() == 1;
                d0Var.f3533g = parcel.readArrayList(c0.class.getClassLoader());
                return d0Var;
            case 18:
                return new ParcelImpl(parcel);
            default:
                C0552b c0552b = new C0552b();
                c0552b.i = 255;
                c0552b.f4440k = -2;
                c0552b.f4441l = -2;
                c0552b.f4442m = -2;
                c0552b.f4449t = Boolean.TRUE;
                c0552b.f4433a = parcel.readInt();
                c0552b.f4434b = (Integer) parcel.readSerializable();
                c0552b.f4435c = (Integer) parcel.readSerializable();
                c0552b.d = (Integer) parcel.readSerializable();
                c0552b.f4436e = (Integer) parcel.readSerializable();
                c0552b.f4437f = (Integer) parcel.readSerializable();
                c0552b.f4438g = (Integer) parcel.readSerializable();
                c0552b.h = (Integer) parcel.readSerializable();
                c0552b.i = parcel.readInt();
                c0552b.f4439j = parcel.readString();
                c0552b.f4440k = parcel.readInt();
                c0552b.f4441l = parcel.readInt();
                c0552b.f4442m = parcel.readInt();
                c0552b.f4444o = parcel.readString();
                c0552b.f4445p = parcel.readString();
                c0552b.f4446q = parcel.readInt();
                c0552b.f4448s = (Integer) parcel.readSerializable();
                c0552b.f4450u = (Integer) parcel.readSerializable();
                c0552b.f4451v = (Integer) parcel.readSerializable();
                c0552b.f4452w = (Integer) parcel.readSerializable();
                c0552b.f4453x = (Integer) parcel.readSerializable();
                c0552b.f4454y = (Integer) parcel.readSerializable();
                c0552b.f4455z = (Integer) parcel.readSerializable();
                c0552b.f4431C = (Integer) parcel.readSerializable();
                c0552b.f4429A = (Integer) parcel.readSerializable();
                c0552b.f4430B = (Integer) parcel.readSerializable();
                c0552b.f4449t = (Boolean) parcel.readSerializable();
                c0552b.f4443n = (Locale) parcel.readSerializable();
                c0552b.f4432D = (Boolean) parcel.readSerializable();
                return c0552b;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.f342a) {
            case 0:
                return new c[i];
            case 1:
                return new g[i];
            case 2:
                return new k[i];
            case 3:
                return new C0201b[i];
            case 4:
                return new C0202c[i];
            case 5:
                return new N[i];
            case 6:
                return new T[i];
            case 7:
                return new X[i];
            case 8:
                return new C0268a[i];
            case 9:
                return new C0275h[i];
            case 10:
                return new com.google.android.material.datepicker.b[i];
            case 11:
                return new com.google.android.material.datepicker.d[i];
            case 12:
                return new n[i];
            case 13:
                return new C0407k[i];
            case 14:
                return new C0371Q[i];
            case 15:
                return new C0463u[i];
            case 16:
                return new c0[i];
            case 17:
                return new d0[i];
            case 18:
                return new ParcelImpl[i];
            default:
                return new C0552b[i];
        }
    }
}
