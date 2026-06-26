package y0;

import L.S;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.datepicker.k;
import java.util.WeakHashMap;
import y.AbstractC0542a;

/* JADX INFO: renamed from: y0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0549a extends AbstractC0542a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f4410a;

    @Override // y.AbstractC0542a
    public boolean g(CoordinatorLayout coordinatorLayout, View view, int i) {
        r(coordinatorLayout, view, i);
        if (this.f4410a == null) {
            this.f4410a = new k(view);
        }
        k kVar = this.f4410a;
        View view2 = (View) kVar.f2098a;
        kVar.f2099b = view2.getTop();
        kVar.f2100c = view2.getLeft();
        k kVar2 = this.f4410a;
        View view3 = (View) kVar2.f2098a;
        int top = 0 - (view3.getTop() - kVar2.f2099b);
        WeakHashMap weakHashMap = S.f493a;
        view3.offsetTopAndBottom(top);
        view3.offsetLeftAndRight(0 - (view3.getLeft() - kVar2.f2100c));
        return true;
    }

    public void r(CoordinatorLayout coordinatorLayout, View view, int i) {
        coordinatorLayout.q(view, i);
    }
}
