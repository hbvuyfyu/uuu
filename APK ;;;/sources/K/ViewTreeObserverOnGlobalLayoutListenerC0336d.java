package k;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Iterator;
import l.C0356I0;
import l.C0369P;
import l.C0376T;

/* JADX INFO: renamed from: k.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC0336d implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2986b;

    public /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC0336d(int i, Object obj) {
        this.f2985a = i;
        this.f2986b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        switch (this.f2985a) {
            case 0:
                g gVar = (g) this.f2986b;
                if (gVar.a()) {
                    ArrayList arrayList = gVar.h;
                    if (arrayList.size() > 0 && !((f) arrayList.get(0)).f2990a.f3149y) {
                        View view = gVar.f3003o;
                        if (view != null && view.isShown()) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                ((f) it.next()).f2990a.show();
                            }
                        } else {
                            gVar.dismiss();
                        }
                        break;
                    }
                }
                break;
            case 1:
                D d = (D) this.f2986b;
                if (d.a()) {
                    C0356I0 c0356i0 = d.h;
                    if (!c0356i0.f3149y) {
                        View view2 = d.f2960m;
                        if (view2 != null && view2.isShown()) {
                            c0356i0.show();
                        } else {
                            d.dismiss();
                        }
                    }
                }
                break;
            case 2:
                C0376T c0376t = (C0376T) this.f2986b;
                if (!c0376t.getInternalPopup().a()) {
                    c0376t.f3209f.g(c0376t.getTextDirection(), c0376t.getTextAlignment());
                }
                ViewTreeObserver viewTreeObserver = c0376t.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                }
                break;
            default:
                C0369P c0369p = (C0369P) this.f2986b;
                C0376T c0376t2 = c0369p.f3193E;
                c0369p.getClass();
                if (c0376t2.isAttachedToWindow() && c0376t2.getGlobalVisibleRect(c0369p.f3191C)) {
                    c0369p.q();
                    c0369p.show();
                } else {
                    c0369p.dismiss();
                }
                break;
        }
    }
}
