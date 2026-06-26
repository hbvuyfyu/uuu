package g;

import L.C0182l;
import L.S;
import L.Y;
import Y.AbstractC0206g;
import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import f.AbstractC0283a;
import j.AbstractC0322a;
import j.C0324c;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;
import l.C0339A;
import l.C0341B;
import l.C0343C;
import l.C0351G;
import l.C0355I;
import l.C0376T;
import l.C0383W0;
import l.C0399g;
import l.C0400g0;
import l.C0409l;
import l.C0423s;
import l.C0429v;
import l.C0433x;
import l.InterfaceC0404i0;
import l.InterfaceC0406j0;
import l.b1;
import l.d1;

/* JADX INFO: loaded from: classes2.dex */
public final class B extends p implements k.k, LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final o.j f2595h0 = new o.j(0);

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final int[] f2596i0 = {R.attr.windowBackground};

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final boolean f2597j0 = !"robolectric".equals(Build.FINGERPRINT);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public ViewGroup f2598A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public TextView f2599B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public View f2600C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f2601D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public boolean f2602E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f2603F;
    public boolean G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f2604H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f2605I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f2606J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public boolean f2607K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public A[] f2608L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public A f2609M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public boolean f2610N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public boolean f2611O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public boolean f2612P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f2613Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public Configuration f2614R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public final int f2615S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f2616T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f2617U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f2618V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public x f2619W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public x f2620X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f2621Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public int f2622Z;
    public boolean b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Rect f2624c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public Rect f2625d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public E f2626e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public OnBackInvokedDispatcher f2627f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public OnBackInvokedCallback f2628g0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f2629j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Context f2630k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Window f2631l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public w f2632m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f2633n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public L f2634o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public j.h f2635p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f2636q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public InterfaceC0404i0 f2637r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public r f2638s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public r f2639t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public AbstractC0322a f2640u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ActionBarContextView f2641v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public PopupWindow f2642w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public q f2643x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f2645z;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Y f2644y = null;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final q f2623a0 = new q(this, 0);

    public B(Context context, Window window, InterfaceC0313j interfaceC0313j, Object obj) {
        AbstractActivityC0312i abstractActivityC0312i = null;
        this.f2615S = -100;
        this.f2630k = context;
        this.f2633n = interfaceC0313j;
        this.f2629j = obj;
        if (obj instanceof Dialog) {
            while (true) {
                if (context != null) {
                    if (!(context instanceof AbstractActivityC0312i)) {
                        if (!(context instanceof ContextWrapper)) {
                            break;
                        } else {
                            context = ((ContextWrapper) context).getBaseContext();
                        }
                    } else {
                        abstractActivityC0312i = (AbstractActivityC0312i) context;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (abstractActivityC0312i != null) {
                this.f2615S = ((B) abstractActivityC0312i.l()).f2615S;
            }
        }
        if (this.f2615S == -100) {
            o.j jVar = f2595h0;
            Integer num = (Integer) jVar.get(this.f2629j.getClass().getName());
            if (num != null) {
                this.f2615S = num.intValue();
                jVar.remove(this.f2629j.getClass().getName());
            }
        }
        if (window != null) {
            l(window);
        }
        C0429v.d();
    }

    public static H.g m(Context context) {
        H.g gVar;
        H.g gVar2;
        if (Build.VERSION.SDK_INT >= 33 || (gVar = p.f2738c) == null) {
            return null;
        }
        H.g gVarB = u.b(context.getApplicationContext().getResources().getConfiguration());
        H.h hVar = gVar.f371a;
        if (hVar.f372a.isEmpty()) {
            gVar2 = H.g.f370b;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i = 0;
            while (i < gVarB.f371a.f372a.size() + hVar.f372a.size()) {
                Locale locale = i < hVar.f372a.size() ? hVar.f372a.get(i) : gVarB.f371a.f372a.get(i - hVar.f372a.size());
                if (locale != null) {
                    linkedHashSet.add(locale);
                }
                i++;
            }
            gVar2 = new H.g(new H.h(H.f.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]))));
        }
        return gVar2.f371a.f372a.isEmpty() ? gVarB : gVar2;
    }

    public static Configuration s(Context context, int i, H.g gVar, Configuration configuration, boolean z2) {
        int i2 = i != 1 ? i != 2 ? z2 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i2 | (configuration2.uiMode & (-49));
        if (gVar != null) {
            u.d(configuration2, gVar);
        }
        return configuration2;
    }

    public final void A(int i) {
        this.f2622Z = (1 << i) | this.f2622Z;
        if (this.f2621Y) {
            return;
        }
        View decorView = this.f2631l.getDecorView();
        q qVar = this.f2623a0;
        WeakHashMap weakHashMap = S.f493a;
        decorView.postOnAnimation(qVar);
        this.f2621Y = true;
    }

    public final int B(Context context, int i) {
        if (i != -100) {
            if (i != -1) {
                if (i != 0) {
                    if (i != 1 && i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                        }
                        if (this.f2620X == null) {
                            this.f2620X = new x(this, context);
                        }
                        return this.f2620X.f();
                    }
                } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    return x(context).f();
                }
            }
            return i;
        }
        return -1;
    }

    public final boolean C() {
        InterfaceC0406j0 interfaceC0406j0;
        C0383W0 c0383w0;
        boolean z2 = this.f2610N;
        this.f2610N = false;
        A aY = y(0);
        if (!aY.f2591m) {
            AbstractC0322a abstractC0322a = this.f2640u;
            if (abstractC0322a != null) {
                abstractC0322a.a();
                return true;
            }
            z();
            L l2 = this.f2634o;
            if (l2 == null || (interfaceC0406j0 = l2.i) == null || (c0383w0 = ((b1) interfaceC0406j0).f3245a.f1619L) == null || c0383w0.f3218b == null) {
                return false;
            }
            C0383W0 c0383w02 = ((b1) interfaceC0406j0).f3245a.f1619L;
            k.o oVar = c0383w02 == null ? null : c0383w02.f3218b;
            if (oVar != null) {
                oVar.collapseActionView();
            }
        } else if (!z2) {
            r(aY, true);
            return true;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:87:0x0176, code lost:
    
        if (r3.f3021f.getCount() > 0) goto L88;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void D(g.A r18, android.view.KeyEvent r19) {
        /*
            Method dump skipped, instruction units count: 474
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g.B.D(g.A, android.view.KeyEvent):void");
    }

    public final boolean E(A a2, int i, KeyEvent keyEvent) {
        k.m mVar;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((a2.f2589k || F(a2, keyEvent)) && (mVar = a2.h) != null) {
            return mVar.performShortcut(i, keyEvent, 1);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean F(g.A r13, android.view.KeyEvent r14) {
        /*
            Method dump skipped, instruction units count: 361
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g.B.F(g.A, android.view.KeyEvent):boolean");
    }

    public final void G() {
        if (this.f2645z) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void H() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z2 = false;
            if (this.f2627f0 != null && (y(0).f2591m || this.f2640u != null)) {
                z2 = true;
            }
            if (z2 && this.f2628g0 == null) {
                this.f2628g0 = v.b(this.f2627f0, this);
            } else {
                if (z2 || (onBackInvokedCallback = this.f2628g0) == null) {
                    return;
                }
                v.c(this.f2627f0, onBackInvokedCallback);
                this.f2628g0 = null;
            }
        }
    }

    @Override // g.p
    public final void a() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f2630k);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof B) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // g.p
    public final void c() {
        String strC;
        this.f2611O = true;
        k(false, true);
        w();
        Object obj = this.f2629j;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    strC = A.c.c(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e2) {
                    throw new IllegalArgumentException(e2);
                }
            } catch (IllegalArgumentException unused) {
                strC = null;
            }
            if (strC != null) {
                L l2 = this.f2634o;
                if (l2 == null) {
                    this.b0 = true;
                } else {
                    l2.k0(true);
                }
            }
            synchronized (p.h) {
                p.e(this);
                p.f2741g.add(new WeakReference(this));
            }
        }
        this.f2614R = new Configuration(this.f2630k.getResources().getConfiguration());
        this.f2612P = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
    @Override // g.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f2629j
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L11
            java.lang.Object r0 = g.p.h
            monitor-enter(r0)
            g.p.e(r3)     // Catch: java.lang.Throwable -> Le
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            goto L11
        Le:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            throw r3
        L11:
            boolean r0 = r3.f2621Y
            if (r0 == 0) goto L20
            android.view.Window r0 = r3.f2631l
            android.view.View r0 = r0.getDecorView()
            g.q r1 = r3.f2623a0
            r0.removeCallbacks(r1)
        L20:
            r0 = 1
            r3.f2613Q = r0
            int r0 = r3.f2615S
            r1 = -100
            if (r0 == r1) goto L4d
            java.lang.Object r0 = r3.f2629j
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L4d
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L4d
            o.j r0 = g.B.f2595h0
            java.lang.Object r1 = r3.f2629j
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            int r2 = r3.f2615S
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            goto L5c
        L4d:
            o.j r0 = g.B.f2595h0
            java.lang.Object r1 = r3.f2629j
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r0.remove(r1)
        L5c:
            g.x r0 = r3.f2619W
            if (r0 == 0) goto L63
            r0.c()
        L63:
            g.x r3 = r3.f2620X
            if (r3 == 0) goto L6a
            r3.c()
        L6a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g.B.d():void");
    }

    @Override // g.p
    public final boolean f(int i) {
        if (i == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i = 108;
        } else if (i == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i = 109;
        }
        if (this.f2606J && i == 108) {
            return false;
        }
        if (this.f2603F && i == 1) {
            this.f2603F = false;
        }
        if (i == 1) {
            G();
            this.f2606J = true;
            return true;
        }
        if (i == 2) {
            G();
            this.f2601D = true;
            return true;
        }
        if (i == 5) {
            G();
            this.f2602E = true;
            return true;
        }
        if (i == 10) {
            G();
            this.f2604H = true;
            return true;
        }
        if (i == 108) {
            G();
            this.f2603F = true;
            return true;
        }
        if (i != 109) {
            return this.f2631l.requestFeature(i);
        }
        G();
        this.G = true;
        return true;
    }

    @Override // g.p
    public final void g(int i) {
        v();
        ViewGroup viewGroup = (ViewGroup) this.f2598A.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f2630k).inflate(i, viewGroup);
        this.f2632m.a(this.f2631l.getCallback());
    }

    @Override // g.p
    public final void h(View view) {
        v();
        ViewGroup viewGroup = (ViewGroup) this.f2598A.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f2632m.a(this.f2631l.getCallback());
    }

    @Override // g.p
    public final void i(View view, ViewGroup.LayoutParams layoutParams) {
        v();
        ViewGroup viewGroup = (ViewGroup) this.f2598A.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f2632m.a(this.f2631l.getCallback());
    }

    @Override // g.p
    public final void j(CharSequence charSequence) {
        this.f2636q = charSequence;
        InterfaceC0404i0 interfaceC0404i0 = this.f2637r;
        if (interfaceC0404i0 != null) {
            interfaceC0404i0.setWindowTitle(charSequence);
            return;
        }
        L l2 = this.f2634o;
        if (l2 == null) {
            TextView textView = this.f2599B;
            if (textView != null) {
                textView.setText(charSequence);
                return;
            }
            return;
        }
        b1 b1Var = (b1) l2.i;
        if (b1Var.f3250g) {
            return;
        }
        b1Var.h = charSequence;
        if ((b1Var.f3246b & 8) != 0) {
            Toolbar toolbar = b1Var.f3245a;
            toolbar.setTitle(charSequence);
            if (b1Var.f3250g) {
                S.i(toolbar.getRootView(), charSequence);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean k(boolean r13, boolean r14) {
        /*
            Method dump skipped, instruction units count: 404
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g.B.k(boolean, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l(android.view.Window r8) {
        /*
            r7 = this;
            android.view.Window r0 = r7.f2631l
            java.lang.String r1 = "AppCompat has already installed itself into the Window"
            if (r0 != 0) goto L80
            android.view.Window$Callback r0 = r8.getCallback()
            boolean r2 = r0 instanceof g.w
            if (r2 != 0) goto L7a
            g.w r1 = new g.w
            r1.<init>(r7, r0)
            r7.f2632m = r1
            r8.setCallback(r1)
            int[] r0 = g.B.f2596i0
            android.content.Context r1 = r7.f2630k
            r2 = 0
            android.content.res.TypedArray r0 = r1.obtainStyledAttributes(r2, r0)
            r3 = 0
            boolean r4 = r0.hasValue(r3)
            if (r4 == 0) goto L3f
            int r3 = r0.getResourceId(r3, r3)
            if (r3 == 0) goto L3f
            l.v r4 = l.C0429v.a()
            monitor-enter(r4)
            l.K0 r5 = r4.f3351a     // Catch: java.lang.Throwable -> L3c
            r6 = 1
            android.graphics.drawable.Drawable r1 = r5.d(r1, r3, r6)     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r4)
            goto L40
        L3c:
            r7 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3c
            throw r7
        L3f:
            r1 = r2
        L40:
            if (r1 == 0) goto L45
            r8.setBackgroundDrawable(r1)
        L45:
            r0.recycle()
            r7.f2631l = r8
            int r8 = android.os.Build.VERSION.SDK_INT
            r0 = 33
            if (r8 < r0) goto L79
            android.window.OnBackInvokedDispatcher r8 = r7.f2627f0
            if (r8 != 0) goto L79
            if (r8 == 0) goto L5f
            android.window.OnBackInvokedCallback r0 = r7.f2628g0
            if (r0 == 0) goto L5f
            g.v.c(r8, r0)
            r7.f2628g0 = r2
        L5f:
            java.lang.Object r8 = r7.f2629j
            boolean r0 = r8 instanceof android.app.Activity
            if (r0 == 0) goto L74
            android.app.Activity r8 = (android.app.Activity) r8
            android.view.Window r0 = r8.getWindow()
            if (r0 == 0) goto L74
            android.window.OnBackInvokedDispatcher r8 = g.v.a(r8)
            r7.f2627f0 = r8
            goto L76
        L74:
            r7.f2627f0 = r2
        L76:
            r7.H()
        L79:
            return
        L7a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r1)
            throw r7
        L80:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r1)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: g.B.l(android.view.Window):void");
    }

    public final void n(int i, A a2, k.m mVar) {
        if (mVar == null) {
            if (a2 == null && i >= 0) {
                A[] aArr = this.f2608L;
                if (i < aArr.length) {
                    a2 = aArr[i];
                }
            }
            if (a2 != null) {
                mVar = a2.h;
            }
        }
        if ((a2 == null || a2.f2591m) && !this.f2613Q) {
            w wVar = this.f2632m;
            Window.Callback callback = this.f2631l.getCallback();
            wVar.getClass();
            try {
                wVar.d = true;
                callback.onPanelClosed(i, mVar);
            } finally {
                wVar.d = false;
            }
        }
    }

    public final void o(k.m mVar) {
        C0409l c0409l;
        if (this.f2607K) {
            return;
        }
        this.f2607K = true;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f2637r;
        actionBarOverlayLayout.k();
        ActionMenuView actionMenuView = ((b1) actionBarOverlayLayout.f1565e).f3245a.f1625a;
        if (actionMenuView != null && (c0409l = actionMenuView.f1589t) != null) {
            c0409l.e();
            C0399g c0399g = c0409l.f3294u;
            if (c0399g != null && c0399g.b()) {
                c0399g.i.dismiss();
            }
        }
        Window.Callback callback = this.f2631l.getCallback();
        if (callback != null && !this.f2613Q) {
            callback.onPanelClosed(108, mVar);
        }
        this.f2607K = false;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        E e2;
        Context c0324c;
        View c0351g;
        if (this.f2626e0 == null) {
            int[] iArr = AbstractC0283a.f2431j;
            Context context2 = this.f2630k;
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(iArr);
            String string = typedArrayObtainStyledAttributes.getString(android.support.design.R.styleable.AppCompatTheme_windowFixedWidthMajor);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                this.f2626e0 = new E();
            } else {
                try {
                    this.f2626e0 = (E) context2.getClassLoader().loadClass(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.f2626e0 = new E();
                }
            }
        }
        e2 = this.f2626e0;
        int i = d1.f3259a;
        e2.getClass();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC0283a.f2445x, 0, 0);
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes2.recycle();
        c0324c = (resourceId == 0 || ((context instanceof C0324c) && ((C0324c) context).f2876a == resourceId)) ? context : new C0324c(context, resourceId);
        str.getClass();
        View view2 = null;
        switch (str) {
            case "RatingBar":
                c0351g = new C0351G(c0324c, attributeSet);
                break;
            case "CheckedTextView":
                c0351g = new C0423s(c0324c, attributeSet);
                break;
            case "MultiAutoCompleteTextView":
                c0351g = new C0343C(c0324c, attributeSet);
                break;
            case "TextView":
                c0351g = e2.e(c0324c, attributeSet);
                break;
            case "ImageButton":
                c0351g = new C0339A(c0324c, attributeSet, com.camera.com.R.attr.imageButtonStyle);
                break;
            case "SeekBar":
                c0351g = new C0355I(c0324c, attributeSet);
                break;
            case "Spinner":
                c0351g = new C0376T(c0324c, attributeSet);
                break;
            case "RadioButton":
                c0351g = e2.d(c0324c, attributeSet);
                break;
            case "ToggleButton":
                c0351g = new C0400g0(c0324c, attributeSet);
                break;
            case "ImageView":
                c0351g = new C0341B(c0324c, attributeSet, 0);
                break;
            case "AutoCompleteTextView":
                c0351g = e2.a(c0324c, attributeSet);
                break;
            case "CheckBox":
                c0351g = e2.c(c0324c, attributeSet);
                break;
            case "EditText":
                c0351g = new C0433x(c0324c, attributeSet);
                break;
            case "Button":
                c0351g = e2.b(c0324c, attributeSet);
                break;
            default:
                c0351g = null;
                break;
        }
        if (c0351g == null && context != c0324c) {
            Object[] objArr = e2.f2653a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = c0324c;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i2 = 0;
                    while (true) {
                        String[] strArr = E.d;
                        if (i2 < 3) {
                            View viewF = e2.f(c0324c, str, strArr[i2]);
                            if (viewF != null) {
                                objArr[0] = null;
                                objArr[1] = null;
                                view2 = viewF;
                            } else {
                                i2++;
                            }
                        }
                    }
                } else {
                    View viewF2 = e2.f(c0324c, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = viewF2;
                }
            } catch (Exception unused) {
            } finally {
                objArr[0] = null;
                objArr[1] = null;
            }
            c0351g = view2;
        }
        if (c0351g != null) {
            Context context3 = c0351g.getContext();
            if ((context3 instanceof ContextWrapper) && c0351g.hasOnClickListeners()) {
                TypedArray typedArrayObtainStyledAttributes3 = context3.obtainStyledAttributes(attributeSet, E.f2651c);
                String string2 = typedArrayObtainStyledAttributes3.getString(0);
                if (string2 != null) {
                    c0351g.setOnClickListener(new D(c0351g, string2));
                }
                typedArrayObtainStyledAttributes3.recycle();
            }
        }
        return c0351g;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        if (r6.n() != false) goto L20;
     */
    @Override // k.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void p(k.m r6) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g.B.p(k.m):void");
    }

    @Override // k.k
    public final boolean q(k.m mVar, MenuItem menuItem) {
        A a2;
        Window.Callback callback = this.f2631l.getCallback();
        if (callback != null && !this.f2613Q) {
            k.m mVarK = mVar.k();
            A[] aArr = this.f2608L;
            int length = aArr != null ? aArr.length : 0;
            int i = 0;
            while (true) {
                if (i < length) {
                    a2 = aArr[i];
                    if (a2 != null && a2.h == mVarK) {
                        break;
                    }
                    i++;
                } else {
                    a2 = null;
                    break;
                }
            }
            if (a2 != null) {
                return callback.onMenuItemSelected(a2.f2582a, menuItem);
            }
        }
        return false;
    }

    public final void r(A a2, boolean z2) {
        z zVar;
        InterfaceC0404i0 interfaceC0404i0;
        C0409l c0409l;
        if (z2 && a2.f2582a == 0 && (interfaceC0404i0 = this.f2637r) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC0404i0;
            actionBarOverlayLayout.k();
            ActionMenuView actionMenuView = ((b1) actionBarOverlayLayout.f1565e).f3245a.f1625a;
            if (actionMenuView != null && (c0409l = actionMenuView.f1589t) != null && c0409l.n()) {
                o(a2.h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.f2630k.getSystemService("window");
        if (windowManager != null && a2.f2591m && (zVar = a2.f2585e) != null) {
            windowManager.removeView(zVar);
            if (z2) {
                n(a2.f2582a, a2, null);
            }
        }
        a2.f2589k = false;
        a2.f2590l = false;
        a2.f2591m = false;
        a2.f2586f = null;
        a2.f2592n = true;
        if (this.f2609M == a2) {
            this.f2609M = null;
        }
        if (a2.f2582a == 0) {
            H();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean t(android.view.KeyEvent r7) {
        /*
            Method dump skipped, instruction units count: 329
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g.B.t(android.view.KeyEvent):boolean");
    }

    public final void u(int i) {
        A aY = y(i);
        if (aY.h != null) {
            Bundle bundle = new Bundle();
            aY.h.t(bundle);
            if (bundle.size() > 0) {
                aY.f2594p = bundle;
            }
            aY.h.w();
            aY.h.clear();
        }
        aY.f2593o = true;
        aY.f2592n = true;
        if ((i == 108 || i == 0) && this.f2637r != null) {
            A aY2 = y(0);
            aY2.f2589k = false;
            F(aY2, null);
        }
    }

    public final void v() {
        ViewGroup viewGroup;
        int i = 1;
        int i2 = 0;
        if (this.f2645z) {
            return;
        }
        int[] iArr = AbstractC0283a.f2431j;
        Context context = this.f2630k;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(android.support.design.R.styleable.AppCompatTheme_windowFixedWidthMinor)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(126, false)) {
            f(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(android.support.design.R.styleable.AppCompatTheme_windowFixedWidthMinor, false)) {
            f(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(android.support.design.R.styleable.AppCompatTheme_windowMinWidthMajor, false)) {
            f(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(android.support.design.R.styleable.AppCompatTheme_windowMinWidthMinor, false)) {
            f(10);
        }
        this.f2605I = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        w();
        this.f2631l.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (this.f2606J) {
            viewGroup = this.f2604H ? (ViewGroup) layoutInflaterFrom.inflate(com.camera.com.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(com.camera.com.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.f2605I) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(com.camera.com.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.G = false;
            this.f2603F = false;
        } else if (this.f2603F) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(com.camera.com.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new C0324c(context, typedValue.resourceId) : context).inflate(com.camera.com.R.layout.abc_screen_toolbar, (ViewGroup) null);
            InterfaceC0404i0 interfaceC0404i0 = (InterfaceC0404i0) viewGroup.findViewById(com.camera.com.R.id.decor_content_parent);
            this.f2637r = interfaceC0404i0;
            interfaceC0404i0.setWindowCallback(this.f2631l.getCallback());
            if (this.G) {
                ((ActionBarOverlayLayout) this.f2637r).j(109);
            }
            if (this.f2601D) {
                ((ActionBarOverlayLayout) this.f2637r).j(2);
            }
            if (this.f2602E) {
                ((ActionBarOverlayLayout) this.f2637r).j(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f2603F + ", windowActionBarOverlay: " + this.G + ", android:windowIsFloating: " + this.f2605I + ", windowActionModeOverlay: " + this.f2604H + ", windowNoTitle: " + this.f2606J + " }");
        }
        r rVar = new r(this, i2);
        WeakHashMap weakHashMap = S.f493a;
        L.G.u(viewGroup, rVar);
        if (this.f2637r == null) {
            this.f2599B = (TextView) viewGroup.findViewById(com.camera.com.R.id.title);
        }
        try {
            Method method = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", new Class[0]);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(viewGroup, new Object[0]);
        } catch (IllegalAccessException e2) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e2);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e3) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e3);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.camera.com.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.f2631l.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f2631l.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new r(this, i));
        this.f2598A = viewGroup;
        Object obj = this.f2629j;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.f2636q;
        if (!TextUtils.isEmpty(title)) {
            InterfaceC0404i0 interfaceC0404i02 = this.f2637r;
            if (interfaceC0404i02 != null) {
                interfaceC0404i02.setWindowTitle(title);
            } else {
                L l2 = this.f2634o;
                if (l2 != null) {
                    b1 b1Var = (b1) l2.i;
                    if (!b1Var.f3250g) {
                        b1Var.h = title;
                        if ((b1Var.f3246b & 8) != 0) {
                            Toolbar toolbar = b1Var.f3245a;
                            toolbar.setTitle(title);
                            if (b1Var.f3250g) {
                                S.i(toolbar.getRootView(), title);
                            }
                        }
                    }
                } else {
                    TextView textView = this.f2599B;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.f2598A.findViewById(R.id.content);
        View decorView = this.f2631l.getDecorView();
        contentFrameLayout2.f1605g.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        typedArrayObtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(122)) {
            typedArrayObtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(123)) {
            typedArrayObtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(android.support.design.R.styleable.AppCompatTheme_windowNoTitle)) {
            typedArrayObtainStyledAttributes2.getValue(android.support.design.R.styleable.AppCompatTheme_windowNoTitle, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(121)) {
            typedArrayObtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.f2645z = true;
        A aY = y(0);
        if (this.f2613Q || aY.h != null) {
            return;
        }
        A(108);
    }

    public final void w() {
        if (this.f2631l == null) {
            Object obj = this.f2629j;
            if (obj instanceof Activity) {
                l(((Activity) obj).getWindow());
            }
        }
        if (this.f2631l == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    public final AbstractC0206g x(Context context) {
        if (this.f2619W == null) {
            if (C0182l.f541e == null) {
                Context applicationContext = context.getApplicationContext();
                C0182l.f541e = new C0182l(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.f2619W = new x(this, C0182l.f541e);
        }
        return this.f2619W;
    }

    public final A y(int i) {
        A[] aArr = this.f2608L;
        if (aArr == null || aArr.length <= i) {
            A[] aArr2 = new A[i + 1];
            if (aArr != null) {
                System.arraycopy(aArr, 0, aArr2, 0, aArr.length);
            }
            this.f2608L = aArr2;
            aArr = aArr2;
        }
        A a2 = aArr[i];
        if (a2 != null) {
            return a2;
        }
        A a3 = new A();
        a3.f2582a = i;
        a3.f2592n = false;
        aArr[i] = a3;
        return a3;
    }

    public final void z() {
        v();
        if (this.f2603F && this.f2634o == null) {
            Object obj = this.f2629j;
            if (obj instanceof Activity) {
                this.f2634o = new L((Activity) obj, this.G);
            } else if (obj instanceof Dialog) {
                this.f2634o = new L((Dialog) obj);
            }
            L l2 = this.f2634o;
            if (l2 != null) {
                l2.k0(this.b0);
            }
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
