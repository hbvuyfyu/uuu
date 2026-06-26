package l;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* JADX INFO: renamed from: l.H0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0354H0 extends C0420q0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f3158m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f3159n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public InterfaceC0348E0 f3160o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public k.o f3161p;

    public C0354H0(Context context, boolean z2) {
        super(context, z2);
        if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
            this.f3158m = 21;
            this.f3159n = 22;
        } else {
            this.f3158m = 22;
            this.f3159n = 21;
        }
    }

    @Override // l.C0420q0, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        k.j jVar;
        int headersCount;
        int iPointToPosition;
        int i;
        if (this.f3160o != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                headersCount = headerViewListAdapter.getHeadersCount();
                jVar = (k.j) headerViewListAdapter.getWrappedAdapter();
            } else {
                jVar = (k.j) adapter;
                headersCount = 0;
            }
            k.o item = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i = iPointToPosition - headersCount) < 0 || i >= jVar.getCount()) ? null : jVar.getItem(i);
            k.o oVar = this.f3161p;
            if (oVar != item) {
                k.m mVar = jVar.f3022a;
                if (oVar != null) {
                    this.f3160o.u(mVar, oVar);
                }
                this.f3161p = item;
                if (item != null) {
                    this.f3160o.f(mVar, item);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i == this.f3158m) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView == null || i != this.f3159n) {
            return super.onKeyDown(i, keyEvent);
        }
        setSelection(-1);
        ListAdapter adapter = getAdapter();
        (adapter instanceof HeaderViewListAdapter ? (k.j) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (k.j) adapter).f3022a.c(false);
        return true;
    }

    public void setHoverListener(InterfaceC0348E0 interfaceC0348E0) {
        this.f3160o = interfaceC0348E0;
    }

    @Override // l.C0420q0, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
