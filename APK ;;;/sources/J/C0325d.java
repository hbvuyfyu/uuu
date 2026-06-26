package j;

import U.v;
import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
import l.C0409l;

/* JADX INFO: renamed from: j.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0325d extends AbstractC0322a implements k.k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f2880c;
    public ActionBarContextView d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C.j f2881e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WeakReference f2882f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2883g;
    public k.m h;

    @Override // j.AbstractC0322a
    public final void a() {
        if (this.f2883g) {
            return;
        }
        this.f2883g = true;
        this.f2881e.B(this);
    }

    @Override // j.AbstractC0322a
    public final View b() {
        WeakReference weakReference = this.f2882f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // j.AbstractC0322a
    public final k.m c() {
        return this.h;
    }

    @Override // j.AbstractC0322a
    public final MenuInflater d() {
        return new h(this.d.getContext());
    }

    @Override // j.AbstractC0322a
    public final CharSequence e() {
        return this.d.getSubtitle();
    }

    @Override // j.AbstractC0322a
    public final CharSequence f() {
        return this.d.getTitle();
    }

    @Override // j.AbstractC0322a
    public final void g() {
        this.f2881e.C(this, this.h);
    }

    @Override // j.AbstractC0322a
    public final boolean h() {
        return this.d.f1555s;
    }

    @Override // j.AbstractC0322a
    public final void i(View view) {
        this.d.setCustomView(view);
        this.f2882f = view != null ? new WeakReference(view) : null;
    }

    @Override // j.AbstractC0322a
    public final void j(int i) {
        k(this.f2880c.getString(i));
    }

    @Override // j.AbstractC0322a
    public final void k(CharSequence charSequence) {
        this.d.setSubtitle(charSequence);
    }

    @Override // j.AbstractC0322a
    public final void l(int i) {
        m(this.f2880c.getString(i));
    }

    @Override // j.AbstractC0322a
    public final void m(CharSequence charSequence) {
        this.d.setTitle(charSequence);
    }

    @Override // j.AbstractC0322a
    public final void n(boolean z2) {
        this.f2874b = z2;
        this.d.setTitleOptional(z2);
    }

    @Override // k.k
    public final void p(k.m mVar) {
        g();
        C0409l c0409l = this.d.d;
        if (c0409l != null) {
            c0409l.o();
        }
    }

    @Override // k.k
    public final boolean q(k.m mVar, MenuItem menuItem) {
        return ((v) this.f2881e.f241b).l(this, menuItem);
    }
}
