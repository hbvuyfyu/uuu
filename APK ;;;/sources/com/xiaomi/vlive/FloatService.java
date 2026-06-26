package com.xiaomi.vlive;

import A.g;
import U.t;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.support.v7.widget.helper.ItemTouchHelper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.ImageView;
import com.camera.com.R;
import com.xiaomi.vlive.FloatService;
import d1.b;
import d1.c;

/* JADX INFO: loaded from: classes2.dex */
public class FloatService extends Service {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f2318g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WindowManager f2319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f2320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WindowManager.LayoutParams f2321c;
    public boolean d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public GridLayout f2322e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public App f2323f;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        this.f2323f = (App) getApplication();
        this.f2319a = (WindowManager) getSystemService("window");
        this.f2320b = LayoutInflater.from(this).inflate(R.layout.float_layout, (ViewGroup) null);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 2038, 8, -3);
        this.f2321c = layoutParams;
        layoutParams.gravity = 8388659;
        layoutParams.x = ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION;
        layoutParams.y = 500;
        ImageView imageView = (ImageView) this.f2320b.findViewById(R.id.main_button);
        this.f2322e = (GridLayout) this.f2320b.findViewById(R.id.button_group);
        imageView.setImageDrawable(getApplicationInfo().loadIcon(getPackageManager()));
        final int i = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: d1.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ FloatService f2362b;

            {
                this.f2362b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WindowManager windowManager;
                switch (i) {
                    case 0:
                        FloatService floatService = this.f2362b;
                        boolean z2 = floatService.d;
                        floatService.d = !z2;
                        floatService.f2322e.setVisibility(!z2 ? 0 : 8);
                        break;
                    case 1:
                        FloatService floatService2 = this.f2362b;
                        t.R(floatService2.f2323f.b(5, 4000000L), floatService2.f2323f.a(5, 4000000L));
                        break;
                    case 2:
                        FloatService floatService3 = this.f2362b;
                        t.R(floatService3.f2323f.b(6, 4000000L), floatService3.f2323f.a(6, 5000000L));
                        break;
                    case 3:
                        FloatService floatService4 = this.f2362b;
                        t.R(floatService4.f2323f.b(8, 5600000L), floatService4.f2323f.a(8, 6800000L));
                        break;
                    case 4:
                        FloatService floatService5 = this.f2362b;
                        floatService5.f2323f.g(!r6.c());
                        t.e(Boolean.valueOf(floatService5.f2323f.c()));
                        break;
                    case 5:
                        FloatService floatService6 = this.f2362b;
                        int i2 = floatService6.f2323f.f2311a.getInt("PlayAngle", 0) + 90;
                        int i3 = i2 <= 360 ? i2 : 0;
                        floatService6.f2323f.f2311a.edit().putInt("PlayAngle", i3).apply();
                        t.d0(i3);
                        break;
                    case 6:
                        FloatService floatService7 = this.f2362b;
                        floatService7.f2323f.f2311a.edit().putBoolean("PlayMirror", !r6.f2311a.getBoolean("PlayMirror", false)).apply();
                        t.c0(Boolean.valueOf(floatService7.f2323f.f2311a.getBoolean("PlayMirror", false)));
                        break;
                    case 7:
                        FloatService floatService8 = this.f2362b;
                        View view2 = floatService8.f2320b;
                        if (view2 != null && (windowManager = floatService8.f2319a) != null) {
                            windowManager.removeView(view2);
                            floatService8.f2320b = null;
                        }
                        floatService8.stopSelf();
                        break;
                    case 8:
                        FloatService floatService9 = this.f2362b;
                        t.R(floatService9.f2323f.b(1, 0L), floatService9.f2323f.a(1, 1170000L));
                        break;
                    case 9:
                        FloatService floatService10 = this.f2362b;
                        t.R(floatService10.f2323f.b(2, 5000000L), floatService10.f2323f.a(2, 5900000L));
                        break;
                    case 10:
                        FloatService floatService11 = this.f2362b;
                        t.R(floatService11.f2323f.b(3, 2000000L), floatService11.f2323f.a(3, 3200000L));
                        break;
                    default:
                        FloatService floatService12 = this.f2362b;
                        t.R(floatService12.f2323f.b(4, 3200000L), floatService12.f2323f.a(4, 4000000L));
                        break;
                }
            }
        });
        ((Button) this.f2320b.findViewById(R.id.butonf7)).setOnClickListener(new b(0));
        final int i2 = 7;
        ((Button) this.f2320b.findViewById(R.id.butonf12)).setOnClickListener(new View.OnClickListener(this) { // from class: d1.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ FloatService f2362b;

            {
                this.f2362b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WindowManager windowManager;
                switch (i2) {
                    case 0:
                        FloatService floatService = this.f2362b;
                        boolean z2 = floatService.d;
                        floatService.d = !z2;
                        floatService.f2322e.setVisibility(!z2 ? 0 : 8);
                        break;
                    case 1:
                        FloatService floatService2 = this.f2362b;
                        t.R(floatService2.f2323f.b(5, 4000000L), floatService2.f2323f.a(5, 4000000L));
                        break;
                    case 2:
                        FloatService floatService3 = this.f2362b;
                        t.R(floatService3.f2323f.b(6, 4000000L), floatService3.f2323f.a(6, 5000000L));
                        break;
                    case 3:
                        FloatService floatService4 = this.f2362b;
                        t.R(floatService4.f2323f.b(8, 5600000L), floatService4.f2323f.a(8, 6800000L));
                        break;
                    case 4:
                        FloatService floatService5 = this.f2362b;
                        floatService5.f2323f.g(!r6.c());
                        t.e(Boolean.valueOf(floatService5.f2323f.c()));
                        break;
                    case 5:
                        FloatService floatService6 = this.f2362b;
                        int i22 = floatService6.f2323f.f2311a.getInt("PlayAngle", 0) + 90;
                        int i3 = i22 <= 360 ? i22 : 0;
                        floatService6.f2323f.f2311a.edit().putInt("PlayAngle", i3).apply();
                        t.d0(i3);
                        break;
                    case 6:
                        FloatService floatService7 = this.f2362b;
                        floatService7.f2323f.f2311a.edit().putBoolean("PlayMirror", !r6.f2311a.getBoolean("PlayMirror", false)).apply();
                        t.c0(Boolean.valueOf(floatService7.f2323f.f2311a.getBoolean("PlayMirror", false)));
                        break;
                    case 7:
                        FloatService floatService8 = this.f2362b;
                        View view2 = floatService8.f2320b;
                        if (view2 != null && (windowManager = floatService8.f2319a) != null) {
                            windowManager.removeView(view2);
                            floatService8.f2320b = null;
                        }
                        floatService8.stopSelf();
                        break;
                    case 8:
                        FloatService floatService9 = this.f2362b;
                        t.R(floatService9.f2323f.b(1, 0L), floatService9.f2323f.a(1, 1170000L));
                        break;
                    case 9:
                        FloatService floatService10 = this.f2362b;
                        t.R(floatService10.f2323f.b(2, 5000000L), floatService10.f2323f.a(2, 5900000L));
                        break;
                    case 10:
                        FloatService floatService11 = this.f2362b;
                        t.R(floatService11.f2323f.b(3, 2000000L), floatService11.f2323f.a(3, 3200000L));
                        break;
                    default:
                        FloatService floatService12 = this.f2362b;
                        t.R(floatService12.f2323f.b(4, 3200000L), floatService12.f2323f.a(4, 4000000L));
                        break;
                }
            }
        });
        final int i3 = 8;
        ((Button) this.f2320b.findViewById(R.id.butonf1)).setOnClickListener(new View.OnClickListener(this) { // from class: d1.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ FloatService f2362b;

            {
                this.f2362b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WindowManager windowManager;
                switch (i3) {
                    case 0:
                        FloatService floatService = this.f2362b;
                        boolean z2 = floatService.d;
                        floatService.d = !z2;
                        floatService.f2322e.setVisibility(!z2 ? 0 : 8);
                        break;
                    case 1:
                        FloatService floatService2 = this.f2362b;
                        t.R(floatService2.f2323f.b(5, 4000000L), floatService2.f2323f.a(5, 4000000L));
                        break;
                    case 2:
                        FloatService floatService3 = this.f2362b;
                        t.R(floatService3.f2323f.b(6, 4000000L), floatService3.f2323f.a(6, 5000000L));
                        break;
                    case 3:
                        FloatService floatService4 = this.f2362b;
                        t.R(floatService4.f2323f.b(8, 5600000L), floatService4.f2323f.a(8, 6800000L));
                        break;
                    case 4:
                        FloatService floatService5 = this.f2362b;
                        floatService5.f2323f.g(!r6.c());
                        t.e(Boolean.valueOf(floatService5.f2323f.c()));
                        break;
                    case 5:
                        FloatService floatService6 = this.f2362b;
                        int i22 = floatService6.f2323f.f2311a.getInt("PlayAngle", 0) + 90;
                        int i32 = i22 <= 360 ? i22 : 0;
                        floatService6.f2323f.f2311a.edit().putInt("PlayAngle", i32).apply();
                        t.d0(i32);
                        break;
                    case 6:
                        FloatService floatService7 = this.f2362b;
                        floatService7.f2323f.f2311a.edit().putBoolean("PlayMirror", !r6.f2311a.getBoolean("PlayMirror", false)).apply();
                        t.c0(Boolean.valueOf(floatService7.f2323f.f2311a.getBoolean("PlayMirror", false)));
                        break;
                    case 7:
                        FloatService floatService8 = this.f2362b;
                        View view2 = floatService8.f2320b;
                        if (view2 != null && (windowManager = floatService8.f2319a) != null) {
                            windowManager.removeView(view2);
                            floatService8.f2320b = null;
                        }
                        floatService8.stopSelf();
                        break;
                    case 8:
                        FloatService floatService9 = this.f2362b;
                        t.R(floatService9.f2323f.b(1, 0L), floatService9.f2323f.a(1, 1170000L));
                        break;
                    case 9:
                        FloatService floatService10 = this.f2362b;
                        t.R(floatService10.f2323f.b(2, 5000000L), floatService10.f2323f.a(2, 5900000L));
                        break;
                    case 10:
                        FloatService floatService11 = this.f2362b;
                        t.R(floatService11.f2323f.b(3, 2000000L), floatService11.f2323f.a(3, 3200000L));
                        break;
                    default:
                        FloatService floatService12 = this.f2362b;
                        t.R(floatService12.f2323f.b(4, 3200000L), floatService12.f2323f.a(4, 4000000L));
                        break;
                }
            }
        });
        final int i4 = 9;
        ((Button) this.f2320b.findViewById(R.id.butonf2)).setOnClickListener(new View.OnClickListener(this) { // from class: d1.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ FloatService f2362b;

            {
                this.f2362b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WindowManager windowManager;
                switch (i4) {
                    case 0:
                        FloatService floatService = this.f2362b;
                        boolean z2 = floatService.d;
                        floatService.d = !z2;
                        floatService.f2322e.setVisibility(!z2 ? 0 : 8);
                        break;
                    case 1:
                        FloatService floatService2 = this.f2362b;
                        t.R(floatService2.f2323f.b(5, 4000000L), floatService2.f2323f.a(5, 4000000L));
                        break;
                    case 2:
                        FloatService floatService3 = this.f2362b;
                        t.R(floatService3.f2323f.b(6, 4000000L), floatService3.f2323f.a(6, 5000000L));
                        break;
                    case 3:
                        FloatService floatService4 = this.f2362b;
                        t.R(floatService4.f2323f.b(8, 5600000L), floatService4.f2323f.a(8, 6800000L));
                        break;
                    case 4:
                        FloatService floatService5 = this.f2362b;
                        floatService5.f2323f.g(!r6.c());
                        t.e(Boolean.valueOf(floatService5.f2323f.c()));
                        break;
                    case 5:
                        FloatService floatService6 = this.f2362b;
                        int i22 = floatService6.f2323f.f2311a.getInt("PlayAngle", 0) + 90;
                        int i32 = i22 <= 360 ? i22 : 0;
                        floatService6.f2323f.f2311a.edit().putInt("PlayAngle", i32).apply();
                        t.d0(i32);
                        break;
                    case 6:
                        FloatService floatService7 = this.f2362b;
                        floatService7.f2323f.f2311a.edit().putBoolean("PlayMirror", !r6.f2311a.getBoolean("PlayMirror", false)).apply();
                        t.c0(Boolean.valueOf(floatService7.f2323f.f2311a.getBoolean("PlayMirror", false)));
                        break;
                    case 7:
                        FloatService floatService8 = this.f2362b;
                        View view2 = floatService8.f2320b;
                        if (view2 != null && (windowManager = floatService8.f2319a) != null) {
                            windowManager.removeView(view2);
                            floatService8.f2320b = null;
                        }
                        floatService8.stopSelf();
                        break;
                    case 8:
                        FloatService floatService9 = this.f2362b;
                        t.R(floatService9.f2323f.b(1, 0L), floatService9.f2323f.a(1, 1170000L));
                        break;
                    case 9:
                        FloatService floatService10 = this.f2362b;
                        t.R(floatService10.f2323f.b(2, 5000000L), floatService10.f2323f.a(2, 5900000L));
                        break;
                    case 10:
                        FloatService floatService11 = this.f2362b;
                        t.R(floatService11.f2323f.b(3, 2000000L), floatService11.f2323f.a(3, 3200000L));
                        break;
                    default:
                        FloatService floatService12 = this.f2362b;
                        t.R(floatService12.f2323f.b(4, 3200000L), floatService12.f2323f.a(4, 4000000L));
                        break;
                }
            }
        });
        final int i5 = 10;
        ((Button) this.f2320b.findViewById(R.id.butonf3)).setOnClickListener(new View.OnClickListener(this) { // from class: d1.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ FloatService f2362b;

            {
                this.f2362b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WindowManager windowManager;
                switch (i5) {
                    case 0:
                        FloatService floatService = this.f2362b;
                        boolean z2 = floatService.d;
                        floatService.d = !z2;
                        floatService.f2322e.setVisibility(!z2 ? 0 : 8);
                        break;
                    case 1:
                        FloatService floatService2 = this.f2362b;
                        t.R(floatService2.f2323f.b(5, 4000000L), floatService2.f2323f.a(5, 4000000L));
                        break;
                    case 2:
                        FloatService floatService3 = this.f2362b;
                        t.R(floatService3.f2323f.b(6, 4000000L), floatService3.f2323f.a(6, 5000000L));
                        break;
                    case 3:
                        FloatService floatService4 = this.f2362b;
                        t.R(floatService4.f2323f.b(8, 5600000L), floatService4.f2323f.a(8, 6800000L));
                        break;
                    case 4:
                        FloatService floatService5 = this.f2362b;
                        floatService5.f2323f.g(!r6.c());
                        t.e(Boolean.valueOf(floatService5.f2323f.c()));
                        break;
                    case 5:
                        FloatService floatService6 = this.f2362b;
                        int i22 = floatService6.f2323f.f2311a.getInt("PlayAngle", 0) + 90;
                        int i32 = i22 <= 360 ? i22 : 0;
                        floatService6.f2323f.f2311a.edit().putInt("PlayAngle", i32).apply();
                        t.d0(i32);
                        break;
                    case 6:
                        FloatService floatService7 = this.f2362b;
                        floatService7.f2323f.f2311a.edit().putBoolean("PlayMirror", !r6.f2311a.getBoolean("PlayMirror", false)).apply();
                        t.c0(Boolean.valueOf(floatService7.f2323f.f2311a.getBoolean("PlayMirror", false)));
                        break;
                    case 7:
                        FloatService floatService8 = this.f2362b;
                        View view2 = floatService8.f2320b;
                        if (view2 != null && (windowManager = floatService8.f2319a) != null) {
                            windowManager.removeView(view2);
                            floatService8.f2320b = null;
                        }
                        floatService8.stopSelf();
                        break;
                    case 8:
                        FloatService floatService9 = this.f2362b;
                        t.R(floatService9.f2323f.b(1, 0L), floatService9.f2323f.a(1, 1170000L));
                        break;
                    case 9:
                        FloatService floatService10 = this.f2362b;
                        t.R(floatService10.f2323f.b(2, 5000000L), floatService10.f2323f.a(2, 5900000L));
                        break;
                    case 10:
                        FloatService floatService11 = this.f2362b;
                        t.R(floatService11.f2323f.b(3, 2000000L), floatService11.f2323f.a(3, 3200000L));
                        break;
                    default:
                        FloatService floatService12 = this.f2362b;
                        t.R(floatService12.f2323f.b(4, 3200000L), floatService12.f2323f.a(4, 4000000L));
                        break;
                }
            }
        });
        final int i6 = 11;
        ((Button) this.f2320b.findViewById(R.id.butonf4)).setOnClickListener(new View.OnClickListener(this) { // from class: d1.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ FloatService f2362b;

            {
                this.f2362b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WindowManager windowManager;
                switch (i6) {
                    case 0:
                        FloatService floatService = this.f2362b;
                        boolean z2 = floatService.d;
                        floatService.d = !z2;
                        floatService.f2322e.setVisibility(!z2 ? 0 : 8);
                        break;
                    case 1:
                        FloatService floatService2 = this.f2362b;
                        t.R(floatService2.f2323f.b(5, 4000000L), floatService2.f2323f.a(5, 4000000L));
                        break;
                    case 2:
                        FloatService floatService3 = this.f2362b;
                        t.R(floatService3.f2323f.b(6, 4000000L), floatService3.f2323f.a(6, 5000000L));
                        break;
                    case 3:
                        FloatService floatService4 = this.f2362b;
                        t.R(floatService4.f2323f.b(8, 5600000L), floatService4.f2323f.a(8, 6800000L));
                        break;
                    case 4:
                        FloatService floatService5 = this.f2362b;
                        floatService5.f2323f.g(!r6.c());
                        t.e(Boolean.valueOf(floatService5.f2323f.c()));
                        break;
                    case 5:
                        FloatService floatService6 = this.f2362b;
                        int i22 = floatService6.f2323f.f2311a.getInt("PlayAngle", 0) + 90;
                        int i32 = i22 <= 360 ? i22 : 0;
                        floatService6.f2323f.f2311a.edit().putInt("PlayAngle", i32).apply();
                        t.d0(i32);
                        break;
                    case 6:
                        FloatService floatService7 = this.f2362b;
                        floatService7.f2323f.f2311a.edit().putBoolean("PlayMirror", !r6.f2311a.getBoolean("PlayMirror", false)).apply();
                        t.c0(Boolean.valueOf(floatService7.f2323f.f2311a.getBoolean("PlayMirror", false)));
                        break;
                    case 7:
                        FloatService floatService8 = this.f2362b;
                        View view2 = floatService8.f2320b;
                        if (view2 != null && (windowManager = floatService8.f2319a) != null) {
                            windowManager.removeView(view2);
                            floatService8.f2320b = null;
                        }
                        floatService8.stopSelf();
                        break;
                    case 8:
                        FloatService floatService9 = this.f2362b;
                        t.R(floatService9.f2323f.b(1, 0L), floatService9.f2323f.a(1, 1170000L));
                        break;
                    case 9:
                        FloatService floatService10 = this.f2362b;
                        t.R(floatService10.f2323f.b(2, 5000000L), floatService10.f2323f.a(2, 5900000L));
                        break;
                    case 10:
                        FloatService floatService11 = this.f2362b;
                        t.R(floatService11.f2323f.b(3, 2000000L), floatService11.f2323f.a(3, 3200000L));
                        break;
                    default:
                        FloatService floatService12 = this.f2362b;
                        t.R(floatService12.f2323f.b(4, 3200000L), floatService12.f2323f.a(4, 4000000L));
                        break;
                }
            }
        });
        final int i7 = 1;
        ((Button) this.f2320b.findViewById(R.id.butonf5)).setOnClickListener(new View.OnClickListener(this) { // from class: d1.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ FloatService f2362b;

            {
                this.f2362b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WindowManager windowManager;
                switch (i7) {
                    case 0:
                        FloatService floatService = this.f2362b;
                        boolean z2 = floatService.d;
                        floatService.d = !z2;
                        floatService.f2322e.setVisibility(!z2 ? 0 : 8);
                        break;
                    case 1:
                        FloatService floatService2 = this.f2362b;
                        t.R(floatService2.f2323f.b(5, 4000000L), floatService2.f2323f.a(5, 4000000L));
                        break;
                    case 2:
                        FloatService floatService3 = this.f2362b;
                        t.R(floatService3.f2323f.b(6, 4000000L), floatService3.f2323f.a(6, 5000000L));
                        break;
                    case 3:
                        FloatService floatService4 = this.f2362b;
                        t.R(floatService4.f2323f.b(8, 5600000L), floatService4.f2323f.a(8, 6800000L));
                        break;
                    case 4:
                        FloatService floatService5 = this.f2362b;
                        floatService5.f2323f.g(!r6.c());
                        t.e(Boolean.valueOf(floatService5.f2323f.c()));
                        break;
                    case 5:
                        FloatService floatService6 = this.f2362b;
                        int i22 = floatService6.f2323f.f2311a.getInt("PlayAngle", 0) + 90;
                        int i32 = i22 <= 360 ? i22 : 0;
                        floatService6.f2323f.f2311a.edit().putInt("PlayAngle", i32).apply();
                        t.d0(i32);
                        break;
                    case 6:
                        FloatService floatService7 = this.f2362b;
                        floatService7.f2323f.f2311a.edit().putBoolean("PlayMirror", !r6.f2311a.getBoolean("PlayMirror", false)).apply();
                        t.c0(Boolean.valueOf(floatService7.f2323f.f2311a.getBoolean("PlayMirror", false)));
                        break;
                    case 7:
                        FloatService floatService8 = this.f2362b;
                        View view2 = floatService8.f2320b;
                        if (view2 != null && (windowManager = floatService8.f2319a) != null) {
                            windowManager.removeView(view2);
                            floatService8.f2320b = null;
                        }
                        floatService8.stopSelf();
                        break;
                    case 8:
                        FloatService floatService9 = this.f2362b;
                        t.R(floatService9.f2323f.b(1, 0L), floatService9.f2323f.a(1, 1170000L));
                        break;
                    case 9:
                        FloatService floatService10 = this.f2362b;
                        t.R(floatService10.f2323f.b(2, 5000000L), floatService10.f2323f.a(2, 5900000L));
                        break;
                    case 10:
                        FloatService floatService11 = this.f2362b;
                        t.R(floatService11.f2323f.b(3, 2000000L), floatService11.f2323f.a(3, 3200000L));
                        break;
                    default:
                        FloatService floatService12 = this.f2362b;
                        t.R(floatService12.f2323f.b(4, 3200000L), floatService12.f2323f.a(4, 4000000L));
                        break;
                }
            }
        });
        final int i8 = 2;
        ((Button) this.f2320b.findViewById(R.id.butonf6)).setOnClickListener(new View.OnClickListener(this) { // from class: d1.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ FloatService f2362b;

            {
                this.f2362b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WindowManager windowManager;
                switch (i8) {
                    case 0:
                        FloatService floatService = this.f2362b;
                        boolean z2 = floatService.d;
                        floatService.d = !z2;
                        floatService.f2322e.setVisibility(!z2 ? 0 : 8);
                        break;
                    case 1:
                        FloatService floatService2 = this.f2362b;
                        t.R(floatService2.f2323f.b(5, 4000000L), floatService2.f2323f.a(5, 4000000L));
                        break;
                    case 2:
                        FloatService floatService3 = this.f2362b;
                        t.R(floatService3.f2323f.b(6, 4000000L), floatService3.f2323f.a(6, 5000000L));
                        break;
                    case 3:
                        FloatService floatService4 = this.f2362b;
                        t.R(floatService4.f2323f.b(8, 5600000L), floatService4.f2323f.a(8, 6800000L));
                        break;
                    case 4:
                        FloatService floatService5 = this.f2362b;
                        floatService5.f2323f.g(!r6.c());
                        t.e(Boolean.valueOf(floatService5.f2323f.c()));
                        break;
                    case 5:
                        FloatService floatService6 = this.f2362b;
                        int i22 = floatService6.f2323f.f2311a.getInt("PlayAngle", 0) + 90;
                        int i32 = i22 <= 360 ? i22 : 0;
                        floatService6.f2323f.f2311a.edit().putInt("PlayAngle", i32).apply();
                        t.d0(i32);
                        break;
                    case 6:
                        FloatService floatService7 = this.f2362b;
                        floatService7.f2323f.f2311a.edit().putBoolean("PlayMirror", !r6.f2311a.getBoolean("PlayMirror", false)).apply();
                        t.c0(Boolean.valueOf(floatService7.f2323f.f2311a.getBoolean("PlayMirror", false)));
                        break;
                    case 7:
                        FloatService floatService8 = this.f2362b;
                        View view2 = floatService8.f2320b;
                        if (view2 != null && (windowManager = floatService8.f2319a) != null) {
                            windowManager.removeView(view2);
                            floatService8.f2320b = null;
                        }
                        floatService8.stopSelf();
                        break;
                    case 8:
                        FloatService floatService9 = this.f2362b;
                        t.R(floatService9.f2323f.b(1, 0L), floatService9.f2323f.a(1, 1170000L));
                        break;
                    case 9:
                        FloatService floatService10 = this.f2362b;
                        t.R(floatService10.f2323f.b(2, 5000000L), floatService10.f2323f.a(2, 5900000L));
                        break;
                    case 10:
                        FloatService floatService11 = this.f2362b;
                        t.R(floatService11.f2323f.b(3, 2000000L), floatService11.f2323f.a(3, 3200000L));
                        break;
                    default:
                        FloatService floatService12 = this.f2362b;
                        t.R(floatService12.f2323f.b(4, 3200000L), floatService12.f2323f.a(4, 4000000L));
                        break;
                }
            }
        });
        final int i9 = 3;
        ((Button) this.f2320b.findViewById(R.id.butonf8)).setOnClickListener(new View.OnClickListener(this) { // from class: d1.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ FloatService f2362b;

            {
                this.f2362b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WindowManager windowManager;
                switch (i9) {
                    case 0:
                        FloatService floatService = this.f2362b;
                        boolean z2 = floatService.d;
                        floatService.d = !z2;
                        floatService.f2322e.setVisibility(!z2 ? 0 : 8);
                        break;
                    case 1:
                        FloatService floatService2 = this.f2362b;
                        t.R(floatService2.f2323f.b(5, 4000000L), floatService2.f2323f.a(5, 4000000L));
                        break;
                    case 2:
                        FloatService floatService3 = this.f2362b;
                        t.R(floatService3.f2323f.b(6, 4000000L), floatService3.f2323f.a(6, 5000000L));
                        break;
                    case 3:
                        FloatService floatService4 = this.f2362b;
                        t.R(floatService4.f2323f.b(8, 5600000L), floatService4.f2323f.a(8, 6800000L));
                        break;
                    case 4:
                        FloatService floatService5 = this.f2362b;
                        floatService5.f2323f.g(!r6.c());
                        t.e(Boolean.valueOf(floatService5.f2323f.c()));
                        break;
                    case 5:
                        FloatService floatService6 = this.f2362b;
                        int i22 = floatService6.f2323f.f2311a.getInt("PlayAngle", 0) + 90;
                        int i32 = i22 <= 360 ? i22 : 0;
                        floatService6.f2323f.f2311a.edit().putInt("PlayAngle", i32).apply();
                        t.d0(i32);
                        break;
                    case 6:
                        FloatService floatService7 = this.f2362b;
                        floatService7.f2323f.f2311a.edit().putBoolean("PlayMirror", !r6.f2311a.getBoolean("PlayMirror", false)).apply();
                        t.c0(Boolean.valueOf(floatService7.f2323f.f2311a.getBoolean("PlayMirror", false)));
                        break;
                    case 7:
                        FloatService floatService8 = this.f2362b;
                        View view2 = floatService8.f2320b;
                        if (view2 != null && (windowManager = floatService8.f2319a) != null) {
                            windowManager.removeView(view2);
                            floatService8.f2320b = null;
                        }
                        floatService8.stopSelf();
                        break;
                    case 8:
                        FloatService floatService9 = this.f2362b;
                        t.R(floatService9.f2323f.b(1, 0L), floatService9.f2323f.a(1, 1170000L));
                        break;
                    case 9:
                        FloatService floatService10 = this.f2362b;
                        t.R(floatService10.f2323f.b(2, 5000000L), floatService10.f2323f.a(2, 5900000L));
                        break;
                    case 10:
                        FloatService floatService11 = this.f2362b;
                        t.R(floatService11.f2323f.b(3, 2000000L), floatService11.f2323f.a(3, 3200000L));
                        break;
                    default:
                        FloatService floatService12 = this.f2362b;
                        t.R(floatService12.f2323f.b(4, 3200000L), floatService12.f2323f.a(4, 4000000L));
                        break;
                }
            }
        });
        final int i10 = 4;
        ((Button) this.f2320b.findViewById(R.id.butonf9)).setOnClickListener(new View.OnClickListener(this) { // from class: d1.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ FloatService f2362b;

            {
                this.f2362b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WindowManager windowManager;
                switch (i10) {
                    case 0:
                        FloatService floatService = this.f2362b;
                        boolean z2 = floatService.d;
                        floatService.d = !z2;
                        floatService.f2322e.setVisibility(!z2 ? 0 : 8);
                        break;
                    case 1:
                        FloatService floatService2 = this.f2362b;
                        t.R(floatService2.f2323f.b(5, 4000000L), floatService2.f2323f.a(5, 4000000L));
                        break;
                    case 2:
                        FloatService floatService3 = this.f2362b;
                        t.R(floatService3.f2323f.b(6, 4000000L), floatService3.f2323f.a(6, 5000000L));
                        break;
                    case 3:
                        FloatService floatService4 = this.f2362b;
                        t.R(floatService4.f2323f.b(8, 5600000L), floatService4.f2323f.a(8, 6800000L));
                        break;
                    case 4:
                        FloatService floatService5 = this.f2362b;
                        floatService5.f2323f.g(!r6.c());
                        t.e(Boolean.valueOf(floatService5.f2323f.c()));
                        break;
                    case 5:
                        FloatService floatService6 = this.f2362b;
                        int i22 = floatService6.f2323f.f2311a.getInt("PlayAngle", 0) + 90;
                        int i32 = i22 <= 360 ? i22 : 0;
                        floatService6.f2323f.f2311a.edit().putInt("PlayAngle", i32).apply();
                        t.d0(i32);
                        break;
                    case 6:
                        FloatService floatService7 = this.f2362b;
                        floatService7.f2323f.f2311a.edit().putBoolean("PlayMirror", !r6.f2311a.getBoolean("PlayMirror", false)).apply();
                        t.c0(Boolean.valueOf(floatService7.f2323f.f2311a.getBoolean("PlayMirror", false)));
                        break;
                    case 7:
                        FloatService floatService8 = this.f2362b;
                        View view2 = floatService8.f2320b;
                        if (view2 != null && (windowManager = floatService8.f2319a) != null) {
                            windowManager.removeView(view2);
                            floatService8.f2320b = null;
                        }
                        floatService8.stopSelf();
                        break;
                    case 8:
                        FloatService floatService9 = this.f2362b;
                        t.R(floatService9.f2323f.b(1, 0L), floatService9.f2323f.a(1, 1170000L));
                        break;
                    case 9:
                        FloatService floatService10 = this.f2362b;
                        t.R(floatService10.f2323f.b(2, 5000000L), floatService10.f2323f.a(2, 5900000L));
                        break;
                    case 10:
                        FloatService floatService11 = this.f2362b;
                        t.R(floatService11.f2323f.b(3, 2000000L), floatService11.f2323f.a(3, 3200000L));
                        break;
                    default:
                        FloatService floatService12 = this.f2362b;
                        t.R(floatService12.f2323f.b(4, 3200000L), floatService12.f2323f.a(4, 4000000L));
                        break;
                }
            }
        });
        final int i11 = 5;
        ((Button) this.f2320b.findViewById(R.id.butonf10)).setOnClickListener(new View.OnClickListener(this) { // from class: d1.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ FloatService f2362b;

            {
                this.f2362b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WindowManager windowManager;
                switch (i11) {
                    case 0:
                        FloatService floatService = this.f2362b;
                        boolean z2 = floatService.d;
                        floatService.d = !z2;
                        floatService.f2322e.setVisibility(!z2 ? 0 : 8);
                        break;
                    case 1:
                        FloatService floatService2 = this.f2362b;
                        t.R(floatService2.f2323f.b(5, 4000000L), floatService2.f2323f.a(5, 4000000L));
                        break;
                    case 2:
                        FloatService floatService3 = this.f2362b;
                        t.R(floatService3.f2323f.b(6, 4000000L), floatService3.f2323f.a(6, 5000000L));
                        break;
                    case 3:
                        FloatService floatService4 = this.f2362b;
                        t.R(floatService4.f2323f.b(8, 5600000L), floatService4.f2323f.a(8, 6800000L));
                        break;
                    case 4:
                        FloatService floatService5 = this.f2362b;
                        floatService5.f2323f.g(!r6.c());
                        t.e(Boolean.valueOf(floatService5.f2323f.c()));
                        break;
                    case 5:
                        FloatService floatService6 = this.f2362b;
                        int i22 = floatService6.f2323f.f2311a.getInt("PlayAngle", 0) + 90;
                        int i32 = i22 <= 360 ? i22 : 0;
                        floatService6.f2323f.f2311a.edit().putInt("PlayAngle", i32).apply();
                        t.d0(i32);
                        break;
                    case 6:
                        FloatService floatService7 = this.f2362b;
                        floatService7.f2323f.f2311a.edit().putBoolean("PlayMirror", !r6.f2311a.getBoolean("PlayMirror", false)).apply();
                        t.c0(Boolean.valueOf(floatService7.f2323f.f2311a.getBoolean("PlayMirror", false)));
                        break;
                    case 7:
                        FloatService floatService8 = this.f2362b;
                        View view2 = floatService8.f2320b;
                        if (view2 != null && (windowManager = floatService8.f2319a) != null) {
                            windowManager.removeView(view2);
                            floatService8.f2320b = null;
                        }
                        floatService8.stopSelf();
                        break;
                    case 8:
                        FloatService floatService9 = this.f2362b;
                        t.R(floatService9.f2323f.b(1, 0L), floatService9.f2323f.a(1, 1170000L));
                        break;
                    case 9:
                        FloatService floatService10 = this.f2362b;
                        t.R(floatService10.f2323f.b(2, 5000000L), floatService10.f2323f.a(2, 5900000L));
                        break;
                    case 10:
                        FloatService floatService11 = this.f2362b;
                        t.R(floatService11.f2323f.b(3, 2000000L), floatService11.f2323f.a(3, 3200000L));
                        break;
                    default:
                        FloatService floatService12 = this.f2362b;
                        t.R(floatService12.f2323f.b(4, 3200000L), floatService12.f2323f.a(4, 4000000L));
                        break;
                }
            }
        });
        final int i12 = 6;
        ((Button) this.f2320b.findViewById(R.id.butonf11)).setOnClickListener(new View.OnClickListener(this) { // from class: d1.a

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ FloatService f2362b;

            {
                this.f2362b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WindowManager windowManager;
                switch (i12) {
                    case 0:
                        FloatService floatService = this.f2362b;
                        boolean z2 = floatService.d;
                        floatService.d = !z2;
                        floatService.f2322e.setVisibility(!z2 ? 0 : 8);
                        break;
                    case 1:
                        FloatService floatService2 = this.f2362b;
                        t.R(floatService2.f2323f.b(5, 4000000L), floatService2.f2323f.a(5, 4000000L));
                        break;
                    case 2:
                        FloatService floatService3 = this.f2362b;
                        t.R(floatService3.f2323f.b(6, 4000000L), floatService3.f2323f.a(6, 5000000L));
                        break;
                    case 3:
                        FloatService floatService4 = this.f2362b;
                        t.R(floatService4.f2323f.b(8, 5600000L), floatService4.f2323f.a(8, 6800000L));
                        break;
                    case 4:
                        FloatService floatService5 = this.f2362b;
                        floatService5.f2323f.g(!r6.c());
                        t.e(Boolean.valueOf(floatService5.f2323f.c()));
                        break;
                    case 5:
                        FloatService floatService6 = this.f2362b;
                        int i22 = floatService6.f2323f.f2311a.getInt("PlayAngle", 0) + 90;
                        int i32 = i22 <= 360 ? i22 : 0;
                        floatService6.f2323f.f2311a.edit().putInt("PlayAngle", i32).apply();
                        t.d0(i32);
                        break;
                    case 6:
                        FloatService floatService7 = this.f2362b;
                        floatService7.f2323f.f2311a.edit().putBoolean("PlayMirror", !r6.f2311a.getBoolean("PlayMirror", false)).apply();
                        t.c0(Boolean.valueOf(floatService7.f2323f.f2311a.getBoolean("PlayMirror", false)));
                        break;
                    case 7:
                        FloatService floatService8 = this.f2362b;
                        View view2 = floatService8.f2320b;
                        if (view2 != null && (windowManager = floatService8.f2319a) != null) {
                            windowManager.removeView(view2);
                            floatService8.f2320b = null;
                        }
                        floatService8.stopSelf();
                        break;
                    case 8:
                        FloatService floatService9 = this.f2362b;
                        t.R(floatService9.f2323f.b(1, 0L), floatService9.f2323f.a(1, 1170000L));
                        break;
                    case 9:
                        FloatService floatService10 = this.f2362b;
                        t.R(floatService10.f2323f.b(2, 5000000L), floatService10.f2323f.a(2, 5900000L));
                        break;
                    case 10:
                        FloatService floatService11 = this.f2362b;
                        t.R(floatService11.f2323f.b(3, 2000000L), floatService11.f2323f.a(3, 3200000L));
                        break;
                    default:
                        FloatService floatService12 = this.f2362b;
                        t.R(floatService12.f2323f.b(4, 3200000L), floatService12.f2323f.a(4, 4000000L));
                        break;
                }
            }
        });
        imageView.setOnTouchListener(new c(0, this));
        this.f2319a.addView(this.f2320b, this.f2321c);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        stopForeground(true);
        super.onDestroy();
        View view = this.f2320b;
        if (view != null) {
            this.f2319a.removeView(view);
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        ((NotificationManager) getSystemService("notification")).createNotificationChannel(new NotificationChannel("com.xiaomi.vlive", "前台服务通知", 2));
        g gVar = new g(this, "com.xiaomi.vlive");
        gVar.f197e = g.b("已开启悬浮窗口");
        gVar.f198f = g.b("防止程序后台运行被关闭");
        gVar.f201k.icon = R.drawable.ic_launcher_foreground;
        startForeground(1, gVar.a());
        return 1;
    }
}
