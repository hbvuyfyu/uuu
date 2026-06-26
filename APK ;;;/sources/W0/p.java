package W0;

import L.C0182l;
import L.S;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.support.v4.view.GravityCompat;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.camera.com.R;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import l.C0390b0;

/* JADX INFO: loaded from: classes2.dex */
public final class p extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInputLayout f1060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FrameLayout f1061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CheckableImageButton f1062c;
    public ColorStateList d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public PorterDuff.Mode f1063e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View.OnLongClickListener f1064f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CheckableImageButton f1065g;
    public final o h;
    public int i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinkedHashSet f1066j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f1067k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public PorterDuff.Mode f1068l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1069m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ImageView.ScaleType f1070n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View.OnLongClickListener f1071o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f1072p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final C0390b0 f1073q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1074r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public EditText f1075s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final AccessibilityManager f1076t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Q.b f1077u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final l f1078v;

    public p(TextInputLayout textInputLayout, C0182l c0182l) {
        CharSequence text;
        super(textInputLayout.getContext());
        int i = 0;
        this.i = 0;
        this.f1066j = new LinkedHashSet();
        this.f1078v = new l(this);
        m mVar = new m(this);
        this.f1076t = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f1060a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, GravityCompat.END));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f1061b = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButtonA = a(this, layoutInflaterFrom, R.id.text_input_error_icon);
        this.f1062c = checkableImageButtonA;
        CheckableImageButton checkableImageButtonA2 = a(frameLayout, layoutInflaterFrom, R.id.text_input_end_icon);
        this.f1065g = checkableImageButtonA2;
        this.h = new o(this, c0182l);
        C0390b0 c0390b0 = new C0390b0(getContext(), null);
        this.f1073q = c0390b0;
        TypedArray typedArray = (TypedArray) c0182l.f544c;
        if (typedArray.hasValue(38)) {
            this.d = Z0.i.w(getContext(), c0182l, 38);
        }
        if (typedArray.hasValue(39)) {
            this.f1063e = M0.m.i(typedArray.getInt(39, -1), null);
        }
        if (typedArray.hasValue(37)) {
            i(c0182l.h(37));
        }
        checkableImageButtonA.setContentDescription(getResources().getText(R.string.error_icon_content_description));
        WeakHashMap weakHashMap = S.f493a;
        checkableImageButtonA.setImportantForAccessibility(2);
        checkableImageButtonA.setClickable(false);
        checkableImageButtonA.setPressable(false);
        checkableImageButtonA.setFocusable(false);
        if (!typedArray.hasValue(53)) {
            if (typedArray.hasValue(32)) {
                this.f1067k = Z0.i.w(getContext(), c0182l, 32);
            }
            if (typedArray.hasValue(33)) {
                this.f1068l = M0.m.i(typedArray.getInt(33, -1), null);
            }
        }
        if (typedArray.hasValue(30)) {
            g(typedArray.getInt(30, 0));
            if (typedArray.hasValue(27) && checkableImageButtonA2.getContentDescription() != (text = typedArray.getText(27))) {
                checkableImageButtonA2.setContentDescription(text);
            }
            checkableImageButtonA2.setCheckable(typedArray.getBoolean(26, true));
        } else if (typedArray.hasValue(53)) {
            if (typedArray.hasValue(54)) {
                this.f1067k = Z0.i.w(getContext(), c0182l, 54);
            }
            if (typedArray.hasValue(55)) {
                this.f1068l = M0.m.i(typedArray.getInt(55, -1), null);
            }
            g(typedArray.getBoolean(53, false) ? 1 : 0);
            CharSequence text2 = typedArray.getText(51);
            if (checkableImageButtonA2.getContentDescription() != text2) {
                checkableImageButtonA2.setContentDescription(text2);
            }
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(29, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (dimensionPixelSize != this.f1069m) {
            this.f1069m = dimensionPixelSize;
            checkableImageButtonA2.setMinimumWidth(dimensionPixelSize);
            checkableImageButtonA2.setMinimumHeight(dimensionPixelSize);
            checkableImageButtonA.setMinimumWidth(dimensionPixelSize);
            checkableImageButtonA.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray.hasValue(31)) {
            ImageView.ScaleType scaleTypeN = U.t.n(typedArray.getInt(31, -1));
            this.f1070n = scaleTypeN;
            checkableImageButtonA2.setScaleType(scaleTypeN);
            checkableImageButtonA.setScaleType(scaleTypeN);
        }
        c0390b0.setVisibility(8);
        c0390b0.setId(R.id.textinput_suffix_text);
        c0390b0.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        c0390b0.setAccessibilityLiveRegion(1);
        c0390b0.setTextAppearance(typedArray.getResourceId(72, 0));
        if (typedArray.hasValue(73)) {
            c0390b0.setTextColor(c0182l.g(73));
        }
        CharSequence text3 = typedArray.getText(71);
        this.f1072p = TextUtils.isEmpty(text3) ? null : text3;
        c0390b0.setText(text3);
        n();
        frameLayout.addView(checkableImageButtonA2);
        addView(c0390b0);
        addView(frameLayout);
        addView(checkableImageButtonA);
        textInputLayout.f2216e0.add(mVar);
        if (textInputLayout.d != null) {
            mVar.a(textInputLayout);
        }
        addOnAttachStateChangeListener(new n(i, this));
    }

    public final CheckableImageButton a(ViewGroup viewGroup, LayoutInflater layoutInflater, int i) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(R.layout.design_text_input_end_icon, viewGroup, false);
        checkableImageButton.setId(i);
        if (Z0.i.J(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        return checkableImageButton;
    }

    public final q b() {
        q fVar;
        int i = this.i;
        o oVar = this.h;
        SparseArray sparseArray = oVar.f1057a;
        q qVar = (q) sparseArray.get(i);
        if (qVar != null) {
            return qVar;
        }
        p pVar = oVar.f1058b;
        if (i == -1) {
            fVar = new f(pVar, 0);
        } else if (i == 0) {
            fVar = new f(pVar, 1);
        } else if (i == 1) {
            fVar = new x(pVar, oVar.d);
        } else if (i == 2) {
            fVar = new e(pVar);
        } else {
            if (i != 3) {
                throw new IllegalArgumentException(D.f.b("Invalid end icon mode: ", i));
            }
            fVar = new k(pVar);
        }
        sparseArray.append(i, fVar);
        return fVar;
    }

    public final int c() {
        int marginStart;
        if (d() || e()) {
            CheckableImageButton checkableImageButton = this.f1065g;
            marginStart = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginStart() + checkableImageButton.getMeasuredWidth();
        } else {
            marginStart = 0;
        }
        WeakHashMap weakHashMap = S.f493a;
        return this.f1073q.getPaddingEnd() + getPaddingEnd() + marginStart;
    }

    public final boolean d() {
        return this.f1061b.getVisibility() == 0 && this.f1065g.getVisibility() == 0;
    }

    public final boolean e() {
        return this.f1062c.getVisibility() == 0;
    }

    public final void f(boolean z2) {
        boolean z3;
        boolean zIsActivated;
        boolean z4;
        q qVarB = b();
        boolean zK = qVarB.k();
        CheckableImageButton checkableImageButton = this.f1065g;
        boolean z5 = true;
        if (!zK || (z4 = checkableImageButton.d) == qVarB.l()) {
            z3 = false;
        } else {
            checkableImageButton.setChecked(!z4);
            z3 = true;
        }
        if (!(qVarB instanceof k) || (zIsActivated = checkableImageButton.isActivated()) == qVarB.j()) {
            z5 = z3;
        } else {
            checkableImageButton.setActivated(!zIsActivated);
        }
        if (z2 || z5) {
            U.t.V(this.f1060a, checkableImageButton, this.f1067k);
        }
    }

    public final void g(int i) {
        if (this.i == i) {
            return;
        }
        q qVarB = b();
        Q.b bVar = this.f1077u;
        AccessibilityManager accessibilityManager = this.f1076t;
        if (bVar != null && accessibilityManager != null) {
            accessibilityManager.removeTouchExplorationStateChangeListener(new M.b(bVar));
        }
        this.f1077u = null;
        qVarB.s();
        this.i = i;
        Iterator it = this.f1066j.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
        h(i != 0);
        q qVarB2 = b();
        int iD = this.h.f1059c;
        if (iD == 0) {
            iD = qVarB2.d();
        }
        Drawable drawableU = iD != 0 ? U.t.u(getContext(), iD) : null;
        CheckableImageButton checkableImageButton = this.f1065g;
        checkableImageButton.setImageDrawable(drawableU);
        TextInputLayout textInputLayout = this.f1060a;
        if (drawableU != null) {
            U.t.h(textInputLayout, checkableImageButton, this.f1067k, this.f1068l);
            U.t.V(textInputLayout, checkableImageButton, this.f1067k);
        }
        int iC = qVarB2.c();
        CharSequence text = iC != 0 ? getResources().getText(iC) : null;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
        checkableImageButton.setCheckable(qVarB2.k());
        if (!qVarB2.i(textInputLayout.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + textInputLayout.getBoxBackgroundMode() + " is not supported by the end icon mode " + i);
        }
        qVarB2.r();
        Q.b bVarH = qVarB2.h();
        this.f1077u = bVarH;
        if (bVarH != null && accessibilityManager != null) {
            WeakHashMap weakHashMap = S.f493a;
            if (isAttachedToWindow()) {
                accessibilityManager.addTouchExplorationStateChangeListener(new M.b(this.f1077u));
            }
        }
        View.OnClickListener onClickListenerF = qVarB2.f();
        View.OnLongClickListener onLongClickListener = this.f1071o;
        checkableImageButton.setOnClickListener(onClickListenerF);
        U.t.b0(checkableImageButton, onLongClickListener);
        EditText editText = this.f1075s;
        if (editText != null) {
            qVarB2.m(editText);
            j(qVarB2);
        }
        U.t.h(textInputLayout, checkableImageButton, this.f1067k, this.f1068l);
        f(true);
    }

    public final void h(boolean z2) {
        if (d() != z2) {
            this.f1065g.setVisibility(z2 ? 0 : 8);
            k();
            m();
            this.f1060a.q();
        }
    }

    public final void i(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f1062c;
        checkableImageButton.setImageDrawable(drawable);
        l();
        U.t.h(this.f1060a, checkableImageButton, this.d, this.f1063e);
    }

    public final void j(q qVar) {
        if (this.f1075s == null) {
            return;
        }
        if (qVar.e() != null) {
            this.f1075s.setOnFocusChangeListener(qVar.e());
        }
        if (qVar.g() != null) {
            this.f1065g.setOnFocusChangeListener(qVar.g());
        }
    }

    public final void k() {
        this.f1061b.setVisibility((this.f1065g.getVisibility() != 0 || e()) ? 8 : 0);
        setVisibility((d() || e() || ((this.f1072p == null || this.f1074r) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    public final void l() {
        CheckableImageButton checkableImageButton = this.f1062c;
        Drawable drawable = checkableImageButton.getDrawable();
        TextInputLayout textInputLayout = this.f1060a;
        checkableImageButton.setVisibility((drawable != null && textInputLayout.f2223j.f1102q && textInputLayout.m()) ? 0 : 8);
        k();
        m();
        if (this.i != 0) {
            return;
        }
        textInputLayout.q();
    }

    public final void m() {
        int paddingEnd;
        TextInputLayout textInputLayout = this.f1060a;
        if (textInputLayout.d == null) {
            return;
        }
        if (d() || e()) {
            paddingEnd = 0;
        } else {
            EditText editText = textInputLayout.d;
            WeakHashMap weakHashMap = S.f493a;
            paddingEnd = editText.getPaddingEnd();
        }
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int paddingTop = textInputLayout.d.getPaddingTop();
        int paddingBottom = textInputLayout.d.getPaddingBottom();
        WeakHashMap weakHashMap2 = S.f493a;
        this.f1073q.setPaddingRelative(dimensionPixelSize, paddingTop, paddingEnd, paddingBottom);
    }

    public final void n() {
        C0390b0 c0390b0 = this.f1073q;
        int visibility = c0390b0.getVisibility();
        int i = (this.f1072p == null || this.f1074r) ? 8 : 0;
        if (visibility != i) {
            b().p(i == 0);
        }
        k();
        c0390b0.setVisibility(i);
        this.f1060a.q();
    }
}
