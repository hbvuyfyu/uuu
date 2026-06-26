package Q;

import L.C0174d;
import L.InterfaceC0173c;
import L.S;
import android.content.ClipData;
import android.content.ClipDescription;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
import l.C0433x;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends InputConnectionWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f766a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(InputConnection inputConnection, b bVar) {
        super(inputConnection, false);
        this.f766a = bVar;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        Bundle bundle2;
        InterfaceC0173c cVar;
        A0.c cVar2 = inputContentInfo == null ? null : new A0.c(8, new A0.c(7, inputContentInfo));
        b bVar = this.f766a;
        if ((i & 1) != 0) {
            try {
                ((InputContentInfo) ((A0.c) cVar2.f213b).f213b).requestPermission();
                InputContentInfo inputContentInfo2 = (InputContentInfo) ((A0.c) cVar2.f213b).f213b;
                bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle2.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", inputContentInfo2);
            } catch (Exception e2) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e2);
            }
        } else {
            bundle2 = bundle;
        }
        ClipDescription description = ((InputContentInfo) ((A0.c) cVar2.f213b).f213b).getDescription();
        A0.c cVar3 = (A0.c) cVar2.f213b;
        ClipData clipData = new ClipData(description, new ClipData.Item(((InputContentInfo) cVar3.f213b).getContentUri()));
        if (Build.VERSION.SDK_INT >= 31) {
            cVar = new A0.c(clipData, 2);
        } else {
            C0174d c0174d = new C0174d();
            c0174d.f511b = clipData;
            c0174d.f512c = 2;
            cVar = c0174d;
        }
        cVar.c(((InputContentInfo) cVar3.f213b).getLinkUri());
        cVar.a(bundle2);
        if (S.e((C0433x) bVar.f765a, cVar.k()) == null) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
