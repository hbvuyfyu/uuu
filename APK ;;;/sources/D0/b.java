package D0;

import a.C0229e;
import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import c.C0273f;
import c.InterfaceC0269b;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f284c;
    public final /* synthetic */ Object d;

    public /* synthetic */ b(C0229e c0229e, int i, Object obj, int i2) {
        this.f282a = i2;
        this.d = c0229e;
        this.f283b = i;
        this.f284c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f282a) {
            case 0:
                ((BottomSheetBehavior) this.d).E((View) this.f284c, this.f283b, false);
                break;
            case 1:
                Serializable serializable = (Serializable) ((A0.c) this.f284c).f213b;
                C0229e c0229e = (C0229e) this.d;
                String str = (String) c0229e.f1437a.get(Integer.valueOf(this.f283b));
                if (str != null) {
                    C0273f c0273f = (C0273f) c0229e.f1440e.get(str);
                    if (c0273f == null) {
                        c0229e.f1442g.remove(str);
                        c0229e.f1441f.put(str, serializable);
                    } else {
                        InterfaceC0269b interfaceC0269b = c0273f.f1923a;
                        if (c0229e.d.remove(str)) {
                            interfaceC0269b.b(serializable);
                        }
                    }
                    break;
                }
                break;
            case 2:
                ((C0229e) this.d).a(this.f283b, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.f284c));
                break;
            default:
                ((TextView) this.f284c).setTypeface((Typeface) this.d, this.f283b);
                break;
        }
    }

    public b(TextView textView, Typeface typeface, int i) {
        this.f282a = 3;
        this.f284c = textView;
        this.d = typeface;
        this.f283b = i;
    }

    public b(BottomSheetBehavior bottomSheetBehavior, View view, int i) {
        this.f282a = 0;
        this.d = bottomSheetBehavior;
        this.f284c = view;
        this.f283b = i;
    }
}
