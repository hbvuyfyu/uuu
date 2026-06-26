package d1;

import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import com.xiaomi.vlive.FloatService;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2366c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2367e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2368f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f2369g;

    public /* synthetic */ c(int i, Object obj) {
        this.f2364a = i;
        this.f2369g = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.f2364a) {
            case 0:
                int rawX = (int) motionEvent.getRawX();
                int rawY = (int) motionEvent.getRawY();
                int action = motionEvent.getAction();
                FloatService floatService = (FloatService) this.f2369g;
                if (action == 0) {
                    this.f2368f = false;
                    this.f2365b = rawX;
                    this.f2366c = rawY;
                    WindowManager.LayoutParams layoutParams = floatService.f2321c;
                    this.d = layoutParams.x;
                    this.f2367e = layoutParams.y;
                    break;
                } else if (action == 1) {
                    break;
                } else if (action == 2) {
                    int i = rawX - this.f2365b;
                    int i2 = rawY - this.f2366c;
                    if (Math.abs(i) > 5 || Math.abs(i2) > 5) {
                        this.f2368f = true;
                        WindowManager.LayoutParams layoutParams2 = floatService.f2321c;
                        layoutParams2.x = this.d + i;
                        layoutParams2.y = this.f2367e + i2;
                        floatService.f2319a.updateViewLayout(floatService.f2320b, layoutParams2);
                    }
                    break;
                }
                break;
            default:
                int rawX2 = (int) motionEvent.getRawX();
                int rawY2 = (int) motionEvent.getRawY();
                int action2 = motionEvent.getAction();
                e eVar = (e) this.f2369g;
                if (action2 == 0) {
                    this.f2368f = false;
                    this.f2365b = rawX2;
                    this.f2366c = rawY2;
                    WindowManager.LayoutParams layoutParams3 = eVar.f2374c;
                    this.d = layoutParams3.x;
                    this.f2367e = layoutParams3.y;
                    break;
                } else if (action2 == 1) {
                    break;
                } else if (action2 == 2) {
                    int i3 = rawX2 - this.f2365b;
                    int i4 = rawY2 - this.f2366c;
                    if (Math.abs(i3) > 5 || Math.abs(i4) > 5) {
                        this.f2368f = true;
                        WindowManager.LayoutParams layoutParams4 = eVar.f2374c;
                        layoutParams4.x = this.d + i3;
                        layoutParams4.y = this.f2367e + i4;
                        eVar.f2372a.updateViewLayout(eVar.f2373b, layoutParams4);
                    }
                    break;
                }
                break;
        }
        return false;
    }
}
