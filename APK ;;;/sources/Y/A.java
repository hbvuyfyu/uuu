package Y;

import a.C0229e;
import android.os.Bundle;
import b.InterfaceC0267b;
import g.AbstractActivityC0312i;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class A implements InterfaceC0267b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC0312i f1139b;

    public /* synthetic */ A(AbstractActivityC0312i abstractActivityC0312i, int i) {
        this.f1138a = i;
        this.f1139b = abstractActivityC0312i;
    }

    @Override // b.InterfaceC0267b
    public final void a() {
        switch (this.f1138a) {
            case 0:
                B b2 = (B) this.f1139b.f2725r.f213b;
                b2.h.b(b2, b2, null);
                break;
            default:
                AbstractActivityC0312i abstractActivityC0312i = this.f1139b;
                Bundle bundleB = ((C.j) abstractActivityC0312i.f1452e.f242c).b("android:support:activity-result");
                if (bundleB != null) {
                    C0229e c0229e = abstractActivityC0312i.f1455j;
                    c0229e.getClass();
                    ArrayList<Integer> integerArrayList = bundleB.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = bundleB.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList != null && integerArrayList != null) {
                        c0229e.d = bundleB.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                        Bundle bundle = bundleB.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
                        Bundle bundle2 = c0229e.f1442g;
                        bundle2.putAll(bundle);
                        for (int i = 0; i < stringArrayList.size(); i++) {
                            String str = stringArrayList.get(i);
                            HashMap map = c0229e.f1438b;
                            boolean zContainsKey = map.containsKey(str);
                            HashMap map2 = c0229e.f1437a;
                            if (zContainsKey) {
                                Integer num = (Integer) map.remove(str);
                                if (!bundle2.containsKey(str)) {
                                    map2.remove(num);
                                }
                            }
                            Integer num2 = integerArrayList.get(i);
                            num2.intValue();
                            String str2 = stringArrayList.get(i);
                            map2.put(num2, str2);
                            map.put(str2, num2);
                        }
                        break;
                    }
                }
                break;
        }
    }
}
