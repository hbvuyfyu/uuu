package l;

import android.database.DataSetObserver;

/* JADX INFO: renamed from: l.A0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0340A0 extends DataSetObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0346D0 f3119a;

    public C0340A0(C0346D0 c0346d0) {
        this.f3119a = c0346d0;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        C0346D0 c0346d0 = this.f3119a;
        if (c0346d0.f3150z.isShowing()) {
            c0346d0.show();
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        this.f3119a.dismiss();
    }
}
