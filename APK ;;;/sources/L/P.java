package L;

import android.view.ContentInfo;
import android.view.OnReceiveContentListener;
import android.view.View;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class P implements OnReceiveContentListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0188s f492a;

    public P(InterfaceC0188s interfaceC0188s) {
        this.f492a = interfaceC0188s;
    }

    public final ContentInfo onReceiveContent(View view, ContentInfo contentInfo) {
        C0176f c0176f = new C0176f(new A0.c(contentInfo));
        C0176f c0176fA = ((R.p) this.f492a).a(view, c0176f);
        if (c0176fA == null) {
            return null;
        }
        if (c0176fA == c0176f) {
            return contentInfo;
        }
        ContentInfo contentInfoT = c0176fA.f520a.t();
        Objects.requireNonNull(contentInfoT);
        return D0.a.g(contentInfoT);
    }
}
