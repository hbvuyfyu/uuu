package a;

import Y.I;
import java.util.ListIterator;

/* JADX INFO: renamed from: a.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0238n extends q1.e implements p1.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1472c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0238n(int i, Object obj) {
        super(0);
        this.f1471b = i;
        this.f1472c = obj;
    }

    @Override // p1.a
    public final Object a() {
        Object objPrevious;
        switch (this.f1471b) {
            case 0:
                ((v) this.f1472c).a();
                return i1.g.f2869c;
            case 1:
                v vVar = (v) this.f1472c;
                j1.h hVar = vVar.f1490b;
                ListIterator listIterator = hVar.listIterator(hVar.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        objPrevious = listIterator.previous();
                        if (((I) objPrevious).f1156a) {
                        }
                    } else {
                        objPrevious = null;
                    }
                }
                vVar.f1491c = null;
                return i1.g.f2869c;
            case 2:
                ((v) this.f1472c).a();
                return i1.g.f2869c;
            default:
                return this.f1472c;
        }
    }
}
