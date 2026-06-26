package a;

import Y.I;
import Y.S;
import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import f0.y;
import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f1489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j1.h f1490b = new j1.h();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public I f1491c;
    public final OnBackInvokedCallback d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public OnBackInvokedDispatcher f1492e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1493f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1494g;

    public v(Runnable runnable) {
        this.f1489a = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            this.d = i >= 34 ? r.f1479a.a(new C0237m(this, 0), new C0237m(this, 1), new C0238n(0, this), new C0238n(1, this)) : C0240p.f1475a.a(new C0238n(2, this));
        }
    }

    public final void a() {
        Object objPrevious;
        j1.h hVar = this.f1490b;
        hVar.getClass();
        ListIterator listIterator = hVar.listIterator(hVar.f2941c);
        while (true) {
            if (listIterator.hasPrevious()) {
                objPrevious = listIterator.previous();
                if (((I) objPrevious).f1156a) {
                    break;
                }
            } else {
                objPrevious = null;
                break;
            }
        }
        I i = (I) objPrevious;
        this.f1491c = null;
        if (i == null) {
            this.f1489a.run();
            return;
        }
        switch (i.d) {
            case 0:
                S s2 = (S) i.f1159e;
                s2.y(true);
                if (!s2.h.f1156a) {
                    s2.f1191g.a();
                } else {
                    s2.P();
                }
                break;
            default:
                i0.j jVar = ((y) i.f1159e).f2555b;
                if (!jVar.f2830f.isEmpty()) {
                    f0.v vVarF = jVar.f();
                    q1.d.b(vVarF);
                    if (jVar.k(vVarF.f2549b.f2850a, true, false)) {
                        jVar.b();
                    }
                    break;
                }
                break;
        }
    }

    public final void b(boolean z2) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f1492e;
        OnBackInvokedCallback onBackInvokedCallback = this.d;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        C0240p c0240p = C0240p.f1475a;
        if (z2 && !this.f1493f) {
            c0240p.b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f1493f = true;
        } else {
            if (z2 || !this.f1493f) {
                return;
            }
            c0240p.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f1493f = false;
        }
    }

    public final void c() {
        boolean z2 = this.f1494g;
        boolean z3 = false;
        j1.h hVar = this.f1490b;
        if (hVar == null || !hVar.isEmpty()) {
            Iterator<E> it = hVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((I) it.next()).f1156a) {
                    z3 = true;
                    break;
                }
            }
        }
        this.f1494g = z3;
        if (z3 == z2 || Build.VERSION.SDK_INT < 33) {
            return;
        }
        b(z3);
    }
}
