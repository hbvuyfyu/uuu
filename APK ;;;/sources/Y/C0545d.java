package y;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;
import x.AbstractC0540a;

/* JADX INFO: renamed from: y.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0545d extends ViewGroup.MarginLayoutParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC0542a f4394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4396c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4397e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4398f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4399g;
    public int h;
    public int i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4400j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f4401k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f4402l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f4403m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4404n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Rect f4405o;

    public C0545d() {
        super(-2, -2);
        this.f4395b = false;
        this.f4396c = 0;
        this.d = 0;
        this.f4397e = -1;
        this.f4398f = -1;
        this.f4399g = 0;
        this.h = 0;
        this.f4405o = new Rect();
    }

    public final boolean a(int i) {
        if (i == 0) {
            return this.f4403m;
        }
        if (i != 1) {
            return false;
        }
        return this.f4404n;
    }

    public C0545d(Context context, AttributeSet attributeSet) {
        AbstractC0542a abstractC0542a;
        super(context, attributeSet);
        this.f4395b = false;
        this.f4396c = 0;
        this.d = 0;
        this.f4397e = -1;
        this.f4398f = -1;
        this.f4399g = 0;
        this.h = 0;
        this.f4405o = new Rect();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0540a.f4378b);
        this.f4396c = typedArrayObtainStyledAttributes.getInteger(0, 0);
        this.f4398f = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        this.d = typedArrayObtainStyledAttributes.getInteger(2, 0);
        this.f4397e = typedArrayObtainStyledAttributes.getInteger(6, -1);
        this.f4399g = typedArrayObtainStyledAttributes.getInt(5, 0);
        this.h = typedArrayObtainStyledAttributes.getInt(4, 0);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(3);
        this.f4395b = zHasValue;
        if (zHasValue) {
            String string = typedArrayObtainStyledAttributes.getString(3);
            String str = CoordinatorLayout.f1665t;
            if (TextUtils.isEmpty(string)) {
                abstractC0542a = null;
            } else {
                if (string.startsWith(".")) {
                    string = context.getPackageName() + string;
                } else if (string.indexOf(46) < 0) {
                    String str2 = CoordinatorLayout.f1665t;
                    if (!TextUtils.isEmpty(str2)) {
                        string = str2 + '.' + string;
                    }
                }
                try {
                    ThreadLocal threadLocal = CoordinatorLayout.f1667v;
                    Map map = (Map) threadLocal.get();
                    if (map == null) {
                        map = new HashMap();
                        threadLocal.set(map);
                    }
                    Constructor<?> constructor = (Constructor) map.get(string);
                    if (constructor == null) {
                        constructor = Class.forName(string, false, context.getClassLoader()).getConstructor(CoordinatorLayout.f1666u);
                        constructor.setAccessible(true);
                        map.put(string, constructor);
                    }
                    abstractC0542a = (AbstractC0542a) constructor.newInstance(context, attributeSet);
                } catch (Exception e2) {
                    throw new RuntimeException("Could not inflate Behavior subclass " + string, e2);
                }
            }
            this.f4394a = abstractC0542a;
        }
        typedArrayObtainStyledAttributes.recycle();
        AbstractC0542a abstractC0542a2 = this.f4394a;
        if (abstractC0542a2 != null) {
            abstractC0542a2.c(this);
        }
    }

    public C0545d(C0545d c0545d) {
        super((ViewGroup.MarginLayoutParams) c0545d);
        this.f4395b = false;
        this.f4396c = 0;
        this.d = 0;
        this.f4397e = -1;
        this.f4398f = -1;
        this.f4399g = 0;
        this.h = 0;
        this.f4405o = new Rect();
    }

    public C0545d(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f4395b = false;
        this.f4396c = 0;
        this.d = 0;
        this.f4397e = -1;
        this.f4398f = -1;
        this.f4399g = 0;
        this.h = 0;
        this.f4405o = new Rect();
    }

    public C0545d(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f4395b = false;
        this.f4396c = 0;
        this.d = 0;
        this.f4397e = -1;
        this.f4398f = -1;
        this.f4399g = 0;
        this.h = 0;
        this.f4405o = new Rect();
    }
}
