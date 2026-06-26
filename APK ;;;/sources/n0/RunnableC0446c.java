package n0;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: n0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC0446c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f3519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0452i f3520c;

    public /* synthetic */ RunnableC0446c(C0452i c0452i, ArrayList arrayList, int i) {
        this.f3518a = i;
        this.f3520c = c0452i;
        this.f3519b = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3518a) {
            case 0:
                ArrayList arrayList = this.f3519b;
                Iterator it = arrayList.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    C0452i c0452i = this.f3520c;
                    if (!zHasNext) {
                        arrayList.clear();
                        c0452i.f3571m.remove(arrayList);
                    } else {
                        C0451h c0451h = (C0451h) it.next();
                        W w2 = c0451h.f3562a;
                        c0452i.getClass();
                        View view = w2.f3487a;
                        int i = c0451h.d - c0451h.f3563b;
                        int i2 = c0451h.f3565e - c0451h.f3564c;
                        if (i != 0) {
                            view.animate().translationX(0.0f);
                        }
                        if (i2 != 0) {
                            view.animate().translationY(0.0f);
                        }
                        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                        c0452i.f3574p.add(w2);
                        viewPropertyAnimatorAnimate.setDuration(c0452i.f3429e).setListener(new C0448e(c0452i, w2, i, view, i2, viewPropertyAnimatorAnimate)).start();
                    }
                    break;
                }
                break;
            case 1:
                ArrayList arrayList2 = this.f3519b;
                Iterator it2 = arrayList2.iterator();
                while (true) {
                    boolean zHasNext2 = it2.hasNext();
                    C0452i c0452i2 = this.f3520c;
                    if (!zHasNext2) {
                        arrayList2.clear();
                        c0452i2.f3572n.remove(arrayList2);
                        break;
                    } else {
                        C0450g c0450g = (C0450g) it2.next();
                        c0452i2.getClass();
                        W w3 = c0450g.f3554a;
                        View view2 = w3 == null ? null : w3.f3487a;
                        W w4 = c0450g.f3555b;
                        View view3 = w4 != null ? w4.f3487a : null;
                        ArrayList arrayList3 = c0452i2.f3576r;
                        long j2 = c0452i2.f3430f;
                        if (view2 != null) {
                            ViewPropertyAnimator duration = view2.animate().setDuration(j2);
                            arrayList3.add(c0450g.f3554a);
                            duration.translationX(c0450g.f3557e - c0450g.f3556c);
                            duration.translationY(c0450g.f3558f - c0450g.d);
                            duration.alpha(0.0f).setListener(new C0449f(c0452i2, c0450g, duration, view2, 0)).start();
                        }
                        if (view3 != null) {
                            ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view3.animate();
                            arrayList3.add(c0450g.f3555b);
                            viewPropertyAnimatorAnimate2.translationX(0.0f).translationY(0.0f).setDuration(j2).alpha(1.0f).setListener(new C0449f(c0452i2, c0450g, viewPropertyAnimatorAnimate2, view3, 1)).start();
                        }
                    }
                }
                break;
            default:
                ArrayList arrayList4 = this.f3519b;
                Iterator it3 = arrayList4.iterator();
                while (true) {
                    boolean zHasNext3 = it3.hasNext();
                    C0452i c0452i3 = this.f3520c;
                    if (!zHasNext3) {
                        arrayList4.clear();
                        c0452i3.f3570l.remove(arrayList4);
                    } else {
                        W w5 = (W) it3.next();
                        c0452i3.getClass();
                        View view4 = w5.f3487a;
                        ViewPropertyAnimator viewPropertyAnimatorAnimate3 = view4.animate();
                        c0452i3.f3573o.add(w5);
                        viewPropertyAnimatorAnimate3.alpha(1.0f).setDuration(c0452i3.f3428c).setListener(new C0447d(c0452i3, w5, view4, viewPropertyAnimatorAnimate3)).start();
                    }
                    break;
                }
                break;
        }
    }
}
