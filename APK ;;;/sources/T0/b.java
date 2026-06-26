package T0;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f846a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f847b;

    public b(float f2, c cVar) {
        while (cVar instanceof b) {
            cVar = ((b) cVar).f846a;
            f2 += ((b) cVar).f847b;
        }
        this.f846a = cVar;
        this.f847b = f2;
    }

    @Override // T0.c
    public final float a(RectF rectF) {
        return Math.max(0.0f, this.f846a.a(rectF) + this.f847b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f846a.equals(bVar.f846a) && this.f847b == bVar.f847b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f846a, Float.valueOf(this.f847b)});
    }
}
