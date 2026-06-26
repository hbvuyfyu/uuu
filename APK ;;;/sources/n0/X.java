package n0;

import L.C0172b;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class X extends C0172b {
    public final Y d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WeakHashMap f3502e = new WeakHashMap();

    public X(Y y2) {
        this.d = y2;
    }

    @Override // L.C0172b
    public final boolean a(View view, AccessibilityEvent accessibilityEvent) {
        C0172b c0172b = (C0172b) this.f3502e.get(view);
        return c0172b != null ? c0172b.a(view, accessibilityEvent) : this.f501a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // L.C0172b
    public final A0.c b(View view) {
        C0172b c0172b = (C0172b) this.f3502e.get(view);
        return c0172b != null ? c0172b.b(view) : super.b(view);
    }

    @Override // L.C0172b
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        C0172b c0172b = (C0172b) this.f3502e.get(view);
        if (c0172b != null) {
            c0172b.c(view, accessibilityEvent);
        } else {
            super.c(view, accessibilityEvent);
        }
    }

    @Override // L.C0172b
    public final void d(View view, M.k kVar) {
        Y y2 = this.d;
        boolean zK = y2.d.K();
        View.AccessibilityDelegate accessibilityDelegate = this.f501a;
        AccessibilityNodeInfo accessibilityNodeInfo = kVar.f599a;
        if (!zK) {
            RecyclerView recyclerView = y2.d;
            if (recyclerView.getLayoutManager() != null) {
                recyclerView.getLayoutManager().U(view, kVar);
                C0172b c0172b = (C0172b) this.f3502e.get(view);
                if (c0172b != null) {
                    c0172b.d(view, kVar);
                    return;
                } else {
                    accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                    return;
                }
            }
        }
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
    }

    @Override // L.C0172b
    public final void e(View view, AccessibilityEvent accessibilityEvent) {
        C0172b c0172b = (C0172b) this.f3502e.get(view);
        if (c0172b != null) {
            c0172b.e(view, accessibilityEvent);
        } else {
            super.e(view, accessibilityEvent);
        }
    }

    @Override // L.C0172b
    public final boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        C0172b c0172b = (C0172b) this.f3502e.get(viewGroup);
        return c0172b != null ? c0172b.f(viewGroup, view, accessibilityEvent) : this.f501a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    @Override // L.C0172b
    public final boolean g(View view, int i, Bundle bundle) {
        Y y2 = this.d;
        if (!y2.d.K()) {
            RecyclerView recyclerView = y2.d;
            if (recyclerView.getLayoutManager() != null) {
                C0172b c0172b = (C0172b) this.f3502e.get(view);
                if (c0172b != null) {
                    if (c0172b.g(view, i, bundle)) {
                        return true;
                    }
                } else if (super.g(view, i, bundle)) {
                    return true;
                }
                N n2 = recyclerView.getLayoutManager().f3437b.f1854b;
                return false;
            }
        }
        return super.g(view, i, bundle);
    }

    @Override // L.C0172b
    public final void h(View view, int i) {
        C0172b c0172b = (C0172b) this.f3502e.get(view);
        if (c0172b != null) {
            c0172b.h(view, i);
        } else {
            super.h(view, i);
        }
    }

    @Override // L.C0172b
    public final void i(View view, AccessibilityEvent accessibilityEvent) {
        C0172b c0172b = (C0172b) this.f3502e.get(view);
        if (c0172b != null) {
            c0172b.i(view, accessibilityEvent);
        } else {
            super.i(view, accessibilityEvent);
        }
    }
}
