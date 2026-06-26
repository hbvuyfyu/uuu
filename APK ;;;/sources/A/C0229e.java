package a;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import c.C0268a;
import c.C0272e;
import c.C0273f;
import c.C0274g;
import c.C0275h;
import c.InterfaceC0269b;
import g.AbstractActivityC0312i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: a.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0229e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f1437a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f1438b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f1439c = new HashMap();
    public ArrayList d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient HashMap f1440e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f1441f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bundle f1442g = new Bundle();
    public final /* synthetic */ AbstractActivityC0312i h;

    public C0229e(AbstractActivityC0312i abstractActivityC0312i) {
        this.h = abstractActivityC0312i;
    }

    public final boolean a(int i, int i2, Intent intent) {
        String str = (String) this.f1437a.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        C0273f c0273f = (C0273f) this.f1440e.get(str);
        if (c0273f != null) {
            InterfaceC0269b interfaceC0269b = c0273f.f1923a;
            if (this.d.contains(str)) {
                interfaceC0269b.b(c0273f.f1924b.S(i2, intent));
                this.d.remove(str);
                return true;
            }
        }
        this.f1441f.remove(str);
        this.f1442g.putParcelable(str, new C0268a(i2, intent));
        return true;
    }

    public final void b(int i, U.t tVar, Object obj) {
        Bundle bundleExtra;
        int i2;
        AbstractActivityC0312i abstractActivityC0312i = this.h;
        A0.c cVarG = tVar.G(abstractActivityC0312i, obj);
        if (cVarG != null) {
            new Handler(Looper.getMainLooper()).post(new D0.b(this, i, cVarG, 1));
            return;
        }
        Intent intentO = tVar.o(abstractActivityC0312i, obj);
        if (intentO.getExtras() != null && intentO.getExtras().getClassLoader() == null) {
            intentO.setExtrasClassLoader(abstractActivityC0312i.getClassLoader());
        }
        if (intentO.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundleExtra = intentO.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            intentO.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        } else {
            bundleExtra = null;
        }
        Bundle bundle = bundleExtra;
        if (!"androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentO.getAction())) {
            if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentO.getAction())) {
                abstractActivityC0312i.startActivityForResult(intentO, i, bundle);
                return;
            }
            C0275h c0275h = (C0275h) intentO.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                i2 = i;
            } catch (IntentSender.SendIntentException e2) {
                e = e2;
                i2 = i;
            }
            try {
                abstractActivityC0312i.startIntentSenderForResult(c0275h.f1927a, i2, c0275h.f1928b, c0275h.f1929c, c0275h.d, 0, bundle);
                return;
            } catch (IntentSender.SendIntentException e3) {
                e = e3;
                new Handler(Looper.getMainLooper()).post(new D0.b(this, i2, e, 2));
                return;
            }
        }
        String[] stringArrayExtra = intentO.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        if (stringArrayExtra == null) {
            stringArrayExtra = new String[0];
        }
        HashSet hashSet = new HashSet();
        for (int i3 = 0; i3 < stringArrayExtra.length; i3++) {
            if (TextUtils.isEmpty(stringArrayExtra[i3])) {
                throw new IllegalArgumentException("Permission request for permissions " + Arrays.toString(stringArrayExtra) + " must not contain null or empty values");
            }
            if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(stringArrayExtra[i3], "android.permission.POST_NOTIFICATIONS")) {
                hashSet.add(Integer.valueOf(i3));
            }
        }
        int size = hashSet.size();
        String[] strArr = size > 0 ? new String[stringArrayExtra.length - size] : stringArrayExtra;
        if (size > 0) {
            if (size == stringArrayExtra.length) {
                return;
            }
            int i4 = 0;
            for (int i5 = 0; i5 < stringArrayExtra.length; i5++) {
                if (!hashSet.contains(Integer.valueOf(i5))) {
                    strArr[i4] = stringArrayExtra[i5];
                    i4++;
                }
            }
        }
        A.a.b(abstractActivityC0312i, stringArrayExtra, i);
    }

    public final C0272e c(String str, U.t tVar, InterfaceC0269b interfaceC0269b) {
        d(str);
        this.f1440e.put(str, new C0273f(tVar, interfaceC0269b));
        HashMap map = this.f1441f;
        if (map.containsKey(str)) {
            Object obj = map.get(str);
            map.remove(str);
            interfaceC0269b.b(obj);
        }
        Bundle bundle = this.f1442g;
        C0268a c0268a = (C0268a) bundle.getParcelable(str);
        if (c0268a != null) {
            bundle.remove(str);
            interfaceC0269b.b(tVar.S(c0268a.f1915a, c0268a.f1916b));
        }
        return new C0272e(this, str, tVar, 1);
    }

    public final void d(String str) {
        HashMap map = this.f1438b;
        if (((Integer) map.get(str)) != null) {
            return;
        }
        s1.a aVar = s1.e.f3855a;
        int iNextInt = s1.e.f3855a.a().nextInt(2147418112);
        while (true) {
            int i = iNextInt + 65536;
            HashMap map2 = this.f1437a;
            if (!map2.containsKey(Integer.valueOf(i))) {
                map2.put(Integer.valueOf(i), str);
                map.put(str, Integer.valueOf(i));
                return;
            } else {
                s1.a aVar2 = s1.e.f3855a;
                iNextInt = s1.e.f3855a.a().nextInt(2147418112);
            }
        }
    }

    public final void e(String str) {
        Integer num;
        if (!this.d.contains(str) && (num = (Integer) this.f1438b.remove(str)) != null) {
            this.f1437a.remove(num);
        }
        this.f1440e.remove(str);
        HashMap map = this.f1441f;
        if (map.containsKey(str)) {
            StringBuilder sbE = D.f.e("Dropping pending result for request ", str, ": ");
            sbE.append(map.get(str));
            Log.w("ActivityResultRegistry", sbE.toString());
            map.remove(str);
        }
        Bundle bundle = this.f1442g;
        if (bundle.containsKey(str)) {
            StringBuilder sbE2 = D.f.e("Dropping pending result for request ", str, ": ");
            sbE2.append(bundle.getParcelable(str));
            Log.w("ActivityResultRegistry", sbE2.toString());
            bundle.remove(str);
        }
        HashMap map2 = this.f1439c;
        C0274g c0274g = (C0274g) map2.get(str);
        if (c0274g != null) {
            ArrayList arrayList = c0274g.f1926b;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                c0274g.f1925a.f((androidx.lifecycle.r) it.next());
            }
            arrayList.clear();
            map2.remove(str);
        }
    }
}
