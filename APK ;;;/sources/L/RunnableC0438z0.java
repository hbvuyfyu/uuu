package l;

/* JADX INFO: renamed from: l.z0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC0438z0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0346D0 f3375b;

    public /* synthetic */ RunnableC0438z0(C0346D0 c0346d0, int i) {
        this.f3374a = i;
        this.f3375b = c0346d0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3374a) {
            case 0:
                C0420q0 c0420q0 = this.f3375b.f3130c;
                if (c0420q0 != null) {
                    c0420q0.setListSelectionHidden(true);
                    c0420q0.requestLayout();
                }
                break;
            default:
                C0346D0 c0346d0 = this.f3375b;
                C0420q0 c0420q02 = c0346d0.f3130c;
                if (c0420q02 != null && c0420q02.isAttachedToWindow() && c0346d0.f3130c.getCount() > c0346d0.f3130c.getChildCount() && c0346d0.f3130c.getChildCount() <= c0346d0.f3137m) {
                    c0346d0.f3150z.setInputMethodMode(2);
                    c0346d0.show();
                    break;
                }
                break;
        }
    }
}
