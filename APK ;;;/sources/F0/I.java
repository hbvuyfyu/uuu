package f0;

import android.os.Bundle;
import androidx.lifecycle.EnumC0258o;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public final class I {
    public static C0299i a(U.m mVar, v vVar, Bundle bundle, EnumC0258o enumC0258o, o oVar, String str, Bundle bundle2) {
        q1.d.e(vVar, "destination");
        q1.d.e(enumC0258o, "hostLifecycleState");
        q1.d.e(str, "id");
        return new C0299i(mVar, vVar, bundle, enumC0258o, oVar, str, bundle2);
    }

    public static C0299i b(U.m mVar, v vVar, Bundle bundle, EnumC0258o enumC0258o, o oVar) {
        String string = UUID.randomUUID().toString();
        q1.d.d(string, "toString(...)");
        return a(mVar, vVar, bundle, enumC0258o, oVar, string, null);
    }
}
