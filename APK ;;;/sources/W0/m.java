package W0;

import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f1054a;

    public m(p pVar) {
        this.f1054a = pVar;
    }

    public final void a(TextInputLayout textInputLayout) {
        p pVar = this.f1054a;
        if (pVar.f1075s == textInputLayout.getEditText()) {
            return;
        }
        EditText editText = pVar.f1075s;
        l lVar = pVar.f1078v;
        if (editText != null) {
            editText.removeTextChangedListener(lVar);
            if (pVar.f1075s.getOnFocusChangeListener() == pVar.b().e()) {
                pVar.f1075s.setOnFocusChangeListener(null);
            }
        }
        EditText editText2 = textInputLayout.getEditText();
        pVar.f1075s = editText2;
        if (editText2 != null) {
            editText2.addTextChangedListener(lVar);
        }
        pVar.b().m(pVar.f1075s);
        pVar.j(pVar.b());
    }
}
