package androidx.navigation.fragment;

import Y.AbstractComponentCallbacksC0222x;
import Y.C0200a;
import a.C0228d;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentContainerView;
import com.camera.com.R;
import f0.C0291a;
import f0.M;
import f0.y;
import g.AbstractActivityC0312i;
import h0.n;
import i1.f;
import j1.q;
import q1.d;
import w1.c;
import w1.h;

/* JADX INFO: loaded from: classes2.dex */
public class NavHostFragment extends AbstractComponentCallbacksC0222x {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final f f1801W = new f(new C0228d(2, this));

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public View f1802X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public int f1803Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f1804Z;

    @Override // Y.AbstractComponentCallbacksC0222x
    public final void C(View view) {
        d.e(view, "view");
        if (!(view instanceof ViewGroup)) {
            throw new IllegalStateException(("created host view " + view + " is not a ViewGroup").toString());
        }
        f fVar = this.f1801W;
        view.setTag(R.id.nav_controller_view_tag, (y) fVar.getValue());
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.getParent() != null) {
            Object parent = viewGroup.getParent();
            d.c(parent, "null cannot be cast to non-null type android.view.View");
            View view2 = (View) parent;
            this.f1802X = view2;
            if (view2.getId() == this.f1383w) {
                View view3 = this.f1802X;
                d.b(view3);
                view3.setTag(R.id.nav_controller_view_tag, (y) fVar.getValue());
            }
        }
    }

    @Override // Y.AbstractComponentCallbacksC0222x
    public final void s(AbstractActivityC0312i abstractActivityC0312i) {
        d.e(abstractActivityC0312i, "context");
        super.s(abstractActivityC0312i);
        if (this.f1804Z) {
            C0200a c0200a = new C0200a(k());
            c0200a.g(this);
            c0200a.d(false);
        }
    }

    @Override // Y.AbstractComponentCallbacksC0222x
    public final void t(Bundle bundle) {
        if (bundle != null && bundle.getBoolean("android-support-nav:fragment:defaultHost", false)) {
            this.f1804Z = true;
            C0200a c0200a = new C0200a(k());
            c0200a.g(this);
            c0200a.d(false);
        }
        super.t(bundle);
    }

    @Override // Y.AbstractComponentCallbacksC0222x
    public final View u(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        d.e(layoutInflater, "inflater");
        Context context = layoutInflater.getContext();
        d.d(context, "getContext(...)");
        FragmentContainerView fragmentContainerView = new FragmentContainerView(context);
        int i = this.f1383w;
        if (i == 0 || i == -1) {
            i = R.id.nav_host_fragment_container;
        }
        fragmentContainerView.setId(i);
        return fragmentContainerView;
    }

    @Override // Y.AbstractComponentCallbacksC0222x
    public final void v() {
        this.f1347D = true;
        View view = this.f1802X;
        if (view != null) {
            c cVar = new c(new q(1, new h(w1.f.y(view, new C0291a(5)), new C0291a(6), 1)));
            y yVar = (y) (!cVar.hasNext() ? null : cVar.next());
            if (yVar == null) {
                throw new IllegalStateException("View " + view + " does not have a NavController set");
            }
            if (yVar == ((y) this.f1801W.getValue())) {
                view.setTag(R.id.nav_controller_view_tag, null);
            }
        }
        this.f1802X = null;
    }

    @Override // Y.AbstractComponentCallbacksC0222x
    public final void y(Context context, AttributeSet attributeSet, Bundle bundle) {
        d.e(context, "context");
        d.e(attributeSet, "attrs");
        super.y(context, attributeSet, bundle);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, M.f2482b);
        d.d(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            this.f1803Y = resourceId;
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, n.f2792c);
        d.d(typedArrayObtainStyledAttributes2, "obtainStyledAttributes(...)");
        if (typedArrayObtainStyledAttributes2.getBoolean(0, false)) {
            this.f1804Z = true;
        }
        typedArrayObtainStyledAttributes2.recycle();
    }

    @Override // Y.AbstractComponentCallbacksC0222x
    public final void z(Bundle bundle) {
        if (this.f1804Z) {
            bundle.putBoolean("android-support-nav:fragment:defaultHost", true);
        }
    }
}
