package W0;

import L.S;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.camera.com.R;
import com.google.android.material.textfield.TextInputLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import l.C0390b0;
import x0.AbstractC0541a;

/* JADX INFO: loaded from: classes2.dex */
public final class t {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public ColorStateList f1087A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public Typeface f1088B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1091c;
    public final TimeInterpolator d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TimeInterpolator f1092e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TimeInterpolator f1093f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f1094g;
    public final TextInputLayout h;
    public LinearLayout i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1095j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public FrameLayout f1096k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AnimatorSet f1097l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f1098m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1099n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1100o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f1101p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1102q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public C0390b0 f1103r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public CharSequence f1104s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f1105t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f1106u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ColorStateList f1107v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public CharSequence f1108w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f1109x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public C0390b0 f1110y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f1111z;

    public t(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f1094g = context;
        this.h = textInputLayout;
        this.f1098m = context.getResources().getDimensionPixelSize(R.dimen.design_textinput_caption_translate_y);
        this.f1089a = Z0.i.b0(context, R.attr.motionDurationShort4, 217);
        this.f1090b = Z0.i.b0(context, R.attr.motionDurationMedium4, 167);
        this.f1091c = Z0.i.b0(context, R.attr.motionDurationShort4, 167);
        this.d = Z0.i.c0(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, AbstractC0541a.d);
        LinearInterpolator linearInterpolator = AbstractC0541a.f4379a;
        this.f1092e = Z0.i.c0(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, linearInterpolator);
        this.f1093f = Z0.i.c0(context, R.attr.motionEasingLinearInterpolator, linearInterpolator);
    }

