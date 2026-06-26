package android.support.transition;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
class ViewGroupUtils {
    static ViewGroupOverlayImpl getOverlay(ViewGroup viewGroup) {
        return new ViewGroupOverlayApi18(viewGroup);
    }

    static void suppressLayout(ViewGroup viewGroup, boolean z2) {
        ViewGroupUtilsApi18.suppressLayout(viewGroup, z2);
    }

    private ViewGroupUtils() {
    }
}
