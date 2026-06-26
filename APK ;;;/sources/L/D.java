package L;

import android.os.Build;
import android.view.View;
import java.nio.ByteBuffer;
import java.util.ConcurrentModificationException;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f488c;
    public Object d;

    public D() {
        if (T0.e.f848b == null) {
            T0.e.f848b = new T0.e(6);
        }
    }

    public int a(int i) {
        if (i < this.f488c) {
            return ((ByteBuffer) this.d).getShort(this.f487b + i);
        }
        return 0;
    }

    public void b() {
        if (((k1.c) this.d).h != this.f488c) {
            throw new ConcurrentModificationException();
        }
    }

    public abstract Object c(View view);

    public abstract void d(View view, Object obj);

    public void e() {
        while (true) {
            int i = this.f486a;
            k1.c cVar = (k1.c) this.d;
            if (i >= cVar.f3107f || cVar.f3105c[i] >= 0) {
                return;
            } else {
                this.f486a = i + 1;
            }
        }
    }

    public void f(View view, Object obj) {
        Object tag;
        if (Build.VERSION.SDK_INT >= this.f487b) {
            d(view, obj);
            return;
        }
        if (Build.VERSION.SDK_INT >= this.f487b) {
            tag = c(view);
        } else {
            tag = view.getTag(this.f486a);
            if (!((Class) this.d).isInstance(tag)) {
                tag = null;
            }
        }
        if (g(tag, obj)) {
            WeakHashMap weakHashMap = S.f493a;
            View.AccessibilityDelegate accessibilityDelegateA = M.a(view);
            C0172b c0172b = accessibilityDelegateA != null ? accessibilityDelegateA instanceof C0171a ? ((C0171a) accessibilityDelegateA).f499a : new C0172b(accessibilityDelegateA) : null;
            if (c0172b == null) {
                c0172b = new C0172b();
            }
            S.h(view, c0172b);
            view.setTag(this.f486a, obj);
            S.d(view, this.f488c);
        }
    }

    public abstract boolean g(Object obj, Object obj2);

    public boolean hasNext() {
        return this.f486a < ((k1.c) this.d).f3107f;
    }

    public void remove() {
        b();
        if (this.f487b == -1) {
            throw new IllegalStateException("Call next() before removing element from the iterator.");
        }
        k1.c cVar = (k1.c) this.d;
        cVar.b();
        cVar.k(this.f487b);
        this.f487b = -1;
        this.f488c = cVar.h;
    }
}
