package T0;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f882a;

    public h(float f2) {
        this.f882a = f2;
    }

    @Override // T0.c
    public final float a(RectF rectF) {
        return Math.min(rectF.width(), rectF.height()) * this.f882a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && this.f882a == ((h) obj).f882a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f882a)});
    }
}
