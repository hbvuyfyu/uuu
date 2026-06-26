package L0;

import Z0.i;
import android.content.Context;
import com.camera.com.R;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f580f = (int) Math.round(5.1000000000000005d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f583c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f584e;

    public a(Context context) {
        boolean zA0 = i.a0(context, R.attr.elevationOverlayEnabled, false);
        int iT = i.t(context, R.attr.elevationOverlayColor, 0);
        int iT2 = i.t(context, R.attr.elevationOverlayAccentColor, 0);
        int iT3 = i.t(context, R.attr.colorSurface, 0);
        float f2 = context.getResources().getDisplayMetrics().density;
        this.f581a = zA0;
        this.f582b = iT;
        this.f583c = iT2;
        this.d = iT3;
        this.f584e = f2;
    }
}
