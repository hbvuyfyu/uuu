package l;

import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;
import f.AbstractC0283a;

/* JADX INFO: renamed from: l.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0435y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f3370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A0.c f3371b;

    public C0435y(TextView textView) {
        this.f3370a = textView;
        this.f3371b = new A0.c(textView);
    }

    public final void a(AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = this.f3370a.getContext().obtainStyledAttributes(attributeSet, AbstractC0283a.i, i, 0);
        try {
            boolean z2 = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            c(z2);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void b(boolean z2) {
        ((U.t) this.f3371b.f213b).X(z2);
    }

    public final void c(boolean z2) {
        ((U.t) this.f3371b.f213b).Z(z2);
    }
}
