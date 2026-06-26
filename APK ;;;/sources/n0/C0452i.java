package n0;

import L.C0187q;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: renamed from: n0.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0452i extends D {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static TimeInterpolator f3566s;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3567g;
    public ArrayList h;
    public ArrayList i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList f3568j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList f3569k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList f3570l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList f3571m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ArrayList f3572n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ArrayList f3573o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ArrayList f3574p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ArrayList f3575q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ArrayList f3576r;

    public static void h(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((W) arrayList.get(size)).f3487a.animate().cancel();
        }
    }

    @Override // n0.D
    public final boolean a(W w2, W w3, C0187q c0187q, C0187q c0187q2) {
        int i;
        int i2;
        int i3 = c0187q.f559a;
        int i4 = c0187q.f560b;
        if (w3.o()) {
            int i5 = c0187q.f559a;
            i2 = c0187q.f560b;
            i = i5;
        } else {
            i = c0187q2.f559a;
            i2 = c0187q2.f560b;
        }
        if (w2 == w3) {
            return g(w2, i3, i4, i, i2);
        }
        View view = w2.f3487a;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        l(w2);
        view.setTranslationX(translationX);
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        l(w3);
        float f2 = -((int) ((i - i3) - translationX));
        View view2 = w3.f3487a;
        view2.setTranslationX(f2);
        view2.setTranslationY(-((int) ((i2 - i4) - translationY)));
        view2.setAlpha(0.0f);
        ArrayList arrayList = this.f3569k;
        C0450g c0450g = new C0450g();
        c0450g.f3554a = w2;
        c0450g.f3555b = w3;
        c0450g.f3556c = i3;
        c0450g.d = i4;
        c0450g.f3557e = i;
        c0450g.f3558f = i2;
        arrayList.add(c0450g);
        return true;
    }

    @Override // n0.D
    public final void d(W w2) {
        View view = w2.f3487a;
        view.animate().cancel();
        ArrayList arrayList = this.f3568j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((C0451h) arrayList.get(size)).f3562a == w2) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                c(w2);
                arrayList.remove(size);
            }
        }
        j(this.f3569k, w2);
        if (this.h.remove(w2)) {
            view.setAlpha(1.0f);
            c(w2);
        }
        if (this.i.remove(w2)) {
            view.setAlpha(1.0f);
            c(w2);
        }
        ArrayList arrayList2 = this.f3572n;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            j(arrayList3, w2);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList arrayList4 = this.f3571m;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList5 = (ArrayList) arrayList4.get(size3);
            int size4 = arrayList5.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (((C0451h) arrayList5.get(size4)).f3562a == w2) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    c(w2);
                    arrayList5.remove(size4);
                    if (arrayList5.isEmpty()) {
                        arrayList4.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        ArrayList arrayList6 = this.f3570l;
        for (int size5 = arrayList6.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size5);
            if (arrayList7.remove(w2)) {
                view.setAlpha(1.0f);
                c(w2);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.f3575q.remove(w2);
        this.f3573o.remove(w2);
        this.f3576r.remove(w2);
        this.f3574p.remove(w2);
        i();
    }

    @Override // n0.D
    public final void e() {
        ArrayList arrayList = this.f3568j;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            C0451h c0451h = (C0451h) arrayList.get(size);
            View view = c0451h.f3562a.f3487a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            c(c0451h.f3562a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.h;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            c((W) arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.i;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            W w2 = (W) arrayList3.get(size3);
            w2.f3487a.setAlpha(1.0f);
            c(w2);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.f3569k;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            C0450g c0450g = (C0450g) arrayList4.get(size4);
            W w3 = c0450g.f3554a;
            if (w3 != null) {
                k(c0450g, w3);
            }
            W w4 = c0450g.f3555b;
            if (w4 != null) {
                k(c0450g, w4);
            }
        }
        arrayList4.clear();
        if (f()) {
            ArrayList arrayList5 = this.f3571m;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    C0451h c0451h2 = (C0451h) arrayList6.get(size6);
                    View view2 = c0451h2.f3562a.f3487a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    c(c0451h2.f3562a);
                    arrayList6.remove(size6);
                    if (arrayList6.isEmpty()) {
                        arrayList5.remove(arrayList6);
                    }
                }
            }
            ArrayList arrayList7 = this.f3570l;
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList8 = (ArrayList) arrayList7.get(size7);
                for (int size8 = arrayList8.size() - 1; size8 >= 0; size8--) {
                    W w5 = (W) arrayList8.get(size8);
                    w5.f3487a.setAlpha(1.0f);
                    c(w5);
                    arrayList8.remove(size8);
                    if (arrayList8.isEmpty()) {
                        arrayList7.remove(arrayList8);
                    }
                }
            }
            ArrayList arrayList9 = this.f3572n;
            for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList9.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    C0450g c0450g2 = (C0450g) arrayList10.get(size10);
                    W w6 = c0450g2.f3554a;
                    if (w6 != null) {
                        k(c0450g2, w6);
                    }
                    W w7 = c0450g2.f3555b;
                    if (w7 != null) {
                        k(c0450g2, w7);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList9.remove(arrayList10);
                    }
                }
            }
            h(this.f3575q);
            h(this.f3574p);
            h(this.f3573o);
            h(this.f3576r);
            ArrayList arrayList11 = this.f3427b;
            if (arrayList11.size() > 0) {
                arrayList11.get(0).getClass();
                throw new ClassCastException();
            }
            arrayList11.clear();
        }
    }

    @Override // n0.D
    public final boolean f() {
        return (this.i.isEmpty() && this.f3569k.isEmpty() && this.f3568j.isEmpty() && this.h.isEmpty() && this.f3574p.isEmpty() && this.f3575q.isEmpty() && this.f3573o.isEmpty() && this.f3576r.isEmpty() && this.f3571m.isEmpty() && this.f3570l.isEmpty() && this.f3572n.isEmpty()) ? false : true;
    }

    public final boolean g(W w2, int i, int i2, int i3, int i4) {
        View view = w2.f3487a;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) w2.f3487a.getTranslationY());
        l(w2);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            c(w2);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        ArrayList arrayList = this.f3568j;
        C0451h c0451h = new C0451h();
        c0451h.f3562a = w2;
        c0451h.f3563b = translationX;
        c0451h.f3564c = translationY;
        c0451h.d = i3;
        c0451h.f3565e = i4;
        arrayList.add(c0451h);
        return true;
    }

    public final void i() {
        if (f()) {
            return;
        }
        ArrayList arrayList = this.f3427b;
        if (arrayList.size() <= 0) {
            arrayList.clear();
        } else {
            arrayList.get(0).getClass();
            throw new ClassCastException();
        }
    }

    public final void j(ArrayList arrayList, W w2) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C0450g c0450g = (C0450g) arrayList.get(size);
            if (k(c0450g, w2) && c0450g.f3554a == null && c0450g.f3555b == null) {
                arrayList.remove(c0450g);
            }
        }
    }

    public final boolean k(C0450g c0450g, W w2) {
        if (c0450g.f3555b == w2) {
            c0450g.f3555b = null;
        } else {
            if (c0450g.f3554a != w2) {
                return false;
            }
            c0450g.f3554a = null;
        }
        w2.f3487a.setAlpha(1.0f);
        View view = w2.f3487a;
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        c(w2);
        return true;
    }

    public final void l(W w2) {
        if (f3566s == null) {
            f3566s = new ValueAnimator().getInterpolator();
        }
        w2.f3487a.animate().setInterpolator(f3566s);
        d(w2);
    }
}
