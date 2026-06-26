package Y;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class P implements O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ S f1169c;

    public P(S s2, String str, int i) {
        this.f1169c = s2;
        this.f1167a = str;
        this.f1168b = i;
    }

    @Override // Y.O
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = this.f1169c.f1206x;
        if (abstractComponentCallbacksC0222x == null || this.f1168b >= 0 || this.f1167a != null || !abstractComponentCallbacksC0222x.g().Q(-1, 0)) {
            return this.f1169c.R(arrayList, arrayList2, this.f1167a, this.f1168b, 1);
        }
        return false;
    }
}
