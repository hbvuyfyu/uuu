package t0;

import android.content.res.ColorStateList;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: t0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0495b extends Animatable2.AnimationCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ G0.a f4019a;

    public C0495b(G0.a aVar) {
        this.f4019a = aVar;
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationEnd(Drawable drawable) {
        ColorStateList colorStateList = this.f4019a.f341b.f356o;
        if (colorStateList != null) {
            E.a.h(drawable, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public final void onAnimationStart(Drawable drawable) {
        G0.d dVar = this.f4019a.f341b;
        ColorStateList colorStateList = dVar.f356o;
        if (colorStateList != null) {
            E.a.g(drawable, colorStateList.getColorForState(dVar.f360s, colorStateList.getDefaultColor()));
        }
    }
}
