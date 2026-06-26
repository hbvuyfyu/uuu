package com.google.android.material.datepicker;

import L.S;
import android.R;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.Scroller;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import n0.C0466x;
import n0.Z;

/* JADX INFO: loaded from: classes2.dex */
public final class j<S> extends s {

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public int f2088X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public b f2089Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public n f2090Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f2091a0;
    public c b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public RecyclerView f2092c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public RecyclerView f2093d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public View f2094e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public View f2095f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public View f2096g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public View f2097h0;

    public final void L(n nVar) {
        r rVar = (r) this.f2093d0.getAdapter();
        int iD = rVar.f2138c.f2067a.d(nVar);
        int iD2 = iD - rVar.f2138c.f2067a.d(this.f2090Z);
        boolean z2 = Math.abs(iD2) > 3;
        boolean z3 = iD2 > 0;
        this.f2090Z = nVar;
        if (z2 && z3) {
            this.f2093d0.Y(iD - 3);
            this.f2093d0.post(new I.a(this, iD, 3));
        } else if (!z2) {
            this.f2093d0.post(new I.a(this, iD, 3));
        } else {
            this.f2093d0.Y(iD + 3);
            this.f2093d0.post(new I.a(this, iD, 3));
        }
    }

    public final void M(int i) {
        this.f2091a0 = i;
        if (i == 2) {
            this.f2092c0.getLayoutManager().n0(this.f2090Z.f2126c - ((x) this.f2092c0.getAdapter()).f2143c.f2089Y.f2067a.f2126c);
            this.f2096g0.setVisibility(0);
            this.f2097h0.setVisibility(8);
            this.f2094e0.setVisibility(8);
            this.f2095f0.setVisibility(8);
            return;
        }
        if (i == 1) {
            this.f2096g0.setVisibility(8);
            this.f2097h0.setVisibility(0);
            this.f2094e0.setVisibility(0);
            this.f2095f0.setVisibility(0);
            L(this.f2090Z);
        }
    }

