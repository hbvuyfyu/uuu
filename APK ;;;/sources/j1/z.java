package j1;

import f0.C0299i;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class z extends U.t {
    public static LinkedHashSet h0(Set set, C0299i c0299i) {
        q1.d.e(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(w.h0(set.size() + 1));
        linkedHashSet.addAll(set);
        linkedHashSet.add(c0299i);
        return linkedHashSet;
    }
}
