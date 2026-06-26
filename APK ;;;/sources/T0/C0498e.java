package t0;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: t0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0498e extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable.ConstantState f4024a;

    public C0498e(Drawable.ConstantState constantState) {
        this.f4024a = constantState;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final boolean canApplyTheme() {
        return this.f4024a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return this.f4024a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        C0499f c0499f = new C0499f(null);
        Drawable drawableNewDrawable = this.f4024a.newDrawable();
        c0499f.f4029a = drawableNewDrawable;
        drawableNewDrawable.setCallback(c0499f.f4028f);
        return c0499f;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        C0499f c0499f = new C0499f(null);
        Drawable drawableNewDrawable = this.f4024a.newDrawable(resources);
        c0499f.f4029a = drawableNewDrawable;
        drawableNewDrawable.setCallback(c0499f.f4028f);
        return c0499f;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources, Resources.Theme theme) {
        C0499f c0499f = new C0499f(null);
        Drawable drawableNewDrawable = this.f4024a.newDrawable(resources, theme);
        c0499f.f4029a = drawableNewDrawable;
        drawableNewDrawable.setCallback(c0499f.f4028f);
        return c0499f;
    }
}
