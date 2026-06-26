package l;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.camera.com.R;

/* JADX INFO: renamed from: l.I, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0355I extends SeekBar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0357J f3162a;

    public C0355I(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.seekBarStyle);
        AbstractC0370P0.a(this, getContext());
        C0357J c0357j = new C0357J(this);
        this.f3162a = c0357j;
        c0357j.e(attributeSet, R.attr.seekBarStyle);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C0357J c0357j = this.f3162a;
        Drawable drawable = c0357j.f3165f;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        C0355I c0355i = c0357j.f3164e;
        if (drawable.setState(c0355i.getDrawableState())) {
            c0355i.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f3162a.f3165f;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f3162a.j(canvas);
    }
}
