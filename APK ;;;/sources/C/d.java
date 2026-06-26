package C;

import L.C0182l;
import L.M;
import L.S;
import U.t;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import f.AbstractC0283a;
import java.util.WeakHashMap;
import l.AbstractC0408k0;
import l.C0373R0;
import l.C0429v;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f231c;

    public d(ImageView imageView) {
        this.f229a = 0;
        this.f230b = imageView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01df, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException(r3.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static C.d b(android.content.res.Resources r29, int r30, android.content.res.Resources.Theme r31) {
        /*
            Method dump skipped, instruction units count: 675
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: C.d.b(android.content.res.Resources, int, android.content.res.Resources$Theme):C.d");
    }

    public void a() {
        C0373R0 c0373r0;
        ImageView imageView = (ImageView) this.f230b;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            AbstractC0408k0.a(drawable);
        }
        if (drawable == null || (c0373r0 = (C0373R0) this.f231c) == null) {
            return;
        }
        C0429v.e(drawable, c0373r0, imageView.getDrawableState());
    }

    public boolean c() {
        ColorStateList colorStateList;
        return ((Shader) this.f230b) == null && (colorStateList = (ColorStateList) this.f231c) != null && colorStateList.isStateful();
    }

    public void d(AttributeSet attributeSet, int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.f230b;
        Context context = imageView.getContext();
        int[] iArr = AbstractC0283a.f2429f;
        C0182l c0182lS = C0182l.s(context, attributeSet, iArr, i);
        Context context2 = imageView.getContext();
        WeakHashMap weakHashMap = S.f493a;
        M.d(imageView, context2, iArr, attributeSet, (TypedArray) c0182lS.f544c, i, 0);
        try {
            Drawable drawable = imageView.getDrawable();
            TypedArray typedArray = (TypedArray) c0182lS.f544c;
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = t.u(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                AbstractC0408k0.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                R.f.c(imageView, c0182lS.g(2));
            }
            if (typedArray.hasValue(3)) {
                R.f.d(imageView, AbstractC0408k0.b(typedArray.getInt(3, -1), null));
            }
            c0182lS.u();
        } catch (Throwable th) {
            c0182lS.u();
            throw th;
        }
    }

    public d(Shader shader, ColorStateList colorStateList, int i) {
        this.f230b = shader;
        this.f231c = colorStateList;
        this.f229a = i;
    }
}
