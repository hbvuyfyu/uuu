package t0;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: t0.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0499f extends AbstractC0500g implements Animatable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f4026c;
    public A0.a d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f4027e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0496c f4028f = new C0496c(this);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0497d f4025b = new C0497d();

    public C0499f(Context context) {
        this.f4026c = context;
    }

    @Override // t0.AbstractC0500g, android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f4029a;
        if (drawable != null) {
            E.a.a(drawable, theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f4029a;
        if (drawable != null) {
            return E.a.b(drawable);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable = this.f4029a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        C0497d c0497d = this.f4025b;
        c0497d.f4021a.draw(canvas);
        if (c0497d.f4022b.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f4029a;
        return drawable != null ? drawable.getAlpha() : this.f4025b.f4021a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f4029a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        int changingConfigurations = super.getChangingConfigurations();
        this.f4025b.getClass();
        return changingConfigurations;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f4029a;
        return drawable != null ? E.a.c(drawable) : this.f4025b.f4021a.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f4029a != null) {
            return new C0498e(this.f4029a.getConstantState());
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f4029a;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f4025b.f4021a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f4029a;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f4025b.f4021a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f4029a;
        return drawable != null ? drawable.getOpacity() : this.f4025b.f4021a.getOpacity();
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ca, code lost:
    
        if (r3.f4022b != null) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00cc, code lost:
    
        r3.f4022b = new android.animation.AnimatorSet();
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d3, code lost:
    
        r3.f4022b.playTogether(r3.f4023c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00da, code lost:
    
        return;
     */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void inflate(android.content.res.Resources r9, org.xmlpull.v1.XmlPullParser r10, android.util.AttributeSet r11, android.content.res.Resources.Theme r12) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: t0.C0499f.inflate(android.content.res.Resources, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, android.content.res.Resources$Theme):void");
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f4029a;
        return drawable != null ? drawable.isAutoMirrored() : this.f4025b.f4021a.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        Drawable drawable = this.f4029a;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f4025b.f4022b.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f4029a;
        return drawable != null ? drawable.isStateful() : this.f4025b.f4021a.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f4029a;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f4029a;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f4025b.f4021a.setBounds(rect);
        }
    }

    @Override // t0.AbstractC0500g, android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        Drawable drawable = this.f4029a;
        return drawable != null ? drawable.setLevel(i) : this.f4025b.f4021a.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f4029a;
        return drawable != null ? drawable.setState(iArr) : this.f4025b.f4021a.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Drawable drawable = this.f4029a;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else {
            this.f4025b.f4021a.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z2) {
        Drawable drawable = this.f4029a;
        if (drawable != null) {
            drawable.setAutoMirrored(z2);
        } else {
            this.f4025b.f4021a.setAutoMirrored(z2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f4029a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f4025b.f4021a.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        Drawable drawable = this.f4029a;
        if (drawable != null) {
            Z0.i.j0(drawable, i);
        } else {
            this.f4025b.f4021a.setTint(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f4029a;
        if (drawable != null) {
            E.a.h(drawable, colorStateList);
        } else {
            this.f4025b.f4021a.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f4029a;
        if (drawable != null) {
            E.a.i(drawable, mode);
        } else {
            this.f4025b.f4021a.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z2, boolean z3) {
        Drawable drawable = this.f4029a;
        if (drawable != null) {
            return drawable.setVisible(z2, z3);
        }
        this.f4025b.f4021a.setVisible(z2, z3);
        return super.setVisible(z2, z3);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable drawable = this.f4029a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
            return;
        }
        C0497d c0497d = this.f4025b;
        if (c0497d.f4022b.isStarted()) {
            return;
        }
        c0497d.f4022b.start();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        Drawable drawable = this.f4029a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f4025b.f4022b.end();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}
