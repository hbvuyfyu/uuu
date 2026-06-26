package androidx.appcompat.widget;

import L.Y;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import g.B;
import g.r;
import k.m;
import l.C0399g;
import l.C0409l;
import l.InterfaceC0402h0;
import l.InterfaceC0404i0;
import l.b1;

/* JADX INFO: loaded from: classes2.dex */
public class ContentFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TypedValue f1600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public TypedValue f1601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TypedValue f1602c;
    public TypedValue d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TypedValue f1603e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TypedValue f1604f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Rect f1605g;
    public InterfaceC0402h0 h;

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f1605g = new Rect();
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f1603e == null) {
            this.f1603e = new TypedValue();
        }
        return this.f1603e;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f1604f == null) {
            this.f1604f = new TypedValue();
        }
        return this.f1604f;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f1602c == null) {
            this.f1602c = new TypedValue();
        }
        return this.f1602c;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.d == null) {
            this.d = new TypedValue();
        }
        return this.d;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f1600a == null) {
            this.f1600a = new TypedValue();
        }
        return this.f1600a;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f1601b == null) {
            this.f1601b = new TypedValue();
        }
        return this.f1601b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC0402h0 interfaceC0402h0 = this.h;
        if (interfaceC0402h0 != null) {
            interfaceC0402h0.getClass();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        C0409l c0409l;
        super.onDetachedFromWindow();
        InterfaceC0402h0 interfaceC0402h0 = this.h;
        if (interfaceC0402h0 != null) {
            B b2 = ((r) interfaceC0402h0).f2745b;
            InterfaceC0404i0 interfaceC0404i0 = b2.f2637r;
            if (interfaceC0404i0 != null) {
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC0404i0;
                actionBarOverlayLayout.k();
                ActionMenuView actionMenuView = ((b1) actionBarOverlayLayout.f1565e).f3245a.f1625a;
                if (actionMenuView != null && (c0409l = actionMenuView.f1589t) != null) {
                    c0409l.e();
                    C0399g c0399g = c0409l.f3294u;
                    if (c0399g != null && c0399g.b()) {
                        c0399g.i.dismiss();
                    }
                }
            }
            if (b2.f2642w != null) {
                b2.f2631l.getDecorView().removeCallbacks(b2.f2643x);
                if (b2.f2642w.isShowing()) {
                    try {
                        b2.f2642w.dismiss();
                    } catch (IllegalArgumentException unused) {
                    }
                }
                b2.f2642w = null;
            }
            Y y2 = b2.f2644y;
            if (y2 != null) {
                y2.b();
            }
            m mVar = b2.y(0).h;
            if (mVar != null) {
                mVar.c(true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00de  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onMeasure(int r17, int r18) {
        /*
            Method dump skipped, instruction units count: 229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ContentFrameLayout.onMeasure(int, int):void");
    }

    public void setAttachListener(InterfaceC0402h0 interfaceC0402h0) {
        this.h = interfaceC0402h0;
    }
}
