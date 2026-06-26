package l;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
import com.camera.com.R;

/* JADX INFO: renamed from: l.G, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0351G extends RatingBar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0347E f3157a;

    public C0351G(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.ratingBarStyle);
        AbstractC0370P0.a(this, getContext());
        C0347E c0347e = new C0347E(this);
        this.f3157a = c0347e;
        c0347e.e(attributeSet, R.attr.ratingBarStyle);
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Bitmap bitmap = (Bitmap) this.f3157a.f3153c;
        if (bitmap != null) {
            setMeasuredDimension(View.resolveSizeAndState(bitmap.getWidth() * getNumStars(), i, 0), getMeasuredHeight());
        }
    }
}
