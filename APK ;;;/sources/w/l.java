package w;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f4309c;
    public float d;

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r.f4332g);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == 1) {
                this.f4309c = typedArrayObtainStyledAttributes.getFloat(index, this.f4309c);
            } else if (index == 0) {
                int i2 = typedArrayObtainStyledAttributes.getInt(index, this.f4307a);
                this.f4307a = i2;
                this.f4307a = n.d[i2];
            } else if (index == 4) {
                this.f4308b = typedArrayObtainStyledAttributes.getInt(index, this.f4308b);
            } else if (index == 3) {
                this.d = typedArrayObtainStyledAttributes.getFloat(index, this.d);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
