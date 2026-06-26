package Y;

import android.util.Log;
import c.C0268a;
import c.InterfaceC0269b;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class H implements InterfaceC0269b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f1154f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ S f1155g;

    public /* synthetic */ H(S s2, int i) {
        this.f1154f = i;
        this.f1155g = s2;
    }

    @Override // c.InterfaceC0269b
    public final void b(Object obj) {
        switch (this.f1154f) {
            case 0:
                Map map = (Map) obj;
                ArrayList arrayList = new ArrayList(map.values());
                int[] iArr = new int[arrayList.size()];
                for (int i = 0; i < arrayList.size(); i++) {
                    iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
                }
                S s2 = this.f1155g;
                N n2 = (N) s2.f1176D.pollFirst();
                if (n2 == null) {
                    Log.w("FragmentManager", "No permissions were requested for " + this);
                } else {
                    U.v vVar = s2.f1188c;
                    String str = n2.f1165a;
                    if (vVar.d(str) == null) {
                        Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
                    }
                }
                break;
            case 1:
                C0268a c0268a = (C0268a) obj;
                S s3 = this.f1155g;
                N n3 = (N) s3.f1176D.pollLast();
                if (n3 == null) {
                    Log.w("FragmentManager", "No Activities were started for result for " + this);
                } else {
                    U.v vVar2 = s3.f1188c;
                    String str2 = n3.f1165a;
                    AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222xD = vVar2.d(str2);
                    if (abstractComponentCallbacksC0222xD == null) {
                        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str2);
                    } else {
                        abstractComponentCallbacksC0222xD.r(n3.f1166b, c0268a.f1915a, c0268a.f1916b);
                    }
                }
                break;
            default:
                C0268a c0268a2 = (C0268a) obj;
                S s4 = this.f1155g;
                N n4 = (N) s4.f1176D.pollFirst();
                if (n4 == null) {
                    Log.w("FragmentManager", "No IntentSenders were started for " + this);
                } else {
                    U.v vVar3 = s4.f1188c;
                    String str3 = n4.f1165a;
                    AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222xD2 = vVar3.d(str3);
                    if (abstractComponentCallbacksC0222xD2 == null) {
                        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str3);
                    } else {
                        abstractComponentCallbacksC0222xD2.r(n4.f1166b, c0268a2.f1915a, c0268a2.f1916b);
                    }
                }
                break;
        }
    }
}
