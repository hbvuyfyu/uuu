package T0;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import w0.AbstractC0539a;

/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Z0.i f892a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Z0.i f893b = new i();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Z0.i f894c = new i();
    public Z0.i d = new i();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f895e = new a(0.0f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f896f = new a(0.0f);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f897g = new a(0.0f);
    public c h = new a(0.0f);
    public e i = new e(0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public e f898j = new e(0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public e f899k = new e(0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public e f900l = new e(0);

    public static j a(Context context, int i, int i2, a aVar) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
        if (i2 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i2);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(AbstractC0539a.f4362z);
        try {
            int i3 = typedArrayObtainStyledAttributes.getInt(0, 0);
            int i4 = typedArrayObtainStyledAttributes.getInt(3, i3);
            int i5 = typedArrayObtainStyledAttributes.getInt(4, i3);
            int i6 = typedArrayObtainStyledAttributes.getInt(2, i3);
            int i7 = typedArrayObtainStyledAttributes.getInt(1, i3);
            c cVarC = c(typedArrayObtainStyledAttributes, 5, aVar);
            c cVarC2 = c(typedArrayObtainStyledAttributes, 8, cVarC);
            c cVarC3 = c(typedArrayObtainStyledAttributes, 9, cVarC);
            c cVarC4 = c(typedArrayObtainStyledAttributes, 7, cVarC);
            c cVarC5 = c(typedArrayObtainStyledAttributes, 6, cVarC);
            j jVar = new j();
            Z0.i iVarQ = Z0.i.q(i4);
            jVar.f883a = iVarQ;
            j.b(iVarQ);
            jVar.f886e = cVarC2;
            Z0.i iVarQ2 = Z0.i.q(i5);
            jVar.f884b = iVarQ2;
            j.b(iVarQ2);
            jVar.f887f = cVarC3;
            Z0.i iVarQ3 = Z0.i.q(i6);
            jVar.f885c = iVarQ3;
            j.b(iVarQ3);
            jVar.f888g = cVarC4;
            Z0.i iVarQ4 = Z0.i.q(i7);
            jVar.d = iVarQ4;
            j.b(iVarQ4);
            jVar.h = cVarC5;
            return jVar;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static j b(Context context, AttributeSet attributeSet, int i, int i2) {
        a aVar = new a(0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0539a.f4354r, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return a(context, resourceId, resourceId2, aVar);
    }

    public static c c(TypedArray typedArray, int i, c cVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        if (typedValuePeekValue != null) {
            int i2 = typedValuePeekValue.type;
            if (i2 == 5) {
                return new a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i2 == 6) {
                return new h(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return cVar;
    }

    public final boolean d(RectF rectF) {
        boolean z2 = this.f900l.getClass().equals(e.class) && this.f898j.getClass().equals(e.class) && this.i.getClass().equals(e.class) && this.f899k.getClass().equals(e.class);
        float fA = this.f895e.a(rectF);
        return z2 && ((this.f896f.a(rectF) > fA ? 1 : (this.f896f.a(rectF) == fA ? 0 : -1)) == 0 && (this.h.a(rectF) > fA ? 1 : (this.h.a(rectF) == fA ? 0 : -1)) == 0 && (this.f897g.a(rectF) > fA ? 1 : (this.f897g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.f893b instanceof i) && (this.f892a instanceof i) && (this.f894c instanceof i) && (this.d instanceof i));
    }

    public final j e() {
        j jVar = new j();
        jVar.f883a = this.f892a;
        jVar.f884b = this.f893b;
        jVar.f885c = this.f894c;
        jVar.d = this.d;
        jVar.f886e = this.f895e;
        jVar.f887f = this.f896f;
        jVar.f888g = this.f897g;
        jVar.h = this.h;
        jVar.i = this.i;
        jVar.f889j = this.f898j;
        jVar.f890k = this.f899k;
        jVar.f891l = this.f900l;
        return jVar;
    }
}
