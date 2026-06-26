package j;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import k.MenuC0331B;

/* JADX INFO: renamed from: j.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0326e extends ActionMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC0322a f2885b;

    public C0326e(Context context, AbstractC0322a abstractC0322a) {
        this.f2884a = context;
        this.f2885b = abstractC0322a;
    }

    @Override // android.view.ActionMode
    public final void finish() {
        this.f2885b.a();
    }

    @Override // android.view.ActionMode
    public final View getCustomView() {
        return this.f2885b.b();
    }

    @Override // android.view.ActionMode
    public final Menu getMenu() {
        return new MenuC0331B(this.f2884a, this.f2885b.c());
    }

    @Override // android.view.ActionMode
    public final MenuInflater getMenuInflater() {
        return this.f2885b.d();
    }

    @Override // android.view.ActionMode
    public final CharSequence getSubtitle() {
        return this.f2885b.e();
    }

    @Override // android.view.ActionMode
    public final Object getTag() {
        return this.f2885b.f2873a;
    }

    @Override // android.view.ActionMode
    public final CharSequence getTitle() {
        return this.f2885b.f();
    }

    @Override // android.view.ActionMode
    public final boolean getTitleOptionalHint() {
        return this.f2885b.f2874b;
    }

    @Override // android.view.ActionMode
    public final void invalidate() {
        this.f2885b.g();
    }

    @Override // android.view.ActionMode
    public final boolean isTitleOptional() {
        return this.f2885b.h();
    }

    @Override // android.view.ActionMode
    public final void setCustomView(View view) {
        this.f2885b.i(view);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(CharSequence charSequence) {
        this.f2885b.k(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTag(Object obj) {
        this.f2885b.f2873a = obj;
    }

    @Override // android.view.ActionMode
    public final void setTitle(CharSequence charSequence) {
        this.f2885b.m(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTitleOptionalHint(boolean z2) {
        this.f2885b.n(z2);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(int i) {
        this.f2885b.j(i);
    }

    @Override // android.view.ActionMode
    public final void setTitle(int i) {
        this.f2885b.l(i);
    }
}
