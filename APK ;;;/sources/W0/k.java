package W0;

import L.S;
import L.X;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import com.camera.com.R;
import com.google.android.material.textfield.TextInputLayout;
import java.util.WeakHashMap;
import x0.AbstractC0541a;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1041e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1042f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TimeInterpolator f1043g;
    public AutoCompleteTextView h;
    public final ViewOnClickListenerC0197a i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ViewOnFocusChangeListenerC0198b f1044j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Q.b f1045k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f1046l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1047m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f1048n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f1049o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public AccessibilityManager f1050p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ValueAnimator f1051q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ValueAnimator f1052r;

    public k(p pVar) {
        super(pVar);
        int i = 1;
        this.i = new ViewOnClickListenerC0197a(i, this);
        this.f1044j = new ViewOnFocusChangeListenerC0198b(this, i);
        this.f1045k = new Q.b(this);
        this.f1049o = Long.MAX_VALUE;
        this.f1042f = Z0.i.b0(pVar.getContext(), R.attr.motionDurationShort3, 67);
        this.f1041e = Z0.i.b0(pVar.getContext(), R.attr.motionDurationShort3, 50);
        this.f1043g = Z0.i.c0(pVar.getContext(), R.attr.motionEasingLinearInterpolator, AbstractC0541a.f4379a);
    }

    @Override // W0.q
    public final void a() {
        if (this.f1050p.isTouchExplorationEnabled() && U.t.H(this.h) && !this.d.hasFocus()) {
            this.h.dismissDropDown();
        }
        this.h.post(new F0.b(5, this));
    }

    @Override // W0.q
    public final int c() {
        return R.string.exposed_dropdown_menu_content_description;
    }

    @Override // W0.q
    public final int d() {
        return R.drawable.mtrl_dropdown_arrow;
    }

    @Override // W0.q
    public final View.OnFocusChangeListener e() {
        return this.f1044j;
    }

    @Override // W0.q
    public final View.OnClickListener f() {
        return this.i;
    }

    @Override // W0.q
    public final Q.b h() {
        return this.f1045k;
    }

    @Override // W0.q
    public final boolean i(int i) {
        return i != 0;
    }

    @Override // W0.q
    public final boolean j() {
        return this.f1046l;
    }

    @Override // W0.q
    public final boolean l() {
        return this.f1048n;
    }

    @Override // W0.q
    public final void m(EditText editText) {
        if (!(editText instanceof AutoCompleteTextView)) {
            throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
        }
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
        this.h = autoCompleteTextView;
        autoCompleteTextView.setOnTouchListener(new View.OnTouchListener() { // from class: W0.i
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                k kVar = this.f1039a;
                kVar.getClass();
                if (motionEvent.getAction() == 1) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - kVar.f1049o;
                    if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300) {
                        kVar.f1047m = false;
                    }
                    kVar.u();
                    kVar.f1047m = true;
                    kVar.f1049o = System.currentTimeMillis();
                }
                return false;
            }
        });
        this.h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: W0.j
            @Override // android.widget.AutoCompleteTextView.OnDismissListener
            public final void onDismiss() {
                k kVar = this.f1040a;
                kVar.f1047m = true;
                kVar.f1049o = System.currentTimeMillis();
                kVar.t(false);
            }
        });
        this.h.setThreshold(0);
        TextInputLayout textInputLayout = this.f1079a;
        textInputLayout.setErrorIconDrawable((Drawable) null);
        if (!U.t.H(editText) && this.f1050p.isTouchExplorationEnabled()) {
            WeakHashMap weakHashMap = S.f493a;
            this.d.setImportantForAccessibility(2);
        }
        textInputLayout.setEndIconVisible(true);
    }

    @Override // W0.q
    public final void n(M.k kVar) {
        boolean zH = U.t.H(this.h);
        AccessibilityNodeInfo accessibilityNodeInfo = kVar.f599a;
        if (!zH) {
            accessibilityNodeInfo.setClassName(Spinner.class.getName());
        }
        if (accessibilityNodeInfo.isShowingHintText()) {
            accessibilityNodeInfo.setHintText(null);
        }
    }

    @Override // W0.q
    public final void o(AccessibilityEvent accessibilityEvent) {
        if (!this.f1050p.isEnabled() || U.t.H(this.h)) {
            return;
        }
        boolean z2 = (accessibilityEvent.getEventType() == 32768 || accessibilityEvent.getEventType() == 8) && this.f1048n && !this.h.isPopupShowing();
        if (accessibilityEvent.getEventType() == 1 || z2) {
            u();
            this.f1047m = true;
            this.f1049o = System.currentTimeMillis();
        }
    }

    @Override // W0.q
    public final void r() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.f1043g;
        valueAnimatorOfFloat.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat.setDuration(this.f1042f);
        valueAnimatorOfFloat.addUpdateListener(new X(this));
        this.f1052r = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat2.setDuration(this.f1041e);
        valueAnimatorOfFloat2.addUpdateListener(new X(this));
        this.f1051q = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.addListener(new A0.a(2, this));
        this.f1050p = (AccessibilityManager) this.f1081c.getSystemService("accessibility");
    }

    @Override // W0.q
    public final void s() {
        AutoCompleteTextView autoCompleteTextView = this.h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            this.h.setOnDismissListener(null);
        }
    }

    public final void t(boolean z2) {
        if (this.f1048n != z2) {
            this.f1048n = z2;
            this.f1052r.cancel();
            this.f1051q.start();
        }
    }

    public final void u() {
        if (this.h == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f1049o;
        if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300) {
            this.f1047m = false;
        }
        if (this.f1047m) {
            this.f1047m = false;
            return;
        }
        t(!this.f1048n);
        if (!this.f1048n) {
            this.h.dismissDropDown();
        } else {
            this.h.requestFocus();
            this.h.showDropDown();
        }
    }
}
