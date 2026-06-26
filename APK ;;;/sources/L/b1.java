package l;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;

/* JADX INFO: loaded from: classes2.dex */
public final class b1 implements InterfaceC0406j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Toolbar f3245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f3247c;
    public Drawable d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f3248e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f3249f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3250g;
    public CharSequence h;
    public CharSequence i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f3251j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Window.Callback f3252k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3253l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C0409l f3254m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3255n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Drawable f3256o;

    public final void a(int i) {
        View view;
        int i2 = this.f3246b ^ i;
        this.f3246b = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    b();
                }
                int i3 = this.f3246b & 4;
                Toolbar toolbar = this.f3245a;
                if (i3 != 0) {
                    Drawable drawable = this.f3249f;
                    if (drawable == null) {
                        drawable = this.f3256o;
                    }
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            if ((i2 & 3) != 0) {
                c();
            }
            int i4 = i2 & 8;
            Toolbar toolbar2 = this.f3245a;
            if (i4 != 0) {
                if ((i & 8) != 0) {
                    toolbar2.setTitle(this.h);
                    toolbar2.setSubtitle(this.i);
                } else {
                    toolbar2.setTitle((CharSequence) null);
                    toolbar2.setSubtitle((CharSequence) null);
                }
            }
            if ((i2 & 16) == 0 || (view = this.f3247c) == null) {
                return;
            }
            if ((i & 16) != 0) {
                toolbar2.addView(view);
            } else {
                toolbar2.removeView(view);
            }
        }
    }

    public final void b() {
        if ((this.f3246b & 4) != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(this.f3251j);
            Toolbar toolbar = this.f3245a;
            if (zIsEmpty) {
                toolbar.setNavigationContentDescription(this.f3255n);
            } else {
                toolbar.setNavigationContentDescription(this.f3251j);
            }
        }
    }

    public final void c() {
        Drawable drawable;
        int i = this.f3246b;
        if ((i & 2) == 0) {
            drawable = null;
        } else if ((i & 1) == 0 || (drawable = this.f3248e) == null) {
            drawable = this.d;
        }
        this.f3245a.setLogo(drawable);
    }
}
