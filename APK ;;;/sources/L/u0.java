package L;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class u0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u0 f570b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s0 f571a;

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            f570b = r0.f564q;
        } else {
            f570b = s0.f565b;
        }
    }

    public u0(WindowInsets windowInsets) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f571a = new r0(this, windowInsets);
        } else {
            this.f571a = new q0(this, windowInsets);
        }
    }

    public static u0 f(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        u0 u0Var = new u0(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = S.f493a;
            u0 u0VarA = H.a(view);
            s0 s0Var = u0Var.f571a;
            s0Var.p(u0VarA);
            s0Var.d(view.getRootView());
        }
        return u0Var;
    }

    public final int a() {
        return this.f571a.j().d;
    }

    public final int b() {
        return this.f571a.j().f274a;
    }

    public final int c() {
        return this.f571a.j().f276c;
    }

    public final int d() {
        return this.f571a.j().f275b;
    }

    public final WindowInsets e() {
        s0 s0Var = this.f571a;
        if (s0Var instanceof n0) {
            return ((n0) s0Var).f554c;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        return Objects.equals(this.f571a, ((u0) obj).f571a);
    }

    public final int hashCode() {
        s0 s0Var = this.f571a;
        if (s0Var == null) {
            return 0;
        }
        return s0Var.hashCode();
    }

    public u0() {
        this.f571a = new s0(this);
    }
}
