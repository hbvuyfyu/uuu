package com.google.android.material.datepicker;

import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import android.icu.util.TimeZone;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class n implements Comparable, Parcelable {
    public static final Parcelable.Creator<n> CREATOR = new G0.b(12);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Calendar f2124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2126c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2127e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f2128f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f2129g;

    public n(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarA = v.a(calendar);
        this.f2124a = calendarA;
        this.f2125b = calendarA.get(2);
        this.f2126c = calendarA.get(1);
        this.d = calendarA.getMaximum(7);
        this.f2127e = calendarA.getActualMaximum(5);
        this.f2128f = calendarA.getTimeInMillis();
    }

    public static n a(int i, int i2) {
        Calendar calendarC = v.c(null);
        calendarC.set(1, i);
        calendarC.set(2, i2);
        return new n(calendarC);
    }

    public static n b(long j2) {
        Calendar calendarC = v.c(null);
        calendarC.setTimeInMillis(j2);
        return new n(calendarC);
    }

    public final String c() {
        if (this.f2129g == null) {
            long timeInMillis = this.f2124a.getTimeInMillis();
            Locale locale = Locale.getDefault();
            AtomicReference atomicReference = v.f2141a;
            DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("yMMMM", locale);
            instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
            instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
            this.f2129g = instanceForSkeleton.format(new Date(timeInMillis));
        }
        return this.f2129g;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f2124a.compareTo(((n) obj).f2124a);
    }

    public final int d(n nVar) {
        if (!(this.f2124a instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        return (nVar.f2125b - this.f2125b) + ((nVar.f2126c - this.f2126c) * 12);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f2125b == nVar.f2125b && this.f2126c == nVar.f2126c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f2125b), Integer.valueOf(this.f2126c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f2126c);
        parcel.writeInt(this.f2125b);
    }
}
