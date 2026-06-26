package Y;

import a.C0229e;
import android.os.Bundle;
import androidx.lifecycle.EnumC0257n;
import g.AbstractActivityC0312i;
import java.util.ArrayList;
import java.util.HashMap;
import o0.InterfaceC0472c;

/* JADX INFO: renamed from: Y.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0223y implements InterfaceC0472c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC0312i f1388b;

    public /* synthetic */ C0223y(AbstractActivityC0312i abstractActivityC0312i, int i) {
        this.f1387a = i;
        this.f1388b = abstractActivityC0312i;
    }

    @Override // o0.InterfaceC0472c
    public final Bundle a() {
        switch (this.f1387a) {
            case 0:
                AbstractActivityC0312i abstractActivityC0312i = this.f1388b;
                while (AbstractActivityC0312i.m(((B) abstractActivityC0312i.f2725r.f213b).h)) {
                }
                abstractActivityC0312i.f2726s.d(EnumC0257n.ON_STOP);
                return new Bundle();
            default:
                AbstractActivityC0312i abstractActivityC0312i2 = this.f1388b;
                Bundle bundle = new Bundle();
                C0229e c0229e = abstractActivityC0312i2.f1455j;
                c0229e.getClass();
                HashMap map = c0229e.f1438b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(map.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(map.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(c0229e.d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) c0229e.f1442g.clone());
                return bundle;
        }
    }
}
