package n0;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes2.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H f3432b;

    public /* synthetic */ F(H h, int i) {
        this.f3431a = i;
        this.f3432b = h;
    }

    public final int a(View view) {
        switch (this.f3431a) {
            case 0:
                I i = (I) view.getLayoutParams();
                this.f3432b.getClass();
                return view.getRight() + ((I) view.getLayoutParams()).f3449b.right + ((ViewGroup.MarginLayoutParams) i).rightMargin;
            default:
                I i2 = (I) view.getLayoutParams();
                this.f3432b.getClass();
                return view.getBottom() + ((I) view.getLayoutParams()).f3449b.bottom + ((ViewGroup.MarginLayoutParams) i2).bottomMargin;
        }
    }

    public final int b(View view) {
        switch (this.f3431a) {
            case 0:
                I i = (I) view.getLayoutParams();
                this.f3432b.getClass();
                return (view.getLeft() - ((I) view.getLayoutParams()).f3449b.left) - ((ViewGroup.MarginLayoutParams) i).leftMargin;
            default:
                I i2 = (I) view.getLayoutParams();
                this.f3432b.getClass();
                return (view.getTop() - ((I) view.getLayoutParams()).f3449b.top) - ((ViewGroup.MarginLayoutParams) i2).topMargin;
        }
    }

    public final int c() {
        switch (this.f3431a) {
            case 0:
                H h = this.f3432b;
                return h.f3446n - h.F();
            default:
                H h2 = this.f3432b;
                return h2.f3447o - h2.D();
        }
    }

    public final int d() {
        switch (this.f3431a) {
            case 0:
                return this.f3432b.E();
            default:
                return this.f3432b.G();
        }
    }
}