    public final void a(C0390b0 c0390b0, int i) {
        if (this.i == null && this.f1096k == null) {
            Context context = this.f1094g;
            LinearLayout linearLayout = new LinearLayout(context);
            this.i = linearLayout;
            linearLayout.setOrientation(0);
            LinearLayout linearLayout2 = this.i;
            TextInputLayout textInputLayout = this.h;
            textInputLayout.addView(linearLayout2, -1, -2);
            this.f1096k = new FrameLayout(context);
            this.i.addView(this.f1096k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (textInputLayout.getEditText() != null) {
                b();
            }
        }
        if (i == 0 || i == 1) {
            this.f1096k.setVisibility(0);
            this.f1096k.addView(c0390b0);
        } else {
            this.i.addView(c0390b0, new LinearLayout.LayoutParams(-2, -2));
        }
        this.i.setVisibility(0);
        this.f1095j++;
    }

    public final void b() {
        if (this.i != null) {
            TextInputLayout textInputLayout = this.h;
            if (textInputLayout.getEditText() != null) {
                EditText editText = textInputLayout.getEditText();
                Context context = this.f1094g;
                boolean zJ = Z0.i.J(context);
                LinearLayout linearLayout = this.i;
                WeakHashMap weakHashMap = S.f493a;
                int paddingStart = editText.getPaddingStart();
                if (zJ) {
                    paddingStart = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_default_padding_top);
                if (zJ) {
                    dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_top);
                }
                int paddingEnd = editText.getPaddingEnd();
                if (zJ) {
                    paddingEnd = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                linearLayout.setPaddingRelative(paddingStart, dimensionPixelSize, paddingEnd, 0);
            }
        }
    }

    public final void c() {
        AnimatorSet animatorSet = this.f1097l;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public final void d(ArrayList arrayList, boolean z2, C0390b0 c0390b0, int i, int i2, int i3) {
        if (c0390b0 == null || !z2) {
            return;
        }
        if (i == i3 || i == i2) {
            boolean z3 = i3 == i;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c0390b0, (Property<C0390b0, Float>) View.ALPHA, z3 ? 1.0f : 0.0f);
            int i4 = this.f1091c;
            objectAnimatorOfFloat.setDuration(z3 ? this.f1090b : i4);
            objectAnimatorOfFloat.setInterpolator(z3 ? this.f1092e : this.f1093f);
            if (i == i3 && i2 != 0) {
                objectAnimatorOfFloat.setStartDelay(i4);
            }
            arrayList.add(objectAnimatorOfFloat);
            if (i3 != i || i2 == 0) {
                return;
            }
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(c0390b0, (Property<C0390b0, Float>) View.TRANSLATION_Y, -this.f1098m, 0.0f);
            objectAnimatorOfFloat2.setDuration(this.f1089a);
            objectAnimatorOfFloat2.setInterpolator(this.d);
            objectAnimatorOfFloat2.setStartDelay(i4);
            arrayList.add(objectAnimatorOfFloat2);
        }
    }

    public final TextView e(int i) {
        if (i == 1) {
            return this.f1103r;
        }
        if (i != 2) {
            return null;
        }
        return this.f1110y;
    }

    public final void f() {
        this.f1101p = null;
        c();
        if (this.f1099n == 1) {
            if (!this.f1109x || TextUtils.isEmpty(this.f1108w)) {
                this.f1100o = 0;
            } else {
                this.f1100o = 2;
            }
        }
        i(this.f1099n, this.f1100o, h(this.f1103r, ""));
    }

    public final void g(C0390b0 c0390b0, int i) {
        FrameLayout frameLayout;
        LinearLayout linearLayout = this.i;
        if (linearLayout == null) {
            return;
        }
        if ((i == 0 || i == 1) && (frameLayout = this.f1096k) != null) {
            frameLayout.removeView(c0390b0);
        } else {
            linearLayout.removeView(c0390b0);
        }
        int i2 = this.f1095j - 1;
        this.f1095j = i2;
        LinearLayout linearLayout2 = this.i;
        if (i2 == 0) {
            linearLayout2.setVisibility(8);
        }
    }

    public final boolean h(C0390b0 c0390b0, CharSequence charSequence) {
        WeakHashMap weakHashMap = S.f493a;
        TextInputLayout textInputLayout = this.h;
        if (textInputLayout.isLaidOut() && textInputLayout.isEnabled()) {
            return (this.f1100o == this.f1099n && c0390b0 != null && TextUtils.equals(c0390b0.getText(), charSequence)) ? false : true;
        }
        return false;
    }

    public final void i(int i, int i2, boolean z2) {
        TextView textViewE;
        TextView textViewE2;
        t tVar = this;
        if (i == i2) {
            return;
        }
        if (z2) {
            AnimatorSet animatorSet = new AnimatorSet();
            tVar.f1097l = animatorSet;
            ArrayList arrayList = new ArrayList();
            tVar.d(arrayList, tVar.f1109x, tVar.f1110y, 2, i, i2);
            tVar.d(arrayList, tVar.f1102q, tVar.f1103r, 1, i, i2);
            int size = arrayList.size();
            long jMax = 0;
            for (int i3 = 0; i3 < size; i3++) {
                Animator animator = (Animator) arrayList.get(i3);
                jMax = Math.max(jMax, animator.getDuration() + animator.getStartDelay());
            }
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 0);
            valueAnimatorOfInt.setDuration(jMax);
            arrayList.add(0, valueAnimatorOfInt);
            animatorSet.playTogether(arrayList);
            r rVar = new r(this, i2, e(i), i, tVar.e(i2));
            tVar = this;
            animatorSet.addListener(rVar);
            animatorSet.start();
        } else if (i != i2) {
            if (i2 != 0 && (textViewE2 = tVar.e(i2)) != null) {
                textViewE2.setVisibility(0);
                textViewE2.setAlpha(1.0f);
            }
            if (i != 0 && (textViewE = e(i)) != null) {
                textViewE.setVisibility(4);
                if (i == 1) {
                    textViewE.setText((CharSequence) null);
                }
            }
            tVar.f1099n = i2;
        }
        TextInputLayout textInputLayout = tVar.h;
        textInputLayout.r();
        textInputLayout.u(z2, false);
        textInputLayout.x();
    }
}
