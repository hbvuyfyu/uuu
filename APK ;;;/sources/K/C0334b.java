package k;

import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;
import l.AbstractViewOnTouchListenerC0426t0;
import l.C0399g;
import l.C0401h;
import l.C0405j;
import l.C0409l;

/* JADX INFO: renamed from: k.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0334b extends AbstractViewOnTouchListenerC0426t0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2983j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ View f2984k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0334b(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.f2984k = actionMenuItemView;
    }

    @Override // l.AbstractViewOnTouchListenerC0426t0
    public final InterfaceC0332C b() {
        C0399g c0399g;
        switch (this.f2983j) {
            case 0:
                AbstractC0335c abstractC0335c = ((ActionMenuItemView) this.f2984k).f1512l;
                if (abstractC0335c == null || (c0399g = ((C0401h) abstractC0335c).f3271a.f3294u) == null) {
                    return null;
                }
                return c0399g.a();
            default:
                C0399g c0399g2 = ((C0405j) this.f2984k).d.f3293t;
                if (c0399g2 == null) {
                    return null;
                }
                return c0399g2.a();
        }
    }

    @Override // l.AbstractViewOnTouchListenerC0426t0
    public final boolean c() {
        InterfaceC0332C interfaceC0332CB;
        switch (this.f2983j) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) this.f2984k;
                l lVar = actionMenuItemView.f1510j;
                return lVar != null && lVar.b(actionMenuItemView.f1509g) && (interfaceC0332CB = b()) != null && interfaceC0332CB.a();
            default:
                ((C0405j) this.f2984k).d.o();
                return true;
        }
    }

    @Override // l.AbstractViewOnTouchListenerC0426t0
    public boolean d() {
        switch (this.f2983j) {
            case 1:
                C0409l c0409l = ((C0405j) this.f2984k).d;
                if (c0409l.f3295v != null) {
                    return false;
                }
                c0409l.e();
                return true;
            default:
                return super.d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0334b(C0405j c0405j, C0405j c0405j2) {
        super(c0405j2);
        this.f2984k = c0405j;
    }
}
