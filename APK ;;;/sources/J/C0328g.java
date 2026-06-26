package j;

import L.AbstractC0183m;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.util.Log;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import k.o;
import k.p;
import k.t;

/* JADX INFO: renamed from: j.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0328g {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public CharSequence f2889A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public CharSequence f2890B;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final /* synthetic */ h f2893E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Menu f2894a;
    public boolean h;
    public int i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2900j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f2901k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CharSequence f2902l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f2903m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public char f2904n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2905o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public char f2906p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2907q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f2908r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f2909s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f2910t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f2911u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f2912v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f2913w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f2914x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f2915y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public p f2916z;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public ColorStateList f2891C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public PorterDuff.Mode f2892D = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2895b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2896c = 0;
    public int d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2897e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2898f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2899g = true;

    public C0328g(h hVar, Menu menu) {
        this.f2893E = hVar;
        this.f2894a = menu;
    }

    public final Object a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.f2893E.f2921c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e2) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e2);
            return null;
        }
    }

    public final void b(MenuItem menuItem) {
        boolean z2 = false;
        menuItem.setChecked(this.f2909s).setVisible(this.f2910t).setEnabled(this.f2911u).setCheckable(this.f2908r >= 1).setTitleCondensed(this.f2902l).setIcon(this.f2903m);
        int i = this.f2912v;
        if (i >= 0) {
            menuItem.setShowAsAction(i);
        }
        String str = this.f2915y;
        h hVar = this.f2893E;
        if (str != null) {
            if (hVar.f2921c.isRestricted()) {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
            if (hVar.d == null) {
                hVar.d = h.a(hVar.f2921c);
            }
            Object obj = hVar.d;
            String str2 = this.f2915y;
            MenuItemOnMenuItemClickListenerC0327f menuItemOnMenuItemClickListenerC0327f = new MenuItemOnMenuItemClickListenerC0327f();
            menuItemOnMenuItemClickListenerC0327f.f2887a = obj;
            Class<?> cls = obj.getClass();
            try {
                menuItemOnMenuItemClickListenerC0327f.f2888b = cls.getMethod(str2, MenuItemOnMenuItemClickListenerC0327f.f2886c);
                menuItem.setOnMenuItemClickListener(menuItemOnMenuItemClickListenerC0327f);
            } catch (Exception e2) {
                StringBuilder sbE = D.f.e("Couldn't resolve menu item onClick handler ", str2, " in class ");
                sbE.append(cls.getName());
                InflateException inflateException = new InflateException(sbE.toString());
                inflateException.initCause(e2);
                throw inflateException;
            }
        }
        if (this.f2908r >= 2) {
            if (menuItem instanceof o) {
                ((o) menuItem).f(true);
            } else if (menuItem instanceof t) {
                t tVar = (t) menuItem;
                try {
                    Method method = tVar.d;
                    F.a aVar = tVar.f3086c;
                    if (method == null) {
                        tVar.d = aVar.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                    }
                    tVar.d.invoke(aVar, Boolean.TRUE);
                } catch (Exception e3) {
                    Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e3);
                }
            }
        }
        String str3 = this.f2914x;
        if (str3 != null) {
            menuItem.setActionView((View) a(str3, h.f2917e, hVar.f2919a));
            z2 = true;
        }
        int i2 = this.f2913w;
        if (i2 > 0) {
            if (z2) {
                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            } else {
                menuItem.setActionView(i2);
            }
        }
        p pVar = this.f2916z;
        if (pVar != null) {
            if (menuItem instanceof F.a) {
                ((F.a) menuItem).b(pVar);
            } else {
                Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
            }
        }
        CharSequence charSequence = this.f2889A;
        boolean z3 = menuItem instanceof F.a;
        if (z3) {
            ((F.a) menuItem).setContentDescription(charSequence);
        } else {
            AbstractC0183m.h(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.f2890B;
        if (z3) {
            ((F.a) menuItem).setTooltipText(charSequence2);
        } else {
            AbstractC0183m.m(menuItem, charSequence2);
        }
        char c2 = this.f2904n;
        int i3 = this.f2905o;
        if (z3) {
            ((F.a) menuItem).setAlphabeticShortcut(c2, i3);
        } else {
            AbstractC0183m.g(menuItem, c2, i3);
        }
        char c3 = this.f2906p;
        int i4 = this.f2907q;
        if (z3) {
            ((F.a) menuItem).setNumericShortcut(c3, i4);
        } else {
            AbstractC0183m.k(menuItem, c3, i4);
        }
        PorterDuff.Mode mode = this.f2892D;
        if (mode != null) {
            if (z3) {
                ((F.a) menuItem).setIconTintMode(mode);
            } else {
                AbstractC0183m.j(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.f2891C;
        if (colorStateList != null) {
            if (z3) {
                ((F.a) menuItem).setIconTintList(colorStateList);
            } else {
                AbstractC0183m.i(menuItem, colorStateList);
            }
        }
    }
}
