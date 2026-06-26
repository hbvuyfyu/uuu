package k0;

import O0.m;
import U.t;
import android.view.Menu;
import android.view.MenuItem;
import f0.InterfaceC0296f;
import f0.v;
import f0.y;
import i0.j;
import java.lang.ref.WeakReference;
import q1.d;

/* JADX INFO: renamed from: k0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0338a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeakReference f3097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y f3098b;

    public C0338a(WeakReference weakReference, y yVar) {
        this.f3097a = weakReference;
        this.f3098b = yVar;
    }

    public final void a(y yVar, v vVar) {
        d.e(yVar, "controller");
        d.e(vVar, "destination");
        m mVar = (m) this.f3097a.get();
        if (mVar == null) {
            j jVar = this.f3098b.f2555b;
            jVar.getClass();
            jVar.f2837o.remove(this);
        } else {
            if (vVar instanceof InterfaceC0296f) {
                return;
            }
            Menu menu = mVar.getMenu();
            d.d(menu, "getMenu(...)");
            int size = menu.size();
            for (int i = 0; i < size; i++) {
                MenuItem item = menu.getItem(i);
                if (t.N(item.getItemId(), vVar)) {
                    item.setChecked(true);
                }
            }
        }
    }
}
