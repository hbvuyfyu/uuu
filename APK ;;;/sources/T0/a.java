package T0;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f845a;

    public a(float f2) {
        this.f845a = f2;
    }

    @Override // T0.c
    public final float a(RectF rectF) {
        return this.f845a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f845a == ((a) obj).f845a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f845a)});
    }
}
