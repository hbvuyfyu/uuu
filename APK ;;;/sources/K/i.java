package k;

import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.view.PointerIconCompat;
import android.support.v7.view.menu.ListMenuPresenter;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;
import g.C0305b;
import g.DialogInterfaceC0309f;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements y, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f3017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LayoutInflater f3018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m f3019c;
    public ExpandedMenuView d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public x f3020e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public h f3021f;

    public i(ContextWrapper contextWrapper) {
        this.f3017a = contextWrapper;
        this.f3018b = LayoutInflater.from(contextWrapper);
    }

    @Override // k.y
    public final void b(m mVar, boolean z2) {
        x xVar = this.f3020e;
        if (xVar != null) {
            xVar.b(mVar, z2);
        }
    }

    @Override // k.y
    public final int c() {
        return 0;
    }

    @Override // k.y
    public final boolean d(o oVar) {
        return false;
    }

    @Override // k.y
    public final boolean f(E e2) {
        if (!e2.hasVisibleItems()) {
            return false;
        }
        n nVar = new n();
        nVar.f3049a = e2;
        Context context = e2.f3028a;
        D0.f fVar = new D0.f(context);
        C0305b c0305b = (C0305b) fVar.f292b;
        i iVar = new i(c0305b.f2692a);
        nVar.f3051c = iVar;
        iVar.f3020e = nVar;
        e2.b(iVar, context);
        i iVar2 = nVar.f3051c;
        if (iVar2.f3021f == null) {
            iVar2.f3021f = new h(iVar2);
        }
        c0305b.f2697g = iVar2.f3021f;
        c0305b.h = nVar;
        View view = e2.f3039o;
        if (view != null) {
            c0305b.f2695e = view;
        } else {
            c0305b.f2694c = e2.f3038n;
            c0305b.d = e2.f3037m;
        }
        c0305b.f2696f = nVar;
        DialogInterfaceC0309f dialogInterfaceC0309fA = fVar.a();
        nVar.f3050b = dialogInterfaceC0309fA;
        dialogInterfaceC0309fA.setOnDismissListener(nVar);
        WindowManager.LayoutParams attributes = nVar.f3050b.getWindow().getAttributes();
        attributes.type = PointerIconCompat.TYPE_HELP;
        attributes.flags |= 131072;
        nVar.f3050b.show();
        x xVar = this.f3020e;
        if (xVar == null) {
            return true;
        }
        xVar.g(e2);
        return true;
    }

    @Override // k.y
    public final void g(x xVar) {
        throw null;
    }

    @Override // k.y
    public final boolean h(o oVar) {
        return false;
    }

    @Override // k.y
    public final void i(Context context, m mVar) {
        if (this.f3017a != null) {
            this.f3017a = context;
            if (this.f3018b == null) {
                this.f3018b = LayoutInflater.from(context);
            }
        }
        this.f3019c = mVar;
        h hVar = this.f3021f;
        if (hVar != null) {
            hVar.notifyDataSetChanged();
        }
    }

    @Override // k.y
    public final boolean j() {
        return false;
    }

    @Override // k.y
    public final Parcelable k() {
        if (this.d == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.d;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray(ListMenuPresenter.VIEWS_TAG, sparseArray);
        return bundle;
    }

    @Override // k.y
    public final void l(boolean z2) {
        h hVar = this.f3021f;
        if (hVar != null) {
            hVar.notifyDataSetChanged();
        }
    }

    @Override // k.y
    public final void m(Parcelable parcelable) {
        SparseArray<Parcelable> sparseParcelableArray = ((Bundle) parcelable).getSparseParcelableArray(ListMenuPresenter.VIEWS_TAG);
        if (sparseParcelableArray != null) {
            this.d.restoreHierarchyState(sparseParcelableArray);
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j2) {
        this.f3019c.q(this.f3021f.getItem(i), this, 0);
    }
}
