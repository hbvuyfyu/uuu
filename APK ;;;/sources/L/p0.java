package L;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public abstract class p0 extends o0 {
    public p0(u0 u0Var, WindowInsets windowInsets) {
        super(u0Var, windowInsets);
    }

    @Override // L.s0
    public u0 a() {
        return u0.f(null, this.f554c.consumeDisplayCutout());
    }

    @Override // L.s0
    public C0180j e() {
        DisplayCutout displayCutout = this.f554c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new C0180j(displayCutout);
    }

    @Override // L.s0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) obj;
        return Objects.equals(this.f554c, p0Var.f554c) && Objects.equals(this.f557g, p0Var.f557g);
    }

    @Override // L.s0
    public int hashCode() {
        return this.f554c.hashCode();
    }
}
