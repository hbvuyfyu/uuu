package f1;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.view.Surface;
import com.xiaomi.vlive.ui.controller.ControllerFragment;
import java.util.Collections;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends CameraDevice.StateCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ControllerFragment f2580a;

    public j(ControllerFragment controllerFragment) {
        this.f2580a = controllerFragment;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        cameraDevice.close();
        this.f2580a.b0 = null;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i) {
        cameraDevice.close();
        this.f2580a.b0 = null;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        ControllerFragment controllerFragment = this.f2580a;
        controllerFragment.b0 = cameraDevice;
        try {
            SurfaceTexture surfaceTexture = controllerFragment.f2325W.d.getSurfaceTexture();
            surfaceTexture.setDefaultBufferSize(640, 480);
            Surface surface = new Surface(surfaceTexture);
            CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(1);
            builderCreateCaptureRequest.addTarget(surface);
            cameraDevice.createCaptureSession(Collections.singletonList(surface), new i(this, builderCreateCaptureRequest), controllerFragment.f2332e0);
        } catch (CameraAccessException e2) {
            e2.printStackTrace();
        }
    }
}
