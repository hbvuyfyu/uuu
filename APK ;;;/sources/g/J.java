package g;

import L.S;
import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class J extends Z0.i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f2660f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ L f2661g;

    public /* synthetic */ J(L l2, int i) {
        this.f2660f = i;
        this.f2661g = l2;
    }

    @Override // L.Z
    public final void a() {
        View view;
        L l2 = this.f2661g;
        switch (this.f2660f) {
            case 0:
                if (l2.f2682s && (view = l2.f2674k) != null) {
                    view.setTranslationY(0.0f);
                    l2.h.setTranslationY(0.0f);
                }
                l2.h.setVisibility(8);
                l2.h.setTransitioning(false);
                l2.f2686w = null;
                C.j jVar = l2.f2678o;
                if (jVar != null) {
                    jVar.B(l2.f2677n);
                    l2.f2677n = null;
                    l2.f2678o = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = l2.f2672g;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = S.f493a;
                    L.E.c(actionBarOverlayLayout);
                }
                break;
            default:
                l2.f2686w = null;
                l2.h.requestLayout();
                break;
        }
    }
}
