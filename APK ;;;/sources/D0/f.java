package D0;

import M.t;
import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import g.C0304a;
import g.C0305b;
import g.C0307d;
import g.C0308e;
import g.DialogInterfaceC0309f;
import k.n;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f292b;

    public f(Context context) {
        int iG = DialogInterfaceC0309f.g(context, 0);
        this.f292b = new C0305b(new ContextThemeWrapper(context, DialogInterfaceC0309f.g(context, iG)));
        this.f291a = iG;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.widget.ListAdapter] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    public DialogInterfaceC0309f a() {
        C0305b c0305b = (C0305b) this.f292b;
        DialogInterfaceC0309f dialogInterfaceC0309f = new DialogInterfaceC0309f(c0305b.f2692a, this.f291a);
        View view = c0305b.f2695e;
        C0308e c0308e = dialogInterfaceC0309f.f2721f;
        if (view != null) {
            c0308e.f2710n = view;
        } else {
            CharSequence charSequence = c0305b.d;
            if (charSequence != null) {
                c0308e.d = charSequence;
                TextView textView = c0308e.f2708l;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = c0305b.f2694c;
            if (drawable != null) {
                c0308e.f2706j = drawable;
                ImageView imageView = c0308e.f2707k;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    c0308e.f2707k.setImageDrawable(drawable);
                }
            }
        }
        if (c0305b.f2697g != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) c0305b.f2693b.inflate(c0308e.f2714r, (ViewGroup) null);
            int i = c0305b.i ? c0308e.f2715s : c0308e.f2716t;
            Object obj = c0305b.f2697g;
            ?? c0307d = obj;
            if (obj == null) {
                c0307d = new C0307d(c0305b.f2692a, i, R.id.text1, null);
            }
            c0308e.f2711o = c0307d;
            c0308e.f2712p = c0305b.f2698j;
            if (c0305b.h != null) {
                alertController$RecycleListView.setOnItemClickListener(new C0304a(c0305b, c0308e));
            }
            if (c0305b.i) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            c0308e.f2703e = alertController$RecycleListView;
        }
        dialogInterfaceC0309f.setCancelable(true);
        dialogInterfaceC0309f.setCanceledOnTouchOutside(true);
        dialogInterfaceC0309f.setOnCancelListener(null);
        dialogInterfaceC0309f.setOnDismissListener(null);
        n nVar = c0305b.f2696f;
        if (nVar != null) {
            dialogInterfaceC0309f.setOnKeyListener(nVar);
        }
        return dialogInterfaceC0309f;
    }

    @Override // M.t
    public boolean j(View view) {
        ((BottomSheetBehavior) this.f292b).B(this.f291a);
        return true;
    }

    public f(int i, I.i[] iVarArr) {
        this.f291a = i;
        this.f292b = iVarArr;
    }

    public f(BottomSheetBehavior bottomSheetBehavior, int i) {
        this.f292b = bottomSheetBehavior;
        this.f291a = i;
    }
}
