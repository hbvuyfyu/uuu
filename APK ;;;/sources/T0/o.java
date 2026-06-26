package T0;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f913c;

    public o(q qVar, float f2, float f3) {
        this.f911a = qVar;
        this.f912b = f2;
        this.f913c = f3;
    }

    public final float a() {
        q qVar = this.f911a;
        return (float) Math.toDegrees(Math.atan((qVar.f920c - this.f913c) / (qVar.f919b - this.f912b)));
    }
}
