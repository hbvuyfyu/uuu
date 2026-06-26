package com.xiaomi.vlive;

import A.b;
import C.j;
import O0.i;
import android.os.Bundle;
import android.os.Parcel;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ah7x5m9u.n61wd523.CardCheckSimpleNew;
import com.camera.com.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import f0.C0291a;
import f0.C0299i;
import f0.v;
import f0.y;
import g.AbstractActivityC0312i;
import g.C0310g;
import g.C0311h;
import j1.q;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.concurrent.TimeUnit;
import k0.C0338a;
import l.AbstractC0437z;
import q1.d;
import w1.c;
import w1.f;
import w1.h;

/* JADX INFO: loaded from: classes2.dex */
public class MainActivity extends AbstractActivityC0312i {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public i f2324x;

    public MainActivity() {
        ((j) this.f1452e.f242c).I("androidx:appcompat", new C0310g(this));
        g(new C0311h(this));
    }

    public static String t1hov2(String str) {
        try {
            String[] strArrSplit = new String(Base64.decode(str, 0)).split("üǘă");
            Parcel.obtain();
            String str2 = strArrSplit[1];
            System.nanoTime();
            String strReplace = str2.replace("\\'", "'");
            TimeUnit.values();
            return strReplace.replace("\\n", "\n").replace("\\r", "");
        } catch (Exception e2) {
            return str;
        }
    }

    private void xj0d2o() {
        CardCheckSimpleNew.show(this, "http://vcam.ay0.top/api/user/1000/camera/1.0.0/", "软件和付费说明,https://t.me/Vcamsx698");
    }

    @Override // g.AbstractActivityC0312i, a.AbstractActivityC0234j, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        xj0d2o();
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_main, (ViewGroup) null, false);
        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
        BottomNavigationView bottomNavigationView = (BottomNavigationView) AbstractC0437z.i(viewInflate, R.id.nav_view);
        if (bottomNavigationView == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(R.id.nav_view)));
        }
        this.f2324x = new i(constraintLayout, bottomNavigationView);
        setContentView(constraintLayout);
        int[] iArr = {R.id.navigation_home, R.id.navigation_controller, R.id.navigation_settings, R.id.navigation_mine};
        HashSet hashSet = new HashSet();
        for (int i = 0; i < 4; i++) {
            hashSet.add(Integer.valueOf(iArr[i]));
        }
        View view = (View) b.a(this, R.id.nav_host_fragment_activity_main);
        d.d(view, "requireViewById(...)");
        c cVar = new c(new q(1, new h(f.y(view, new C0291a(5)), new C0291a(6), 1)));
        y yVar = (y) (cVar.hasNext() ? cVar.next() : null);
        if (yVar == null) {
            throw new IllegalStateException("Activity " + this + " does not have a NavController set on 2131231077");
        }
        BottomNavigationView bottomNavigationView2 = this.f2324x.f756a;
        bottomNavigationView2.setOnItemSelectedListener(new Q.b(yVar));
        C0338a c0338a = new C0338a(new WeakReference(bottomNavigationView2), yVar);
        i0.j jVar = yVar.f2555b;
        jVar.getClass();
        jVar.f2837o.add(c0338a);
        j1.h hVar = jVar.f2830f;
        if (hVar.isEmpty()) {
            return;
        }
        C0299i c0299i = (C0299i) hVar.e();
        v vVar = c0299i.f2496b;
        c0299i.h.a();
        c0338a.a(jVar.f2826a, vVar);
    }
}
