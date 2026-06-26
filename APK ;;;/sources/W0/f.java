package W0;

import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1035e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(p pVar, int i) {
        super(pVar);
        this.f1035e = i;
    }

    @Override // W0.q
    public void r() {
        switch (this.f1035e) {
            case 0:
                p pVar = this.f1080b;
                pVar.f1071o = null;
                CheckableImageButton checkableImageButton = pVar.f1065g;
                checkableImageButton.setOnLongClickListener(null);
                U.t.b0(checkableImageButton, null);
                break;
        }
    }
}
