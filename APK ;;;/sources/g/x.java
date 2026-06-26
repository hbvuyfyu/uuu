package g;

import L.C0182l;
import Y.AbstractC0206g;
import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import java.util.Calendar;

/* JADX INFO: loaded from: classes2.dex */
public final class x extends AbstractC0206g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2752c = 1;
    public final /* synthetic */ B d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f2753e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(B b2, C0182l c0182l) {
        super(b2);
        this.d = b2;
        this.f2753e = c0182l;
    }

    @Override // Y.AbstractC0206g
    public final IntentFilter e() {
        switch (this.f2752c) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            default:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.TIME_SET");
                intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter2.addAction("android.intent.action.TIME_TICK");
                return intentFilter2;
        }
    }

    @Override // Y.AbstractC0206g
    public final int f() {
        Location location;
        boolean z2;
        long j2;
        switch (this.f2752c) {
            case 0:
                return t.a((PowerManager) this.f2753e) ? 2 : 1;
            default:
                C0182l c0182l = (C0182l) this.f2753e;
                I i = (I) c0182l.d;
                if (i.f2659b <= System.currentTimeMillis()) {
                    Context context = (Context) c0182l.f543b;
                    int iK = Z0.i.k(context, "android.permission.ACCESS_COARSE_LOCATION");
                    Location lastKnownLocation = null;
                    LocationManager locationManager = (LocationManager) c0182l.f544c;
                    if (iK == 0) {
                        try {
                        } catch (Exception e2) {
                            Log.d("TwilightManager", "Failed to get last known location", e2);
                        }
                        Location lastKnownLocation2 = locationManager.isProviderEnabled("network") ? locationManager.getLastKnownLocation("network") : null;
                        location = lastKnownLocation2;
                    } else {
                        location = null;
                    }
                    if (Z0.i.k(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                        try {
                            if (locationManager.isProviderEnabled("gps")) {
                                lastKnownLocation = locationManager.getLastKnownLocation("gps");
                            }
                        } catch (Exception e3) {
                            Log.d("TwilightManager", "Failed to get last known location", e3);
                        }
                    }
                    if (lastKnownLocation == null || location == null ? lastKnownLocation != null : lastKnownLocation.getTime() > location.getTime()) {
                        location = lastKnownLocation;
                    }
                    if (location != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (H.d == null) {
                            H.d = new H();
                        }
                        H h = H.d;
                        h.a(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
                        h.a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
                        z2 = h.f2657c == 1;
                        long j3 = h.f2656b;
                        long j4 = h.f2655a;
                        h.a(86400000 + jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
                        long j5 = h.f2656b;
                        if (j3 == -1 || j4 == -1) {
                            j2 = jCurrentTimeMillis + 43200000;
                        } else {
                            if (jCurrentTimeMillis <= j4) {
                                j5 = jCurrentTimeMillis > j3 ? j4 : j3;
                            }
                            j2 = j5 + 60000;
                        }
                        i.f2658a = z2;
                        i.f2659b = j2;
                    } else {
                        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                        int i2 = Calendar.getInstance().get(11);
                        if (i2 < 6 || i2 >= 22) {
                            z2 = true;
                        }
                    }
                    break;
                } else {
                    z2 = i.f2658a;
                }
                return z2 ? 2 : 1;
        }
    }

    @Override // Y.AbstractC0206g
    public final void i() {
        switch (this.f2752c) {
            case 0:
                this.d.k(true, true);
                break;
            default:
                this.d.k(true, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(B b2, Context context) {
        super(b2);
        this.d = b2;
        this.f2753e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }
}
