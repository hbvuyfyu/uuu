package g;

import Y.AbstractComponentCallbacksC0222x;
import Y.C0223y;
import Y.S;
import Y.a0;
import a.AbstractActivityC0234j;
import android.R;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.C0264v;
import androidx.lifecycle.EnumC0257n;
import androidx.lifecycle.EnumC0258o;
import g.AbstractActivityC0312i;
import l.C0360K0;
import l.C0429v;
import l.b1;
import l.d1;

/* JADX INFO: renamed from: g.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractActivityC0312i extends AbstractActivityC0234j implements InterfaceC0313j {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f2727t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f2728u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public B f2730w;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final A0.c f2725r = new A0.c(16, new Y.B(this));

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final C0264v f2726s = new C0264v(this);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f2729v = true;

    public AbstractActivityC0312i() {
        ((C.j) this.f1452e.f242c).I("android:support:lifecycle", new C0223y(this, 0));
        final int i = 0;
        f(new K.a(this) { // from class: Y.z

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ AbstractActivityC0312i f1390b;

            {
                this.f1390b = this;
            }

            @Override // K.a
            public final void a(Object obj) {
                switch (i) {
                    case 0:
                        this.f1390b.f2725r.z();
                        break;
                    default:
                        this.f1390b.f2725r.z();
                        break;
                }
            }
        });
        final int i2 = 1;
        this.f1458m.add(new K.a(this) { // from class: Y.z

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ AbstractActivityC0312i f1390b;

            {
                this.f1390b = this;
            }

            @Override // K.a
            public final void a(Object obj) {
                switch (i2) {
                    case 0:
                        this.f1390b.f2725r.z();
                        break;
                    default:
                        this.f1390b.f2725r.z();
                        break;
                }
            }
        });
        g(new Y.A(this, 0));
    }

    public static boolean m(S s2) {
        EnumC0258o enumC0258o = EnumC0258o.f1782c;
        boolean zM = false;
        for (AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x : s2.f1188c.h()) {
            if (abstractComponentCallbacksC0222x != null) {
                Y.B b2 = abstractComponentCallbacksC0222x.f1380t;
                if ((b2 == null ? null : b2.i) != null) {
                    zM |= m(abstractComponentCallbacksC0222x.g());
                }
                a0 a0Var = abstractComponentCallbacksC0222x.f1357O;
                EnumC0258o enumC0258o2 = EnumC0258o.d;
                if (a0Var != null && a0Var.d().f1790c.compareTo(enumC0258o2) >= 0) {
                    abstractComponentCallbacksC0222x.f1357O.d.g(enumC0258o);
                    zM = true;
                }
                if (abstractComponentCallbacksC0222x.f1356N.f1790c.compareTo(enumC0258o2) >= 0) {
                    abstractComponentCallbacksC0222x.f1356N.g(enumC0258o);
                    zM = true;
                }
            }
        }
        return zM;
    }

    @Override // android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        i();
        B b2 = (B) l();
        b2.v();
        ((ViewGroup) b2.f2598A.findViewById(R.id.content)).addView(view, layoutParams);
        b2.f2632m.a(b2.f2631l.getCallback());
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ab  */
    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void attachBaseContext(android.content.Context r9) {
        /*
            Method dump skipped, instruction units count: 489
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g.AbstractActivityC0312i.attachBaseContext(android.content.Context):void");
    }

    @Override // android.app.Activity
    public final void closeOptionsMenu() {
        ((B) l()).z();
        if (getWindow().hasFeature(0)) {
            super.closeOptionsMenu();
        }
    }

    @Override // a.AbstractActivityC0234j, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        keyEvent.getKeyCode();
        ((B) l()).z();
        return super.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0038  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void dump(java.lang.String r7, java.io.FileDescriptor r8, java.io.PrintWriter r9, java.lang.String[] r10) {
        /*
            Method dump skipped, instruction units count: 306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g.AbstractActivityC0312i.dump(java.lang.String, java.io.FileDescriptor, java.io.PrintWriter, java.lang.String[]):void");
    }

    @Override // android.app.Activity
    public final View findViewById(int i) {
        B b2 = (B) l();
        b2.v();
        return b2.f2631l.findViewById(i);
    }

    @Override // android.app.Activity
    public final MenuInflater getMenuInflater() {
        B b2 = (B) l();
        if (b2.f2635p == null) {
            b2.z();
            L l2 = b2.f2634o;
            b2.f2635p = new j.h(l2 != null ? l2.i0() : b2.f2630k);
        }
        return b2.f2635p;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        int i = d1.f3259a;
        return super.getResources();
    }

    @Override // android.app.Activity
    public final void invalidateOptionsMenu() {
        B b2 = (B) l();
        if (b2.f2634o != null) {
            b2.z();
            b2.f2634o.getClass();
            b2.A(0);
        }
    }

    public final p l() {
        if (this.f2730w == null) {
            n nVar = p.f2736a;
            this.f2730w = new B(this, null, this, this);
        }
        return this.f2730w;
    }

    public final void n() {
        super.onDestroy();
        ((Y.B) this.f2725r.f213b).h.k();
        this.f2726s.d(EnumC0257n.ON_DESTROY);
    }

    public final boolean o(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((Y.B) this.f2725r.f213b).h.i();
        }
        return false;
    }

    @Override // a.AbstractActivityC0234j, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        this.f2725r.z();
        super.onActivityResult(i, i2, intent);
    }

    @Override // a.AbstractActivityC0234j, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        B b2 = (B) l();
        if (b2.f2603F && b2.f2645z) {
            b2.z();
            L l2 = b2.f2634o;
            if (l2 != null) {
                l2.l0(l2.f2670e.getResources().getBoolean(com.camera.com.R.bool.abc_action_bar_embed_tabs));
            }
        }
        C0429v c0429vA = C0429v.a();
        Context context = b2.f2630k;
        synchronized (c0429vA) {
            C0360K0 c0360k0 = c0429vA.f3351a;
            synchronized (c0360k0) {
                o.h hVar = (o.h) c0360k0.f3173b.get(context);
                if (hVar != null) {
                    hVar.a();
                }
            }
        }
        b2.f2614R = new Configuration(b2.f2630k.getResources().getConfiguration());
        b2.k(false, false);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onContentChanged() {
    }

    @Override // a.AbstractActivityC0234j, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f2726s.d(EnumC0257n.ON_CREATE);
        S s2 = ((Y.B) this.f2725r.f213b).h;
        s2.f1178F = false;
        s2.G = false;
        s2.f1184M.f1220g = false;
        s2.t(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = ((Y.B) this.f2725r.f213b).h.f1190f.onCreateView(view, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewOnCreateView;
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        n();
        l().d();
    }

    @Override // a.AbstractActivityC0234j, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        Intent intentB;
        if (!o(i, menuItem)) {
            B b2 = (B) l();
            b2.z();
            L l2 = b2.f2634o;
            if (menuItem.getItemId() != 16908332 || l2 == null || (((b1) l2.i).f3246b & 4) == 0 || (intentB = A.c.b(this)) == null) {
                return false;
            }
            if (!shouldUpRecreateTask(intentB)) {
                navigateUpTo(intentB);
                return true;
            }
            A.q qVar = new A.q(this);
            Intent intentB2 = A.c.b(this);
            if (intentB2 == null) {
                intentB2 = A.c.b(this);
            }
            if (intentB2 != null) {
                ComponentName component = intentB2.getComponent();
                if (component == null) {
                    component = intentB2.resolveActivity(qVar.f206b.getPackageManager());
                }
                qVar.a(component);
                qVar.f205a.add(intentB2);
            }
            qVar.b();
            try {
                finishAffinity();
            } catch (IllegalStateException unused) {
                finish();
            }
        }
        return true;
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        this.f2728u = false;
        ((Y.B) this.f2725r.f213b).h.t(5);
        this.f2726s.d(EnumC0257n.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        ((B) l()).v();
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        p();
        B b2 = (B) l();
        b2.z();
        L l2 = b2.f2634o;
        if (l2 != null) {
            l2.f2687x = true;
        }
    }

    @Override // a.AbstractActivityC0234j, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.f2725r.z();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public final void onResume() {
        A0.c cVar = this.f2725r;
        cVar.z();
        super.onResume();
        this.f2728u = true;
        ((Y.B) cVar.f213b).h.y(true);
    }

    @Override // android.app.Activity
    public final void onStart() {
        q();
        ((B) l()).k(true, false);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.f2725r.z();
    }

    @Override // android.app.Activity
    public final void onStop() {
        r();
        B b2 = (B) l();
        b2.z();
        L l2 = b2.f2634o;
        if (l2 != null) {
            l2.f2687x = false;
            j.j jVar = l2.f2686w;
            if (jVar != null) {
                jVar.a();
            }
        }
    }

    @Override // android.app.Activity
    public final void onTitleChanged(CharSequence charSequence, int i) {
        super.onTitleChanged(charSequence, i);
        l().j(charSequence);
    }

    @Override // android.app.Activity
    public final void openOptionsMenu() {
        ((B) l()).z();
        if (getWindow().hasFeature(0)) {
            super.openOptionsMenu();
        }
    }

    public final void p() {
        super.onPostResume();
        this.f2726s.d(EnumC0257n.ON_RESUME);
        S s2 = ((Y.B) this.f2725r.f213b).h;
        s2.f1178F = false;
        s2.G = false;
        s2.f1184M.f1220g = false;
        s2.t(7);
    }

    public final void q() {
        A0.c cVar = this.f2725r;
        cVar.z();
        super.onStart();
        this.f2729v = false;
        boolean z2 = this.f2727t;
        Y.B b2 = (Y.B) cVar.f213b;
        if (!z2) {
            this.f2727t = true;
            S s2 = b2.h;
            s2.f1178F = false;
            s2.G = false;
            s2.f1184M.f1220g = false;
            s2.t(4);
        }
        b2.h.y(true);
        this.f2726s.d(EnumC0257n.ON_START);
        S s3 = b2.h;
        s3.f1178F = false;
        s3.G = false;
        s3.f1184M.f1220g = false;
        s3.t(5);
    }

    public final void r() {
        A0.c cVar;
        super.onStop();
        this.f2729v = true;
        do {
            cVar = this.f2725r;
        } while (m(((Y.B) cVar.f213b).h));
        S s2 = ((Y.B) cVar.f213b).h;
        s2.G = true;
        s2.f1184M.f1220g = true;
        s2.t(4);
        this.f2726s.d(EnumC0257n.ON_STOP);
    }

    @Override // android.app.Activity
    public final void setContentView(int i) {
        i();
        l().g(i);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i) {
        super.setTheme(i);
        ((B) l()).f2616T = i;
    }

    @Override // a.AbstractActivityC0234j, android.app.Activity
    public void setContentView(View view) {
        i();
        l().h(view);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = ((Y.B) this.f2725r.f213b).h.f1190f.onCreateView(null, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewOnCreateView;
    }

    @Override // android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        i();
        l().i(view, layoutParams);
    }
}
