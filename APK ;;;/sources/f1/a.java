package f1;

import U.t;
import android.content.Intent;
import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.HandlerThread;
import android.provider.Settings;
import android.widget.Toast;
import c.C0268a;
import c.InterfaceC0269b;
import com.xiaomi.vlive.App;
import com.xiaomi.vlive.ui.controller.ControllerFragment;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements InterfaceC0269b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f2563f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ControllerFragment f2564g;

    public /* synthetic */ a(ControllerFragment controllerFragment, int i) {
        this.f2563f = i;
        this.f2564g = controllerFragment;
    }

    @Override // c.InterfaceC0269b
    public final void b(Object obj) {
        Intent intent;
        Intent intent2;
        switch (this.f2563f) {
            case 0:
                ControllerFragment controllerFragment = this.f2564g;
                if (!Settings.canDrawOverlays(controllerFragment.H())) {
                    t.g("悬浮窗权限未授权");
                } else {
                    App.h();
                    controllerFragment.f2325W.f2402w.setChecked(true);
                    controllerFragment.f2326X.f2311a.edit().putBoolean("FloatingTool", true).apply();
                }
                break;
            case 1:
                C0268a c0268a = (C0268a) obj;
                ControllerFragment controllerFragment2 = this.f2564g;
                if (c0268a.f1915a == -1 && (intent = c0268a.f1916b) != null) {
                    String absolutePath = null;
                    try {
                        InputStream inputStreamOpenInputStream = controllerFragment2.f2327Y.getContentResolver().openInputStream(intent.getData());
                        if (inputStreamOpenInputStream != null) {
                            File file = new File(controllerFragment2.f2327Y.getCacheDir(), "play.mp4");
                            if (!file.exists() || file.delete()) {
                                FileOutputStream fileOutputStream = new FileOutputStream(file);
                                byte[] bArr = new byte[8192];
                                while (true) {
                                    int i = inputStreamOpenInputStream.read(bArr);
                                    if (i == -1) {
                                        inputStreamOpenInputStream.close();
                                        fileOutputStream.close();
                                        absolutePath = file.getAbsolutePath();
                                    } else {
                                        fileOutputStream.write(bArr, 0, i);
                                    }
                                    break;
                                }
                            }
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    if (absolutePath != null) {
                        controllerFragment2.f2325W.f2390k.setText(!absolutePath.isEmpty() ? "已设置MP4视频文件" : absolutePath);
                        controllerFragment2.f2326X.f2311a.edit().putInt("PlayFileType", 1).apply();
                        controllerFragment2.f2326X.f2311a.edit().putString("PlayFileMp4", absolutePath).apply();
                        if (!t.a0(absolutePath, 1).booleanValue()) {
                            t.g("文件设置成功未播放");
                        } else {
                            t.g("播放文件更换成功");
                        }
                    } else {
                        t.f(1, App.f2309k.getApplicationContext(), "保存文件失败");
                    }
                    break;
                }
                break;
            case 2:
                C0268a c0268a2 = (C0268a) obj;
                final ControllerFragment controllerFragment3 = this.f2564g;
                int i2 = c0268a2.f1915a;
                if (i2 == -1 && (intent2 = c0268a2.f1916b) != null) {
                    controllerFragment3.f2338k0 = controllerFragment3.f2337j0.getMediaProjection(i2, intent2);
                    HandlerThread handlerThread = new HandlerThread("ScreenCaptureThread");
                    handlerThread.start();
                    controllerFragment3.f2341n0 = new Handler(handlerThread.getLooper());
                    ImageReader imageReaderNewInstance = ImageReader.newInstance(controllerFragment3.f2342o0, controllerFragment3.f2343p0, 1, 2);
                    controllerFragment3.f2340m0 = imageReaderNewInstance;
                    controllerFragment3.f2339l0 = controllerFragment3.f2338k0.createVirtualDisplay("ScreenCapture", controllerFragment3.f2342o0, controllerFragment3.f2343p0, controllerFragment3.f2344q0, 16, imageReaderNewInstance.getSurface(), null, controllerFragment3.f2341n0);
                    controllerFragment3.f2340m0.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: f1.e
                        @Override // android.media.ImageReader.OnImageAvailableListener
                        public final void onImageAvailable(ImageReader imageReader) {
                            int iL;
                            ControllerFragment controllerFragment4 = controllerFragment3;
                            Image imageAcquireLatestImage = null;
                            try {
                                try {
                                    imageAcquireLatestImage = imageReader.acquireLatestImage();
                                    if (imageAcquireLatestImage != null && controllerFragment4.f2346t0 != (iL = ControllerFragment.L(imageAcquireLatestImage, controllerFragment4.r0, controllerFragment4.f2345s0)) && t.Y(iL).booleanValue()) {
                                        controllerFragment4.f2346t0 = iL;
                                    }
                                    if (imageAcquireLatestImage != null) {
                                        imageAcquireLatestImage.close();
                                    }
                                } catch (Exception e3) {
                                    e3.toString();
                                    if (imageAcquireLatestImage != null) {
                                        imageAcquireLatestImage.close();
                                    }
                                }
                            } catch (Throwable th) {
                                if (imageAcquireLatestImage != null) {
                                    imageAcquireLatestImage.close();
                                }
                                throw th;
                            }
                        }
                    }, controllerFragment3.f2341n0);
                } else {
                    Toast.makeText(controllerFragment3.H(), "你已拒绝授权，无法使用三色功能", 1).show();
                }
                break;
            default:
                ControllerFragment controllerFragment4 = this.f2564g;
                controllerFragment4.getClass();
                if (!((Boolean) obj).booleanValue()) {
                    t.g("相机权限被拒绝，无法打开预览");
                } else {
                    controllerFragment4.M();
                }
                break;
        }
    }
}
