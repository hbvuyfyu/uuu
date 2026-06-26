package D0;

import android.animation.ValueAnimator;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.textfield.TextInputLayout;
import n0.C0455l;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f286b;

    public /* synthetic */ c(int i, Object obj) {
        this.f285a = i;
        this.f286b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f285a) {
            case 0:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                T0.g gVar = ((BottomSheetBehavior) this.f286b).i;
                if (gVar != null) {
                    T0.f fVar = gVar.f865a;
                    if (fVar.i != fFloatValue) {
                        fVar.i = fFloatValue;
                        gVar.f868e = true;
                        gVar.invalidateSelf();
                    }
                }
                break;
            case 1:
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView textView = (TextView) this.f286b;
                textView.setScaleX(fFloatValue2);
                textView.setScaleY(fFloatValue2);
                break;
            case 2:
                ((TextInputLayout) this.f286b).v0.k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
                C0455l c0455l = (C0455l) this.f286b;
                c0455l.f3586c.setAlpha(iFloatValue);
                c0455l.d.setAlpha(iFloatValue);
                c0455l.f3599s.invalidate();
                break;
        }
    }
}
