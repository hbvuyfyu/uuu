package U;

import L.C0182l;
import android.os.Build;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends Z0.i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f933f;

    public d(e eVar) {
        this.f933f = eVar;
    }

    @Override // Z0.i
    public final void Q(Throwable th) {
        this.f933f.f934a.d(th);
    }

    @Override // Z0.i
    public final void T(v vVar) {
        e eVar = this.f933f;
        eVar.f936c = vVar;
        v vVar2 = eVar.f936c;
        i iVar = eVar.f934a;
        eVar.f935b = new C0182l(vVar2, iVar.f947g, iVar.i, Build.VERSION.SDK_INT >= 34 ? o.a() : Z0.i.C());
        i iVar2 = eVar.f934a;
        iVar2.getClass();
        ArrayList arrayList = new ArrayList();
        iVar2.f942a.writeLock().lock();
        try {
            iVar2.f944c = 1;
            arrayList.addAll(iVar2.f943b);
            iVar2.f943b.clear();
            iVar2.f942a.writeLock().unlock();
            iVar2.d.post(new I.a(arrayList, iVar2.f944c, (Throwable) null));
        } catch (Throwable th) {
            iVar2.f942a.writeLock().unlock();
            throw th;
        }
    }
}
