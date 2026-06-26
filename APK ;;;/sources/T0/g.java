package T0;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import java.util.BitSet;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class g extends Drawable implements u {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f864u = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s[] f866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s[] f867c;
    public final BitSet d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f868e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Matrix f869f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f870g;
    public final Path h;
    public final RectF i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RectF f871j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Region f872k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Region f873l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public k f874m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Paint f875n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Paint f876o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final A0.c f877p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final m f878q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public PorterDuffColorFilter f879r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public PorterDuffColorFilter f880s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final RectF f881t;

    static {
        Paint paint = new Paint(1);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public g() {
        this(new k());
    }

    public final void b(RectF rectF, Path path) {
        f fVar = this.f865a;
        this.f878q.a(fVar.f851a, fVar.i, rectF, this.f877p, path);
        if (this.f865a.h != 1.0f) {
            Matrix matrix = this.f869f;
            matrix.reset();
            float f2 = this.f865a.h;
            matrix.setScale(f2, f2, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.f881t, true);
    }

    public final int c(int i) {
        int i2;
        f fVar = this.f865a;
        float f2 = fVar.f860m + 0.0f + fVar.f859l;
        L0.a aVar = fVar.f852b;
        if (aVar == null || !aVar.f581a || D.a.d(i, 255) != aVar.d) {
            return i;
        }
        float fMin = (aVar.f584e <= 0.0f || f2 <= 0.0f) ? 0.0f : Math.min(((((float) Math.log1p(f2 / r3)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        int iAlpha = Color.alpha(i);
        int iL = Z0.i.L(D.a.d(i, 255), aVar.f582b, fMin);
        if (fMin > 0.0f && (i2 = aVar.f583c) != 0) {
            iL = D.a.b(D.a.d(i2, L0.a.f580f), iL);
        }
        return D.a.d(iL, iAlpha);
    }

    public final void d(Canvas canvas, Paint paint, Path path, k kVar, RectF rectF) {
        if (!kVar.d(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fA = kVar.f896f.a(rectF) * this.f865a.i;
            canvas.drawRoundRect(rectF, fA, fA, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Paint paint = this.f875n;
        paint.setColorFilter(this.f879r);
        int alpha = paint.getAlpha();
        int i = this.f865a.f858k;
        paint.setAlpha(((i + (i >>> 7)) * alpha) >>> 8);
        Paint paint2 = this.f876o;
        paint2.setColorFilter(this.f880s);
        paint2.setStrokeWidth(this.f865a.f857j);
        int alpha2 = paint2.getAlpha();
        int i2 = this.f865a.f858k;
        paint2.setAlpha(((i2 + (i2 >>> 7)) * alpha2) >>> 8);
        boolean z2 = this.f868e;
        Path path = this.f870g;
        if (z2) {
            float f2 = -(g() ? paint2.getStrokeWidth() / 2.0f : 0.0f);
            k kVar = this.f865a.f851a;
            j jVarE = kVar.e();
            c bVar = kVar.f895e;
            if (!(bVar instanceof h)) {
                bVar = new b(f2, bVar);
            }
            jVarE.f886e = bVar;
            c bVar2 = kVar.f896f;
            if (!(bVar2 instanceof h)) {
                bVar2 = new b(f2, bVar2);
            }
            jVarE.f887f = bVar2;
            c bVar3 = kVar.h;
            if (!(bVar3 instanceof h)) {
                bVar3 = new b(f2, bVar3);
            }
            jVarE.h = bVar3;
            c bVar4 = kVar.f897g;
            if (!(bVar4 instanceof h)) {
                bVar4 = new b(f2, bVar4);
            }
            jVarE.f888g = bVar4;
            k kVarA = jVarE.a();
            this.f874m = kVarA;
            float f3 = this.f865a.i;
            RectF rectF = this.f871j;
            rectF.set(f());
            float strokeWidth = g() ? paint2.getStrokeWidth() / 2.0f : 0.0f;
            rectF.inset(strokeWidth, strokeWidth);
            this.f878q.a(kVarA, f3, rectF, null, this.h);
            b(f(), path);
            this.f868e = false;
        }
        f fVar = this.f865a;
        fVar.getClass();
        if (fVar.f861n > 0 && !this.f865a.f851a.d(f())) {
            path.isConvex();
        }
        f fVar2 = this.f865a;
        Paint.Style style = fVar2.f863p;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            d(canvas, paint, path, fVar2.f851a, f());
        }
        if (g()) {
            e(canvas);
        }
        paint.setAlpha(alpha);
        paint2.setAlpha(alpha2);
    }

    public void e(Canvas canvas) {
        Paint paint = this.f876o;
        Path path = this.h;
        k kVar = this.f874m;
        RectF rectF = this.f871j;
        rectF.set(f());
        float strokeWidth = g() ? paint.getStrokeWidth() / 2.0f : 0.0f;
        rectF.inset(strokeWidth, strokeWidth);
        d(canvas, paint, path, kVar, rectF);
    }

    public final RectF f() {
        RectF rectF = this.i;
        rectF.set(getBounds());
        return rectF;
    }

    public final boolean g() {
        Paint.Style style = this.f865a.f863p;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f876o.getStrokeWidth() > 0.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f865a.f858k;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f865a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        this.f865a.getClass();
        if (this.f865a.f851a.d(f())) {
            outline.setRoundRect(getBounds(), this.f865a.f851a.f895e.a(f()) * this.f865a.i);
            return;
        }
        RectF rectFF = f();
        Path path = this.f870g;
        b(rectFF, path);
        if (Build.VERSION.SDK_INT >= 30) {
            K0.c.a(outline, path);
        } else {
            try {
                K0.a.a(outline, path);
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.f865a.f856g;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.f872k;
        region.set(bounds);
        RectF rectFF = f();
        Path path = this.f870g;
        b(rectFF, path);
        Region region2 = this.f873l;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    public final void h(Context context) {
        this.f865a.f852b = new L0.a(context);
        m();
    }

    public final void i(float f2) {
        f fVar = this.f865a;
        if (fVar.f860m != f2) {
            fVar.f860m = f2;
            m();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.f868e = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.f865a.f854e;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        this.f865a.getClass();
        ColorStateList colorStateList2 = this.f865a.d;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.f865a.f853c;
        return colorStateList3 != null && colorStateList3.isStateful();
    }

    public final void j(ColorStateList colorStateList) {
        f fVar = this.f865a;
        if (fVar.f853c != colorStateList) {
            fVar.f853c = colorStateList;
            onStateChange(getState());
        }
    }

    public final boolean k(int[] iArr) {
        boolean z2;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.f865a.f853c == null || color2 == (colorForState2 = this.f865a.f853c.getColorForState(iArr, (color2 = (paint2 = this.f875n).getColor())))) {
            z2 = false;
        } else {
            paint2.setColor(colorForState2);
            z2 = true;
        }
        if (this.f865a.d == null || color == (colorForState = this.f865a.d.getColorForState(iArr, (color = (paint = this.f876o).getColor())))) {
            return z2;
        }
        paint.setColor(colorForState);
        return true;
    }

    public final boolean l() {
        PorterDuffColorFilter porterDuffColorFilter;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f879r;
        PorterDuffColorFilter porterDuffColorFilter3 = this.f880s;
        f fVar = this.f865a;
        ColorStateList colorStateList = fVar.f854e;
        PorterDuff.Mode mode = fVar.f855f;
        Paint paint = this.f875n;
        if (colorStateList == null || mode == null) {
            int color = paint.getColor();
            int iC = c(color);
            porterDuffColorFilter = iC != color ? new PorterDuffColorFilter(iC, PorterDuff.Mode.SRC_IN) : null;
        } else {
            porterDuffColorFilter = new PorterDuffColorFilter(c(colorStateList.getColorForState(getState(), 0)), mode);
        }
        this.f879r = porterDuffColorFilter;
        this.f865a.getClass();
        this.f880s = null;
        this.f865a.getClass();
        return (Objects.equals(porterDuffColorFilter2, this.f879r) && Objects.equals(porterDuffColorFilter3, this.f880s)) ? false : true;
    }

    public final void m() {
        f fVar = this.f865a;
        float f2 = fVar.f860m + 0.0f;
        fVar.f861n = (int) Math.ceil(0.75f * f2);
        this.f865a.f862o = (int) Math.ceil(f2 * 0.25f);
        l();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f865a = new f(this.f865a);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f868e = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, M0.i
    public boolean onStateChange(int[] iArr) {
        boolean z2 = k(iArr) || l();
        if (z2) {
            invalidateSelf();
        }
        return z2;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        f fVar = this.f865a;
        if (fVar.f858k != i) {
            fVar.f858k = i;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f865a.getClass();
        super.invalidateSelf();
    }

    @Override // T0.u
    public final void setShapeAppearanceModel(k kVar) {
        this.f865a.f851a = kVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f865a.f854e = colorStateList;
        l();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        f fVar = this.f865a;
        if (fVar.f855f != mode) {
            fVar.f855f = mode;
            l();
            super.invalidateSelf();
        }
    }

    public g(Context context, AttributeSet attributeSet, int i, int i2) {
        this(k.b(context, attributeSet, i, i2).a());
    }

    public g(k kVar) {
        this(new f(kVar));
    }

    public g(f fVar) {
        m mVar;
        this.f866b = new s[4];
        this.f867c = new s[4];
        this.d = new BitSet(8);
        this.f869f = new Matrix();
        this.f870g = new Path();
        this.h = new Path();
        this.i = new RectF();
        this.f871j = new RectF();
        this.f872k = new Region();
        this.f873l = new Region();
        Paint paint = new Paint(1);
        this.f875n = paint;
        Paint paint2 = new Paint(1);
        this.f876o = paint2;
        new S0.a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            mVar = l.f901a;
        } else {
            mVar = new m();
        }
        this.f878q = mVar;
        this.f881t = new RectF();
        this.f865a = fVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        l();
        k(getState());
        this.f877p = new A0.c(10, this);
    }
}
