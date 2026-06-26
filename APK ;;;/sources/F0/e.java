package F0;

import com.google.android.material.carousel.CarouselLayoutManager;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CarouselLayoutManager f337c;

    public e(int i) {
        this.f335a = i;
    }

    public final int a() {
        switch (this.f336b) {
            case 0:
                return 0;
            default:
                CarouselLayoutManager carouselLayoutManager = this.f337c;
                if (carouselLayoutManager.B0()) {
                    return carouselLayoutManager.f3446n;
                }
                return 0;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(CarouselLayoutManager carouselLayoutManager, int i) {
        this(1);
        this.f336b = i;
        switch (i) {
            case 1:
                this.f337c = carouselLayoutManager;
                this(0);
                break;
            default:
                this.f337c = carouselLayoutManager;
                break;
        }
    }
}
