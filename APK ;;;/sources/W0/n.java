package W0;

import L.E;
import L.S;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import java.util.WeakHashMap;
import k.D;

/* JADX INFO: loaded from: classes2.dex */
public final class n implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1056b;

    public /* synthetic */ n(int i, Object obj) {
        this.f1055a = i;
        this.f1056b = obj;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        AccessibilityManager accessibilityManager;
        Object obj = this.f1056b;
        switch (this.f1055a) {
            case 0:
                p pVar = (p) obj;
                if (pVar.f1077u != null && (accessibilityManager = pVar.f1076t) != null) {
                    WeakHashMap weakHashMap = S.f493a;
                    if (pVar.isAttachedToWindow()) {
                        accessibilityManager.addTouchExplorationStateChangeListener(new M.b(pVar.f1077u));
                    }
                    break;
                }
                break;
            case 1:
                View view2 = (View) obj;
                view2.removeOnAttachStateChangeListener(this);
                WeakHashMap weakHashMap2 = S.f493a;
                E.c(view2);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        AccessibilityManager accessibilityManager;
        switch (this.f1055a) {
            case 0:
                p pVar = (p) this.f1056b;
                Q.b bVar = pVar.f1077u;
                if (bVar != null && (accessibilityManager = pVar.f1076t) != null) {
                    accessibilityManager.removeTouchExplorationStateChangeListener(new M.b(bVar));
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                k.g gVar = (k.g) this.f1056b;
                ViewTreeObserver viewTreeObserver = gVar.f3012x;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        gVar.f3012x = view.getViewTreeObserver();
                    }
                    gVar.f3012x.removeGlobalOnLayoutListener(gVar.i);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            default:
                D d = (D) this.f1056b;
                ViewTreeObserver viewTreeObserver2 = d.f2962o;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        d.f2962o = view.getViewTreeObserver();
                    }
                    d.f2962o.removeGlobalOnLayoutListener(d.i);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
        }
    }
}
