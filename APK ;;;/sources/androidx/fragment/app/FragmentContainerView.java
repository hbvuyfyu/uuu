package androidx.fragment.app;

import D.f;
import L.E;
import L.S;
import L.u0;
import X.a;
import Y.AbstractComponentCallbacksC0222x;
import Y.B;
import Y.C0200a;
import Y.K;
import Y.Y;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.camera.com.R;
import g.AbstractActivityC0312i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;
import q1.d;

/* JADX INFO: loaded from: classes2.dex */
public final class FragmentContainerView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f1726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f1727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View.OnApplyWindowInsetsListener f1728c;
    public boolean d;

    public FragmentContainerView(Context context) {
        super(context);
        this.f1726a = new ArrayList();
        this.f1727b = new ArrayList();
        this.d = true;
    }

    public final void a(View view) {
        if (this.f1727b.contains(view)) {
            this.f1726a.add(view);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        d.e(view, "child");
        Object tag = view.getTag(R.id.fragment_container_view_tag);
        if ((tag instanceof AbstractComponentCallbacksC0222x ? (AbstractComponentCallbacksC0222x) tag : null) != null) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.").toString());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        u0 u0VarF;
        d.e(windowInsets, "insets");
        u0 u0VarF2 = u0.f(null, windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.f1728c;
        if (onApplyWindowInsetsListener != null) {
            WindowInsets windowInsetsOnApplyWindowInsets = onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets);
            d.d(windowInsetsOnApplyWindowInsets, "onApplyWindowInsetsListe…lyWindowInsets(v, insets)");
            u0VarF = u0.f(null, windowInsetsOnApplyWindowInsets);
        } else {
            WeakHashMap weakHashMap = S.f493a;
            WindowInsets windowInsetsE = u0VarF2.e();
            if (windowInsetsE != null) {
                WindowInsets windowInsetsB = E.b(this, windowInsetsE);
                if (!windowInsetsB.equals(windowInsetsE)) {
                    u0VarF2 = u0.f(this, windowInsetsB);
                }
            }
            u0VarF = u0VarF2;
        }
        if (!u0VarF.f571a.m()) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                WeakHashMap weakHashMap2 = S.f493a;
                WindowInsets windowInsetsE2 = u0VarF.e();
                if (windowInsetsE2 != null) {
                    WindowInsets windowInsetsA = E.a(childAt, windowInsetsE2);
                    if (!windowInsetsA.equals(windowInsetsE2)) {
                        u0.f(childAt, windowInsetsA);
                    }
                }
            }
        }
        return windowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        d.e(canvas, "canvas");
        if (this.d) {
            Iterator it = this.f1726a.iterator();
            while (it.hasNext()) {
                super.drawChild(canvas, (View) it.next(), getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j2) {
        d.e(canvas, "canvas");
        d.e(view, "child");
        if (this.d) {
            ArrayList arrayList = this.f1726a;
            if (!arrayList.isEmpty() && arrayList.contains(view)) {
                return false;
            }
        }
        return super.drawChild(canvas, view, j2);
    }

    @Override // android.view.ViewGroup
    public final void endViewTransition(View view) {
        d.e(view, "view");
        this.f1727b.remove(view);
        if (this.f1726a.remove(view)) {
            this.d = true;
        }
        super.endViewTransition(view);
    }

    public final <F extends AbstractComponentCallbacksC0222x> F getFragment() {
        AbstractActivityC0312i abstractActivityC0312i;
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x;
        Y.S sG;
        View view = this;
        while (true) {
            abstractActivityC0312i = null;
            if (view == null) {
                abstractComponentCallbacksC0222x = null;
                break;
            }
            Object tag = view.getTag(R.id.fragment_container_view_tag);
            abstractComponentCallbacksC0222x = tag instanceof AbstractComponentCallbacksC0222x ? (AbstractComponentCallbacksC0222x) tag : null;
            if (abstractComponentCallbacksC0222x != null) {
                break;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        if (abstractComponentCallbacksC0222x == null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    break;
                }
                if (context instanceof AbstractActivityC0312i) {
                    abstractActivityC0312i = (AbstractActivityC0312i) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (abstractActivityC0312i == null) {
                throw new IllegalStateException("View " + this + " is not within a subclass of FragmentActivity.");
            }
            sG = ((B) abstractActivityC0312i.f2725r.f213b).h;
        } else {
            if (abstractComponentCallbacksC0222x.f1380t == null || !abstractComponentCallbacksC0222x.f1371k) {
                throw new IllegalStateException("The Fragment " + abstractComponentCallbacksC0222x + " that owns View " + this + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
            }
            sG = abstractComponentCallbacksC0222x.g();
        }
        return (F) sG.B(getId());
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        d.e(windowInsets, "insets");
        return windowInsets;
    }

    @Override // android.view.ViewGroup
    public final void removeAllViewsInLayout() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                super.removeAllViewsInLayout();
                return;
            } else {
                View childAt = getChildAt(childCount);
                d.d(childAt, "view");
                a(childAt);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        d.e(view, "view");
        a(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i) {
        View childAt = getChildAt(i);
        d.d(childAt, "view");
        a(childAt);
        super.removeViewAt(i);
    }

    @Override // android.view.ViewGroup
    public final void removeViewInLayout(View view) {
        d.e(view, "view");
        a(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViews(int i, int i2) {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            View childAt = getChildAt(i4);
            d.d(childAt, "view");
            a(childAt);
        }
        super.removeViews(i, i2);
    }

    @Override // android.view.ViewGroup
    public final void removeViewsInLayout(int i, int i2) {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            View childAt = getChildAt(i4);
            d.d(childAt, "view");
            a(childAt);
        }
        super.removeViewsInLayout(i, i2);
    }

    public final void setDrawDisappearingViewsLast(boolean z2) {
        this.d = z2;
    }

    @Override // android.view.ViewGroup
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.View
    public void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        d.e(onApplyWindowInsetsListener, "listener");
        this.f1728c = onApplyWindowInsetsListener;
    }

    @Override // android.view.ViewGroup
    public final void startViewTransition(View view) {
        d.e(view, "view");
        if (view.getParent() == this) {
            this.f1727b.add(view);
        }
        super.startViewTransition(view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet) {
        String str;
        super(context, attributeSet, 0);
        d.e(context, "context");
        this.f1726a = new ArrayList();
        this.f1727b = new ArrayList();
        this.d = true;
        if (attributeSet != null) {
            String classAttribute = attributeSet.getClassAttribute();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f1137b, 0, 0);
            if (classAttribute == null) {
                classAttribute = typedArrayObtainStyledAttributes.getString(0);
                str = "android:name";
            } else {
                str = "class";
            }
            typedArrayObtainStyledAttributes.recycle();
            if (classAttribute == null || isInEditMode()) {
                return;
            }
            throw new UnsupportedOperationException("FragmentContainerView must be within a FragmentActivity to use " + str + "=\"" + classAttribute + '\"');
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentContainerView(Context context, AttributeSet attributeSet, Y.S s2) {
        View view;
        super(context, attributeSet);
        d.e(context, "context");
        d.e(attributeSet, "attrs");
        d.e(s2, "fm");
        this.f1726a = new ArrayList();
        this.f1727b = new ArrayList();
        this.d = true;
        String classAttribute = attributeSet.getClassAttribute();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f1137b, 0, 0);
        classAttribute = classAttribute == null ? typedArrayObtainStyledAttributes.getString(0) : classAttribute;
        String string = typedArrayObtainStyledAttributes.getString(1);
        typedArrayObtainStyledAttributes.recycle();
        int id = getId();
        AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222xB = s2.B(id);
        if (classAttribute != null && abstractComponentCallbacksC0222xB == null) {
            if (id == -1) {
                throw new IllegalStateException(f.d("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? " with tag ".concat(string) : ""));
            }
            K kE = s2.E();
            context.getClassLoader();
            AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222xA = kE.a(classAttribute);
            d.d(abstractComponentCallbacksC0222xA, "fm.fragmentFactory.insta…ontext.classLoader, name)");
            abstractComponentCallbacksC0222xA.f1383w = id;
            abstractComponentCallbacksC0222xA.f1384x = id;
            abstractComponentCallbacksC0222xA.f1385y = string;
            abstractComponentCallbacksC0222xA.f1379s = s2;
            abstractComponentCallbacksC0222xA.f1380t = s2.f1203u;
            abstractComponentCallbacksC0222xA.y(context, attributeSet, null);
            C0200a c0200a = new C0200a(s2);
            c0200a.f1254p = true;
            abstractComponentCallbacksC0222xA.f1348E = this;
            c0200a.e(getId(), abstractComponentCallbacksC0222xA, string, 1);
            if (!c0200a.f1247g) {
                c0200a.h = false;
                Y.S s3 = c0200a.f1255q;
                if (s3.f1203u != null && !s3.f1179H) {
                    s3.x(true);
                    c0200a.a(s3.f1181J, s3.f1182K);
                    s3.f1187b = true;
                    try {
                        s3.T(s3.f1181J, s3.f1182K);
                        s3.d();
                        s3.e0();
                        if (s3.f1180I) {
                            s3.f1180I = false;
                            s3.c0();
                        }
                        ((HashMap) s3.f1188c.f973b).values().removeAll(Collections.singleton(null));
                    } catch (Throwable th) {
                        s3.d();
                        throw th;
                    }
                }
            } else {
                throw new IllegalStateException("This transaction is already being added to the back stack");
            }
        }
        for (Y y2 : s2.f1188c.f()) {
            AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x = y2.f1234c;
            if (abstractComponentCallbacksC0222x.f1384x == getId() && (view = abstractComponentCallbacksC0222x.f1349F) != null && view.getParent() == null) {
                abstractComponentCallbacksC0222x.f1348E = this;
                y2.b();
            }
        }
    }
}
