package L;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public abstract class n0 extends s0 {
    public static boolean h;
    public static Method i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Class f551j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static Field f552k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Field f553l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WindowInsets f554c;
    public D.c[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public D.c f555e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public u0 f556f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public D.c f557g;

    public n0(u0 u0Var, WindowInsets windowInsets) {
        super(u0Var);
        this.f555e = null;
        this.f554c = windowInsets;
    }

    @SuppressLint({"WrongConstant"})
    private D.c q(int i2, boolean z2) {
        D.c cVarA = D.c.f273e;
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                cVarA = D.c.a(cVarA, r(i3, z2));
            }
        }
        return cVarA;
    }

    private D.c s() {
        u0 u0Var = this.f556f;
        return u0Var != null ? u0Var.f571a.h() : D.c.f273e;
    }

    private D.c t(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!h) {
            u();
        }
        Method method = i;
        if (method != null && f551j != null && f552k != null) {
            try {
                Object objInvoke = method.invoke(view, new Object[0]);
                if (objInvoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) f552k.get(f553l.get(objInvoke));
                if (rect != null) {
                    return D.c.b(rect.left, rect.top, rect.right, rect.bottom);
                }
            } catch (ReflectiveOperationException e2) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e2.getMessage(), e2);
            }
        }
        return null;
    }

    @SuppressLint({"PrivateApi"})
    private static void u() {
        try {
            i = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            f551j = cls;
            f552k = cls.getDeclaredField("mVisibleInsets");
            f553l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            f552k.setAccessible(true);
            f553l.setAccessible(true);
        } catch (ReflectiveOperationException e2) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e2.getMessage(), e2);
        }
        h = true;
    }

    @Override // L.s0
    public void d(View view) {
        D.c cVarT = t(view);
        if (cVarT == null) {
            cVarT = D.c.f273e;
        }
        v(cVarT);
    }

    @Override // L.s0
    public D.c f(int i2) {
        return q(i2, false);
    }

    @Override // L.s0
    public final D.c j() {
        if (this.f555e == null) {
            WindowInsets windowInsets = this.f554c;
            this.f555e = D.c.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.f555e;
    }

    @Override // L.s0
    public boolean n() {
        return this.f554c.isRound();
    }

    @Override // L.s0
    public void o(D.c[] cVarArr) {
        this.d = cVarArr;
    }

    @Override // L.s0
    public void p(u0 u0Var) {
        this.f556f = u0Var;
    }

    public D.c r(int i2, boolean z2) {
        D.c cVarH;
        int i3;
        if (i2 == 1) {
            return z2 ? D.c.b(0, Math.max(s().f275b, j().f275b), 0, 0) : D.c.b(0, j().f275b, 0, 0);
        }
        if (i2 == 2) {
            if (z2) {
                D.c cVarS = s();
                D.c cVarH2 = h();
                return D.c.b(Math.max(cVarS.f274a, cVarH2.f274a), 0, Math.max(cVarS.f276c, cVarH2.f276c), Math.max(cVarS.d, cVarH2.d));
            }
            D.c cVarJ = j();
            u0 u0Var = this.f556f;
            cVarH = u0Var != null ? u0Var.f571a.h() : null;
            int iMin = cVarJ.d;
            if (cVarH != null) {
                iMin = Math.min(iMin, cVarH.d);
            }
            return D.c.b(cVarJ.f274a, 0, cVarJ.f276c, iMin);
        }
        D.c cVar = D.c.f273e;
        if (i2 == 8) {
            D.c[] cVarArr = this.d;
            cVarH = cVarArr != null ? cVarArr[Z0.i.G(8)] : null;
            if (cVarH != null) {
                return cVarH;
            }
            D.c cVarJ2 = j();
            D.c cVarS2 = s();
            int i4 = cVarJ2.d;
            if (i4 > cVarS2.d) {
                return D.c.b(0, 0, 0, i4);
            }
            D.c cVar2 = this.f557g;
            return (cVar2 == null || cVar2.equals(cVar) || (i3 = this.f557g.d) <= cVarS2.d) ? cVar : D.c.b(0, 0, 0, i3);
        }
        if (i2 == 16) {
            return i();
        }
        if (i2 == 32) {
            return g();
        }
        if (i2 == 64) {
            return k();
        }
        if (i2 != 128) {
            return cVar;
        }
        u0 u0Var2 = this.f556f;
        C0180j c0180jE = u0Var2 != null ? u0Var2.f571a.e() : e();
        if (c0180jE == null) {
            return cVar;
        }
        DisplayCutout displayCutout = c0180jE.f536a;
        return D.c.b(AbstractC0179i.d(displayCutout), AbstractC0179i.f(displayCutout), AbstractC0179i.e(displayCutout), AbstractC0179i.c(displayCutout));
    }

    public void v(D.c cVar) {
        this.f557g = cVar;
    }
}
