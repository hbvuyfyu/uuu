package t0;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: t0.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0507n extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0506m f4063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ColorStateList f4064c;
    public PorterDuff.Mode d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Bitmap f4066f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f4067g;
    public PorterDuff.Mode h;
    public int i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4068j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4069k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Paint f4070l;

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.f4062a;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new C0509p(this);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        return new C0509p(this);
    }
}
