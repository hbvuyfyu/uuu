package W;

import U.t;
import android.text.InputFilter;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends t {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f1013e;

    public g(TextView textView) {
        this.f1013e = new f(textView);
    }

    @Override // U.t
    public final void X(boolean z2) {
        if (U.i.f941k != null) {
            this.f1013e.X(z2);
        }
    }

    @Override // U.t
    public final void Z(boolean z2) {
        boolean z3 = U.i.f941k != null;
        f fVar = this.f1013e;
        if (z3) {
            fVar.Z(z2);
        } else {
            fVar.f1012g = z2;
        }
    }

    @Override // U.t
    public final InputFilter[] w(InputFilter[] inputFilterArr) {
        return !(U.i.f941k != null) ? inputFilterArr : this.f1013e.w(inputFilterArr);
    }
}
