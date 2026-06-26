package l;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.camera.com.R;
import k.C0334b;

/* JADX INFO: renamed from: l.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0405j extends C0341B implements InterfaceC0411m {
    public final /* synthetic */ C0409l d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0405j(C0409l c0409l, Context context) {
        super(context, null, R.attr.actionOverflowButtonStyle);
        this.d = c0409l;
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        setEnabled(true);
        c1.a(this, getContentDescription());
        setOnTouchListener(new C0334b(this, this));
    }

    @Override // l.InterfaceC0411m
    public final boolean b() {
        return false;
    }

    @Override // l.InterfaceC0411m
    public final boolean c() {
        return false;
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        playSoundEffect(0);
        this.d.o();
        return true;
    }

    @Override // android.widget.ImageView
    public final boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        Drawable drawable = getDrawable();
        Drawable background = getBackground();
        if (drawable != null && background != null) {
            int width = getWidth();
            int height = getHeight();
            int iMax = Math.max(width, height) / 2;
            int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
            int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
            E.a.f(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
        }
        return frame;
    }
}
