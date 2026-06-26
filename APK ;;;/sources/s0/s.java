package s0;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f3837b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f3836a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f3838c = new ArrayList();

    public s(View view) {
        this.f3837b = view;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f3837b == sVar.f3837b && this.f3836a.equals(sVar.f3836a);
    }

    public final int hashCode() {
        return this.f3836a.hashCode() + (this.f3837b.hashCode() * 31);
    }

    public final String toString() {
        String strC = D.f.c(("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f3837b + "\n", "    values:");
        HashMap map = this.f3836a;
        for (String str : map.keySet()) {
            strC = strC + "    " + str + ": " + map.get(str) + "\n";
        }
        return strC;
    }
}
