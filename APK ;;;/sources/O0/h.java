package O0;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.MenuItem;
import k.E;
import k.o;
import k.y;
import s0.C0488a;
import s0.p;
import z0.C0551a;
import z0.C0552b;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C0.b f753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f755c;

    @Override // k.y
    public final void b(k.m mVar, boolean z2) {
    }

    @Override // k.y
    public final int c() {
        return this.f755c;
    }

    @Override // k.y
    public final boolean d(o oVar) {
        return false;
    }

    @Override // k.y
    public final boolean f(E e2) {
        return false;
    }

    @Override // k.y
    public final boolean h(o oVar) {
        return false;
    }

    @Override // k.y
    public final void i(Context context, k.m mVar) {
        this.f753a.f727E = mVar;
    }

    @Override // k.y
    public final boolean j() {
        return false;
    }

    @Override // k.y
    public final Parcelable k() {
        g gVar = new g();
        gVar.f751a = this.f753a.getSelectedItemId();
        SparseArray<C0551a> badgeDrawables = this.f753a.getBadgeDrawables();
        M0.f fVar = new M0.f();
        for (int i = 0; i < badgeDrawables.size(); i++) {
            int iKeyAt = badgeDrawables.keyAt(i);
            C0551a c0551aValueAt = badgeDrawables.valueAt(i);
            fVar.put(iKeyAt, c0551aValueAt != null ? c0551aValueAt.f4422e.f4456a : null);
        }
        gVar.f752b = fVar;
        return gVar;
    }

    @Override // k.y
    public final void l(boolean z2) {
        C0488a c0488a;
        if (this.f754b) {
            return;
        }
        if (z2) {
            this.f753a.a();
            return;
        }
        C0.b bVar = this.f753a;
        k.m mVar = bVar.f727E;
        if (mVar == null || bVar.f732f == null) {
            return;
        }
        int size = mVar.f3032f.size();
        if (size != bVar.f732f.length) {
            bVar.a();
            return;
        }
        int i = bVar.f733g;
        for (int i2 = 0; i2 < size; i2++) {
            MenuItem item = bVar.f727E.getItem(i2);
            if (item.isChecked()) {
                bVar.f733g = item.getItemId();
                bVar.h = i2;
            }
        }
        if (i != bVar.f733g && (c0488a = bVar.f728a) != null) {
            p.a(bVar, c0488a);
        }
        int i3 = bVar.f731e;
        boolean z3 = i3 != -1 ? i3 == 0 : bVar.f727E.l().size() > 3;
        for (int i4 = 0; i4 < size; i4++) {
            bVar.f726D.f754b = true;
            bVar.f732f[i4].setLabelVisibilityMode(bVar.f731e);
            bVar.f732f[i4].setShifting(z3);
            bVar.f732f[i4].a((o) bVar.f727E.getItem(i4));
            bVar.f726D.f754b = false;
        }
    }

    @Override // k.y
    public final void m(Parcelable parcelable) {
        SparseArray sparseArray;
        if (parcelable instanceof g) {
            C0.b bVar = this.f753a;
            g gVar = (g) parcelable;
            int i = gVar.f751a;
            int size = bVar.f727E.f3032f.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    break;
                }
                MenuItem item = bVar.f727E.getItem(i2);
                if (i == item.getItemId()) {
                    bVar.f733g = i;
                    bVar.h = i2;
                    item.setChecked(true);
                    break;
                }
                i2++;
            }
            Context context = this.f753a.getContext();
            M0.f fVar = gVar.f752b;
            SparseArray sparseArray2 = new SparseArray(fVar.size());
            for (int i3 = 0; i3 < fVar.size(); i3++) {
                int iKeyAt = fVar.keyAt(i3);
                C0552b c0552b = (C0552b) fVar.valueAt(i3);
                sparseArray2.put(iKeyAt, c0552b != null ? new C0551a(context, c0552b) : null);
            }
            C0.b bVar2 = this.f753a;
            bVar2.getClass();
            int i4 = 0;
            while (true) {
                int size2 = sparseArray2.size();
                sparseArray = bVar2.f743s;
                if (i4 >= size2) {
                    break;
                }
                int iKeyAt2 = sparseArray2.keyAt(i4);
                if (sparseArray.indexOfKey(iKeyAt2) < 0) {
                    sparseArray.append(iKeyAt2, (C0551a) sparseArray2.get(iKeyAt2));
                }
                i4++;
            }
            c[] cVarArr = bVar2.f732f;
            if (cVarArr != null) {
                for (c cVar : cVarArr) {
                    C0551a c0551a = (C0551a) sparseArray.get(cVar.getId());
                    if (c0551a != null) {
                        cVar.setBadge(c0551a);
                    }
                }
            }
        }
    }
}
