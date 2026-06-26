package f0;

import a.C0228d;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import g0.AbstractC0316a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import l.AbstractC0437z;

/* JADX INFO: loaded from: classes2.dex */
public abstract class v {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f2547f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i0.l f2549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public w f2550c;
    public CharSequence d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o.k f2551e;

    static {
        new LinkedHashMap();
    }

    public v(K k2) {
        LinkedHashMap linkedHashMap = L.f2479b;
        this.f2548a = U.t.B(k2.getClass());
        this.f2549b = new i0.l(this);
        this.f2551e = new o.k(0);
    }

    public final Bundle a(Bundle bundle) {
        Object obj;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f2549b.f2854f;
        if (bundle == null && linkedHashMap.isEmpty()) {
            return null;
        }
        Bundle bundleF = Z0.i.f((i1.d[]) Arrays.copyOf(new i1.d[0], 0));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            C0298h c0298h = (C0298h) entry.getValue();
            c0298h.getClass();
            q1.d.e(str, "name");
            if (c0298h.f2494c && (obj = c0298h.d) != null) {
                c0298h.f2492a.e(bundleF, str, obj);
            }
        }
        if (bundle != null) {
            bundleF.putAll(bundle);
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                String str2 = (String) entry2.getKey();
                C0298h c0298h2 = (C0298h) entry2.getValue();
                c0298h2.getClass();
                q1.d.e(str2, "name");
                H h = c0298h2.f2492a;
                if (c0298h2.f2493b || !bundleF.containsKey(str2) || !AbstractC0437z.o(bundleF, str2)) {
                    try {
                        h.a(bundleF, str2);
                    } catch (IllegalStateException unused) {
                    }
                }
                StringBuilder sbE = D.f.e("Wrong argument type for '", str2, "' in argument savedState. ");
                sbE.append(h.b());
                sbE.append(" expected.");
                throw new IllegalArgumentException(sbE.toString().toString());
            }
        }
        return bundleF;
    }

    public final C0297g b(int i) {
        o.k kVar = this.f2551e;
        C0297g c0297g = kVar.e() == 0 ? null : (C0297g) kVar.b(i);
        if (c0297g != null) {
            return c0297g;
        }
        w wVar = this.f2550c;
        if (wVar != null) {
            return wVar.b(i);
        }
        return null;
    }

    public final Map c() {
        return j1.w.j0((LinkedHashMap) this.f2549b.f2854f);
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01c6  */
    /* JADX WARN: Type inference failed for: r9v9, types: [i1.b, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public f0.u d(L.C0182l r28) {
        /*
            Method dump skipped, instruction units count: 1061
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.v.d(L.l):f0.u");
    }

    public void e(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, AbstractC0316a.f2758e);
        q1.d.d(typedArrayObtainAttributes, "obtainAttributes(...)");
        String string = typedArrayObtainAttributes.getString(2);
        i0.l lVar = this.f2549b;
        if (string == null) {
            lVar.f2850a = 0;
            lVar.f2852c = null;
        } else {
            lVar.getClass();
            if (x1.k.z(string)) {
                throw new IllegalArgumentException("Cannot have an empty route");
            }
            String strConcat = "android-app://androidx.navigation/".concat(string);
            q1.d.e(strConcat, "uriPattern");
            ArrayList arrayListO = U.t.O((LinkedHashMap) lVar.f2854f, new i0.k(new t(strConcat, null, null), 1));
            if (!arrayListO.isEmpty()) {
                StringBuilder sbE = D.f.e("Cannot set route \"", string, "\" for destination ");
                sbE.append((v) lVar.f2851b);
                sbE.append(". Following required arguments are missing: ");
                sbE.append(arrayListO);
                throw new IllegalArgumentException(sbE.toString().toString());
            }
            new i1.f(new C0228d(3, strConcat));
            lVar.f2850a = strConcat.hashCode();
            lVar.f2852c = null;
        }
        lVar.d = string;
        if (typedArrayObtainAttributes.hasValue(1)) {
            int resourceId = typedArrayObtainAttributes.getResourceId(1, 0);
            lVar.f2850a = resourceId;
            lVar.f2852c = null;
            lVar.f2852c = U.t.t(new U.m(context, 1), resourceId);
        }
        this.d = typedArrayObtainAttributes.getText(0);
        typedArrayObtainAttributes.recycle();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean equals(java.lang.Object r11) {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.v.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        i0.l lVar = this.f2549b;
        int i = lVar.f2850a * 31;
        String str = (String) lVar.d;
        int iHashCode = i + (str != null ? str.hashCode() : 0);
        for (t tVar : (ArrayList) lVar.f2853e) {
            int i2 = iHashCode * 31;
            String str2 = tVar.f2529a;
            int iHashCode2 = (i2 + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = tVar.f2530b;
            int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = tVar.f2531c;
            iHashCode = iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }
        o.k kVar = this.f2551e;
        q1.d.e(kVar, "<this>");
        int i3 = 0;
        while (true) {
            if (!(i3 < kVar.e())) {
                break;
            }
            int i4 = i3 + 1;
            C0297g c0297g = (C0297g) kVar.f(i3);
            int i5 = ((iHashCode * 31) + c0297g.f2489a) * 31;
            C0284A c0284a = c0297g.f2490b;
            iHashCode = i5 + (c0284a != null ? c0284a.hashCode() : 0);
            Bundle bundle = c0297g.f2491c;
            if (bundle != null) {
                iHashCode = AbstractC0437z.h(bundle) + (iHashCode * 31);
            }
            i3 = i4;
        }
        for (String str5 : c().keySet()) {
            int iHashCode4 = (str5.hashCode() + (iHashCode * 31)) * 31;
            Object obj = c().get(str5);
            iHashCode = (obj != null ? obj.hashCode() : 0) + iHashCode4;
        }
        return iHashCode;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("(");
        i0.l lVar = this.f2549b;
        String str = (String) lVar.f2852c;
        if (str == null) {
            sb.append("0x");
            sb.append(Integer.toHexString(lVar.f2850a));
        } else {
            sb.append(str);
        }
        sb.append(")");
        String str2 = (String) lVar.d;
        if (str2 != null && !x1.k.z(str2)) {
            sb.append(" route=");
            sb.append((String) lVar.d);
        }
        if (this.d != null) {
            sb.append(" label=");
            sb.append(this.d);
        }
        String string = sb.toString();
        q1.d.d(string, "toString(...)");
        return string;
    }
}
