package Y;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.navigation.fragment.NavHostFragment;
import f0.C0299i;
import f0.C0300j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import l.AbstractC0437z;
import o0.InterfaceC0472c;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class G implements InterfaceC0472c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1153b;

    public /* synthetic */ G(int i, Object obj) {
        this.f1152a = i;
        this.f1153b = obj;
    }

    @Override // o0.InterfaceC0472c
    public final Bundle a() {
        i1.d[] dVarArr;
        Bundle bundleF;
        switch (this.f1152a) {
            case 0:
                return ((S) this.f1153b).V();
            case 1:
                I.d dVar = (I.d) this.f1153b;
                for (Map.Entry entry : j1.w.j0((LinkedHashMap) dVar.f442e).entrySet()) {
                    dVar.j(((y1.c) ((y1.a) entry.getValue())).a(), (String) entry.getKey());
                }
                for (Map.Entry entry2 : j1.w.j0((LinkedHashMap) dVar.f441c).entrySet()) {
                    dVar.j(((InterfaceC0472c) entry2.getValue()).a(), (String) entry2.getKey());
                }
                LinkedHashMap linkedHashMap = (LinkedHashMap) dVar.f440b;
                if (linkedHashMap.isEmpty()) {
                    dVarArr = new i1.d[0];
                } else {
                    ArrayList arrayList = new ArrayList(linkedHashMap.size());
                    for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                        arrayList.add(new i1.d((String) entry3.getKey(), entry3.getValue()));
                    }
                    dVarArr = (i1.d[]) arrayList.toArray(new i1.d[0]);
                }
                return Z0.i.f((i1.d[]) Arrays.copyOf(dVarArr, dVarArr.length));
            case 2:
                f0.y yVar = (f0.y) this.f1153b;
                i0.j jVar = yVar.f2555b;
                jVar.getClass();
                ArrayList arrayList2 = new ArrayList();
                Bundle bundleF2 = Z0.i.f((i1.d[]) Arrays.copyOf(new i1.d[0], 0));
                for (Map.Entry entry4 : j1.w.j0(jVar.f2840r.f2480a).entrySet()) {
                    String str = (String) entry4.getKey();
                    Bundle bundleH = ((f0.K) entry4.getValue()).h();
                    if (bundleH != null) {
                        arrayList2.add(str);
                        AbstractC0437z.t(bundleF2, str, bundleH);
                    }
                }
                if (arrayList2.isEmpty()) {
                    bundleF = null;
                } else {
                    bundleF = Z0.i.f((i1.d[]) Arrays.copyOf(new i1.d[0], 0));
                    AbstractC0437z.u(bundleF2, "android-support-nav:controller:navigatorState:names", arrayList2);
                    AbstractC0437z.t(bundleF, "android-support-nav:controller:navigatorState", bundleF2);
                }
                j1.h<C0299i> hVar = jVar.f2830f;
                if (!hVar.isEmpty()) {
                    if (bundleF == null) {
                        bundleF = Z0.i.f((i1.d[]) Arrays.copyOf(new i1.d[0], 0));
                    }
                    ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
                    for (C0299i c0299i : hVar) {
                        q1.d.e(c0299i, "entry");
                        i0.e eVar = new i0.e(c0299i, c0299i.f2496b.f2549b.f2850a);
                        Bundle bundleF3 = Z0.i.f((i1.d[]) Arrays.copyOf(new i1.d[0], 0));
                        String str2 = eVar.f2811b;
                        q1.d.e(str2, "value");
                        bundleF3.putString("nav-entry-state:id", str2);
                        bundleF3.putInt("nav-entry-state:destination-id", eVar.f2810a);
                        Bundle bundleF4 = (Bundle) eVar.f2812c;
                        if (bundleF4 == null) {
                            bundleF4 = Z0.i.f((i1.d[]) Arrays.copyOf(new i1.d[0], 0));
                        }
                        AbstractC0437z.t(bundleF3, "nav-entry-state:args", bundleF4);
                        AbstractC0437z.t(bundleF3, "nav-entry-state:saved-state", (Bundle) eVar.d);
                        arrayList3.add(bundleF3);
                    }
                    bundleF.putParcelableArrayList("android-support-nav:controller:backStack", arrayList3);
                }
                LinkedHashMap linkedHashMap2 = jVar.f2833k;
                if (!linkedHashMap2.isEmpty()) {
                    if (bundleF == null) {
                        bundleF = Z0.i.f((i1.d[]) Arrays.copyOf(new i1.d[0], 0));
                    }
                    int[] iArr = new int[linkedHashMap2.size()];
                    ArrayList arrayList4 = new ArrayList();
                    int i = 0;
                    for (Map.Entry entry5 : linkedHashMap2.entrySet()) {
                        int iIntValue = ((Number) entry5.getKey()).intValue();
                        String str3 = (String) entry5.getValue();
                        int i2 = i + 1;
                        iArr[i] = iIntValue;
                        if (str3 == null) {
                            str3 = "";
                        }
                        arrayList4.add(str3);
                        i = i2;
                    }
                    bundleF.putIntArray("android-support-nav:controller:backStackDestIds", iArr);
                    AbstractC0437z.u(bundleF, "android-support-nav:controller:backStackIds", arrayList4);
                }
                LinkedHashMap linkedHashMap3 = jVar.f2834l;
                if (!linkedHashMap3.isEmpty()) {
                    if (bundleF == null) {
                        bundleF = Z0.i.f((i1.d[]) Arrays.copyOf(new i1.d[0], 0));
                    }
                    ArrayList arrayList5 = new ArrayList();
                    for (Map.Entry entry6 : linkedHashMap3.entrySet()) {
                        String str4 = (String) entry6.getKey();
                        j1.h hVar2 = (j1.h) entry6.getValue();
                        arrayList5.add(str4);
                        ArrayList<? extends Parcelable> arrayList6 = new ArrayList<>();
                        Iterator it = hVar2.iterator();
                        while (it.hasNext()) {
                            i0.e eVar2 = ((C0300j) it.next()).f2501a;
                            eVar2.getClass();
                            Bundle bundleF5 = Z0.i.f((i1.d[]) Arrays.copyOf(new i1.d[0], 0));
                            String str5 = eVar2.f2811b;
                            q1.d.e(str5, "value");
                            bundleF5.putString("nav-entry-state:id", str5);
                            bundleF5.putInt("nav-entry-state:destination-id", eVar2.f2810a);
                            Bundle bundleF6 = (Bundle) eVar2.f2812c;
                            if (bundleF6 == null) {
                                bundleF6 = Z0.i.f((i1.d[]) Arrays.copyOf(new i1.d[0], 0));
                            }
                            AbstractC0437z.t(bundleF5, "nav-entry-state:args", bundleF6);
                            AbstractC0437z.t(bundleF5, "nav-entry-state:saved-state", (Bundle) eVar2.d);
                            arrayList6.add(bundleF5);
                        }
                        String str6 = "android-support-nav:controller:backStackStates:" + str4;
                        q1.d.e(str6, "key");
                        bundleF.putParcelableArrayList(str6, arrayList6);
                    }
                    AbstractC0437z.u(bundleF, "android-support-nav:controller:backStackStates", arrayList5);
                }
                if (yVar.f2557e) {
                    if (bundleF == null) {
                        bundleF = Z0.i.f((i1.d[]) Arrays.copyOf(new i1.d[0], 0));
                    }
                    bundleF.putBoolean("android-support-nav:controller:deepLinkHandled", yVar.f2557e);
                }
                if (bundleF != null) {
                    return bundleF;
                }
                Bundle bundle = Bundle.EMPTY;
                q1.d.d(bundle, "EMPTY");
                return bundle;
            default:
                int i3 = ((NavHostFragment) this.f1153b).f1803Y;
                if (i3 != 0) {
                    return Z0.i.f(new i1.d("android-support-nav:fragment:graphId", Integer.valueOf(i3)));
                }
                Bundle bundle2 = Bundle.EMPTY;
                q1.d.b(bundle2);
                return bundle2;
        }
    }
}
