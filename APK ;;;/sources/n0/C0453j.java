package n0;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: n0.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0453j extends K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0455l f3577a;

    public C0453j(C0455l c0455l) {
        this.f3577a = c0455l;
    }

    @Override // n0.K
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
        int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        C0455l c0455l = this.f3577a;
        int iComputeVerticalScrollRange = c0455l.f3599s.computeVerticalScrollRange();
        int i3 = c0455l.f3598r;
        int i4 = iComputeVerticalScrollRange - i3;
        int i5 = c0455l.f3584a;
        c0455l.f3600t = i4 > 0 && i3 >= i5;
        int iComputeHorizontalScrollRange = c0455l.f3599s.computeHorizontalScrollRange();
        int i6 = c0455l.f3597q;
        boolean z2 = iComputeHorizontalScrollRange - i6 > 0 && i6 >= i5;
        c0455l.f3601u = z2;
        boolean z3 = c0455l.f3600t;
        if (!z3 && !z2) {
            if (c0455l.f3602v != 0) {
                c0455l.f(0);
                return;
            }
            return;
        }
        if (z3) {
            float f2 = i3;
            c0455l.f3592l = (int) ((((f2 / 2.0f) + iComputeVerticalScrollOffset) * f2) / iComputeVerticalScrollRange);
            c0455l.f3591k = Math.min(i3, (i3 * i3) / iComputeVerticalScrollRange);
        }
        if (c0455l.f3601u) {
            float f3 = iComputeHorizontalScrollOffset;
            float f4 = i6;
            c0455l.f3595o = (int) ((((f4 / 2.0f) + f3) * f4) / iComputeHorizontalScrollRange);
            c0455l.f3594n = Math.min(i6, (i6 * i6) / iComputeHorizontalScrollRange);
        }
        int i7 = c0455l.f3602v;
        if (i7 == 0 || i7 == 1) {
            c0455l.f(1);
        }
    }
}
