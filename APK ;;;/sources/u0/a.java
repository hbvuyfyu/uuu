package U0;

import U.t;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends t {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f986e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SideSheetBehavior f987f;

    public /* synthetic */ a(SideSheetBehavior sideSheetBehavior, int i) {
        this.f986e = i;
        this.f987f = sideSheetBehavior;
    }

    @Override // U.t
    public final int A() {
        switch (this.f986e) {
            case 0:
                return -this.f987f.f2168l;
            default:
                return v();
        }
    }

    @Override // U.t
    public final int C(View view) {
        switch (this.f986e) {
            case 0:
                return view.getRight() + this.f987f.f2171o;
            default:
                return view.getLeft() - this.f987f.f2171o;
        }
    }

    @Override // U.t
    public final int D(CoordinatorLayout coordinatorLayout) {
        switch (this.f986e) {
            case 0:
                return coordinatorLayout.getLeft();
            default:
                return coordinatorLayout.getRight();
        }
    }

    @Override // U.t
    public final int F() {
        switch (this.f986e) {
            case 0:
                return 1;
            default:
                return 0;
        }
    }

    @Override // U.t
    public final boolean I(float f2) {
        switch (this.f986e) {
            case 0:
                if (f2 > 0.0f) {
                }
                break;
            default:
                if (f2 < 0.0f) {
                }
                break;
        }
        return false;
    }

    @Override // U.t
    public final boolean J(View view) {
        switch (this.f986e) {
            case 0:
                if (view.getRight() < (v() - x()) / 2) {
                }
                break;
            default:
                if (view.getLeft() > (v() + this.f987f.f2169m) / 2) {
                }
                break;
        }
        return false;
    }

    @Override // U.t
    public final boolean K(float f2, float f3) {
        switch (this.f986e) {
            case 0:
                if (Math.abs(f2) > Math.abs(f3)) {
                    float fAbs = Math.abs(f2);
                    this.f987f.getClass();
                    if (fAbs > 500) {
                    }
                }
                break;
            default:
                if (Math.abs(f2) > Math.abs(f3)) {
                    float fAbs2 = Math.abs(f2);
                    this.f987f.getClass();
                    if (fAbs2 > 500) {
                    }
                }
                break;
        }
        return false;
    }

    @Override // U.t
    public final boolean e0(View view, float f2) {
        switch (this.f986e) {
            case 0:
                float left = view.getLeft();
                SideSheetBehavior sideSheetBehavior = this.f987f;
                float fAbs = Math.abs((f2 * sideSheetBehavior.f2167k) + left);
                sideSheetBehavior.getClass();
                if (fAbs > 0.5f) {
                }
                break;
            default:
                float right = view.getRight();
                SideSheetBehavior sideSheetBehavior2 = this.f987f;
                float fAbs2 = Math.abs((f2 * sideSheetBehavior2.f2167k) + right);
                sideSheetBehavior2.getClass();
                if (fAbs2 > 0.5f) {
                }
                break;
        }
        return false;
    }

    @Override // U.t
    public final void g0(ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2) {
        switch (this.f986e) {
            case 0:
                if (i <= this.f987f.f2169m) {
                    marginLayoutParams.leftMargin = i2;
                }
                break;
            default:
                int i3 = this.f987f.f2169m;
                if (i <= i3) {
                    marginLayoutParams.rightMargin = i3 - i;
                }
                break;
        }
    }

    @Override // U.t
    public final int j(ViewGroup.MarginLayoutParams marginLayoutParams) {
        switch (this.f986e) {
            case 0:
                return marginLayoutParams.leftMargin;
            default:
                return marginLayoutParams.rightMargin;
        }
    }

    @Override // U.t
    public final float k(int i) {
        switch (this.f986e) {
            case 0:
                float fX = x();
                return (i - fX) / (v() - fX);
            default:
                float f2 = this.f987f.f2169m;
                return (f2 - i) / (f2 - v());
        }
    }

    @Override // U.t
    public final int v() {
        switch (this.f986e) {
            case 0:
                SideSheetBehavior sideSheetBehavior = this.f987f;
                return Math.max(0, sideSheetBehavior.f2170n + sideSheetBehavior.f2171o);
            default:
                SideSheetBehavior sideSheetBehavior2 = this.f987f;
                return Math.max(0, (sideSheetBehavior2.f2169m - sideSheetBehavior2.f2168l) - sideSheetBehavior2.f2171o);
        }
    }

    @Override // U.t
    public final int x() {
        switch (this.f986e) {
            case 0:
                SideSheetBehavior sideSheetBehavior = this.f987f;
                return (-sideSheetBehavior.f2168l) - sideSheetBehavior.f2171o;
            default:
                return this.f987f.f2169m;
        }
    }

    @Override // U.t
    public final int z() {
        switch (this.f986e) {
            case 0:
                return this.f987f.f2171o;
            default:
                return this.f987f.f2169m;
        }
    }
}