    @Override // Y.AbstractComponentCallbacksC0222x
    public final void t(Bundle bundle) {
        super.t(bundle);
        if (bundle == null) {
            bundle = this.f1368f;
        }
        this.f2088X = bundle.getInt("THEME_RES_ID_KEY");
        if (bundle.getParcelable("GRID_SELECTOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.f2089Y = (b) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        if (bundle.getParcelable("DAY_VIEW_DECORATOR_KEY") != null) {
            throw new ClassCastException();
        }
        this.f2090Z = (n) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // Y.AbstractComponentCallbacksC0222x
    public final View u(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i;
        int i2;
        C0466x c0466x;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(h(), this.f2088X);
        this.b0 = new c(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        n nVar = this.f2089Y.f2067a;
        if (l.Q(contextThemeWrapper, R.attr.windowFullscreen)) {
            i = com.camera.com.R.layout.mtrl_calendar_vertical;
            i2 = 1;
        } else {
            i = com.camera.com.R.layout.mtrl_calendar_horizontal;
            i2 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i, viewGroup, false);
        Resources resources = H().getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(com.camera.com.R.dimen.mtrl_calendar_navigation_bottom_padding) + resources.getDimensionPixelOffset(com.camera.com.R.dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelSize(com.camera.com.R.dimen.mtrl_calendar_navigation_height);
        int dimensionPixelSize = resources.getDimensionPixelSize(com.camera.com.R.dimen.mtrl_calendar_days_of_week_height);
        int i3 = o.d;
        viewInflate.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(com.camera.com.R.dimen.mtrl_calendar_month_vertical_padding) * (i3 - 1)) + (resources.getDimensionPixelSize(com.camera.com.R.dimen.mtrl_calendar_day_height) * i3) + resources.getDimensionPixelOffset(com.camera.com.R.dimen.mtrl_calendar_bottom_padding));
        GridView gridView = (GridView) viewInflate.findViewById(com.camera.com.R.id.mtrl_calendar_days_of_week);
        S.h(gridView, new R.h(1));
        int i4 = this.f2089Y.f2070e;
        gridView.setAdapter((ListAdapter) (i4 > 0 ? new e(i4) : new e()));
        gridView.setNumColumns(nVar.d);
        gridView.setEnabled(false);
        this.f2093d0 = (RecyclerView) viewInflate.findViewById(com.camera.com.R.id.mtrl_calendar_months);
        this.f2093d0.setLayoutManager(new g(this, i2, i2));
        this.f2093d0.setTag("MONTHS_VIEW_GROUP_TAG");
        r rVar = new r(contextThemeWrapper, this.f2089Y, new A0.c(18, this));
        this.f2093d0.setAdapter(rVar);
        int integer = contextThemeWrapper.getResources().getInteger(com.camera.com.R.integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView3 = (RecyclerView) viewInflate.findViewById(com.camera.com.R.id.mtrl_calendar_year_selector_frame);
        this.f2092c0 = recyclerView3;
        if (recyclerView3 != null) {
            recyclerView3.setHasFixedSize(true);
            this.f2092c0.setLayoutManager(new GridLayoutManager(integer));
            this.f2092c0.setAdapter(new x(this));
            this.f2092c0.g(new h(this));
        }
        if (viewInflate.findViewById(com.camera.com.R.id.month_navigation_fragment_toggle) != null) {
            MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(com.camera.com.R.id.month_navigation_fragment_toggle);
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            S.h(materialButton, new E0.e(3, this));
            View viewFindViewById = viewInflate.findViewById(com.camera.com.R.id.month_navigation_previous);
            this.f2094e0 = viewFindViewById;
            viewFindViewById.setTag("NAVIGATION_PREV_TAG");
            View viewFindViewById2 = viewInflate.findViewById(com.camera.com.R.id.month_navigation_next);
            this.f2095f0 = viewFindViewById2;
            viewFindViewById2.setTag("NAVIGATION_NEXT_TAG");
            this.f2096g0 = viewInflate.findViewById(com.camera.com.R.id.mtrl_calendar_year_selector_frame);
            this.f2097h0 = viewInflate.findViewById(com.camera.com.R.id.mtrl_calendar_day_selector_frame);
            M(1);
            materialButton.setText(this.f2090Z.c());
            this.f2093d0.h(new i(this, rVar, materialButton));
            int i5 = 1;
            materialButton.setOnClickListener(new O0.e(i5, this));
            this.f2095f0.setOnClickListener(new f(this, rVar, i5));
            this.f2094e0.setOnClickListener(new f(this, rVar, 0));
        }
        if (!l.Q(contextThemeWrapper, R.attr.windowFullscreen) && (recyclerView2 = (c0466x = new C0466x()).f3659a) != (recyclerView = this.f2093d0)) {
            Z z2 = c0466x.f3660b;
            if (recyclerView2 != null) {
                ArrayList arrayList = recyclerView2.f1859e0;
                if (arrayList != null) {
                    arrayList.remove(z2);
                }
                c0466x.f3659a.setOnFlingListener(null);
            }
            c0466x.f3659a = recyclerView;
            if (recyclerView != null) {
                if (recyclerView.getOnFlingListener() != null) {
                    throw new IllegalStateException("An instance of OnFlingListener already set.");
                }
                c0466x.f3659a.h(z2);
                c0466x.f3659a.setOnFlingListener(c0466x);
                new Scroller(c0466x.f3659a.getContext(), new DecelerateInterpolator());
                c0466x.f();
            }
        }
        this.f2093d0.Y(rVar.f2138c.f2067a.d(this.f2090Z));
        S.h(this.f2093d0, new R.h(2));
        return viewInflate;
    }

    @Override // Y.AbstractComponentCallbacksC0222x
    public final void z(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.f2088X);
        bundle.putParcelable("GRID_SELECTOR_KEY", null);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f2089Y);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f2090Z);
    }
}
