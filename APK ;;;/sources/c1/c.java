package c1;

import android.animation.ObjectAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends Drawable implements Animatable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final LinearInterpolator f1937k = new LinearInterpolator();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final DecelerateInterpolator f1938l = new DecelerateInterpolator();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RectF f1939a = new RectF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ObjectAnimator f1940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObjectAnimator f1941c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f1942e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f1943f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f1944g;
    public float h;
    public final float i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1945j;

    public c(int i, float f2) {
        a aVar = new a(Float.class, "angle", 0);
        a aVar2 = new a(Float.class, "arc", 1);
        this.i = f2;
        Paint paint = new Paint();
        this.f1942e = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(f2);
        paint.setColor(i);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, aVar, 360.0f);
        this.f1941c = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setInterpolator(f1937k);
        this.f1941c.setDuration(1000L);
        this.f1941c.setRepeatMode(1);
        this.f1941c.setRepeatCount(-1);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, aVar2, 300.0f);
        this.f1940b = objectAnimatorOfFloat2;
        objectAnimatorOfFloat2.setInterpolator(f1938l);
        this.f1940b.setDuration(1000L);
        this.f1940b.setRepeatMode(1);
        this.f1940b.setRepeatCount(-1);
        this.f1940b.addListener(new b(this));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float f2;
        float f3 = this.f1944g - this.f1943f;
        float f4 = this.h;
        if (this.d) {
            f2 = f4 + 30.0f;
        } else {
            f3 += f4;
            f2 = (360.0f - f4) - 30.0f;
        }
        canvas.drawArc(this.f1939a, f3, f2, false, this.f1942e);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f1945j;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        RectF rectF = this.f1939a;
        float f2 = rect.left;
        float f3 = this.i;
        rectF.left = (f3 / 2.0f) + f2 + 0.5f;
        rectF.right = (rect.right - (f3 / 2.0f)) - 0.5f;
        rectF.top = (f3 / 2.0f) + rect.top + 0.5f;
        rectF.bottom = (rect.bottom - (f3 / 2.0f)) - 0.5f;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.f1942e.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f1942e.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        if (this.f1945j) {
            return;
        }
        this.f1945j = true;
        this.f1941c.start();
        this.f1940b.start();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        if (this.f1945j) {
            this.f1945j = false;
            this.f1941c.cancel();
            this.f1940b.cancel();
            invalidateSelf();
        }
    }
}
