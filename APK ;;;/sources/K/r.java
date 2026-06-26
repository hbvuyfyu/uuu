package k;

import android.view.MenuItem;

/* JADX INFO: loaded from: classes2.dex */
public final class r implements MenuItem.OnActionExpandListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuItem.OnActionExpandListener f3082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t f3083b;

    public r(t tVar, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f3083b = tVar;
        this.f3082a = onActionExpandListener;
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionCollapse(MenuItem menuItem) {
        return this.f3082a.onMenuItemActionCollapse(this.f3083b.g(menuItem));
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionExpand(MenuItem menuItem) {
        return this.f3082a.onMenuItemActionExpand(this.f3083b.g(menuItem));
    }
}
