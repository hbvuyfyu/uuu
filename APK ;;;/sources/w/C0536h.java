package w;

import java.util.Arrays;

/* JADX INFO: renamed from: w.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0536h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f4223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f4224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4225c;
    public int[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f4226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4227f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[] f4228g;
    public String[] h;
    public int i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f4229j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean[] f4230k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f4231l;

    public final void a(int i, float f2) {
        int i2 = this.f4227f;
        int[] iArr = this.d;
        if (i2 >= iArr.length) {
            this.d = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f4226e;
            this.f4226e = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.d;
        int i3 = this.f4227f;
        iArr2[i3] = i;
        float[] fArr2 = this.f4226e;
        this.f4227f = i3 + 1;
        fArr2[i3] = f2;
    }

    public final void b(int i, int i2) {
        int i3 = this.f4225c;
        int[] iArr = this.f4223a;
        if (i3 >= iArr.length) {
            this.f4223a = Arrays.copyOf(iArr, iArr.length * 2);
            int[] iArr2 = this.f4224b;
            this.f4224b = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f4223a;
        int i4 = this.f4225c;
        iArr3[i4] = i;
        int[] iArr4 = this.f4224b;
        this.f4225c = i4 + 1;
        iArr4[i4] = i2;
    }

    public final void c(int i, boolean z2) {
        int i2 = this.f4231l;
        int[] iArr = this.f4229j;
        if (i2 >= iArr.length) {
            this.f4229j = Arrays.copyOf(iArr, iArr.length * 2);
            boolean[] zArr = this.f4230k;
            this.f4230k = Arrays.copyOf(zArr, zArr.length * 2);
        }
        int[] iArr2 = this.f4229j;
        int i3 = this.f4231l;
        iArr2[i3] = i;
        boolean[] zArr2 = this.f4230k;
        this.f4231l = i3 + 1;
        zArr2[i3] = z2;
    }

    public final void d(String str, int i) {
        int i2 = this.i;
        int[] iArr = this.f4228g;
        if (i2 >= iArr.length) {
            this.f4228g = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.h;
            this.h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        }
        int[] iArr2 = this.f4228g;
        int i3 = this.i;
        iArr2[i3] = i;
        String[] strArr2 = this.h;
        this.i = i3 + 1;
        strArr2[i3] = str;
    }
}
