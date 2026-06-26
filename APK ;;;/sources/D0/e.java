package D0;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import y.AbstractC0542a;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends Z0.i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f289f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AbstractC0542a f290g;

    public /* synthetic */ e(AbstractC0542a abstractC0542a, int i) {
        this.f289f = i;
        this.f290g = abstractC0542a;
    }

    @Override // Z0.i
    public int E(View view) {
        switch (this.f289f) {
            case 1:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f290g;
                return sideSheetBehavior.f2168l + sideSheetBehavior.f2171o;
            default:
                return super.E(view);
        }
    }

    @Override // Z0.i
    public int F() {
        switch (this.f289f) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f290g;
                return bottomSheetBehavior.f1977I ? bottomSheetBehavior.f1988T : bottomSheetBehavior.G;
            default:
                return super.F();
        }
    }

    @Override // Z0.i
    public final void W(int i) {
        switch (this.f289f) {
            case 0:
                if (i == 1) {
                    BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f290g;
                    if (bottomSheetBehavior.f1979K) {
                        bottomSheetBehavior.C(1);
                    }
                }
                break;
            default:
                if (i == 1) {
                    SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f290g;
                    if (sideSheetBehavior.f2165g) {
                        sideSheetBehavior.r(1);
                    }
                }
                break;
        }
    }

    @Override // Z0.i
    public final void X(View view, int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        switch (this.f289f) {
            case 0:
                ((BottomSheetBehavior) this.f290g).u(i2);
                return;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f290g;
                WeakReference weakReference = sideSheetBehavior.f2173q;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) != null) {
                    sideSheetBehavior.f2160a.g0(marginLayoutParams, view.getLeft(), view.getRight());
                    view2.setLayoutParams(marginLayoutParams);
                }
                LinkedHashSet linkedHashSet = sideSheetBehavior.f2177u;
                if (linkedHashSet.isEmpty()) {
                    return;
                }
                sideSheetBehavior.f2160a.k(i);
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    it.next().getClass();
                    throw new ClassCastException();
                }
                return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e9  */
    @Override // Z0.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Y(android.view.View r5, float r6, float r7) {
        /*
            Method dump skipped, instruction units count: 340
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: D0.e.Y(android.view.View, float, float):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0048  */
    @Override // Z0.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean l0(android.view.View r4, int r5) {
        /*
            r3 = this;
            int r0 = r3.f289f
            switch(r0) {
                case 0: goto L1c;
                default: goto L5;
            }
        L5:
            y.a r3 = r3.f290g
            com.google.android.material.sidesheet.SideSheetBehavior r3 = (com.google.android.material.sidesheet.SideSheetBehavior) r3
            int r5 = r3.h
            r0 = 0
            r1 = 1
            if (r5 != r1) goto L10
            goto L1b
        L10:
            java.lang.ref.WeakReference r3 = r3.f2172p
            if (r3 == 0) goto L1b
            java.lang.Object r3 = r3.get()
            if (r3 != r4) goto L1b
            r0 = r1
        L1b:
            return r0
        L1c:
            y.a r3 = r3.f290g
            com.google.android.material.bottomsheet.BottomSheetBehavior r3 = (com.google.android.material.bottomsheet.BottomSheetBehavior) r3
            int r0 = r3.f1980L
            r1 = 1
            if (r0 != r1) goto L26
            goto L56
        L26:
            boolean r2 = r3.f1996a0
            if (r2 == 0) goto L2b
            goto L56
        L2b:
            r2 = 3
            if (r0 != r2) goto L48
            int r0 = r3.f1993Y
            if (r0 != r5) goto L48
            java.lang.ref.WeakReference r5 = r3.f1990V
            if (r5 == 0) goto L3d
            java.lang.Object r5 = r5.get()
            android.view.View r5 = (android.view.View) r5
            goto L3e
        L3d:
            r5 = 0
        L3e:
            if (r5 == 0) goto L48
            r0 = -1
            boolean r5 = r5.canScrollVertically(r0)
            if (r5 == 0) goto L48
            goto L56
        L48:
            java.lang.System.currentTimeMillis()
            java.lang.ref.WeakReference r3 = r3.f1989U
            if (r3 == 0) goto L56
            java.lang.Object r3 = r3.get()
            if (r3 != r4) goto L56
            goto L57
        L56:
            r1 = 0
        L57:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: D0.e.l0(android.view.View, int):boolean");
    }

    @Override // Z0.i
    public final int m(View view, int i) {
        switch (this.f289f) {
            case 0:
                return view.getLeft();
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f290g;
                return Z0.i.l(i, sideSheetBehavior.f2160a.A(), sideSheetBehavior.f2160a.z());
        }
    }

    @Override // Z0.i
    public final int n(View view, int i) {
        switch (this.f289f) {
            case 0:
                return Z0.i.l(i, ((BottomSheetBehavior) this.f290g).x(), F());
            default:
                return view.getTop();
        }
    }
}
