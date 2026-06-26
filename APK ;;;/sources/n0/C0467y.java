package n0;

import L.C0187q;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* JADX INFO: renamed from: n0.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0467y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f3662a;

    public /* synthetic */ C0467y(RecyclerView recyclerView) {
        this.f3662a = recyclerView;
    }

    public void a(C0444a c0444a) {
        int i = c0444a.f3506a;
        RecyclerView recyclerView = this.f3662a;
        if (i == 1) {
            recyclerView.f1870l.W(c0444a.f3507b, c0444a.f3508c);
            return;
        }
        if (i == 2) {
            recyclerView.f1870l.Z(c0444a.f3507b, c0444a.f3508c);
        } else if (i == 4) {
            recyclerView.f1870l.a0(c0444a.f3507b, c0444a.f3508c);
        } else {
            if (i != 8) {
                return;
            }
            recyclerView.f1870l.Y(c0444a.f3507b, c0444a.f3508c);
        }
    }

    public W b(int i) {
        RecyclerView recyclerView = this.f3662a;
        int iN = recyclerView.f1858e.n();
        int i2 = 0;
        W w2 = null;
        while (true) {
            if (i2 >= iN) {
                break;
            }
            W wI = RecyclerView.I(recyclerView.f1858e.m(i2));
            if (wI != null && !wI.h() && wI.f3489c == i) {
                if (!((ArrayList) recyclerView.f1858e.d).contains(wI.f3487a)) {
                    w2 = wI;
                    break;
                }
                w2 = wI;
            }
            i2++;
        }
        if (w2 == null || ((ArrayList) recyclerView.f1858e.d).contains(w2.f3487a)) {
            return null;
        }
        return w2;
    }

    public void c(int i, int i2) {
        int i3;
        int i4;
        RecyclerView recyclerView = this.f3662a;
        int iN = recyclerView.f1858e.n();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < iN; i6++) {
            View viewM = recyclerView.f1858e.m(i6);
            W wI = RecyclerView.I(viewM);
            if (wI != null && !wI.o() && (i4 = wI.f3489c) >= i && i4 < i5) {
                wI.a(2);
                wI.a(1024);
                ((I) viewM.getLayoutParams()).f3450c = true;
            }
        }
        N n2 = recyclerView.f1854b;
        ArrayList arrayList = n2.f3458c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            W w2 = (W) arrayList.get(size);
            if (w2 != null && (i3 = w2.f3489c) >= i && i3 < i5) {
                w2.a(2);
                n2.e(size);
            }
        }
        recyclerView.f1863g0 = true;
    }

    public void d(int i, int i2) {
        RecyclerView recyclerView = this.f3662a;
        int iN = recyclerView.f1858e.n();
        for (int i3 = 0; i3 < iN; i3++) {
            W wI = RecyclerView.I(recyclerView.f1858e.m(i3));
            if (wI != null && !wI.o() && wI.f3489c >= i) {
                wI.l(i2, false);
                recyclerView.f1856c0.f3473f = true;
            }
        }
        ArrayList arrayList = recyclerView.f1854b.f3458c;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            W w2 = (W) arrayList.get(i4);
            if (w2 != null && w2.f3489c >= i) {
                w2.l(i2, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.f1861f0 = true;
    }

    public void e(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        RecyclerView recyclerView = this.f3662a;
        int iN = recyclerView.f1858e.n();
        int i10 = -1;
        if (i < i2) {
            i4 = i;
            i3 = i2;
            i5 = -1;
        } else {
            i3 = i;
            i4 = i2;
            i5 = 1;
        }
        for (int i11 = 0; i11 < iN; i11++) {
            W wI = RecyclerView.I(recyclerView.f1858e.m(i11));
            if (wI != null && (i9 = wI.f3489c) >= i4 && i9 <= i3) {
                if (i9 == i) {
                    wI.l(i2 - i, false);
                } else {
                    wI.l(i5, false);
                }
                recyclerView.f1856c0.f3473f = true;
            }
        }
        N n2 = recyclerView.f1854b;
        n2.getClass();
        if (i < i2) {
            i7 = i;
            i6 = i2;
        } else {
            i6 = i;
            i7 = i2;
            i10 = 1;
        }
        ArrayList arrayList = n2.f3458c;
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            W w2 = (W) arrayList.get(i12);
            if (w2 != null && (i8 = w2.f3489c) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    w2.l(i2 - i, false);
                } else {
                    w2.l(i10, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.f1861f0 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f(n0.W r8, L.C0187q r9, L.C0187q r10) {
        /*
            r7 = this;
            androidx.recyclerview.widget.RecyclerView r7 = r7.f3662a
            r7.getClass()
            r0 = 0
            r8.n(r0)
            n0.D r0 = r7.f1836H
            r1 = r0
            n0.i r1 = (n0.C0452i) r1
            if (r9 == 0) goto L20
            r1.getClass()
            int r3 = r9.f559a
            int r5 = r10.f559a
            if (r3 != r5) goto L22
            int r0 = r9.f560b
            int r2 = r10.f560b
            if (r0 == r2) goto L20
            goto L22
        L20:
            r2 = r8
            goto L2c
        L22:
            int r4 = r9.f560b
            int r6 = r10.f560b
            r2 = r8
            boolean r8 = r1.g(r2, r3, r4, r5, r6)
            goto L3b
        L2c:
            r1.l(r2)
            android.view.View r8 = r2.f3487a
            r9 = 0
            r8.setAlpha(r9)
            java.util.ArrayList r8 = r1.i
            r8.add(r2)
            r8 = 1
        L3b:
            if (r8 == 0) goto L40
            r7.S()
        L40:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.C0467y.f(n0.W, L.q, L.q):void");
    }

    public void g(W w2, C0187q c0187q, C0187q c0187q2) {
        boolean zG;
        RecyclerView recyclerView = this.f3662a;
        recyclerView.f1854b.j(w2);
        recyclerView.f(w2);
        w2.n(false);
        C0452i c0452i = (C0452i) recyclerView.f1836H;
        c0452i.getClass();
        int i = c0187q.f559a;
        int i2 = c0187q.f560b;
        View view = w2.f3487a;
        int left = c0187q2 == null ? view.getLeft() : c0187q2.f559a;
        int top = c0187q2 == null ? view.getTop() : c0187q2.f560b;
        if (w2.h() || (i == left && i2 == top)) {
            c0452i.l(w2);
            c0452i.h.add(w2);
            zG = true;
        } else {
            view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
            zG = c0452i.g(w2, i, i2, left, top);
        }
        if (zG) {
            recyclerView.S();
        }
    }

    public void h(int i) {
        RecyclerView recyclerView = this.f3662a;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            RecyclerView.I(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }
}
