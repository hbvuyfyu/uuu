package com.google.android.material.timepicker;

import L.S;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import com.camera.com.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import w.C0537i;
import w.C0538j;
import w.n;
import w0.AbstractC0539a;

/* JADX INFO: loaded from: classes2.dex */
class ClockFaceView extends e implements d {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final float[] f2257A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final int f2258B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final int f2259C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final int f2260D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final int f2261E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final String[] f2262F;
    public float G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final ColorStateList f2263H;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ClockHandView f2264t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Rect f2265u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final RectF f2266v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Rect f2267w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final SparseArray f2268x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final c f2269y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int[] f2270z;

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2265u = new Rect();
        this.f2266v = new RectF();
        this.f2267w = new Rect();
        SparseArray sparseArray = new SparseArray();
        this.f2268x = sparseArray;
        this.f2257A = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0539a.f4344f, R.attr.materialClockStyle, R.style.Widget_MaterialComponents_TimePicker_Clock);
        Resources resources = getResources();
        ColorStateList colorStateListX = Z0.i.x(context, typedArrayObtainStyledAttributes, 1);
        this.f2263H = colorStateListX;
        LayoutInflater.from(context).inflate(R.layout.material_clockface_view, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(R.id.material_clock_hand);
        this.f2264t = clockHandView;
        this.f2258B = resources.getDimensionPixelSize(R.dimen.material_clock_hand_padding);
        int colorForState = colorStateListX.getColorForState(new int[]{android.R.attr.state_selected}, colorStateListX.getDefaultColor());
        this.f2270z = new int[]{colorForState, colorForState, colorStateListX.getDefaultColor()};
        clockHandView.f2273c.add(this);
        int defaultColor = Z0.i.v(context, R.color.material_timepicker_clockface).getDefaultColor();
        ColorStateList colorStateListX2 = Z0.i.x(context, typedArrayObtainStyledAttributes, 0);
        setBackgroundColor(colorStateListX2 != null ? colorStateListX2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new b(this));
        setFocusable(true);
        typedArrayObtainStyledAttributes.recycle();
        this.f2269y = new c(this);
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        this.f2262F = strArr;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = sparseArray.size();
        boolean z2 = false;
        for (int i = 0; i < Math.max(this.f2262F.length, size); i++) {
            TextView textView = (TextView) sparseArray.get(i);
            if (i >= this.f2262F.length) {
                removeView(textView);
                sparseArray.remove(i);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(R.layout.material_clockface_textview, (ViewGroup) this, false);
                    sparseArray.put(i, textView);
                    addView(textView);
                }
                textView.setText(this.f2262F[i]);
                textView.setTag(R.id.material_value_index, Integer.valueOf(i));
                int i2 = (i / 12) + 1;
                textView.setTag(R.id.material_clock_level, Integer.valueOf(i2));
                z2 = i2 > 1 ? true : z2;
                S.h(textView, this.f2269y);
                textView.setTextColor(this.f2263H);
            }
        }
        ClockHandView clockHandView2 = this.f2264t;
        if (clockHandView2.f2272b && !z2) {
            clockHandView2.f2280m = 1;
        }
        clockHandView2.f2272b = z2;
        clockHandView2.invalidate();
        this.f2259C = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_height);
        this.f2260D = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_width);
        this.f2261E = resources.getDimensionPixelSize(R.dimen.material_clock_size);
    }

    @Override // com.google.android.material.timepicker.e
    public final void m() {
        n nVar = new n();
        nVar.b(this);
        HashMap map = new HashMap();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getId() != R.id.circle_center && !"skip".equals(childAt.getTag())) {
                int i2 = (Integer) childAt.getTag(R.id.material_clock_level);
                if (i2 == null) {
                    i2 = 1;
                }
                if (!map.containsKey(i2)) {
                    map.put(i2, new ArrayList());
                }
                ((List) map.get(i2)).add(childAt);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            List list = (List) entry.getValue();
            int iRound = ((Integer) entry.getKey()).intValue() == 2 ? Math.round(this.f2286r * 0.66f) : this.f2286r;
            Iterator it = list.iterator();
            float size = 0.0f;
            while (it.hasNext()) {
                int id = ((View) it.next()).getId();
                HashMap map2 = nVar.f4325c;
                if (!map2.containsKey(Integer.valueOf(id))) {
                    map2.put(Integer.valueOf(id), new C0537i());
                }
                C0538j c0538j = ((C0537i) map2.get(Integer.valueOf(id))).d;
                c0538j.f4299z = R.id.circle_center;
                c0538j.f4238A = iRound;
                c0538j.f4239B = size;
                size += 360.0f / list.size();
            }
        }
        nVar.a(this);
        setConstraintSet(null);
        requestLayout();
        int i3 = 0;
        while (true) {
            SparseArray sparseArray = this.f2268x;
            if (i3 >= sparseArray.size()) {
                return;
            }
            ((TextView) sparseArray.get(i3)).setVisibility(0);
            i3++;
        }
    }

    public final void n() {
        SparseArray sparseArray;
        RectF rectF;
        Rect rect;
        RectF rectF2 = this.f2264t.f2276g;
        float f2 = Float.MAX_VALUE;
        TextView textView = null;
        int i = 0;
        while (true) {
            sparseArray = this.f2268x;
            int size = sparseArray.size();
            rectF = this.f2266v;
            rect = this.f2265u;
            if (i >= size) {
                break;
            }
            TextView textView2 = (TextView) sparseArray.get(i);
            if (textView2 != null) {
                textView2.getHitRect(rect);
                rectF.set(rect);
                rectF.union(rectF2);
                float fHeight = rectF.height() * rectF.width();
                if (fHeight < f2) {
                    textView = textView2;
                    f2 = fHeight;
                }
            }
            i++;
        }
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            TextView textView3 = (TextView) sparseArray.get(i2);
            if (textView3 != null) {
                textView3.setSelected(textView3 == textView);
                textView3.getHitRect(rect);
                rectF.set(rect);
                textView3.getLineBounds(0, this.f2267w);
                rectF.inset(r8.left, r8.top);
                textView3.getPaint().setShader(!RectF.intersects(rectF2, rectF) ? null : new RadialGradient(rectF2.centerX() - rectF.left, rectF2.centerY() - rectF.top, 0.5f * rectF2.width(), this.f2270z, this.f2257A, Shader.TileMode.CLAMP));
                textView3.invalidate();
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(1, this.f2262F.length, false, 1));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i, int i2, int i3, int i4) {
        super.onLayout(z2, i, i2, i3, i4);
        n();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iMax = (int) (this.f2261E / Math.max(Math.max(this.f2259C / displayMetrics.heightPixels, this.f2260D / displayMetrics.widthPixels), 1.0f));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
        setMeasuredDimension(iMax, iMax);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }
}
