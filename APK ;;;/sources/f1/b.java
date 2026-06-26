package f1;

import Y.AbstractComponentCallbacksC0222x;
import android.widget.RadioGroup;
import com.xiaomi.vlive.ui.controller.ControllerFragment;
import com.xiaomi.vlive.ui.settings.SettingsFragment;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements RadioGroup.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractComponentCallbacksC0222x f2566b;

    public /* synthetic */ b(int i, AbstractComponentCallbacksC0222x abstractComponentCallbacksC0222x) {
        this.f2565a = i;
        this.f2566b = abstractComponentCallbacksC0222x;
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public final void onCheckedChanged(RadioGroup radioGroup, int i) {
        switch (this.f2565a) {
            case 0:
                ControllerFragment controllerFragment = (ControllerFragment) this.f2566b;
                if (i == controllerFragment.f2325W.f2387f.getId()) {
                    controllerFragment.f2325W.h.setText("文件路径:");
                    controllerFragment.f2325W.f2397r.setButtonText("选择视频");
                    String string = controllerFragment.f2326X.f2311a.getString("PlayFileMp4", "");
                    if (!string.isEmpty()) {
                        string = "已设置MP4视频文件";
                    }
                    controllerFragment.f2325W.f2390k.setText(string);
                    controllerFragment.f2326X.f2311a.edit().putInt("PlayFileType", 1).apply();
                } else if (i == controllerFragment.f2325W.f2388g.getId()) {
                    controllerFragment.f2325W.h.setText("rtmp链接:");
                    controllerFragment.f2325W.f2397r.setButtonText("保存链接");
                    controllerFragment.f2325W.f2390k.setText(controllerFragment.f2326X.f2311a.getString("PlayRtmpUrl", "rtmp://ns8.indexforce.com/home/mystream"));
                    controllerFragment.f2326X.f2311a.edit().putInt("PlayFileType", 2).apply();
                }
                break;
            case 1:
                ControllerFragment controllerFragment2 = (ControllerFragment) this.f2566b;
                if (i == controllerFragment2.f2325W.f2399t.getId()) {
                    controllerFragment2.f2326X.f2311a.edit().putInt("PlayAutoColor_mode", 1).apply();
                } else if (i == controllerFragment2.f2325W.f2400u.getId()) {
                    controllerFragment2.f2326X.f2311a.edit().putInt("PlayAutoColor_mode", 2).apply();
                }
                break;
            default:
                SettingsFragment settingsFragment = (SettingsFragment) this.f2566b;
                if (i == settingsFragment.f2352W.f2417o.getId()) {
                    settingsFragment.f2352W.f2424v.setText("当屏幕闪烁红色播放视频第1帧\n当屏幕闪烁绿色播放视频第2帧\n当屏幕闪烁蓝色播放视频第3帧\n当屏幕闪烁黄色播放视频第4帧");
                } else if (i == settingsFragment.f2352W.f2418p.getId()) {
                    settingsFragment.f2352W.f2424v.setText("功能开发中..........");
                } else if (i == settingsFragment.f2352W.f2419q.getId()) {
                    settingsFragment.f2352W.f2424v.setText("当前模式会自动根据屏幕颜色给视频注入颜色");
                }
                break;
        }
    }
}
