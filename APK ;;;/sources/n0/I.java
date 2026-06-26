package n0;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes2.dex */
public class I extends ViewGroup.MarginLayoutParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public W f3448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f3449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3450c;
    public boolean d;

    public I(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3449b = new Rect();
        this.f3450c = true;
        this.d = false;
    }

    public I(int i, int i2) {
        super(i, i2);
        this.f3449b = new Rect();
        this.f3450c = true;
        this.d = false;
    }

    public I(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f3449b = new Rect();
        this.f3450c = true;
        this.d = false;
    }

    public I(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f3449b = new Rect();
        this.f3450c = true;
        this.d = false;
    }

    public I(I i) {
        super((ViewGroup.LayoutParams) i);
        this.f3449b = new Rect();
        this.f3450c = true;
        this.d = false;
    }
}
