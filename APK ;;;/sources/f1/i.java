package f1;

import U.t;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends CameraCaptureSession.StateCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CaptureRequest.Builder f2578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f2579b;

    public i(j jVar, CaptureRequest.Builder builder) {
        this.f2579b = jVar;
        this.f2578a = builder;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        t.g("配置失败");
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        j jVar = this.f2579b;
        jVar.f2580a.f2330c0 = cameraCaptureSession;
        try {
            cameraCaptureSession.setRepeatingRequest(this.f2578a.build(), null, jVar.f2580a.f2332e0);
        } catch (CameraAccessException e2) {
            e2.printStackTrace();
        }
    }
}
