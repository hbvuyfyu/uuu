package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new G0.b(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f2067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f2068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f2069c;
    public final n d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2070e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2071f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2072g;

    public b(n nVar, n nVar2, d dVar, n nVar3, int i) {
        Objects.requireNonNull(nVar, "start cannot be null");
        Objects.requireNonNull(nVar2, "end cannot be null");
        Objects.requireNonNull(dVar, "validator cannot be null");
        this.f2067a = nVar;
        this.f2068b = nVar2;
        this.d = nVar3;
        this.f2070e = i;
        this.f2069c = dVar;
        if (nVar3 != null && nVar.f2124a.compareTo(nVar3.f2124a) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (nVar3 != null && nVar3.f2124a.compareTo(nVar2.f2124a) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i < 0 || i > v.c(null).getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.f2072g = nVar.d(nVar2) + 1;
        this.f2071f = (nVar2.f2126c - nVar.f2126c) + 1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f2067a.equals(bVar.f2067a) && this.f2068b.equals(bVar.f2068b) && Objects.equals(this.d, bVar.d) && this.f2070e == bVar.f2070e && this.f2069c.equals(bVar.f2069c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2067a, this.f2068b, this.d, Integer.valueOf(this.f2070e), this.f2069c});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f2067a, 0);
        parcel.writeParcelable(this.f2068b, 0);
        parcel.writeParcelable(this.d, 0);
        parcel.writeParcelable(this.f2069c, 0);
        parcel.writeInt(this.f2070e);
    }
}
