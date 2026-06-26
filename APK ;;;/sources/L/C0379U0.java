package l;

import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: l.U0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0379U0 implements InterfaceC0415o, k.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Toolbar f3216a;

    public /* synthetic */ C0379U0(Toolbar toolbar) {
        this.f3216a = toolbar;
    }

    @Override // k.k
    public void p(k.m mVar) {
        Toolbar toolbar = this.f3216a;
        C0409l c0409l = toolbar.f1625a.f1589t;
        if (c0409l == null || !c0409l.n()) {
            Iterator it = ((CopyOnWriteArrayList) toolbar.G.f544c).iterator();
            while (it.hasNext()) {
                ((Y.J) it.next()).f1160a.s();
            }
        }
    }

    @Override // k.k
    public boolean q(k.m mVar, MenuItem menuItem) {
        this.f3216a.getClass();
        return false;
    }
}
