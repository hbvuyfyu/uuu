package n0;

import android.support.design.R;

/* JADX INFO: loaded from: classes2.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3552c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3553e;

    public final boolean a() {
        int i = this.f3550a;
        int i2 = 2;
        if ((i & 7) != 0) {
            int i3 = this.d;
            int i4 = this.f3551b;
            if (((i3 > i4 ? 1 : i3 == i4 ? 2 : 4) & i) == 0) {
                return false;
            }
        }
        if ((i & R.styleable.AppCompatTheme_windowActionBarOverlay) != 0) {
            int i5 = this.d;
            int i6 = this.f3552c;
            if ((((i5 > i6 ? 1 : i5 == i6 ? 2 : 4) << 4) & i) == 0) {
                return false;
            }
        }
        if ((i & 1792) != 0) {
            int i7 = this.f3553e;
            int i8 = this.f3551b;
            if ((((i7 > i8 ? 1 : i7 == i8 ? 2 : 4) << 8) & i) == 0) {
                return false;
            }
        }
        if ((i & 28672) != 0) {
            int i9 = this.f3553e;
            int i10 = this.f3552c;
            if (i9 > i10) {
                i2 = 1;
            } else if (i9 != i10) {
                i2 = 4;
            }
            if (((i2 << 12) & i) == 0) {
                return false;
            }
        }
        return true;
    }
}
