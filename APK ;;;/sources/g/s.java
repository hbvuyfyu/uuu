package g;

import L.S;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class s extends Z0.i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f2746f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f2747g;

    public /* synthetic */ s(int i, Object obj) {
        this.f2746f = i;
        this.f2747g = obj;
    }

    @Override // L.Z
    public final void a() {
        Object obj = this.f2747g;
        switch (this.f2746f) {
            case 0:
                B b2 = ((q) obj).f2743b;
                b2.f2641v.setAlpha(1.0f);
                b2.f2644y.d(null);
                b2.f2644y = null;
                break;
            case 1:
                B b3 = (B) obj;
                b3.f2641v.setAlpha(1.0f);
                b3.f2644y.d(null);
                b3.f2644y = null;
                break;
            default:
                C.j jVar = (C.j) obj;
                ((B) jVar.f242c).f2641v.setVisibility(8);
                B b4 = (B) jVar.f242c;
                PopupWindow popupWindow = b4.f2642w;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (b4.f2641v.getParent() instanceof View) {
                    View view = (View) b4.f2641v.getParent();
                    WeakHashMap weakHashMap = S.f493a;
                    L.E.c(view);
                }
                b4.f2641v.e();
                b4.f2644y.d(null);
                b4.f2644y = null;
                ViewGroup viewGroup = b4.f2598A;
                WeakHashMap weakHashMap2 = S.f493a;
                L.E.c(viewGroup);
                break;
        }
    }

    @Override // Z0.i, L.Z
    public void c() {
        Object obj = this.f2747g;
        switch (this.f2746f) {
            case 0:
                ((q) obj).f2743b.f2641v.setVisibility(0);
                break;
            case 1:
                B b2 = (B) obj;
                b2.f2641v.setVisibility(0);
                if (b2.f2641v.getParent() instanceof View) {
                    View view = (View) b2.f2641v.getParent();
                    WeakHashMap weakHashMap = S.f493a;
                    L.E.c(view);
                }
                break;
        }
    }
}
