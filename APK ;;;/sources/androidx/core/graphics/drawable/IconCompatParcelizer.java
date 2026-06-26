package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.Charset;
import u0.AbstractC0525a;
import u0.C0526b;

/* JADX INFO: loaded from: classes2.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(AbstractC0525a abstractC0525a) {
        IconCompat iconCompat = new IconCompat();
        int i = iconCompat.f1692a;
        if (abstractC0525a.e(1)) {
            i = ((C0526b) abstractC0525a).f4124e.readInt();
        }
        iconCompat.f1692a = i;
        byte[] bArr = iconCompat.f1694c;
        if (abstractC0525a.e(2)) {
            Parcel parcel = ((C0526b) abstractC0525a).f4124e;
            int i2 = parcel.readInt();
            if (i2 < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[i2];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.f1694c = bArr;
        iconCompat.d = abstractC0525a.f(iconCompat.d, 3);
        int i3 = iconCompat.f1695e;
        if (abstractC0525a.e(4)) {
            i3 = ((C0526b) abstractC0525a).f4124e.readInt();
        }
        iconCompat.f1695e = i3;
        int i4 = iconCompat.f1696f;
        if (abstractC0525a.e(5)) {
            i4 = ((C0526b) abstractC0525a).f4124e.readInt();
        }
        iconCompat.f1696f = i4;
        iconCompat.f1697g = (ColorStateList) abstractC0525a.f(iconCompat.f1697g, 6);
        String string = iconCompat.i;
        if (abstractC0525a.e(7)) {
            string = ((C0526b) abstractC0525a).f4124e.readString();
        }
        iconCompat.i = string;
        String string2 = iconCompat.f1698j;
        if (abstractC0525a.e(8)) {
            string2 = ((C0526b) abstractC0525a).f4124e.readString();
        }
        iconCompat.f1698j = string2;
        iconCompat.h = PorterDuff.Mode.valueOf(iconCompat.i);
        switch (iconCompat.f1692a) {
            case -1:
                Parcelable parcelable = iconCompat.d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.f1693b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.d;
                if (parcelable2 != null) {
                    iconCompat.f1693b = parcelable2;
                    return iconCompat;
                }
                byte[] bArr3 = iconCompat.f1694c;
                iconCompat.f1693b = bArr3;
                iconCompat.f1692a = 3;
                iconCompat.f1695e = 0;
                iconCompat.f1696f = bArr3.length;
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str = new String(iconCompat.f1694c, Charset.forName("UTF-16"));
                iconCompat.f1693b = str;
                if (iconCompat.f1692a == 2 && iconCompat.f1698j == null) {
                    iconCompat.f1698j = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f1693b = iconCompat.f1694c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, AbstractC0525a abstractC0525a) {
        abstractC0525a.getClass();
        iconCompat.i = iconCompat.h.name();
        switch (iconCompat.f1692a) {
            case -1:
                iconCompat.d = (Parcelable) iconCompat.f1693b;
                break;
            case 1:
            case 5:
                iconCompat.d = (Parcelable) iconCompat.f1693b;
                break;
            case 2:
                iconCompat.f1694c = ((String) iconCompat.f1693b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f1694c = (byte[]) iconCompat.f1693b;
                break;
            case 4:
            case 6:
                iconCompat.f1694c = iconCompat.f1693b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i = iconCompat.f1692a;
        if (-1 != i) {
            abstractC0525a.h(1);
            ((C0526b) abstractC0525a).f4124e.writeInt(i);
        }
        byte[] bArr = iconCompat.f1694c;
        if (bArr != null) {
            abstractC0525a.h(2);
            int length = bArr.length;
            Parcel parcel = ((C0526b) abstractC0525a).f4124e;
            parcel.writeInt(length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.d;
        if (parcelable != null) {
            abstractC0525a.h(3);
            ((C0526b) abstractC0525a).f4124e.writeParcelable(parcelable, 0);
        }
        int i2 = iconCompat.f1695e;
        if (i2 != 0) {
            abstractC0525a.h(4);
            ((C0526b) abstractC0525a).f4124e.writeInt(i2);
        }
        int i3 = iconCompat.f1696f;
        if (i3 != 0) {
            abstractC0525a.h(5);
            ((C0526b) abstractC0525a).f4124e.writeInt(i3);
        }
        ColorStateList colorStateList = iconCompat.f1697g;
        if (colorStateList != null) {
            abstractC0525a.h(6);
            ((C0526b) abstractC0525a).f4124e.writeParcelable(colorStateList, 0);
        }
        String str = iconCompat.i;
        if (str != null) {
            abstractC0525a.h(7);
            ((C0526b) abstractC0525a).f4124e.writeString(str);
        }
        String str2 = iconCompat.f1698j;
        if (str2 != null) {
            abstractC0525a.h(8);
            ((C0526b) abstractC0525a).f4124e.writeString(str2);
        }
    }
}
