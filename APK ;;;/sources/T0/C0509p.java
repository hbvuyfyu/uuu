package t0;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import java.io.IOException;
import java.util.ArrayDeque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: t0.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0509p extends AbstractC0500g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final PorterDuff.Mode f4072j = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0507n f4073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PorterDuffColorFilter f4074c;
    public ColorFilter d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4075e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4076f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f4077g;
    public final Matrix h;
    public final Rect i;

    public C0509p() {
        this.f4076f = true;
        this.f4077g = new float[9];
        this.h = new Matrix();
        this.i = new Rect();
        C0507n c0507n = new C0507n();
        c0507n.f4064c = null;
        c0507n.d = f4072j;
        c0507n.f4063b = new C0506m();
        this.f4073b = c0507n;
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f4029a;
        if (drawable == null) {
            return false;
        }
        E.a.b(drawable);
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.f4029a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.i;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.d;
        if (colorFilter == null) {
            colorFilter = this.f4074c;
        }
        Matrix matrix = this.h;
        canvas.getMatrix(matrix);
        float[] fArr = this.f4077g;
        matrix.getValues(fArr);
        float fAbs = Math.abs(fArr[0]);
        float fAbs2 = Math.abs(fArr[4]);
        float fAbs3 = Math.abs(fArr[1]);
        float fAbs4 = Math.abs(fArr[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (rect.width() * fAbs);
        int iMin = Math.min(2048, iWidth);
        int iMin2 = Math.min(2048, (int) (rect.height() * fAbs2));
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && E.b.a(this) == 1) {
            canvas.translate(rect.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        C0507n c0507n = this.f4073b;
        Bitmap bitmap = c0507n.f4066f;
        if (bitmap == null || iMin != bitmap.getWidth() || iMin2 != c0507n.f4066f.getHeight()) {
            c0507n.f4066f = Bitmap.createBitmap(iMin, iMin2, Bitmap.Config.ARGB_8888);
            c0507n.f4069k = true;
        }
        if (this.f4076f) {
            C0507n c0507n2 = this.f4073b;
            if (c0507n2.f4069k || c0507n2.f4067g != c0507n2.f4064c || c0507n2.h != c0507n2.d || c0507n2.f4068j != c0507n2.f4065e || c0507n2.i != c0507n2.f4063b.getRootAlpha()) {
                C0507n c0507n3 = this.f4073b;
                c0507n3.f4066f.eraseColor(0);
                Canvas canvas2 = new Canvas(c0507n3.f4066f);
                C0506m c0506m = c0507n3.f4063b;
                c0506m.a(c0506m.f4055g, C0506m.f4049p, canvas2, iMin, iMin2);
                C0507n c0507n4 = this.f4073b;
                c0507n4.f4067g = c0507n4.f4064c;
                c0507n4.h = c0507n4.d;
                c0507n4.i = c0507n4.f4063b.getRootAlpha();
                c0507n4.f4068j = c0507n4.f4065e;
                c0507n4.f4069k = false;
            }
        } else {
            C0507n c0507n5 = this.f4073b;
            c0507n5.f4066f.eraseColor(0);
            Canvas canvas3 = new Canvas(c0507n5.f4066f);
            C0506m c0506m2 = c0507n5.f4063b;
            c0506m2.a(c0506m2.f4055g, C0506m.f4049p, canvas3, iMin, iMin2);
        }
        C0507n c0507n6 = this.f4073b;
        if (c0507n6.f4063b.getRootAlpha() >= 255 && colorFilter == null) {
            paint = null;
        } else {
            if (c0507n6.f4070l == null) {
                Paint paint2 = new Paint();
                c0507n6.f4070l = paint2;
                paint2.setFilterBitmap(true);
            }
            c0507n6.f4070l.setAlpha(c0507n6.f4063b.getRootAlpha());
            c0507n6.f4070l.setColorFilter(colorFilter);
            paint = c0507n6.f4070l;
        }
        canvas.drawBitmap(c0507n6.f4066f, (Rect) null, rect, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f4029a;
        return drawable != null ? drawable.getAlpha() : this.f4073b.f4063b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f4029a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return this.f4073b.getChangingConfigurations() | super.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f4029a;
        return drawable != null ? E.a.c(drawable) : this.d;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f4029a != null) {
            return new C0508o(this.f4029a.getConstantState());
        }
        this.f4073b.f4062a = getChangingConfigurations();
        return this.f4073b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f4029a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f4073b.f4063b.i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f4029a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f4073b.f4063b.h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f4029a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f4029a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.f4029a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f4029a;
        return drawable != null ? drawable.isAutoMirrored() : this.f4073b.f4065e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f4029a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        C0507n c0507n = this.f4073b;
        if (c0507n == null) {
            return false;
        }
        C0506m c0506m = c0507n.f4063b;
        if (c0506m.f4060n == null) {
            c0506m.f4060n = Boolean.valueOf(c0506m.f4055g.a());
        }
        if (c0506m.f4060n.booleanValue()) {
            return true;
        }
        ColorStateList colorStateList = this.f4073b.f4064c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f4029a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f4075e && super.mutate() == this) {
            C0507n c0507n = this.f4073b;
            C0507n c0507n2 = new C0507n();
            c0507n2.f4064c = null;
            c0507n2.d = f4072j;
            if (c0507n != null) {
                c0507n2.f4062a = c0507n.f4062a;
                C0506m c0506m = new C0506m(c0507n.f4063b);
                c0507n2.f4063b = c0506m;
                if (c0507n.f4063b.f4053e != null) {
                    c0506m.f4053e = new Paint(c0507n.f4063b.f4053e);
                }
                if (c0507n.f4063b.d != null) {
                    c0507n2.f4063b.d = new Paint(c0507n.f4063b.d);
                }
                c0507n2.f4064c = c0507n.f4064c;
                c0507n2.d = c0507n.d;
                c0507n2.f4065e = c0507n.f4065e;
            }
            this.f4073b = c0507n2;
            this.f4075e = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f4029a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z2;
        PorterDuff.Mode mode;
        Drawable drawable = this.f4029a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        C0507n c0507n = this.f4073b;
        ColorStateList colorStateList = c0507n.f4064c;
        if (colorStateList == null || (mode = c0507n.d) == null) {
            z2 = false;
        } else {
            this.f4074c = a(colorStateList, mode);
            invalidateSelf();
            z2 = true;
        }
        C0506m c0506m = c0507n.f4063b;
        if (c0506m.f4060n == null) {
            c0506m.f4060n = Boolean.valueOf(c0506m.f4055g.a());
        }
        if (c0506m.f4060n.booleanValue()) {
            boolean zB = c0507n.f4063b.f4055g.b(iArr);
            c0507n.f4069k |= zB;
            if (zB) {
                invalidateSelf();
                return true;
            }
        }
        return z2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j2) {
        Drawable drawable = this.f4029a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j2);
        } else {
            super.scheduleSelf(runnable, j2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Drawable drawable = this.f4029a;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.f4073b.f4063b.getRootAlpha() != i) {
            this.f4073b.f4063b.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z2) {
        Drawable drawable = this.f4029a;
        if (drawable != null) {
            drawable.setAutoMirrored(z2);
        } else {
            this.f4073b.f4065e = z2;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f4029a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.d = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        Drawable drawable = this.f4029a;
        if (drawable != null) {
            Z0.i.j0(drawable, i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f4029a;
        if (drawable != null) {
            E.a.h(drawable, colorStateList);
            return;
        }
        C0507n c0507n = this.f4073b;
        if (c0507n.f4064c != colorStateList) {
            c0507n.f4064c = colorStateList;
            this.f4074c = a(colorStateList, c0507n.d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f4029a;
        if (drawable != null) {
            E.a.i(drawable, mode);
            return;
        }
        C0507n c0507n = this.f4073b;
        if (c0507n.d != mode) {
            c0507n.d = mode;
            this.f4074c = a(c0507n.f4064c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z2, boolean z3) {
        Drawable drawable = this.f4029a;
        return drawable != null ? drawable.setVisible(z2, z3) : super.setVisible(z2, z3);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f4029a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        C0506m c0506m;
        int i;
        boolean z2;
        char c2;
        int i2;
        Paint.Cap cap;
        Paint.Join join;
        Drawable drawable = this.f4029a;
        if (drawable != null) {
            E.a.d(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        C0507n c0507n = this.f4073b;
        c0507n.f4063b = new C0506m();
        TypedArray typedArrayF = C.b.f(resources, theme, attributeSet, AbstractC0494a.f4014a);
        C0507n c0507n2 = this.f4073b;
        C0506m c0506m2 = c0507n2.f4063b;
        int i3 = !C.b.c(xmlPullParser, "tintMode") ? -1 : typedArrayF.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        if (i3 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i3 != 5) {
            if (i3 != 9) {
                switch (i3) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        c0507n2.d = mode;
        int i4 = 1;
        ColorStateList colorStateListA = null;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "tint") != null) {
            TypedValue typedValue = new TypedValue();
            typedArrayF.getValue(1, typedValue);
            int i5 = typedValue.type;
            if (i5 == 2) {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            }
            if (i5 >= 28 && i5 <= 31) {
                colorStateListA = ColorStateList.valueOf(typedValue.data);
            } else {
                Resources resources2 = typedArrayF.getResources();
                int resourceId = typedArrayF.getResourceId(1, 0);
                ThreadLocal threadLocal = C.c.f228a;
                try {
                    colorStateListA = C.c.a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception e2) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e2);
                }
            }
        }
        ColorStateList colorStateList = colorStateListA;
        if (colorStateList != null) {
            c0507n2.f4064c = colorStateList;
        }
        boolean z3 = c0507n2.f4065e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z3 = typedArrayF.getBoolean(5, z3);
        }
        c0507n2.f4065e = z3;
        float f2 = c0506m2.f4056j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f2 = typedArrayF.getFloat(7, f2);
        }
        c0506m2.f4056j = f2;
        float f3 = c0506m2.f4057k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f3 = typedArrayF.getFloat(8, f3);
        }
        c0506m2.f4057k = f3;
        boolean z4 = false;
        if (c0506m2.f4056j <= 0.0f) {
            throw new XmlPullParserException(typedArrayF.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f3 > 0.0f) {
            c0506m2.h = typedArrayF.getDimension(3, c0506m2.h);
            float dimension = typedArrayF.getDimension(2, c0506m2.i);
            c0506m2.i = dimension;
            if (c0506m2.h <= 0.0f) {
                throw new XmlPullParserException(typedArrayF.getPositionDescription() + "<vector> tag requires width > 0");
            }
            if (dimension > 0.0f) {
                float alpha = c0506m2.getAlpha();
                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
                    alpha = typedArrayF.getFloat(4, alpha);
                }
                c0506m2.setAlpha(alpha);
                String string = typedArrayF.getString(0);
                if (string != null) {
                    c0506m2.f4059m = string;
                    c0506m2.f4061o.put(string, c0506m2);
                }
                typedArrayF.recycle();
                c0507n.f4062a = getChangingConfigurations();
                c0507n.f4069k = true;
                C0507n c0507n3 = this.f4073b;
                C0506m c0506m3 = c0507n3.f4063b;
                ArrayDeque arrayDeque = new ArrayDeque();
                arrayDeque.push(c0506m3.f4055g);
                int eventType = xmlPullParser.getEventType();
                int depth = xmlPullParser.getDepth() + 1;
                boolean z5 = true;
                while (eventType != i4 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
                    if (eventType == 2) {
                        String name = xmlPullParser.getName();
                        C0503j c0503j = (C0503j) arrayDeque.peek();
                        boolean zEquals = "path".equals(name);
                        i = depth;
                        o.f fVar = c0506m3.f4061o;
                        if (zEquals) {
                            C0502i c0502i = new C0502i();
                            c0502i.f4030e = 0.0f;
                            c0502i.f4032g = 1.0f;
                            c0502i.h = 1.0f;
                            c0506m = c0506m3;
                            c0502i.i = 0.0f;
                            c0502i.f4033j = 1.0f;
                            c0502i.f4034k = 0.0f;
                            Paint.Cap cap2 = Paint.Cap.BUTT;
                            c0502i.f4035l = cap2;
                            Paint.Join join2 = Paint.Join.MITER;
                            c0502i.f4036m = join2;
                            c0502i.f4037n = 4.0f;
                            TypedArray typedArrayF2 = C.b.f(resources, theme, attributeSet, AbstractC0494a.f4016c);
                            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                String string2 = typedArrayF2.getString(0);
                                if (string2 != null) {
                                    c0502i.f4047b = string2;
                                }
                                String string3 = typedArrayF2.getString(2);
                                if (string3 != null) {
                                    c0502i.f4046a = Z0.i.r(string3);
                                }
                                c0502i.f4031f = C.b.b(typedArrayF2, xmlPullParser, theme, "fillColor", 1);
                                float f4 = c0502i.h;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                                    f4 = typedArrayF2.getFloat(12, f4);
                                }
                                c0502i.h = f4;
                                int i6 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? typedArrayF2.getInt(8, -1) : -1;
                                Paint.Cap cap3 = c0502i.f4035l;
                                if (i6 == 0) {
                                    cap = cap2;
                                } else if (i6 != 1) {
                                    cap = i6 != 2 ? cap3 : Paint.Cap.SQUARE;
                                } else {
                                    cap = Paint.Cap.ROUND;
                                }
                                c0502i.f4035l = cap;
                                int i7 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? typedArrayF2.getInt(9, -1) : -1;
                                Paint.Join join3 = c0502i.f4036m;
                                if (i7 == 0) {
                                    join = join2;
                                } else if (i7 != 1) {
                                    join = i7 != 2 ? join3 : Paint.Join.BEVEL;
                                } else {
                                    join = Paint.Join.ROUND;
                                }
                                c0502i.f4036m = join;
                                float f5 = c0502i.f4037n;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                                    f5 = typedArrayF2.getFloat(10, f5);
                                }
                                c0502i.f4037n = f5;
                                c0502i.d = C.b.b(typedArrayF2, xmlPullParser, theme, "strokeColor", 3);
                                float f6 = c0502i.f4032g;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                                    f6 = typedArrayF2.getFloat(11, f6);
                                }
                                c0502i.f4032g = f6;
                                float f7 = c0502i.f4030e;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                                    f7 = typedArrayF2.getFloat(4, f7);
                                }
                                c0502i.f4030e = f7;
                                float f8 = c0502i.f4033j;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                                    f8 = typedArrayF2.getFloat(6, f8);
                                }
                                c0502i.f4033j = f8;
                                float f9 = c0502i.f4034k;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                                    f9 = typedArrayF2.getFloat(7, f9);
                                }
                                c0502i.f4034k = f9;
                                float f10 = c0502i.i;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                                    f10 = typedArrayF2.getFloat(5, f10);
                                }
                                c0502i.i = f10;
                                int i8 = c0502i.f4048c;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                                    i8 = typedArrayF2.getInt(13, i8);
                                }
                                c0502i.f4048c = i8;
                            }
                            typedArrayF2.recycle();
                            c0503j.f4039b.add(c0502i);
                            if (c0502i.getPathName() != null) {
                                fVar.put(c0502i.getPathName(), c0502i);
                            }
                            c0507n3.f4062a = c0507n3.f4062a;
                            z5 = false;
                            c2 = '\b';
                            z2 = false;
                        } else {
                            c0506m = c0506m3;
                            c2 = '\b';
                            z2 = false;
                            if ("clip-path".equals(name)) {
                                C0501h c0501h = new C0501h();
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                    TypedArray typedArrayF3 = C.b.f(resources, theme, attributeSet, AbstractC0494a.d);
                                    String string4 = typedArrayF3.getString(0);
                                    if (string4 != null) {
                                        c0501h.f4047b = string4;
                                    }
                                    String string5 = typedArrayF3.getString(1);
                                    if (string5 != null) {
                                        c0501h.f4046a = Z0.i.r(string5);
                                    }
                                    c0501h.f4048c = !C.b.c(xmlPullParser, "fillType") ? 0 : typedArrayF3.getInt(2, 0);
                                    typedArrayF3.recycle();
                                }
                                c0503j.f4039b.add(c0501h);
                                if (c0501h.getPathName() != null) {
                                    fVar.put(c0501h.getPathName(), c0501h);
                                }
                                c0507n3.f4062a = c0507n3.f4062a;
                            } else if ("group".equals(name)) {
                                C0503j c0503j2 = new C0503j();
                                TypedArray typedArrayF4 = C.b.f(resources, theme, attributeSet, AbstractC0494a.f4015b);
                                float f11 = c0503j2.f4040c;
                                if (C.b.c(xmlPullParser, "rotation")) {
                                    f11 = typedArrayF4.getFloat(5, f11);
                                }
                                c0503j2.f4040c = f11;
                                c0503j2.d = typedArrayF4.getFloat(1, c0503j2.d);
                                c0503j2.f4041e = typedArrayF4.getFloat(2, c0503j2.f4041e);
                                float f12 = c0503j2.f4042f;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                                    f12 = typedArrayF4.getFloat(3, f12);
                                }
                                c0503j2.f4042f = f12;
                                float f13 = c0503j2.f4043g;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                                    f13 = typedArrayF4.getFloat(4, f13);
                                }
                                c0503j2.f4043g = f13;
                                float f14 = c0503j2.h;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                                    f14 = typedArrayF4.getFloat(6, f14);
                                }
                                c0503j2.h = f14;
                                float f15 = c0503j2.i;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                                    f15 = typedArrayF4.getFloat(7, f15);
                                }
                                c0503j2.i = f15;
                                String string6 = typedArrayF4.getString(0);
                                if (string6 != null) {
                                    c0503j2.f4045k = string6;
                                }
                                c0503j2.c();
                                typedArrayF4.recycle();
                                c0503j.f4039b.add(c0503j2);
                                arrayDeque.push(c0503j2);
                                if (c0503j2.getGroupName() != null) {
                                    fVar.put(c0503j2.getGroupName(), c0503j2);
                                }
                                c0507n3.f4062a = c0507n3.f4062a;
                            }
                        }
                        i2 = 1;
                    } else {
                        c0506m = c0506m3;
                        i = depth;
                        z2 = z4;
                        c2 = '\b';
                        i2 = 1;
                        if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                            arrayDeque.pop();
                        }
                    }
                    eventType = xmlPullParser.next();
                    i4 = i2;
                    z4 = z2;
                    c0506m3 = c0506m;
                    depth = i;
                }
                if (!z5) {
                    this.f4074c = a(c0507n.f4064c, c0507n.d);
                    return;
                }
                throw new XmlPullParserException("no path defined");
            }
            throw new XmlPullParserException(typedArrayF.getPositionDescription() + "<vector> tag requires height > 0");
        }
        throw new XmlPullParserException(typedArrayF.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
    }

    public C0509p(C0507n c0507n) {
        this.f4076f = true;
        this.f4077g = new float[9];
        this.h = new Matrix();
        this.i = new Rect();
        this.f4073b = c0507n;
        this.f4074c = a(c0507n.f4064c, c0507n.d);
    }
}
