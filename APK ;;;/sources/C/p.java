package C;

import U.t;
import android.view.View;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.xiaomi.vlive.ui.controller.ControllerFragment;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f253c;

    public /* synthetic */ p(Object obj, int i, int i2) {
        this.f251a = i2;
        this.f253c = obj;
        this.f252b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f251a) {
            case 0:
                ((b) this.f253c).g(this.f252b);
                break;
            case 1:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f253c;
                View view = (View) sideSheetBehavior.f2172p.get();
                if (view != null) {
                    sideSheetBehavior.t(view, this.f252b, false);
                }
                break;
            default:
                ControllerFragment controllerFragment = (ControllerFragment) this.f253c;
                if (this.f252b == 0) {
                    controllerFragment.getClass();
                    t.g("替换失败");
                }
                controllerFragment.f2325W.f2401v.c();
                controllerFragment.f2325W.f2401v.setEnabled(true);
                break;
        }
    }
}
