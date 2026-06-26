package Z0;

import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

/* JADX INFO: loaded from: classes2.dex */
public class c extends Toast implements a1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f1407a;

    @Override // android.widget.Toast, a1.a
    public final void setText(CharSequence charSequence) {
        super.setText(charSequence);
        TextView textView = this.f1407a;
        if (textView == null) {
            return;
        }
        textView.setText(charSequence);
    }

    @Override // android.widget.Toast, a1.a
    public final void setView(View view) {
        super.setView(view);
        if (view == null) {
            this.f1407a = null;
        } else {
            this.f1407a = a1.a.a(view);
        }
    }
}
