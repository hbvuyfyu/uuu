package l;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.support.v4.view.PointerIconCompat;
import android.support.v7.widget.ActivityChooserView;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import f.AbstractC0283a;
import k.InterfaceC0332C;

/* JADX INFO: renamed from: l.D0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0346D0 implements InterfaceC0332C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ListAdapter f3129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0420q0 f3130c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3132f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3133g;
    public boolean i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3134j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f3135k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public C0340A0 f3138n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View f3139o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public AdapterView.OnItemClickListener f3140p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public AdapterView.OnItemSelectedListener f3141q;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Handler f3146v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Rect f3148x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f3149y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final C0345D f3150z;
    public final int d = -2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3131e = -2;
    public final int h = PointerIconCompat.TYPE_HAND;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3136l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f3137m = ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final RunnableC0438z0 f3142r = new RunnableC0438z0(this, 1);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ViewOnTouchListenerC0344C0 f3143s = new ViewOnTouchListenerC0344C0(this);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C0342B0 f3144t = new C0342B0(this);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final RunnableC0438z0 f3145u = new RunnableC0438z0(this, 0);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Rect f3147w = new Rect();

    public C0346D0(Context context, AttributeSet attributeSet, int i) {
        int resourceId;
        this.f3128a = context;
        this.f3146v = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0283a.f2436o, i, 0);
        this.f3132f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f3133g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.i = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        C0345D c0345d = new C0345D(context, attributeSet, i, 0);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC0283a.f2440s, i, 0);
        if (typedArrayObtainStyledAttributes2.hasValue(2)) {
            R.l.c(c0345d, typedArrayObtainStyledAttributes2.getBoolean(2, false));
        }
        c0345d.setBackgroundDrawable((!typedArrayObtainStyledAttributes2.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes2.getDrawable(0) : U.t.u(context, resourceId));
        typedArrayObtainStyledAttributes2.recycle();
        this.f3150z = c0345d;
        c0345d.setInputMethodMode(1);
    }

    @Override // k.InterfaceC0332C
    public final boolean a() {
        return this.f3150z.isShowing();
    }

    public final void c(int i) {
        this.f3132f = i;
    }

    public final int d() {
        return this.f3132f;
    }

    @Override // k.InterfaceC0332C
    public final void dismiss() {
        C0345D c0345d = this.f3150z;
        c0345d.dismiss();
        c0345d.setContentView(null);
        this.f3130c = null;
        this.f3146v.removeCallbacks(this.f3142r);
    }

    @Override // k.InterfaceC0332C
    public final C0420q0 e() {
        return this.f3130c;
    }

    public final int i() {
        if (this.i) {
            return this.f3133g;
        }
        return 0;
    }

    public final void j(Drawable drawable) {
        this.f3150z.setBackgroundDrawable(drawable);
    }

    public final void k(int i) {
        this.f3133g = i;
        this.i = true;
    }

    public final Drawable l() {
        return this.f3150z.getBackground();
    }

    public void m(ListAdapter listAdapter) {
        C0340A0 c0340a0 = this.f3138n;
        if (c0340a0 == null) {
            this.f3138n = new C0340A0(this);
        } else {
            ListAdapter listAdapter2 = this.f3129b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(c0340a0);
            }
        }
        this.f3129b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f3138n);
        }
        C0420q0 c0420q0 = this.f3130c;
        if (c0420q0 != null) {
            c0420q0.setAdapter(this.f3129b);
        }
    }

    public C0420q0 o(Context context, boolean z2) {
        return new C0420q0(context, z2);
    }

    public final void p(int i) {
        Drawable background = this.f3150z.getBackground();
        if (background == null) {
            this.f3131e = i;
            return;
        }
        Rect rect = this.f3147w;
        background.getPadding(rect);
        this.f3131e = rect.left + rect.right + i;
    }

    @Override // k.InterfaceC0332C
    public final void show() {
        int i;
        int paddingBottom;
        C0420q0 c0420q0;
        C0420q0 c0420q02 = this.f3130c;
        C0345D c0345d = this.f3150z;
        Context context = this.f3128a;
        if (c0420q02 == null) {
            C0420q0 c0420q0O = o(context, !this.f3149y);
            this.f3130c = c0420q0O;
            c0420q0O.setAdapter(this.f3129b);
            this.f3130c.setOnItemClickListener(this.f3140p);
            this.f3130c.setFocusable(true);
            this.f3130c.setFocusableInTouchMode(true);
            this.f3130c.setOnItemSelectedListener(new C0432w0(this));
            this.f3130c.setOnScrollListener(this.f3144t);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f3141q;
            if (onItemSelectedListener != null) {
                this.f3130c.setOnItemSelectedListener(onItemSelectedListener);
            }
            c0345d.setContentView(this.f3130c);
        }
        Drawable background = c0345d.getBackground();
        Rect rect = this.f3147w;
        if (background != null) {
            background.getPadding(rect);
            int i2 = rect.top;
            i = rect.bottom + i2;
            if (!this.i) {
                this.f3133g = -i2;
            }
        } else {
            rect.setEmpty();
            i = 0;
        }
        int iA = AbstractC0434x0.a(c0345d, this.f3139o, this.f3133g, c0345d.getInputMethodMode() == 2);
        int i3 = this.d;
        if (i3 == -1) {
            paddingBottom = iA + i;
        } else {
            int i4 = this.f3131e;
            int iA2 = this.f3130c.a(i4 != -2 ? i4 != -1 ? View.MeasureSpec.makeMeasureSpec(i4, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE), iA);
            paddingBottom = iA2 + (iA2 > 0 ? this.f3130c.getPaddingBottom() + this.f3130c.getPaddingTop() + i : 0);
        }
        boolean z2 = this.f3150z.getInputMethodMode() == 2;
        R.l.d(c0345d, this.h);
        if (c0345d.isShowing()) {
            if (this.f3139o.isAttachedToWindow()) {
                int width = this.f3131e;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.f3139o.getWidth();
                }
                if (i3 == -1) {
                    i3 = z2 ? paddingBottom : -1;
                    if (z2) {
                        c0345d.setWidth(this.f3131e == -1 ? -1 : 0);
                        c0345d.setHeight(0);
                    } else {
                        c0345d.setWidth(this.f3131e == -1 ? -1 : 0);
                        c0345d.setHeight(-1);
                    }
                } else if (i3 == -2) {
                    i3 = paddingBottom;
                }
                c0345d.setOutsideTouchable(true);
                View view = this.f3139o;
                int i5 = this.f3132f;
                int i6 = this.f3133g;
                if (width < 0) {
                    width = -1;
                }
                c0345d.update(view, i5, i6, width, i3 < 0 ? -1 : i3);
                return;
            }
            return;
        }
        int width2 = this.f3131e;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.f3139o.getWidth();
        }
        if (i3 == -1) {
            i3 = -1;
        } else if (i3 == -2) {
            i3 = paddingBottom;
        }
        c0345d.setWidth(width2);
        c0345d.setHeight(i3);
        AbstractC0436y0.b(c0345d, true);
        c0345d.setOutsideTouchable(true);
        c0345d.setTouchInterceptor(this.f3143s);
        if (this.f3135k) {
            R.l.c(c0345d, this.f3134j);
        }
        AbstractC0436y0.a(c0345d, this.f3148x);
        c0345d.showAsDropDown(this.f3139o, this.f3132f, this.f3133g, this.f3136l);
        this.f3130c.setSelection(-1);
        if ((!this.f3149y || this.f3130c.isInTouchMode()) && (c0420q0 = this.f3130c) != null) {
            c0420q0.setListSelectionHidden(true);
            c0420q0.requestLayout();
        }
        if (this.f3149y) {
            return;
        }
        this.f3146v.post(this.f3145u);
    }
}
