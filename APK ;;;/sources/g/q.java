package g;

import L.S;
import L.Y;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes2.dex */
public final class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B f2743b;

    public /* synthetic */ q(B b2, int i) {
        this.f2742a = i;
        this.f2743b = b2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        switch (this.f2742a) {
            case 0:
                B b2 = this.f2743b;
                if ((b2.f2622Z & 1) != 0) {
                    b2.u(0);
                }
                if ((b2.f2622Z & 4096) != 0) {
                    b2.u(108);
                }
                b2.f2621Y = false;
                b2.f2622Z = 0;
                break;
            default:
                B b3 = this.f2743b;
                b3.f2642w.showAtLocation(b3.f2641v, 55, 0, 0);
                Y y2 = b3.f2644y;
                if (y2 != null) {
                    y2.b();
                }
                if (!(b3.f2645z && (viewGroup = b3.f2598A) != null && viewGroup.isLaidOut())) {
                    b3.f2641v.setAlpha(1.0f);
                    b3.f2641v.setVisibility(0);
                } else {
                    b3.f2641v.setAlpha(0.0f);
                    Y yA = S.a(b3.f2641v);
                    yA.a(1.0f);
                    b3.f2644y = yA;
                    yA.d(new s(0, this));
                }
                break;
        }
    }
}
