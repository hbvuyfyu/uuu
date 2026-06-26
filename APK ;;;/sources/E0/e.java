package E0;

import L.C0172b;
import M.j;
import M.k;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.camera.com.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.NavigationMenuItemView;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends C0172b {
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f323e;

    public /* synthetic */ e(int i, Object obj) {
        this.d = i;
        this.f323e = obj;
    }

    @Override // L.C0172b
    public void c(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.d) {
            case 1:
                super.c(view, accessibilityEvent);
                accessibilityEvent.setChecked(((CheckableImageButton) this.f323e).d);
                break;
            default:
                super.c(view, accessibilityEvent);
                break;
        }
    }

    @Override // L.C0172b
    public final void d(View view, k kVar) {
        int i;
        Object obj = this.f323e;
        View.AccessibilityDelegate accessibilityDelegate = this.f501a;
        switch (this.d) {
            case 0:
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, kVar.f599a);
                int i2 = MaterialButtonToggleGroup.f2034k;
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) obj;
                if (view instanceof MaterialButton) {
                    i = 0;
                    for (int i3 = 0; i3 < materialButtonToggleGroup.getChildCount(); i3++) {
                        if (materialButtonToggleGroup.getChildAt(i3) != view) {
                            if ((materialButtonToggleGroup.getChildAt(i3) instanceof MaterialButton) && materialButtonToggleGroup.c(i3)) {
                                i++;
                            }
                        }
                    }
                    i = -1;
                } else {
                    i = -1;
                }
                kVar.h(j.a(((MaterialButton) view).f2031o, 0, 1, i, 1));
                break;
            case 1:
                AccessibilityNodeInfo accessibilityNodeInfo = kVar.f599a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                CheckableImageButton checkableImageButton = (CheckableImageButton) obj;
                accessibilityNodeInfo.setCheckable(checkableImageButton.f2146e);
                accessibilityNodeInfo.setChecked(checkableImageButton.d);
                break;
            case 2:
                AccessibilityNodeInfo accessibilityNodeInfo2 = kVar.f599a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo2);
                accessibilityNodeInfo2.setCheckable(((NavigationMenuItemView) obj).f2156x);
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo3 = kVar.f599a;
                accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo3);
                com.google.android.material.datepicker.j jVar = (com.google.android.material.datepicker.j) obj;
                accessibilityNodeInfo3.setHintText(jVar.f2097h0.getVisibility() == 0 ? jVar.H().getResources().getString(R.string.mtrl_picker_toggle_to_year_selection) : jVar.H().getResources().getString(R.string.mtrl_picker_toggle_to_day_selection));
                break;
        }
    }
}
