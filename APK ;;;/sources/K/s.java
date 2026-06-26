package k;

import android.view.MenuItem;

/* JADX INFO: loaded from: classes2.dex */
public final class s implements MenuItem.OnMenuItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuItem.OnMenuItemClickListener f3084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t f3085b;

    public s(t tVar, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f3085b = tVar;
        this.f3084a = onMenuItemClickListener;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        return this.f3084a.onMenuItemClick(this.f3085b.g(menuItem));
    }
}
