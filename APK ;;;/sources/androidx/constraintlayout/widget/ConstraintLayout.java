package androidx.constraintlayout.widget;

import C.j;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.support.v4.internal.view.SupportMenu;
import android.support.v4.view.InputDeviceCompat;
import android.support.v7.widget.ActivityChooserView;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import r.C0483c;
import t.C0492d;
import t.C0493e;
import t.h;
import w.AbstractC0531c;
import w.AbstractC0532d;
import w.C0533e;
import w.C0534f;
import w.n;
import w.o;
import w.p;
import w.r;
import w.s;

/* JADX INFO: loaded from: classes2.dex */
public class ConstraintLayout extends ViewGroup {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static s f1652p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray f1653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f1654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0493e f1655c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1656e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1657f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1658g;
    public boolean h;
    public int i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public n f1659j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public j f1660k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1661l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public HashMap f1662m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final SparseArray f1663n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0534f f1664o;

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1653a = new SparseArray();
        this.f1654b = new ArrayList(4);
        this.f1655c = new C0493e();
        this.d = 0;
        this.f1656e = 0;
        this.f1657f = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        this.f1658g = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        this.h = true;
        this.i = InputDeviceCompat.SOURCE_KEYBOARD;
        this.f1659j = null;
        this.f1660k = null;
        this.f1661l = -1;
        this.f1662m = new HashMap();
        this.f1663n = new SparseArray();
        this.f1664o = new C0534f(this, this);
        i(attributeSet, 0);
    }

    public static C0533e g() {
        C0533e c0533e = new C0533e(-2, -2);
        c0533e.f4175a = -1;
        c0533e.f4177b = -1;
        c0533e.f4178c = -1.0f;
        c0533e.d = true;
        c0533e.f4181e = -1;
        c0533e.f4183f = -1;
        c0533e.f4185g = -1;
        c0533e.h = -1;
        c0533e.i = -1;
        c0533e.f4189j = -1;
        c0533e.f4191k = -1;
        c0533e.f4193l = -1;
        c0533e.f4195m = -1;
        c0533e.f4197n = -1;
        c0533e.f4199o = -1;
        c0533e.f4201p = -1;
        c0533e.f4203q = 0;
        c0533e.f4204r = 0.0f;
        c0533e.f4205s = -1;
        c0533e.f4206t = -1;
        c0533e.f4207u = -1;
        c0533e.f4208v = -1;
        c0533e.f4209w = Integer.MIN_VALUE;
        c0533e.f4210x = Integer.MIN_VALUE;
        c0533e.f4211y = Integer.MIN_VALUE;
        c0533e.f4212z = Integer.MIN_VALUE;
        c0533e.f4150A = Integer.MIN_VALUE;
        c0533e.f4151B = Integer.MIN_VALUE;
        c0533e.f4152C = Integer.MIN_VALUE;
        c0533e.f4153D = 0;
        c0533e.f4154E = 0.5f;
        c0533e.f4155F = 0.5f;
        c0533e.G = null;
        c0533e.f4156H = -1.0f;
        c0533e.f4157I = -1.0f;
        c0533e.f4158J = 0;
        c0533e.f4159K = 0;
        c0533e.f4160L = 0;
        c0533e.f4161M = 0;
        c0533e.f4162N = 0;
        c0533e.f4163O = 0;
        c0533e.f4164P = 0;
        c0533e.f4165Q = 0;
        c0533e.f4166R = 1.0f;
        c0533e.f4167S = 1.0f;
        c0533e.f4168T = -1;
        c0533e.f4169U = -1;
        c0533e.f4170V = -1;
        c0533e.f4171W = false;
        c0533e.f4172X = false;
        c0533e.f4173Y = null;
        c0533e.f4174Z = 0;
        c0533e.f4176a0 = true;
        c0533e.b0 = true;
        c0533e.f4179c0 = false;
        c0533e.f4180d0 = false;
        c0533e.f4182e0 = false;
        c0533e.f4184f0 = -1;
        c0533e.f4186g0 = -1;
        c0533e.f4187h0 = -1;
        c0533e.f4188i0 = -1;
        c0533e.f4190j0 = Integer.MIN_VALUE;
        c0533e.f4192k0 = Integer.MIN_VALUE;
        c0533e.f4194l0 = 0.5f;
        c0533e.f4202p0 = new C0492d();
        return c0533e;
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int iMax2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static s getSharedValues() {
        if (f1652p == null) {
            s sVar = new s();
            new SparseIntArray();
            new HashMap();
            f1652p = sVar;
        }
        return f1652p;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0533e;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList arrayList = this.f1654b;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i = 0; i < size; i++) {
                ((AbstractC0531c) arrayList.get(i)).getClass();
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i3 = Integer.parseInt(strArrSplit[0]);
                        int i4 = Integer.parseInt(strArrSplit[1]);
                        int i5 = Integer.parseInt(strArrSplit[2]);
                        int i6 = (int) ((i3 / 1080.0f) * width);
                        int i7 = (int) ((i4 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(SupportMenu.CATEGORY_MASK);
                        float f2 = i6;
                        float f3 = i7;
                        float f4 = i6 + ((int) ((i5 / 1080.0f) * width));
                        canvas.drawLine(f2, f3, f4, f3, paint);
                        float f5 = i7 + ((int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height));
                        canvas.drawLine(f4, f3, f4, f5, paint);
                        canvas.drawLine(f4, f5, f2, f5, paint);
                        canvas.drawLine(f2, f5, f2, f3, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f2, f3, f4, f5, paint);
                        canvas.drawLine(f2, f5, f4, f3, paint);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final void forceLayout() {
        this.h = true;
        super.forceLayout();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return g();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        C0533e c0533e = new C0533e(context, attributeSet);
        c0533e.f4175a = -1;
        c0533e.f4177b = -1;
        c0533e.f4178c = -1.0f;
        c0533e.d = true;
        c0533e.f4181e = -1;
        c0533e.f4183f = -1;
        c0533e.f4185g = -1;
        c0533e.h = -1;
        c0533e.i = -1;
        c0533e.f4189j = -1;
        c0533e.f4191k = -1;
        c0533e.f4193l = -1;
        c0533e.f4195m = -1;
        c0533e.f4197n = -1;
        c0533e.f4199o = -1;
        c0533e.f4201p = -1;
        c0533e.f4203q = 0;
        c0533e.f4204r = 0.0f;
        c0533e.f4205s = -1;
        c0533e.f4206t = -1;
        c0533e.f4207u = -1;
        c0533e.f4208v = -1;
        c0533e.f4209w = Integer.MIN_VALUE;
        c0533e.f4210x = Integer.MIN_VALUE;
        c0533e.f4211y = Integer.MIN_VALUE;
        c0533e.f4212z = Integer.MIN_VALUE;
        c0533e.f4150A = Integer.MIN_VALUE;
        c0533e.f4151B = Integer.MIN_VALUE;
        c0533e.f4152C = Integer.MIN_VALUE;
        c0533e.f4153D = 0;
        c0533e.f4154E = 0.5f;
        c0533e.f4155F = 0.5f;
        c0533e.G = null;
        c0533e.f4156H = -1.0f;
        c0533e.f4157I = -1.0f;
        c0533e.f4158J = 0;
        c0533e.f4159K = 0;
        c0533e.f4160L = 0;
        c0533e.f4161M = 0;
        c0533e.f4162N = 0;
        c0533e.f4163O = 0;
        c0533e.f4164P = 0;
        c0533e.f4165Q = 0;
        c0533e.f4166R = 1.0f;
        c0533e.f4167S = 1.0f;
        c0533e.f4168T = -1;
        c0533e.f4169U = -1;
        c0533e.f4170V = -1;
        c0533e.f4171W = false;
        c0533e.f4172X = false;
        c0533e.f4173Y = null;
        c0533e.f4174Z = 0;
        c0533e.f4176a0 = true;
        c0533e.b0 = true;
        c0533e.f4179c0 = false;
        c0533e.f4180d0 = false;
        c0533e.f4182e0 = false;
        c0533e.f4184f0 = -1;
        c0533e.f4186g0 = -1;
        c0533e.f4187h0 = -1;
        c0533e.f4188i0 = -1;
        c0533e.f4190j0 = Integer.MIN_VALUE;
        c0533e.f4192k0 = Integer.MIN_VALUE;
        c0533e.f4194l0 = 0.5f;
        c0533e.f4202p0 = new C0492d();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r.f4328b);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            int i2 = AbstractC0532d.f4149a.get(index);
            switch (i2) {
                case 1:
                    c0533e.f4170V = typedArrayObtainStyledAttributes.getInt(index, c0533e.f4170V);
                    break;
                case 2:
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, c0533e.f4201p);
                    c0533e.f4201p = resourceId;
                    if (resourceId == -1) {
                        c0533e.f4201p = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 3:
                    c0533e.f4203q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0533e.f4203q);
                    break;
                case 4:
                    float f2 = typedArrayObtainStyledAttributes.getFloat(index, c0533e.f4204r) % 360.0f;
                    c0533e.f4204r = f2;
                    if (f2 < 0.0f) {
                        c0533e.f4204r = (360.0f - f2) % 360.0f;
                    }
                    break;
                case 5:
                    c0533e.f4175a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0533e.f4175a);
                    break;
                case 6:
                    c0533e.f4177b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0533e.f4177b);
                    break;
                case 7:
                    c0533e.f4178c = typedArrayObtainStyledAttributes.getFloat(index, c0533e.f4178c);
                    break;
                case 8:
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, c0533e.f4181e);
                    c0533e.f4181e = resourceId2;
                    if (resourceId2 == -1) {
                        c0533e.f4181e = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 9:
                    int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, c0533e.f4183f);
                    c0533e.f4183f = resourceId3;
                    if (resourceId3 == -1) {
                        c0533e.f4183f = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 10:
                    int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, c0533e.f4185g);
                    c0533e.f4185g = resourceId4;
                    if (resourceId4 == -1) {
                        c0533e.f4185g = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 11:
                    int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, c0533e.h);
                    c0533e.h = resourceId5;
                    if (resourceId5 == -1) {
                        c0533e.h = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 12:
                    int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, c0533e.i);
                    c0533e.i = resourceId6;
                    if (resourceId6 == -1) {
                        c0533e.i = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 13:
                    int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, c0533e.f4189j);
                    c0533e.f4189j = resourceId7;
                    if (resourceId7 == -1) {
                        c0533e.f4189j = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 14:
                    int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, c0533e.f4191k);
                    c0533e.f4191k = resourceId8;
                    if (resourceId8 == -1) {
                        c0533e.f4191k = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 15:
                    int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, c0533e.f4193l);
                    c0533e.f4193l = resourceId9;
                    if (resourceId9 == -1) {
                        c0533e.f4193l = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 16:
                    int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, c0533e.f4195m);
                    c0533e.f4195m = resourceId10;
                    if (resourceId10 == -1) {
                        c0533e.f4195m = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 17:
                    int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, c0533e.f4205s);
                    c0533e.f4205s = resourceId11;
                    if (resourceId11 == -1) {
                        c0533e.f4205s = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 18:
                    int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, c0533e.f4206t);
                    c0533e.f4206t = resourceId12;
                    if (resourceId12 == -1) {
                        c0533e.f4206t = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 19:
                    int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, c0533e.f4207u);
                    c0533e.f4207u = resourceId13;
                    if (resourceId13 == -1) {
                        c0533e.f4207u = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 20:
                    int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, c0533e.f4208v);
                    c0533e.f4208v = resourceId14;
                    if (resourceId14 == -1) {
                        c0533e.f4208v = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 21:
                    c0533e.f4209w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0533e.f4209w);
                    break;
                case 22:
                    c0533e.f4210x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0533e.f4210x);
                    break;
                case 23:
                    c0533e.f4211y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0533e.f4211y);
                    break;
                case 24:
                    c0533e.f4212z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0533e.f4212z);
                    break;
                case 25:
                    c0533e.f4150A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0533e.f4150A);
                    break;
                case 26:
                    c0533e.f4151B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0533e.f4151B);
                    break;
                case 27:
                    c0533e.f4171W = typedArrayObtainStyledAttributes.getBoolean(index, c0533e.f4171W);
                    break;
                case 28:
                    c0533e.f4172X = typedArrayObtainStyledAttributes.getBoolean(index, c0533e.f4172X);
                    break;
                case 29:
                    c0533e.f4154E = typedArrayObtainStyledAttributes.getFloat(index, c0533e.f4154E);
                    break;
                case 30:
                    c0533e.f4155F = typedArrayObtainStyledAttributes.getFloat(index, c0533e.f4155F);
                    break;
                case 31:
                    int i3 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    c0533e.f4160L = i3;
                    if (i3 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                    }
                    break;
                case 32:
                    int i4 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    c0533e.f4161M = i4;
                    if (i4 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                    }
                    break;
                case 33:
                    try {
                        c0533e.f4162N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0533e.f4162N);
                    } catch (Exception unused) {
                        if (typedArrayObtainStyledAttributes.getInt(index, c0533e.f4162N) == -2) {
                            c0533e.f4162N = -2;
                        }
                    }
                    break;
                case 34:
                    try {
                        c0533e.f4164P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0533e.f4164P);
                    } catch (Exception unused2) {
                        if (typedArrayObtainStyledAttributes.getInt(index, c0533e.f4164P) == -2) {
                            c0533e.f4164P = -2;
                        }
                    }
                    break;
                case 35:
                    c0533e.f4166R = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, c0533e.f4166R));
                    c0533e.f4160L = 2;
                    break;
                case 36:
                    try {
                        c0533e.f4163O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0533e.f4163O);
                    } catch (Exception unused3) {
                        if (typedArrayObtainStyledAttributes.getInt(index, c0533e.f4163O) == -2) {
                            c0533e.f4163O = -2;
                        }
                    }
                    break;
                case 37:
                    try {
                        c0533e.f4165Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0533e.f4165Q);
                    } catch (Exception unused4) {
                        if (typedArrayObtainStyledAttributes.getInt(index, c0533e.f4165Q) == -2) {
                            c0533e.f4165Q = -2;
                        }
                    }
                    break;
                case 38:
                    c0533e.f4167S = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, c0533e.f4167S));
                    c0533e.f4161M = 2;
                    break;
                default:
                    switch (i2) {
                        case 44:
                            n.h(c0533e, typedArrayObtainStyledAttributes.getString(index));
                            break;
                        case 45:
                            c0533e.f4156H = typedArrayObtainStyledAttributes.getFloat(index, c0533e.f4156H);
                            break;
                        case 46:
                            c0533e.f4157I = typedArrayObtainStyledAttributes.getFloat(index, c0533e.f4157I);
                            break;
                        case 47:
                            c0533e.f4158J = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 48:
                            c0533e.f4159K = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 49:
                            c0533e.f4168T = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0533e.f4168T);
                            break;
                        case 50:
                            c0533e.f4169U = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0533e.f4169U);
                            break;
                        case 51:
                            c0533e.f4173Y = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 52:
                            int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, c0533e.f4197n);
                            c0533e.f4197n = resourceId15;
                            if (resourceId15 == -1) {
                                c0533e.f4197n = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            break;
                        case 53:
                            int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, c0533e.f4199o);
                            c0533e.f4199o = resourceId16;
                            if (resourceId16 == -1) {
                                c0533e.f4199o = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            break;
                        case 54:
                            c0533e.f4153D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0533e.f4153D);
                            break;
                        case 55:
                            c0533e.f4152C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0533e.f4152C);
                            break;
                        default:
                            switch (i2) {
                                case 64:
                                    n.g(c0533e, typedArrayObtainStyledAttributes, index, 0);
                                    break;
                                case 65:
                                    n.g(c0533e, typedArrayObtainStyledAttributes, index, 1);
                                    break;
                                case 66:
                                    c0533e.f4174Z = typedArrayObtainStyledAttributes.getInt(index, c0533e.f4174Z);
                                    break;
                                case 67:
                                    c0533e.d = typedArrayObtainStyledAttributes.getBoolean(index, c0533e.d);
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        c0533e.a();
        return c0533e;
    }

    public int getMaxHeight() {
        return this.f1658g;
    }

    public int getMaxWidth() {
        return this.f1657f;
    }

    public int getMinHeight() {
        return this.f1656e;
    }

    public int getMinWidth() {
        return this.d;
    }

    public int getOptimizationLevel() {
        return this.f1655c.f3945D0;
    }

    public String getSceneString() {
        int id;
        StringBuilder sb = new StringBuilder();
        C0493e c0493e = this.f1655c;
        if (c0493e.f3918j == null) {
            int id2 = getId();
            if (id2 != -1) {
                c0493e.f3918j = getContext().getResources().getResourceEntryName(id2);
            } else {
                c0493e.f3918j = "parent";
            }
        }
        if (c0493e.f3916h0 == null) {
            c0493e.f3916h0 = c0493e.f3918j;
            Log.v("ConstraintLayout", " setDebugName " + c0493e.f3916h0);
        }
        for (C0492d c0492d : c0493e.f3953q0) {
            View view = c0492d.f3913f0;
            if (view != null) {
                if (c0492d.f3918j == null && (id = view.getId()) != -1) {
                    c0492d.f3918j = getContext().getResources().getResourceEntryName(id);
                }
                if (c0492d.f3916h0 == null) {
                    c0492d.f3916h0 = c0492d.f3918j;
                    Log.v("ConstraintLayout", " setDebugName " + c0492d.f3916h0);
                }
            }
        }
        c0493e.n(sb);
        return sb.toString();
    }

    public final C0492d h(View view) {
        if (view == this) {
            return this.f1655c;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof C0533e) {
            return ((C0533e) view.getLayoutParams()).f4202p0;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof C0533e) {
            return ((C0533e) view.getLayoutParams()).f4202p0;
        }
        return null;
    }

    public final void i(AttributeSet attributeSet, int i) {
        C0493e c0493e = this.f1655c;
        c0493e.f3913f0 = this;
        C0534f c0534f = this.f1664o;
        c0493e.f3956u0 = c0534f;
        c0493e.f3954s0.f4091f = c0534f;
        this.f1653a.put(getId(), this);
        this.f1659j = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, r.f4328b, i, 0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                if (index == 16) {
                    this.d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.d);
                } else if (index == 17) {
                    this.f1656e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1656e);
                } else if (index == 14) {
                    this.f1657f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1657f);
                } else if (index == 15) {
                    this.f1658g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1658g);
                } else if (index == 113) {
                    this.i = typedArrayObtainStyledAttributes.getInt(index, this.i);
                } else if (index == 56) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            j(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f1660k = null;
                        }
                    }
                } else if (index == 34) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        n nVar = new n();
                        this.f1659j = nVar;
                        nVar.e(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f1659j = null;
                    }
                    this.f1661l = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        c0493e.f3945D0 = this.i;
        C0483c.f3745q = c0493e.W(512);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j(int r13) {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.j(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0353  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k(t.C0493e r25, int r26, int r27, int r28) {
        /*
            Method dump skipped, instruction units count: 1720
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.k(t.e, int, int, int):void");
    }

    public final void l(C0492d c0492d, C0533e c0533e, SparseArray sparseArray, int i, int i2) {
        View view = (View) this.f1653a.get(i);
        C0492d c0492d2 = (C0492d) sparseArray.get(i);
        if (c0492d2 == null || view == null || !(view.getLayoutParams() instanceof C0533e)) {
            return;
        }
        c0533e.f4179c0 = true;
        if (i2 == 6) {
            C0533e c0533e2 = (C0533e) view.getLayoutParams();
            c0533e2.f4179c0 = true;
            c0533e2.f4202p0.f3883E = true;
        }
        c0492d.i(6).b(c0492d2.i(i2), c0533e.f4153D, c0533e.f4152C, true);
        c0492d.f3883E = true;
        c0492d.i(3).j();
        c0492d.i(5).j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z2, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            C0533e c0533e = (C0533e) childAt.getLayoutParams();
            C0492d c0492d = c0533e.f4202p0;
            if (childAt.getVisibility() != 8 || c0533e.f4180d0 || c0533e.f4182e0 || zIsInEditMode) {
                int iR = c0492d.r();
                int iS = c0492d.s();
                childAt.layout(iR, iS, c0492d.q() + iR, c0492d.k() + iS);
            }
        }
        ArrayList arrayList = this.f1654b;
        int size = arrayList.size();
        if (size > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                ((AbstractC0531c) arrayList.get(i6)).getClass();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0547  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r35, int r36) {
        /*
            Method dump skipped, instruction units count: 1548
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        C0492d c0492dH = h(view);
        if ((view instanceof p) && !(c0492dH instanceof h)) {
            C0533e c0533e = (C0533e) view.getLayoutParams();
            h hVar = new h();
            c0533e.f4202p0 = hVar;
            c0533e.f4180d0 = true;
            hVar.S(c0533e.f4170V);
        }
        if (view instanceof AbstractC0531c) {
            AbstractC0531c abstractC0531c = (AbstractC0531c) view;
            abstractC0531c.i();
            ((C0533e) view.getLayoutParams()).f4182e0 = true;
            ArrayList arrayList = this.f1654b;
            if (!arrayList.contains(abstractC0531c)) {
                arrayList.add(abstractC0531c);
            }
        }
        this.f1653a.put(view.getId(), view);
        this.h = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f1653a.remove(view.getId());
        C0492d c0492dH = h(view);
        this.f1655c.f3953q0.remove(c0492dH);
        c0492dH.C();
        this.f1654b.remove(view);
        this.h = true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.h = true;
        super.requestLayout();
    }

    public void setConstraintSet(n nVar) {
        this.f1659j = nVar;
    }

    @Override // android.view.View
    public void setId(int i) {
        int id = getId();
        SparseArray sparseArray = this.f1653a;
        sparseArray.remove(id);
        super.setId(i);
        sparseArray.put(getId(), this);
    }

    public void setMaxHeight(int i) {
        if (i == this.f1658g) {
            return;
        }
        this.f1658g = i;
        requestLayout();
    }

    public void setMaxWidth(int i) {
        if (i == this.f1657f) {
            return;
        }
        this.f1657f = i;
        requestLayout();
    }

    public void setMinHeight(int i) {
        if (i == this.f1656e) {
            return;
        }
        this.f1656e = i;
        requestLayout();
    }

    public void setMinWidth(int i) {
        if (i == this.d) {
            return;
        }
        this.d = i;
        requestLayout();
    }

    public void setOnConstraintsChanged(o oVar) {
        j jVar = this.f1660k;
        if (jVar != null) {
            jVar.getClass();
        }
    }

    public void setOptimizationLevel(int i) {
        this.i = i;
        C0493e c0493e = this.f1655c;
        c0493e.f3945D0 = i;
        C0483c.f3745q = c0493e.W(512);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f1653a = new SparseArray();
        this.f1654b = new ArrayList(4);
        this.f1655c = new C0493e();
        this.d = 0;
        this.f1656e = 0;
        this.f1657f = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        this.f1658g = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;
        this.h = true;
        this.i = InputDeviceCompat.SOURCE_KEYBOARD;
        this.f1659j = null;
        this.f1660k = null;
        this.f1661l = -1;
        this.f1662m = new HashMap();
        this.f1663n = new SparseArray();
        this.f1664o = new C0534f(this, this);
        i(attributeSet, i);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        C0533e c0533e = new C0533e(layoutParams);
        c0533e.f4175a = -1;
        c0533e.f4177b = -1;
        c0533e.f4178c = -1.0f;
        c0533e.d = true;
        c0533e.f4181e = -1;
        c0533e.f4183f = -1;
        c0533e.f4185g = -1;
        c0533e.h = -1;
        c0533e.i = -1;
        c0533e.f4189j = -1;
        c0533e.f4191k = -1;
        c0533e.f4193l = -1;
        c0533e.f4195m = -1;
        c0533e.f4197n = -1;
        c0533e.f4199o = -1;
        c0533e.f4201p = -1;
        c0533e.f4203q = 0;
        c0533e.f4204r = 0.0f;
        c0533e.f4205s = -1;
        c0533e.f4206t = -1;
        c0533e.f4207u = -1;
        c0533e.f4208v = -1;
        c0533e.f4209w = Integer.MIN_VALUE;
        c0533e.f4210x = Integer.MIN_VALUE;
        c0533e.f4211y = Integer.MIN_VALUE;
        c0533e.f4212z = Integer.MIN_VALUE;
        c0533e.f4150A = Integer.MIN_VALUE;
        c0533e.f4151B = Integer.MIN_VALUE;
        c0533e.f4152C = Integer.MIN_VALUE;
        c0533e.f4153D = 0;
        c0533e.f4154E = 0.5f;
        c0533e.f4155F = 0.5f;
        c0533e.G = null;
        c0533e.f4156H = -1.0f;
        c0533e.f4157I = -1.0f;
        c0533e.f4158J = 0;
        c0533e.f4159K = 0;
        c0533e.f4160L = 0;
        c0533e.f4161M = 0;
        c0533e.f4162N = 0;
        c0533e.f4163O = 0;
        c0533e.f4164P = 0;
        c0533e.f4165Q = 0;
        c0533e.f4166R = 1.0f;
        c0533e.f4167S = 1.0f;
        c0533e.f4168T = -1;
        c0533e.f4169U = -1;
        c0533e.f4170V = -1;
        c0533e.f4171W = false;
        c0533e.f4172X = false;
        c0533e.f4173Y = null;
        c0533e.f4174Z = 0;
        c0533e.f4176a0 = true;
        c0533e.b0 = true;
        c0533e.f4179c0 = false;
        c0533e.f4180d0 = false;
        c0533e.f4182e0 = false;
        c0533e.f4184f0 = -1;
        c0533e.f4186g0 = -1;
        c0533e.f4187h0 = -1;
        c0533e.f4188i0 = -1;
        c0533e.f4190j0 = Integer.MIN_VALUE;
        c0533e.f4192k0 = Integer.MIN_VALUE;
        c0533e.f4194l0 = 0.5f;
        c0533e.f4202p0 = new C0492d();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            ((ViewGroup.MarginLayoutParams) c0533e).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) c0533e).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) c0533e).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) c0533e).bottomMargin = marginLayoutParams.bottomMargin;
            c0533e.setMarginStart(marginLayoutParams.getMarginStart());
            c0533e.setMarginEnd(marginLayoutParams.getMarginEnd());
        }
        if (!(layoutParams instanceof C0533e)) {
            return c0533e;
        }
        C0533e c0533e2 = (C0533e) layoutParams;
        c0533e.f4175a = c0533e2.f4175a;
        c0533e.f4177b = c0533e2.f4177b;
        c0533e.f4178c = c0533e2.f4178c;
        c0533e.d = c0533e2.d;
        c0533e.f4181e = c0533e2.f4181e;
        c0533e.f4183f = c0533e2.f4183f;
        c0533e.f4185g = c0533e2.f4185g;
        c0533e.h = c0533e2.h;
        c0533e.i = c0533e2.i;
        c0533e.f4189j = c0533e2.f4189j;
        c0533e.f4191k = c0533e2.f4191k;
        c0533e.f4193l = c0533e2.f4193l;
        c0533e.f4195m = c0533e2.f4195m;
        c0533e.f4197n = c0533e2.f4197n;
        c0533e.f4199o = c0533e2.f4199o;
        c0533e.f4201p = c0533e2.f4201p;
        c0533e.f4203q = c0533e2.f4203q;
        c0533e.f4204r = c0533e2.f4204r;
        c0533e.f4205s = c0533e2.f4205s;
        c0533e.f4206t = c0533e2.f4206t;
        c0533e.f4207u = c0533e2.f4207u;
        c0533e.f4208v = c0533e2.f4208v;
        c0533e.f4209w = c0533e2.f4209w;
        c0533e.f4210x = c0533e2.f4210x;
        c0533e.f4211y = c0533e2.f4211y;
        c0533e.f4212z = c0533e2.f4212z;
        c0533e.f4150A = c0533e2.f4150A;
        c0533e.f4151B = c0533e2.f4151B;
        c0533e.f4152C = c0533e2.f4152C;
        c0533e.f4153D = c0533e2.f4153D;
        c0533e.f4154E = c0533e2.f4154E;
        c0533e.f4155F = c0533e2.f4155F;
        c0533e.G = c0533e2.G;
        c0533e.f4156H = c0533e2.f4156H;
        c0533e.f4157I = c0533e2.f4157I;
        c0533e.f4158J = c0533e2.f4158J;
        c0533e.f4159K = c0533e2.f4159K;
        c0533e.f4171W = c0533e2.f4171W;
        c0533e.f4172X = c0533e2.f4172X;
        c0533e.f4160L = c0533e2.f4160L;
        c0533e.f4161M = c0533e2.f4161M;
        c0533e.f4162N = c0533e2.f4162N;
        c0533e.f4164P = c0533e2.f4164P;
        c0533e.f4163O = c0533e2.f4163O;
        c0533e.f4165Q = c0533e2.f4165Q;
        c0533e.f4166R = c0533e2.f4166R;
        c0533e.f4167S = c0533e2.f4167S;
        c0533e.f4168T = c0533e2.f4168T;
        c0533e.f4169U = c0533e2.f4169U;
        c0533e.f4170V = c0533e2.f4170V;
        c0533e.f4176a0 = c0533e2.f4176a0;
        c0533e.b0 = c0533e2.b0;
        c0533e.f4179c0 = c0533e2.f4179c0;
        c0533e.f4180d0 = c0533e2.f4180d0;
        c0533e.f4184f0 = c0533e2.f4184f0;
        c0533e.f4186g0 = c0533e2.f4186g0;
        c0533e.f4187h0 = c0533e2.f4187h0;
        c0533e.f4188i0 = c0533e2.f4188i0;
        c0533e.f4190j0 = c0533e2.f4190j0;
        c0533e.f4192k0 = c0533e2.f4192k0;
        c0533e.f4194l0 = c0533e2.f4194l0;
        c0533e.f4173Y = c0533e2.f4173Y;
        c0533e.f4174Z = c0533e2.f4174Z;
        c0533e.f4202p0 = c0533e2.f4202p0;
        return c0533e;
    }
}
