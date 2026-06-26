package P0;

import R.b;
import Z0.i;
import android.R;
import android.content.res.ColorStateList;
import l.C0349F;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends C0349F {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[][] f762g = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f763e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f764f;

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f763e == null) {
            int iU = i.u(this, com.camera.com.R.attr.colorControlActivated);
            int iU2 = i.u(this, com.camera.com.R.attr.colorOnSurface);
            int iU3 = i.u(this, com.camera.com.R.attr.colorSurface);
            this.f763e = new ColorStateList(f762g, new int[]{i.L(iU3, iU, 1.0f), i.L(iU3, iU2, 0.54f), i.L(iU3, iU2, 0.38f), i.L(iU3, iU2, 0.38f)});
        }
        return this.f763e;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f764f && b.a(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z2) {
        this.f764f = z2;
        if (z2) {
            b.c(this, getMaterialThemeColorsTintList());
        } else {
            b.c(this, null);
        }
    }
}
