package Y;

import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1156a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f1157b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a.u f1158c;
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f1159e;

    public I(int i, Object obj) {
        this.d = i;
        this.f1159e = obj;
    }

    public final void a(boolean z2) {
        this.f1156a = z2;
        a.u uVar = this.f1158c;
        if (uVar != null) {
            uVar.a();
        }
    }
}
