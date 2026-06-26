package s0;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import l.AbstractC0437z;

/* JADX INFO: renamed from: s0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0488a extends l {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f3774C;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public ArrayList f3772A = new ArrayList();

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f3773B = true;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f3775D = false;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f3776E = 0;

    public C0488a() {
        L(1);
        I(new g(2));
        I(new e());
        I(new g(1));
    }

    @Override // s0.l
    public final void B(AbstractC0437z abstractC0437z) {
        this.f3776E |= 8;
        int size = this.f3772A.size();
        for (int i = 0; i < size; i++) {
            ((l) this.f3772A.get(i)).B(abstractC0437z);
        }
    }

    @Override // s0.l
    public final void D(Z0.f fVar) {
        super.D(fVar);
        this.f3776E |= 4;
        if (this.f3772A != null) {
            for (int i = 0; i < this.f3772A.size(); i++) {
                ((l) this.f3772A.get(i)).D(fVar);
            }
        }
    }

    @Override // s0.l
    public final void E() {
        this.f3776E |= 2;
        int size = this.f3772A.size();
        for (int i = 0; i < size; i++) {
            ((l) this.f3772A.get(i)).E();
        }
    }

    @Override // s0.l
    public final void F(long j2) {
        this.f3809b = j2;
    }

    @Override // s0.l
    public final String H(String str) {
        String strH = super.H(str);
        for (int i = 0; i < this.f3772A.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(strH);
            sb.append("\n");
            sb.append(((l) this.f3772A.get(i)).H(str + "  "));
            strH = sb.toString();
        }
        return strH;
    }

    public final void I(l lVar) {
        this.f3772A.add(lVar);
        lVar.i = this;
        long j2 = this.f3810c;
        if (j2 >= 0) {
            lVar.A(j2);
        }
        if ((this.f3776E & 1) != 0) {
            lVar.C(this.d);
        }
        if ((this.f3776E & 2) != 0) {
            lVar.E();
        }
        if ((this.f3776E & 4) != 0) {
            lVar.D(this.f3826v);
        }
        if ((this.f3776E & 8) != 0) {
            lVar.B(null);
        }
    }

    @Override // s0.l
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public final void A(long j2) {
        ArrayList arrayList;
        this.f3810c = j2;
        if (j2 < 0 || (arrayList = this.f3772A) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((l) this.f3772A.get(i)).A(j2);
        }
    }

    @Override // s0.l
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public final void C(TimeInterpolator timeInterpolator) {
        this.f3776E |= 1;
        ArrayList arrayList = this.f3772A;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((l) this.f3772A.get(i)).C(timeInterpolator);
            }
        }
        this.d = timeInterpolator;
    }

    public final void L(int i) {
        if (i == 0) {
            this.f3773B = true;
        } else {
            if (i != 1) {
                throw new AndroidRuntimeException(D.f.b("Invalid parameter for TransitionSet ordering: ", i));
            }
            this.f3773B = false;
        }
    }

    @Override // s0.l
    public final void c() {
        super.c();
        int size = this.f3772A.size();
        for (int i = 0; i < size; i++) {
            ((l) this.f3772A.get(i)).c();
        }
    }

    @Override // s0.l
    public final void d(s sVar) {
        if (t(sVar.f3837b)) {
            for (l lVar : this.f3772A) {
                if (lVar.t(sVar.f3837b)) {
                    lVar.d(sVar);
                    sVar.f3838c.add(lVar);
                }
            }
        }
    }

    @Override // s0.l
    public final void f(s sVar) {
        int size = this.f3772A.size();
        for (int i = 0; i < size; i++) {
            ((l) this.f3772A.get(i)).f(sVar);
        }
    }

    @Override // s0.l
    public final void g(s sVar) {
        if (t(sVar.f3837b)) {
            for (l lVar : this.f3772A) {
                if (lVar.t(sVar.f3837b)) {
                    lVar.g(sVar);
                    sVar.f3838c.add(lVar);
                }
            }
        }
    }

    @Override // s0.l
    /* JADX INFO: renamed from: j */
    public final l clone() {
        C0488a c0488a = (C0488a) super.clone();
        c0488a.f3772A = new ArrayList();
        int size = this.f3772A.size();
        for (int i = 0; i < size; i++) {
            l lVarClone = ((l) this.f3772A.get(i)).clone();
            c0488a.f3772A.add(lVarClone);
            lVarClone.i = c0488a;
        }
        return c0488a;
    }

    @Override // s0.l
    public final void l(ViewGroup viewGroup, U.v vVar, U.v vVar2, ArrayList arrayList, ArrayList arrayList2) {
        long j2 = this.f3809b;
        int size = this.f3772A.size();
        for (int i = 0; i < size; i++) {
            l lVar = (l) this.f3772A.get(i);
            if (j2 > 0 && (this.f3773B || i == 0)) {
                long j3 = lVar.f3809b;
                if (j3 > 0) {
                    lVar.F(j3 + j2);
                } else {
                    lVar.F(j2);
                }
            }
            lVar.l(viewGroup, vVar, vVar2, arrayList, arrayList2);
        }
    }

    @Override // s0.l
    public final void w(ViewGroup viewGroup) {
        super.w(viewGroup);
        int size = this.f3772A.size();
        for (int i = 0; i < size; i++) {
            ((l) this.f3772A.get(i)).w(viewGroup);
        }
    }

    @Override // s0.l
    public final l x(j jVar) {
        super.x(jVar);
        return this;
    }

    @Override // s0.l
    public final void y(View view) {
        super.y(view);
        int size = this.f3772A.size();
        for (int i = 0; i < size; i++) {
            ((l) this.f3772A.get(i)).y(view);
        }
    }

    @Override // s0.l
    public final void z() {
        if (this.f3772A.isEmpty()) {
            G();
            m();
            return;
        }
        q qVar = new q();
        qVar.f3835b = this;
        Iterator it = this.f3772A.iterator();
        while (it.hasNext()) {
            ((l) it.next()).a(qVar);
        }
        this.f3774C = this.f3772A.size();
        if (this.f3773B) {
            Iterator it2 = this.f3772A.iterator();
            while (it2.hasNext()) {
                ((l) it2.next()).z();
            }
            return;
        }
        for (int i = 1; i < this.f3772A.size(); i++) {
            ((l) this.f3772A.get(i - 1)).a(new q((l) this.f3772A.get(i)));
        }
        l lVar = (l) this.f3772A.get(0);
        if (lVar != null) {
            lVar.z();
        }
    }
}
