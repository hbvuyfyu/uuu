package g;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import j.AbstractC0322a;
import java.lang.ref.WeakReference;
import l.C0409l;

/* JADX INFO: loaded from: classes2.dex */
public final class K extends AbstractC0322a implements k.k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f2662c;
    public final k.m d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C.j f2663e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WeakReference f2664f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ L f2665g;

    public K(L l2, Context context, C.j jVar) {
        this.f2665g = l2;
        this.f2662c = context;
        this.f2663e = jVar;
        k.m mVar = new k.m(context);
        mVar.f3036l = 1;
        this.d = mVar;
        mVar.f3031e = this;
    }

    @Override // j.AbstractC0322a
    public final void a() {
        L l2 = this.f2665g;
        if (l2.f2676m != this) {
            return;
        }
        if (l2.f2683t) {
            l2.f2677n = this;
            l2.f2678o = this.f2663e;
        } else {
            this.f2663e.B(this);
        }
        this.f2663e = null;
        l2.h0(false);
        ActionBarContextView actionBarContextView = l2.f2673j;
        if (actionBarContextView.f1547k == null) {
            actionBarContextView.e();
        }
        l2.f2672g.setHideOnContentScrollEnabled(l2.f2688y);
        l2.f2676m = null;
    }

    @Override // j.AbstractC0322a
    public final View b() {
        WeakReference weakReference = this.f2664f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // j.AbstractC0322a
    public final k.m c() {
        return this.d;
    }

    @Override // j.AbstractC0322a
    public final MenuInflater d() {
        return new j.h(this.f2662c);
    }

    @Override // j.AbstractC0322a
    public final CharSequence e() {
        return this.f2665g.f2673j.getSubtitle();
    }

    @Override // j.AbstractC0322a
    public final CharSequence f() {
        return this.f2665g.f2673j.getTitle();
    }

    @Override // j.AbstractC0322a
    public final void g() {
        if (this.f2665g.f2676m != this) {
            return;
        }
        k.m mVar = this.d;
        mVar.w();
        try {
            this.f2663e.C(this, mVar);
        } finally {
            mVar.v();
        }
    }

    @Override // j.AbstractC0322a
    public final boolean h() {
        return this.f2665g.f2673j.f1555s;
    }

    @Override // j.AbstractC0322a
    public final void i(View view) {
        this.f2665g.f2673j.setCustomView(view);
        this.f2664f = new WeakReference(view);
    }

    @Override // j.AbstractC0322a
    public final void j(int i) {
        k(this.f2665g.f2670e.getResources().getString(i));
    }

    @Override // j.AbstractC0322a
    public final void k(CharSequence charSequence) {
        this.f2665g.f2673j.setSubtitle(charSequence);
    }

    @Override // j.AbstractC0322a
    public final void l(int i) {
        m(this.f2665g.f2670e.getResources().getString(i));
    }

    @Override // j.AbstractC0322a
    public final void m(CharSequence charSequence) {
        this.f2665g.f2673j.setTitle(charSequence);
    }

    @Override // j.AbstractC0322a
    public final void n(boolean z2) {
        this.f2874b = z2;
        this.f2665g.f2673j.setTitleOptional(z2);
    }

    @Override // k.k
    public final void p(k.m mVar) {
        if (this.f2663e == null) {
            return;
        }
        g();
        C0409l c0409l = this.f2665g.f2673j.d;
        if (c0409l != null) {
            c0409l.o();
        }
    }

    @Override // k.k
    public final boolean q(k.m mVar, MenuItem menuItem) {
        C.j jVar = this.f2663e;
        if (jVar != null) {
            return ((U.v) jVar.f241b).l(this, menuItem);
        }
        return false;
    }
}
