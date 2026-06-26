package f1;

import android.widget.SeekBar;
import com.xiaomi.vlive.ui.controller.ControllerFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements SeekBar.OnSeekBarChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ControllerFragment f2577b;

    public /* synthetic */ h(ControllerFragment controllerFragment, int i) {
        this.f2576a = i;
        this.f2577b = controllerFragment;
    }

    private final void a(SeekBar seekBar) {
    }

    private final void b(SeekBar seekBar) {
    }

    private final void c(SeekBar seekBar) {
    }

    private final void d(SeekBar seekBar) {
    }

    private final void e(SeekBar seekBar) {
    }

    private final void f(SeekBar seekBar) {
    }

    private final void g(SeekBar seekBar) {
    }

    private final void h(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z2) {
        switch (this.f2576a) {
            case 0:
                ControllerFragment controllerFragment = this.f2577b;
                controllerFragment.f2325W.f2404y.setText("照射强度:" + i + "%");
                controllerFragment.f2326X.f2311a.edit().putFloat("AutoColor_intensity", ((float) i) / 100.0f).apply();
                break;
            case 1:
                ControllerFragment controllerFragment2 = this.f2577b;
                controllerFragment2.f2325W.f2405z.setText("照射直径:" + i + "%");
                controllerFragment2.f2326X.f2311a.edit().putFloat("AutoColor_diameter", ((float) i) / 100.0f).apply();
                break;
            case 2:
                ControllerFragment controllerFragment3 = this.f2577b;
                controllerFragment3.f2325W.f2381A.setText("X坐标:" + i + "%");
                controllerFragment3.f2326X.f2311a.edit().putFloat("AutoColor_X", (float) i).apply();
                break;
            default:
                ControllerFragment controllerFragment4 = this.f2577b;
                controllerFragment4.f2325W.f2382B.setText("Y坐标:" + i + "%");
                controllerFragment4.f2326X.f2311a.edit().putFloat("AutoColor_Y", (float) i).apply();
                break;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        int i = this.f2576a;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        int i = this.f2576a;
    }
}
