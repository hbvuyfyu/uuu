package l;

/* JADX INFO: renamed from: l.M0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0364M0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3181c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3183f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3184g;
    public boolean h;

    public final void a(int i, int i2) {
        this.f3181c = i;
        this.d = i2;
        this.h = true;
        if (this.f3184g) {
            if (i2 != Integer.MIN_VALUE) {
                this.f3179a = i2;
            }
            if (i != Integer.MIN_VALUE) {
                this.f3180b = i;
                return;
            }
            return;
        }
        if (i != Integer.MIN_VALUE) {
            this.f3179a = i;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.f3180b = i2;
        }
    }
}
