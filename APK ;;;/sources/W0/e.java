package W0;

import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.EditText;
import com.camera.com.R;
import com.google.android.material.internal.CheckableImageButton;
import x0.AbstractC0541a;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1028e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1029f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TimeInterpolator f1030g;
    public final TimeInterpolator h;
    public EditText i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ViewOnClickListenerC0197a f1031j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ViewOnFocusChangeListenerC0198b f1032k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AnimatorSet f1033l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ValueAnimator f1034m;

    public e(p pVar) {
        super(pVar);
        int i = 0;
        this.f1031j = new ViewOnClickListenerC0197a(i, this);
        this.f1032k = new ViewOnFocusChangeListenerC0198b(this, i);
        this.f1028e = Z0.i.b0(pVar.getContext(), R.attr.motionDurationShort3, 100);
        this.f1029f = Z0.i.b0(pVar.getContext(), R.attr.motionDurationShort3, 150);
        this.f1030g = Z0.i.c0(pVar.getContext(), R.attr.motionEasingLinearInterpolator, AbstractC0541a.f4379a);
        this.h = Z0.i.c0(pVar.getContext(), R.attr.motionEasingEmphasizedInterpolator, AbstractC0541a.d);
    }

    @Override // W0.q
    public final void a() {
        if (this.f1080b.f1072p != null) {
            return;
        }
        t(u());
    }

    @Override // W0.q
    public final int c() {
        return R.string.clear_text_end_icon_content_description;
    }

    @Override // W0.q
    public final int d() {
        return R.drawable.mtrl_ic_cancel;
    }

    @Override // W0.q
    public final View.OnFocusChangeListener e() {
        return this.f1032k;
    }

    @Override // W0.q
    public final View.OnClickListener f() {
        return this.f1031j;
    }

    @Override // W0.q
    public final View.OnFocusChangeListener g() {
        return this.f1032k;
    }

    @Override // W0.q
    public final void m(EditText editText) {
        this.i = editText;
        this.f1079a.setEndIconVisible(u());
    }

    @Override // W0.q
    public final void p(boolean z2) {
        if (this.f1080b.f1072p == null) {
            return;
        }
        t(z2);
    }

    @Override // W0.q
    public final void r() {
        final int i = 1;
        final int i2 = 0;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.h);
        valueAnimatorOfFloat.setDuration(this.f1029f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: W0.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ e f1025b;

            {
                this.f1025b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i3 = i;
                e eVar = this.f1025b;
                eVar.getClass();
                switch (i3) {
                    case 0:
                        eVar.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = eVar.d;
                        checkableImageButton.setScaleX(fFloatValue);
                        checkableImageButton.setScaleY(fFloatValue);
                        break;
                }
            }
        });
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.f1030g;
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        int i3 = this.f1028e;
        valueAnimatorOfFloat2.setDuration(i3);
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: W0.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ e f1025b;

            {
                this.f1025b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i32 = i2;
                e eVar = this.f1025b;
                eVar.getClass();
                switch (i32) {
                    case 0:
                        eVar.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = eVar.d;
                        checkableImageButton.setScaleX(fFloatValue);
                        checkableImageButton.setScaleY(fFloatValue);
                        break;
                }
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.f1033l = animatorSet;
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        this.f1033l.addListener(new d(this, i2));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat3.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat3.setDuration(i3);
        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: W0.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ e f1025b;

            {
                this.f1025b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i32 = i2;
                e eVar = this.f1025b;
                eVar.getClass();
                switch (i32) {
                    case 0:
                        eVar.d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = eVar.d;
                        checkableImageButton.setScaleX(fFloatValue);
                        checkableImageButton.setScaleY(fFloatValue);
                        break;
                }
            }
        });
        this.f1034m = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.addListener(new d(this, i));
    }

    @Override // W0.q
    public final void s() {
        EditText editText = this.i;
        if (editText != null) {
            editText.post(new F0.b(4, this));
        }
    }

    public final void t(boolean z2) {
        boolean z3 = this.f1080b.d() == z2;
        if (z2 && !this.f1033l.isRunning()) {
            this.f1034m.cancel();
            this.f1033l.start();
            if (z3) {
                this.f1033l.end();
                return;
            }
            return;
        }
        if (z2) {
            return;
        }
        this.f1033l.cancel();
        this.f1034m.start();
        if (z3) {
            this.f1034m.end();
        }
    }

    public final boolean u() {
        EditText editText = this.i;
        if (editText != null) {
            return (editText.hasFocus() || this.d.hasFocus()) && this.i.getText().length() > 0;
        }
        return false;
    }
}
