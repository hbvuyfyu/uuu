package l;

import L.C0182l;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.support.design.R;
import android.support.v4.view.GravityCompat;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import f.AbstractC0283a;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: l.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0430v0 extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3354c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3355e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3356f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f3357g;
    public boolean h;
    public int[] i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f3358j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Drawable f3359k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3360l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3361m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3362n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f3363o;

    public AbstractC0430v0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f3352a = true;
        this.f3353b = -1;
        this.f3354c = 0;
        this.f3355e = 8388659;
        int[] iArr = AbstractC0283a.f2435n;
        C0182l c0182lS = C0182l.s(context, attributeSet, iArr, 0);
        WeakHashMap weakHashMap = L.S.f493a;
        L.M.d(this, context, iArr, attributeSet, (TypedArray) c0182lS.f544c, 0, 0);
        TypedArray typedArray = (TypedArray) c0182lS.f544c;
        int i = typedArray.getInt(1, -1);
        if (i >= 0) {
            setOrientation(i);
        }
        int i2 = typedArray.getInt(0, -1);
        if (i2 >= 0) {
            setGravity(i2);
        }
        boolean z2 = typedArray.getBoolean(2, true);
        if (!z2) {
            setBaselineAligned(z2);
        }
        this.f3357g = typedArray.getFloat(4, -1.0f);
        this.f3353b = typedArray.getInt(3, -1);
        this.h = typedArray.getBoolean(7, false);
        setDividerDrawable(c0182lS.h(5));
        this.f3362n = typedArray.getInt(8, 0);
        this.f3363o = typedArray.getDimensionPixelSize(6, 0);
        c0182lS.u();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0428u0;
    }

    public final void d(Canvas canvas, int i) {
        this.f3359k.setBounds(getPaddingLeft() + this.f3363o, i, (getWidth() - getPaddingRight()) - this.f3363o, this.f3361m + i);
        this.f3359k.draw(canvas);
    }

    public final void e(Canvas canvas, int i) {
        this.f3359k.setBounds(i, getPaddingTop() + this.f3363o, this.f3360l + i, (getHeight() - getPaddingBottom()) - this.f3363o);
        this.f3359k.draw(canvas);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public C0428u0 generateDefaultLayoutParams() {
        int i = this.d;
        if (i == 0) {
            return new C0428u0(-2, -2);
        }
        if (i == 1) {
            return new C0428u0(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public C0428u0 generateLayoutParams(AttributeSet attributeSet) {
        return new C0428u0(getContext(), attributeSet);
    }

    @Override // android.view.View
    public int getBaseline() {
        int i;
        if (this.f3353b < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i2 = this.f3353b;
        if (childCount <= i2) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i2);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.f3353b == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int bottom = this.f3354c;
        if (this.d == 1 && (i = this.f3355e & R.styleable.AppCompatTheme_windowActionBarOverlay) != 48) {
            if (i == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f3356f) / 2;
            } else if (i == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.f3356f;
            }
        }
        return bottom + ((LinearLayout.LayoutParams) ((C0428u0) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.f3353b;
    }

    public Drawable getDividerDrawable() {
        return this.f3359k;
    }

    public int getDividerPadding() {
        return this.f3363o;
    }

    public int getDividerWidth() {
        return this.f3360l;
    }

    public int getGravity() {
        return this.f3355e;
    }

    public int getOrientation() {
        return this.d;
    }

    public int getShowDividers() {
        return this.f3362n;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f3357g;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public C0428u0 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0428u0 ? new C0428u0((C0428u0) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0428u0((ViewGroup.MarginLayoutParams) layoutParams) : new C0428u0(layoutParams);
    }

    public final boolean i(int i) {
        if (i == 0) {
            return (this.f3362n & 1) != 0;
        }
        if (i == getChildCount()) {
            return (this.f3362n & 4) != 0;
        }
        if ((this.f3362n & 2) != 0) {
            for (int i2 = i - 1; i2 >= 0; i2--) {
                if (getChildAt(i2).getVisibility() != 8) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int right;
        int left;
        int i;
        if (this.f3359k == null) {
            return;
        }
        int i2 = 0;
        if (this.d == 1) {
            int virtualChildCount = getVirtualChildCount();
            while (i2 < virtualChildCount) {
                View childAt = getChildAt(i2);
                if (childAt != null && childAt.getVisibility() != 8 && i(i2)) {
                    d(canvas, (childAt.getTop() - ((LinearLayout.LayoutParams) ((C0428u0) childAt.getLayoutParams())).topMargin) - this.f3361m);
                }
                i2++;
            }
            if (i(virtualChildCount)) {
                View childAt2 = getChildAt(virtualChildCount - 1);
                d(canvas, childAt2 == null ? (getHeight() - getPaddingBottom()) - this.f3361m : childAt2.getBottom() + ((LinearLayout.LayoutParams) ((C0428u0) childAt2.getLayoutParams())).bottomMargin);
                return;
            }
            return;
        }
        int virtualChildCount2 = getVirtualChildCount();
        boolean z2 = getLayoutDirection() == 1;
        while (i2 < virtualChildCount2) {
            View childAt3 = getChildAt(i2);
            if (childAt3 != null && childAt3.getVisibility() != 8 && i(i2)) {
                C0428u0 c0428u0 = (C0428u0) childAt3.getLayoutParams();
                e(canvas, z2 ? childAt3.getRight() + ((LinearLayout.LayoutParams) c0428u0).rightMargin : (childAt3.getLeft() - ((LinearLayout.LayoutParams) c0428u0).leftMargin) - this.f3360l);
            }
            i2++;
        }
        if (i(virtualChildCount2)) {
            View childAt4 = getChildAt(virtualChildCount2 - 1);
            if (childAt4 != null) {
                C0428u0 c0428u02 = (C0428u0) childAt4.getLayoutParams();
                if (z2) {
                    left = childAt4.getLeft() - ((LinearLayout.LayoutParams) c0428u02).leftMargin;
                    i = this.f3360l;
                    right = left - i;
                } else {
                    right = childAt4.getRight() + ((LinearLayout.LayoutParams) c0428u02).rightMargin;
                }
            } else if (z2) {
                right = getPaddingLeft();
            } else {
                left = getWidth() - getPaddingRight();
                i = this.f3360l;
                right = left - i;
            }
            e(canvas, right);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a7  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onLayout(boolean r23, int r24, int r25, int r26, int r27) {
        /*
            Method dump skipped, instruction units count: 459
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l.AbstractC0430v0.onLayout(boolean, int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:228:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0527  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x079d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0148  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onMeasure(int r39, int r40) {
        /*
            Method dump skipped, instruction units count: 2151
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l.AbstractC0430v0.onMeasure(int, int):void");
    }

    public void setBaselineAligned(boolean z2) {
        this.f3352a = z2;
    }

    public void setBaselineAlignedChildIndex(int i) {
        if (i >= 0 && i < getChildCount()) {
            this.f3353b = i;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.f3359k) {
            return;
        }
        this.f3359k = drawable;
        if (drawable != null) {
            this.f3360l = drawable.getIntrinsicWidth();
            this.f3361m = drawable.getIntrinsicHeight();
        } else {
            this.f3360l = 0;
            this.f3361m = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i) {
        this.f3363o = i;
    }

    public void setGravity(int i) {
        if (this.f3355e != i) {
            if ((8388615 & i) == 0) {
                i |= GravityCompat.START;
            }
            if ((i & R.styleable.AppCompatTheme_windowActionBarOverlay) == 0) {
                i |= 48;
            }
            this.f3355e = i;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i) {
        int i2 = i & GravityCompat.RELATIVE_HORIZONTAL_GRAVITY_MASK;
        int i3 = this.f3355e;
        if ((8388615 & i3) != i2) {
            this.f3355e = i2 | ((-8388616) & i3);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z2) {
        this.h = z2;
    }

    public void setOrientation(int i) {
        if (this.d != i) {
            this.d = i;
            requestLayout();
        }
    }

    public void setShowDividers(int i) {
        if (i != this.f3362n) {
            requestLayout();
        }
        this.f3362n = i;
    }

    public void setVerticalGravity(int i) {
        int i2 = i & R.styleable.AppCompatTheme_windowActionBarOverlay;
        int i3 = this.f3355e;
        if ((i3 & R.styleable.AppCompatTheme_windowActionBarOverlay) != i2) {
            this.f3355e = i2 | (i3 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f2) {
        this.f3357g = Math.max(0.0f, f2);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
