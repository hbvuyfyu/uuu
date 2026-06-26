package n0;

/* JADX INFO: loaded from: classes2.dex */
public final class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3471c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3472e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3473f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3474g;
    public boolean h;
    public boolean i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3475j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f3476k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3477l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f3478m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3479n;

    public final void a(int i) {
        if ((this.d & i) != 0) {
            return;
        }
        throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i) + " but it is " + Integer.toBinaryString(this.d));
    }

    public final int b() {
        return this.f3474g ? this.f3470b - this.f3471c : this.f3472e;
    }

    public final String toString() {
        return "State{mTargetPosition=" + this.f3469a + ", mData=null, mItemCount=" + this.f3472e + ", mIsMeasuring=" + this.i + ", mPreviousLayoutItemCount=" + this.f3470b + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f3471c + ", mStructureChanged=" + this.f3473f + ", mInPreLayout=" + this.f3474g + ", mRunSimpleAnimations=" + this.f3475j + ", mRunPredictiveAnimations=" + this.f3476k + '}';
    }
}
