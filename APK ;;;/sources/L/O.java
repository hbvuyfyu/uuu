package L;

import android.view.ContentInfo;
import android.view.View;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static C0176f b(View view, C0176f c0176f) {
        ContentInfo contentInfoT = c0176f.f520a.t();
        Objects.requireNonNull(contentInfoT);
        ContentInfo contentInfoG = D0.a.g(contentInfoT);
        ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoG);
        if (contentInfoPerformReceiveContent == null) {
            return null;
        }
        return contentInfoPerformReceiveContent == contentInfoG ? c0176f : new C0176f(new A0.c(contentInfoPerformReceiveContent));
    }

    public static void c(View view, String[] strArr, InterfaceC0188s interfaceC0188s) {
        if (interfaceC0188s == null) {
            view.setOnReceiveContentListener(strArr, null);
        } else {
            view.setOnReceiveContentListener(strArr, new P(interfaceC0188s));
        }
    }
}
