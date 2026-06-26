package R;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f786c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f787e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f788f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f789g;
    public float h;
    public int i;

    public final float a(long j2) {
        if (j2 < this.f787e) {
            return 0.0f;
        }
        long j3 = this.f789g;
        if (j3 < 0 || j2 < j3) {
            return g.b((j2 - r0) / this.f784a, 0.0f, 1.0f) * 0.5f;
        }
        float f2 = this.h;
        return (g.b((j2 - j3) / this.i, 0.0f, 1.0f) * f2) + (1.0f - f2);
    }
}
