package D0;

import L.S;
import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import y.AbstractC0542a;

/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f302c;
    public final Runnable d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AbstractC0542a f303e;

    public j(SideSheetBehavior sideSheetBehavior) {
        this.f300a = 1;
        this.f303e = sideSheetBehavior;
        this.d = new F0.b(3, this);
    }

    public final void a(int i) {
        Runnable runnable = this.d;
        AbstractC0542a abstractC0542a = this.f303e;
        switch (this.f300a) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) abstractC0542a;
                WeakReference weakReference = bottomSheetBehavior.f1989U;
                if (weakReference != null && weakReference.get() != null) {
                    this.f301b = i;
                    if (!this.f302c) {
                        WeakHashMap weakHashMap = S.f493a;
                        ((View) bottomSheetBehavior.f1989U.get()).postOnAnimation((i) runnable);
                        this.f302c = true;
                    }
                    break;
                }
                break;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) abstractC0542a;
                WeakReference weakReference2 = sideSheetBehavior.f2172p;
                if (weakReference2 != null && weakReference2.get() != null) {
                    this.f301b = i;
                    if (!this.f302c) {
                        WeakHashMap weakHashMap2 = S.f493a;
                        ((View) sideSheetBehavior.f2172p.get()).postOnAnimation((F0.b) runnable);
                        this.f302c = true;
                    }
                    break;
                }
                break;
        }
    }

    public j(BottomSheetBehavior bottomSheetBehavior) {
        this.f300a = 0;
        this.f303e = bottomSheetBehavior;
        this.d = new i(0, this);
    }
}
