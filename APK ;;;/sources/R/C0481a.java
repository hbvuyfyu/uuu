package r;

import L.C0182l;
import java.util.Arrays;

/* JADX INFO: renamed from: r.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0481a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0482b f3735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0182l f3736c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3734a = 0;
    public int d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f3737e = new int[8];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f3738f = new int[8];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f3739g = new float[8];
    public int h = -1;
    public int i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3740j = false;

    public C0481a(C0482b c0482b, C0182l c0182l) {
        this.f3735b = c0482b;
        this.f3736c = c0182l;
    }

    public final void a(C0486f c0486f, float f2, boolean z2) {
        if (f2 <= -0.001f || f2 >= 0.001f) {
            int i = this.h;
            C0482b c0482b = this.f3735b;
            if (i == -1) {
                this.h = 0;
                this.f3739g[0] = f2;
                this.f3737e[0] = c0486f.f3763b;
                this.f3738f[0] = -1;
                c0486f.f3769k++;
                c0486f.a(c0482b);
                this.f3734a++;
                if (this.f3740j) {
                    return;
                }
                int i2 = this.i + 1;
                this.i = i2;
                int[] iArr = this.f3737e;
                if (i2 >= iArr.length) {
                    this.f3740j = true;
                    this.i = iArr.length - 1;
                    return;
                }
                return;
            }
            int i3 = -1;
            for (int i4 = 0; i != -1 && i4 < this.f3734a; i4++) {
                int i5 = this.f3737e[i];
                int i6 = c0486f.f3763b;
                if (i5 == i6) {
                    float[] fArr = this.f3739g;
                    float f3 = fArr[i] + f2;
                    if (f3 > -0.001f && f3 < 0.001f) {
                        f3 = 0.0f;
                    }
                    fArr[i] = f3;
                    if (f3 == 0.0f) {
                        if (i == this.h) {
                            this.h = this.f3738f[i];
                        } else {
                            int[] iArr2 = this.f3738f;
                            iArr2[i3] = iArr2[i];
                        }
                        if (z2) {
                            c0486f.b(c0482b);
                        }
                        if (this.f3740j) {
                            this.i = i;
                        }
                        c0486f.f3769k--;
                        this.f3734a--;
                        return;
                    }
                    return;
                }
                if (i5 < i6) {
                    i3 = i;
                }
                i = this.f3738f[i];
            }
            int length = this.i;
            int i7 = length + 1;
            if (this.f3740j) {
                int[] iArr3 = this.f3737e;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i7;
            }
            int[] iArr4 = this.f3737e;
            if (length >= iArr4.length && this.f3734a < iArr4.length) {
                int i8 = 0;
                while (true) {
                    int[] iArr5 = this.f3737e;
                    if (i8 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i8] == -1) {
                        length = i8;
                        break;
                    }
                    i8++;
                }
            }
            int[] iArr6 = this.f3737e;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i9 = this.d * 2;
                this.d = i9;
                this.f3740j = false;
                this.i = length - 1;
                this.f3739g = Arrays.copyOf(this.f3739g, i9);
                this.f3737e = Arrays.copyOf(this.f3737e, this.d);
                this.f3738f = Arrays.copyOf(this.f3738f, this.d);
            }
            this.f3737e[length] = c0486f.f3763b;
            this.f3739g[length] = f2;
            if (i3 != -1) {
                int[] iArr7 = this.f3738f;
                iArr7[length] = iArr7[i3];
                iArr7[i3] = length;
            } else {
                this.f3738f[length] = this.h;
                this.h = length;
            }
            c0486f.f3769k++;
            c0486f.a(c0482b);
            this.f3734a++;
            if (!this.f3740j) {
                this.i++;
            }
            int i10 = this.i;
            int[] iArr8 = this.f3737e;
            if (i10 >= iArr8.length) {
                this.f3740j = true;
                this.i = iArr8.length - 1;
            }
        }
    }

    public final void b() {
        int i = this.h;
        for (int i2 = 0; i != -1 && i2 < this.f3734a; i2++) {
            C0486f c0486f = ((C0486f[]) this.f3736c.d)[this.f3737e[i]];
            if (c0486f != null) {
                c0486f.b(this.f3735b);
            }
            i = this.f3738f[i];
        }
        this.h = -1;
        this.i = -1;
        this.f3740j = false;
        this.f3734a = 0;
    }

    public final float c(C0486f c0486f) {
        int i = this.h;
        for (int i2 = 0; i != -1 && i2 < this.f3734a; i2++) {
            if (this.f3737e[i] == c0486f.f3763b) {
                return this.f3739g[i];
            }
            i = this.f3738f[i];
        }
        return 0.0f;
    }

    public final int d() {
        return this.f3734a;
    }

    public final C0486f e(int i) {
        int i2 = this.h;
        for (int i3 = 0; i2 != -1 && i3 < this.f3734a; i3++) {
            if (i3 == i) {
                return ((C0486f[]) this.f3736c.d)[this.f3737e[i2]];
            }
            i2 = this.f3738f[i2];
        }
        return null;
    }

    public final float f(int i) {
        int i2 = this.h;
        for (int i3 = 0; i2 != -1 && i3 < this.f3734a; i3++) {
            if (i3 == i) {
                return this.f3739g[i2];
            }
            i2 = this.f3738f[i2];
        }
        return 0.0f;
    }

    public final void g(C0486f c0486f, float f2) {
        if (f2 == 0.0f) {
            h(c0486f, true);
            return;
        }
        int i = this.h;
        C0482b c0482b = this.f3735b;
        if (i == -1) {
            this.h = 0;
            this.f3739g[0] = f2;
            this.f3737e[0] = c0486f.f3763b;
            this.f3738f[0] = -1;
            c0486f.f3769k++;
            c0486f.a(c0482b);
            this.f3734a++;
            if (this.f3740j) {
                return;
            }
            int i2 = this.i + 1;
            this.i = i2;
            int[] iArr = this.f3737e;
            if (i2 >= iArr.length) {
                this.f3740j = true;
                this.i = iArr.length - 1;
                return;
            }
            return;
        }
        int i3 = -1;
        for (int i4 = 0; i != -1 && i4 < this.f3734a; i4++) {
            int i5 = this.f3737e[i];
            int i6 = c0486f.f3763b;
            if (i5 == i6) {
                this.f3739g[i] = f2;
                return;
            }
            if (i5 < i6) {
                i3 = i;
            }
            i = this.f3738f[i];
        }
        int length = this.i;
        int i7 = length + 1;
        if (this.f3740j) {
            int[] iArr2 = this.f3737e;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i7;
        }
        int[] iArr3 = this.f3737e;
        if (length >= iArr3.length && this.f3734a < iArr3.length) {
            int i8 = 0;
            while (true) {
                int[] iArr4 = this.f3737e;
                if (i8 >= iArr4.length) {
                    break;
                }
                if (iArr4[i8] == -1) {
                    length = i8;
                    break;
                }
                i8++;
            }
        }
        int[] iArr5 = this.f3737e;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i9 = this.d * 2;
            this.d = i9;
            this.f3740j = false;
            this.i = length - 1;
            this.f3739g = Arrays.copyOf(this.f3739g, i9);
            this.f3737e = Arrays.copyOf(this.f3737e, this.d);
            this.f3738f = Arrays.copyOf(this.f3738f, this.d);
        }
        this.f3737e[length] = c0486f.f3763b;
        this.f3739g[length] = f2;
        if (i3 != -1) {
            int[] iArr6 = this.f3738f;
            iArr6[length] = iArr6[i3];
            iArr6[i3] = length;
        } else {
            this.f3738f[length] = this.h;
            this.h = length;
        }
        c0486f.f3769k++;
        c0486f.a(c0482b);
        int i10 = this.f3734a + 1;
        this.f3734a = i10;
        if (!this.f3740j) {
            this.i++;
        }
        int[] iArr7 = this.f3737e;
        if (i10 >= iArr7.length) {
            this.f3740j = true;
        }
        if (this.i >= iArr7.length) {
            this.f3740j = true;
            this.i = iArr7.length - 1;
        }
    }

    public final float h(C0486f c0486f, boolean z2) {
        int i = this.h;
        if (i == -1) {
            return 0.0f;
        }
        int i2 = 0;
        int i3 = -1;
        while (i != -1 && i2 < this.f3734a) {
            if (this.f3737e[i] == c0486f.f3763b) {
                if (i == this.h) {
                    this.h = this.f3738f[i];
                } else {
                    int[] iArr = this.f3738f;
                    iArr[i3] = iArr[i];
                }
                if (z2) {
                    c0486f.b(this.f3735b);
                }
                c0486f.f3769k--;
                this.f3734a--;
                this.f3737e[i] = -1;
                if (this.f3740j) {
                    this.i = i;
                }
                return this.f3739g[i];
            }
            i2++;
            i3 = i;
            i = this.f3738f[i];
        }
        return 0.0f;
    }

    public final String toString() {
        int i = this.h;
        String str = "";
        for (int i2 = 0; i != -1 && i2 < this.f3734a; i2++) {
            str = (D.f.c(str, " -> ") + this.f3739g[i] + " : ") + ((C0486f[]) this.f3736c.d)[this.f3737e[i]];
            i = this.f3738f[i];
        }
        return str;
    }
}
