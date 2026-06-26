package W0;

import android.text.Editable;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;

/* JADX INFO: renamed from: W0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC0197a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1021b;

    public /* synthetic */ ViewOnClickListenerC0197a(int i, Object obj) {
        this.f1020a = i;
        this.f1021b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f1020a) {
            case 0:
                e eVar = (e) this.f1021b;
                EditText editText = eVar.i;
                if (editText == null) {
                    return;
                }
                Editable text = editText.getText();
                if (text != null) {
                    text.clear();
                }
                eVar.q();
                return;
            case 1:
                ((k) this.f1021b).u();
                return;
            case 2:
                x xVar = (x) this.f1021b;
                EditText editText2 = xVar.f1124f;
                if (editText2 == null) {
                    return;
                }
                int selectionEnd = editText2.getSelectionEnd();
                EditText editText3 = xVar.f1124f;
                if (editText3 == null || !(editText3.getTransformationMethod() instanceof PasswordTransformationMethod)) {
                    xVar.f1124f.setTransformationMethod(PasswordTransformationMethod.getInstance());
                } else {
                    xVar.f1124f.setTransformationMethod(null);
                }
                if (selectionEnd >= 0) {
                    xVar.f1124f.setSelection(selectionEnd);
                }
                xVar.q();
                return;
            default:
                ((com.google.android.material.datepicker.l) this.f1021b).O();
                throw null;
        }
    }
}
