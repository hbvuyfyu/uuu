package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import u0.AbstractC0525a;
import u0.C0526b;
import u0.InterfaceC0527c;

/* JADX INFO: loaded from: classes2.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(AbstractC0525a abstractC0525a) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        InterfaceC0527c interfaceC0527cG = remoteActionCompat.f1686a;
        boolean z2 = true;
        if (abstractC0525a.e(1)) {
            interfaceC0527cG = abstractC0525a.g();
        }
        remoteActionCompat.f1686a = (IconCompat) interfaceC0527cG;
        CharSequence charSequence = remoteActionCompat.f1687b;
        if (abstractC0525a.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((C0526b) abstractC0525a).f4124e);
        }
        remoteActionCompat.f1687b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.f1688c;
        if (abstractC0525a.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((C0526b) abstractC0525a).f4124e);
        }
        remoteActionCompat.f1688c = charSequence2;
        remoteActionCompat.d = (PendingIntent) abstractC0525a.f(remoteActionCompat.d, 4);
        boolean z3 = remoteActionCompat.f1689e;
        if (abstractC0525a.e(5)) {
            z3 = ((C0526b) abstractC0525a).f4124e.readInt() != 0;
        }
        remoteActionCompat.f1689e = z3;
        boolean z4 = remoteActionCompat.f1690f;
        if (!abstractC0525a.e(6)) {
            z2 = z4;
        } else if (((C0526b) abstractC0525a).f4124e.readInt() == 0) {
            z2 = false;
        }
        remoteActionCompat.f1690f = z2;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, AbstractC0525a abstractC0525a) {
        abstractC0525a.getClass();
        IconCompat iconCompat = remoteActionCompat.f1686a;
        abstractC0525a.h(1);
        abstractC0525a.i(iconCompat);
        CharSequence charSequence = remoteActionCompat.f1687b;
        abstractC0525a.h(2);
        Parcel parcel = ((C0526b) abstractC0525a).f4124e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.f1688c;
        abstractC0525a.h(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.d;
        abstractC0525a.h(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z2 = remoteActionCompat.f1689e;
        abstractC0525a.h(5);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z3 = remoteActionCompat.f1690f;
        abstractC0525a.h(6);
        parcel.writeInt(z3 ? 1 : 0);
    }
}
