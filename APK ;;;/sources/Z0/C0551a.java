package z0;

import M0.i;
import M0.j;
import M0.m;
import Q0.d;
import T0.g;
import T0.k;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.camera.com.R;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;

/* JADX INFO: renamed from: z0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0551a extends Drawable implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f4419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f4420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f4421c;
    public final Rect d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0553c f4422e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f4423f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f4424g;
    public final int h;
    public float i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f4425j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f4426k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public WeakReference f4427l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public WeakReference f4428m;

    public C0551a(Context context, C0552b c0552b) {
        d dVar;
        WeakReference weakReference = new WeakReference(context);
        this.f4419a = weakReference;
        m.c(context, m.f679b, "Theme.MaterialComponents");
        this.d = new Rect();
        j jVar = new j(this);
        this.f4421c = jVar;
        TextPaint textPaint = jVar.f672a;
        textPaint.setTextAlign(Paint.Align.CENTER);
        C0553c c0553c = new C0553c(context, c0552b);
        this.f4422e = c0553c;
        boolean zE = e();
        C0552b c0552b2 = c0553c.f4457b;
        g gVar = new g(k.a(context, zE ? c0552b2.f4438g.intValue() : c0552b2.f4436e.intValue(), e() ? c0552b2.h.intValue() : c0552b2.f4437f.intValue(), new T0.a(0)).a());
        this.f4420b = gVar;
        g();
        Context context2 = (Context) weakReference.get();
        if (context2 != null && jVar.f677g != (dVar = new d(context2, c0552b2.d.intValue()))) {
            jVar.b(dVar, context2);
            textPaint.setColor(c0552b2.f4435c.intValue());
            invalidateSelf();
            i();
            invalidateSelf();
        }
        int i = c0552b2.f4441l;
        if (i != -2) {
            this.h = ((int) Math.pow(10.0d, ((double) i) - 1.0d)) - 1;
        } else {
            this.h = c0552b2.f4442m;
        }
        jVar.f675e = true;
        i();
        invalidateSelf();
        jVar.f675e = true;
        g();
        i();
        invalidateSelf();
        textPaint.setAlpha(getAlpha());
        invalidateSelf();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(c0552b2.f4434b.intValue());
        if (gVar.f865a.f853c != colorStateListValueOf) {
            gVar.j(colorStateListValueOf);
            invalidateSelf();
        }
        textPaint.setColor(c0552b2.f4435c.intValue());
        invalidateSelf();
        WeakReference weakReference2 = this.f4427l;
        if (weakReference2 != null && weakReference2.get() != null) {
            View view = (View) this.f4427l.get();
            WeakReference weakReference3 = this.f4428m;
            h(view, weakReference3 != null ? (FrameLayout) weakReference3.get() : null);
        }
        i();
        setVisible(c0552b2.f4449t.booleanValue(), false);
    }

    @Override // M0.i
    public final void a() {
        invalidateSelf();
    }

    public final String b() {
        C0553c c0553c = this.f4422e;
        C0552b c0552b = c0553c.f4457b;
        String str = c0552b.f4439j;
        boolean z2 = str != null;
        WeakReference weakReference = this.f4419a;
        if (z2) {
            int i = c0552b.f4441l;
            if (i == -2 || str == null || str.length() <= i) {
                return str;
            }
            Context context = (Context) weakReference.get();
            if (context == null) {
                return "";
            }
            return String.format(context.getString(R.string.m3_exceed_max_badge_text_suffix), str.substring(0, i - 1), "…");
        }
        if (!f()) {
            return null;
        }
        int i2 = this.h;
        C0552b c0552b2 = c0553c.f4457b;
        if (i2 == -2 || d() <= this.h) {
            return NumberFormat.getInstance(c0552b2.f4443n).format(d());
        }
        Context context2 = (Context) weakReference.get();
        return context2 == null ? "" : String.format(c0552b2.f4443n, context2.getString(R.string.mtrl_exceed_max_badge_number_suffix), Integer.valueOf(this.h), "+");
    }

    public final FrameLayout c() {
        WeakReference weakReference = this.f4428m;
        if (weakReference != null) {
            return (FrameLayout) weakReference.get();
        }
        return null;
    }

    public final int d() {
        int i = this.f4422e.f4457b.f4440k;
        if (i != -1) {
            return i;
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        String strB;
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.f4420b.draw(canvas);
        if (!e() || (strB = b()) == null) {
            return;
        }
        Rect rect = new Rect();
        j jVar = this.f4421c;
        jVar.f672a.getTextBounds(strB, 0, strB.length(), rect);
        float fExactCenterY = this.f4424g - rect.exactCenterY();
        canvas.drawText(strB, this.f4423f, rect.bottom <= 0 ? (int) fExactCenterY : Math.round(fExactCenterY), jVar.f672a);
    }

    public final boolean e() {
        return this.f4422e.f4457b.f4439j != null || f();
    }

    public final boolean f() {
        C0552b c0552b = this.f4422e.f4457b;
        return c0552b.f4439j == null && c0552b.f4440k != -1;
    }

    public final void g() {
        Context context = (Context) this.f4419a.get();
        if (context == null) {
            return;
        }
        boolean zE = e();
        C0553c c0553c = this.f4422e;
        this.f4420b.setShapeAppearanceModel(k.a(context, zE ? c0553c.f4457b.f4438g.intValue() : c0553c.f4457b.f4436e.intValue(), e() ? c0553c.f4457b.h.intValue() : c0553c.f4457b.f4437f.intValue(), new T0.a(0)).a());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f4422e.f4457b.i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.d.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.d.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final void h(View view, FrameLayout frameLayout) {
        this.f4427l = new WeakReference(view);
        this.f4428m = new WeakReference(frameLayout);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        i();
        invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0285  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i() {
        /*
            Method dump skipped, instruction units count: 736
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: z0.C0551a.i():void");
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return false;
    }

    @Override // android.graphics.drawable.Drawable, M0.i
    public final boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        C0553c c0553c = this.f4422e;
        c0553c.f4456a.i = i;
        c0553c.f4457b.i = i;
        this.f4421c.f672a.setAlpha(getAlpha());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
