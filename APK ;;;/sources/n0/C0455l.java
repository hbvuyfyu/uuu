package n0;

import android.R;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: n0.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0455l extends E {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final int[] f3580C = {R.attr.state_pressed};

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final int[] f3581D = new int[0];

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f3582A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final D0.i f3583B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final StateListDrawable f3586c;
    public final Drawable d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3587e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3588f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final StateListDrawable f3589g;
    public final Drawable h;
    public final int i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f3590j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3591k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3592l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f3593m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3594n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f3595o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f3596p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final RecyclerView f3599s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ValueAnimator f3606z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f3597q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f3598r = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f3600t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f3601u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f3602v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f3603w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int[] f3604x = new int[2];

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int[] f3605y = new int[2];

    public C0455l(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i, int i2, int i3) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f3606z = valueAnimatorOfFloat;
        this.f3582A = 0;
        D0.i iVar = new D0.i(14, this);
        this.f3583B = iVar;
        C0453j c0453j = new C0453j(this);
        this.f3586c = stateListDrawable;
        this.d = drawable;
        this.f3589g = stateListDrawable2;
        this.h = drawable2;
        this.f3587e = Math.max(i, stateListDrawable.getIntrinsicWidth());
        this.f3588f = Math.max(i, drawable.getIntrinsicWidth());
        this.i = Math.max(i, stateListDrawable2.getIntrinsicWidth());
        this.f3590j = Math.max(i, drawable2.getIntrinsicWidth());
        this.f3584a = i2;
        this.f3585b = i3;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new C0454k(this));
        valueAnimatorOfFloat.addUpdateListener(new D0.c(3, this));
        RecyclerView recyclerView2 = this.f3599s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            H h = recyclerView2.f1870l;
            if (h != null) {
                h.c("Cannot remove item decoration during a scroll  or layout");
            }
            ArrayList arrayList = recyclerView2.f1872m;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                recyclerView2.setWillNotDraw(recyclerView2.getOverScrollMode() == 2);
            }
            recyclerView2.N();
            recyclerView2.requestLayout();
            RecyclerView recyclerView3 = this.f3599s;
            recyclerView3.f1874n.remove(this);
            if (recyclerView3.f1876o == this) {
                recyclerView3.f1876o = null;
            }
            ArrayList arrayList2 = this.f3599s.f1859e0;
            if (arrayList2 != null) {
                arrayList2.remove(c0453j);
            }
            this.f3599s.removeCallbacks(iVar);
        }
        this.f3599s = recyclerView;
        if (recyclerView != null) {
            recyclerView.g(this);
            this.f3599s.f1874n.add(this);
            this.f3599s.h(c0453j);
        }
    }

    public static int e(float f2, float f3, int[] iArr, int i, int i2, int i3) {
        int i4 = iArr[1] - iArr[0];
        if (i4 != 0) {
            int i5 = i - i3;
            int i6 = (int) (((f3 - f2) / i4) * i5);
            int i7 = i2 + i6;
            if (i7 < i5 && i7 >= 0) {
                return i6;
            }
        }
        return 0;
    }

    @Override // n0.E
    public final void b(Canvas canvas, RecyclerView recyclerView) {
        int i = this.f3597q;
        RecyclerView recyclerView2 = this.f3599s;
        if (i != recyclerView2.getWidth() || this.f3598r != recyclerView2.getHeight()) {
            this.f3597q = recyclerView2.getWidth();
            this.f3598r = recyclerView2.getHeight();
            f(0);
            return;
        }
        if (this.f3582A != 0) {
            if (this.f3600t) {
                int i2 = this.f3597q;
                int i3 = this.f3587e;
                int i4 = i2 - i3;
                int i5 = this.f3592l;
                int i6 = this.f3591k;
                int i7 = i5 - (i6 / 2);
                StateListDrawable stateListDrawable = this.f3586c;
                stateListDrawable.setBounds(0, 0, i3, i6);
                int i8 = this.f3598r;
                int i9 = this.f3588f;
                Drawable drawable = this.d;
                drawable.setBounds(0, 0, i9, i8);
                WeakHashMap weakHashMap = L.S.f493a;
                if (recyclerView2.getLayoutDirection() == 1) {
                    drawable.draw(canvas);
                    canvas.translate(i3, i7);
                    canvas.scale(-1.0f, 1.0f);
                    stateListDrawable.draw(canvas);
                    canvas.scale(1.0f, 1.0f);
                    canvas.translate(-i3, -i7);
                } else {
                    canvas.translate(i4, 0.0f);
                    drawable.draw(canvas);
                    canvas.translate(0.0f, i7);
                    stateListDrawable.draw(canvas);
                    canvas.translate(-i4, -i7);
                }
            }
            if (this.f3601u) {
                int i10 = this.f3598r;
                int i11 = this.i;
                int i12 = i10 - i11;
                int i13 = this.f3595o;
                int i14 = this.f3594n;
                int i15 = i13 - (i14 / 2);
                StateListDrawable stateListDrawable2 = this.f3589g;
                stateListDrawable2.setBounds(0, 0, i14, i11);
                int i16 = this.f3597q;
                int i17 = this.f3590j;
                Drawable drawable2 = this.h;
                drawable2.setBounds(0, 0, i16, i17);
                canvas.translate(0.0f, i12);
                drawable2.draw(canvas);
                canvas.translate(i15, 0.0f);
                stateListDrawable2.draw(canvas);
                canvas.translate(-i15, -i12);
            }
        }
    }

    public final boolean c(float f2, float f3) {
        if (f3 < this.f3598r - this.i) {
            return false;
        }
        int i = this.f3595o;
        int i2 = this.f3594n;
        return f2 >= ((float) (i - (i2 / 2))) && f2 <= ((float) ((i2 / 2) + i));
    }

    public final boolean d(float f2, float f3) {
        RecyclerView recyclerView = this.f3599s;
        WeakHashMap weakHashMap = L.S.f493a;
        boolean z2 = recyclerView.getLayoutDirection() == 1;
        int i = this.f3587e;
        if (!z2 ? f2 >= this.f3597q - i : f2 <= i / 2) {
            int i2 = this.f3592l;
            int i3 = this.f3591k / 2;
            if (f3 >= i2 - i3 && f3 <= i3 + i2) {
                return true;
            }
        }
        return false;
    }

    public final void f(int i) {
        D0.i iVar = this.f3583B;
        StateListDrawable stateListDrawable = this.f3586c;
        if (i == 2 && this.f3602v != 2) {
            stateListDrawable.setState(f3580C);
            this.f3599s.removeCallbacks(iVar);
        }
        if (i == 0) {
            this.f3599s.invalidate();
        } else {
            g();
        }
        if (this.f3602v == 2 && i != 2) {
            stateListDrawable.setState(f3581D);
            this.f3599s.removeCallbacks(iVar);
            this.f3599s.postDelayed(iVar, 1200);
        } else if (i == 1) {
            this.f3599s.removeCallbacks(iVar);
            this.f3599s.postDelayed(iVar, 1500);
        }
        this.f3602v = i;
    }

    public final void g() {
        int i = this.f3582A;
        ValueAnimator valueAnimator = this.f3606z;
        if (i != 0) {
            if (i != 3) {
                return;
            } else {
                valueAnimator.cancel();
            }
        }
        this.f3582A = 1;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        valueAnimator.setDuration(500L);
        valueAnimator.setStartDelay(0L);
        valueAnimator.start();
    }
}
