package W0;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends T0.g {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final /* synthetic */ int f1037w = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public g f1038v;

    @Override // T0.g
    public final void e(Canvas canvas) {
        if (this.f1038v.f1036q.isEmpty()) {
            super.e(canvas);
            return;
        }
        canvas.save();
        canvas.clipOutRect(this.f1038v.f1036q);
        super.e(canvas);
        canvas.restore();
    }

    @Override // T0.g, android.graphics.drawable.Drawable
    public final Drawable mutate() {
        this.f1038v = new g(this.f1038v);
        return this;
    }

    public final void n(float f2, float f3, float f4, float f5) {
        RectF rectF = this.f1038v.f1036q;
        if (f2 == rectF.left && f3 == rectF.top && f4 == rectF.right && f5 == rectF.bottom) {
            return;
        }
        rectF.set(f2, f3, f4, f5);
        invalidateSelf();
    }
}
