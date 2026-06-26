package l;

import android.content.Context;
import android.support.v4.view.GravityCompat;
import android.view.View;
import com.camera.com.R;

/* JADX INFO: renamed from: l.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0399g extends k.w {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f3266l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C0409l f3267m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0399g(C0409l c0409l, Context context, k.m mVar, View view) {
        super(R.attr.actionOverflowMenuStyle, context, view, mVar, true);
        this.f3267m = c0409l;
        this.f3093f = GravityCompat.END;
        A0.c cVar = c0409l.f3297x;
        this.h = cVar;
        k.u uVar = this.i;
        if (uVar != null) {
            uVar.g(cVar);
        }
    }

    @Override // k.w
    public final void c() {
        switch (this.f3266l) {
            case 0:
                C0409l c0409l = this.f3267m;
                c0409l.f3294u = null;
                c0409l.f3298y = 0;
                super.c();
                break;
            default:
                C0409l c0409l2 = this.f3267m;
                k.m mVar = c0409l2.f3279c;
                if (mVar != null) {
                    mVar.c(true);
                }
                c0409l2.f3293t = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0399g(C0409l c0409l, Context context, k.E e2, View view) {
        super(R.attr.actionOverflowMenuStyle, context, view, e2, false);
        this.f3267m = c0409l;
        if ((e2.f2968A.f3075x & 32) != 32) {
            View view2 = c0409l.f3283j;
            this.f3092e = view2 == null ? (View) c0409l.h : view2;
        }
        A0.c cVar = c0409l.f3297x;
        this.h = cVar;
        k.u uVar = this.i;
        if (uVar != null) {
            uVar.g(cVar);
        }
    }
}
