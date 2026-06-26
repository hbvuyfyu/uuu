package g;

import b.InterfaceC0267b;
import com.xiaomi.vlive.MainActivity;

/* JADX INFO: renamed from: g.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0311h implements InterfaceC0267b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MainActivity f2724a;

    public C0311h(MainActivity mainActivity) {
        this.f2724a = mainActivity;
    }

    @Override // b.InterfaceC0267b
    public final void a() {
        MainActivity mainActivity = this.f2724a;
        p pVarL = mainActivity.l();
        pVarL.a();
        ((C.j) mainActivity.f1452e.f242c).b("androidx:appcompat");
        pVarL.c();
    }
}
