package f1;

import U.t;
import Y.B;
import android.content.Intent;
import android.graphics.Point;
import android.hardware.display.VirtualDisplay;
import android.media.ImageReader;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.CompoundButton;
import com.google.android.material.chip.Chip;
import com.xiaomi.vlive.App;
import com.xiaomi.vlive.MediaProjectionForegroundService;
import com.xiaomi.vlive.ui.controller.ControllerFragment;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2570b;

    public /* synthetic */ d(int i, Object obj) {
        this.f2569a = i;
        this.f2570b = obj;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
        View view;
        WindowManager windowManager;
        switch (this.f2569a) {
            case 0:
                ControllerFragment controllerFragment = (ControllerFragment) this.f2570b;
                if (z2) {
                    if (!Settings.canDrawOverlays(controllerFragment.f2327Y)) {
                        controllerFragment.f2325W.f2402w.setOnCheckedChangeListener(null);
                        controllerFragment.f2325W.f2402w.setChecked(false);
                        controllerFragment.f2326X.f2311a.edit().putBoolean("FloatingTool", false).apply();
                        controllerFragment.f2325W.f2402w.setOnCheckedChangeListener(controllerFragment.f2335h0);
                        t.g("请开启悬浮窗权限");
                        controllerFragment.f2350y0.a(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + controllerFragment.f2327Y.getPackageName())));
                    } else {
                        App.h();
                        controllerFragment.f2326X.f2311a.edit().putBoolean("FloatingTool", true).apply();
                    }
                    break;
                } else {
                    d1.e eVar = App.f2310l;
                    if (eVar != null && (view = eVar.f2373b) != null && (windowManager = eVar.f2372a) != null) {
                        windowManager.removeViewImmediate(view);
                        eVar.f2373b = null;
                        break;
                    }
                }
                break;
            case 1:
                ControllerFragment controllerFragment2 = (ControllerFragment) this.f2570b;
                if (!z2) {
                    controllerFragment2.f2326X.f2311a.edit().putBoolean("PlayAutoRotate", false).apply();
                    t.i(Boolean.FALSE);
                    t.g("功能已关闭");
                } else {
                    controllerFragment2.f2326X.f2311a.edit().putBoolean("PlayAutoRotate", true).apply();
                    t.i(Boolean.TRUE);
                    t.g("自动图像旋转已开启");
                }
                break;
            case 2:
                ControllerFragment controllerFragment3 = (ControllerFragment) this.f2570b;
                if (!z2) {
                    controllerFragment3.f2326X.g(false);
                    t.e(Boolean.FALSE);
                    t.g("功能已关闭");
                } else {
                    controllerFragment3.f2326X.g(true);
                    t.e(Boolean.TRUE);
                    t.g("循环播放");
                }
                break;
            case 3:
                ControllerFragment controllerFragment4 = (ControllerFragment) this.f2570b;
                if (!z2) {
                    VirtualDisplay virtualDisplay = controllerFragment4.f2339l0;
                    if (virtualDisplay != null) {
                        virtualDisplay.release();
                        controllerFragment4.f2339l0 = null;
                    }
                    ImageReader imageReader = controllerFragment4.f2340m0;
                    if (imageReader != null) {
                        imageReader.setOnImageAvailableListener(null, null);
                        controllerFragment4.f2340m0.close();
                        controllerFragment4.f2340m0 = null;
                    }
                    MediaProjection mediaProjection = controllerFragment4.f2338k0;
                    if (mediaProjection != null) {
                        mediaProjection.stop();
                        controllerFragment4.f2338k0 = null;
                    }
                    Handler handler = controllerFragment4.f2341n0;
                    if (handler != null) {
                        Looper looper = handler.getLooper();
                        controllerFragment4.f2341n0 = null;
                        if (looper != null) {
                            looper.quitSafely();
                        }
                    }
                    controllerFragment4.f2327Y.stopService(new Intent(controllerFragment4.f2327Y, (Class<?>) MediaProjectionForegroundService.class));
                    t.Y(0);
                    t.g("功能已关闭");
                } else {
                    controllerFragment4.r0 = controllerFragment4.f2326X.f2311a.getInt("MonitorTargetX", 55);
                    controllerFragment4.f2345s0 = controllerFragment4.f2326X.f2311a.getInt("MonitorTargetY", 380);
                    controllerFragment4.f2327Y.startForegroundService(new Intent(controllerFragment4.f2327Y, (Class<?>) MediaProjectionForegroundService.class));
                    controllerFragment4.f2344q0 = controllerFragment4.H().getResources().getDisplayMetrics().densityDpi;
                    B b2 = controllerFragment4.f1380t;
                    Display defaultDisplay = (b2 != null ? b2.f1140e : null).getWindowManager().getDefaultDisplay();
                    Point point = new Point();
                    defaultDisplay.getRealSize(point);
                    controllerFragment4.f2342o0 = point.x;
                    controllerFragment4.f2343p0 = point.y;
                    MediaProjectionManager mediaProjectionManager = (MediaProjectionManager) controllerFragment4.H().getSystemService("media_projection");
                    controllerFragment4.f2337j0 = mediaProjectionManager;
                    controllerFragment4.f2336i0.a(mediaProjectionManager.createScreenCaptureIntent());
                    t.g("三色注入已开启");
                }
                break;
            default:
                CompoundButton.OnCheckedChangeListener onCheckedChangeListener = ((Chip) this.f2570b).i;
                if (onCheckedChangeListener != null) {
                    onCheckedChangeListener.onCheckedChanged(compoundButton, z2);
                }
                break;
        }
    }
}
