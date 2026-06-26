package t0;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;

/* JADX INFO: renamed from: t0.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0508o extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable.ConstantState f4071a;

    public C0508o(Drawable.ConstantState constantState) {
        this.f4071a = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        return this.f4071a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.f4071a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        C0509p c0509p = new C0509p();
        c0509p.f4029a = (VectorDrawable) this.f4071a.newDrawable();
        return c0509p;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        C0509p c0509p = new C0509p();
        c0509p.f4029a = (VectorDrawable) this.f4071a.newDrawable(resources);
        return c0509p;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        C0509p c0509p = new C0509p();
        c0509p.f4029a = (VectorDrawable) this.f4071a.newDrawable(resources, theme);
        return c0509p;
    }
}
