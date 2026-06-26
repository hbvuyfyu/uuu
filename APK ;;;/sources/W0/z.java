package W0;

import L.S;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class z implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ EditText f1134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TextInputLayout f1135c;

    public z(TextInputLayout textInputLayout, EditText editText) {
        this.f1135c = textInputLayout;
        this.f1134b = editText;
        this.f1133a = editText.getLineCount();
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        TextInputLayout textInputLayout = this.f1135c;
        textInputLayout.u(!textInputLayout.f2186A0, false);
        if (textInputLayout.f2225k) {
            textInputLayout.n(editable);
        }
        if (textInputLayout.f2240s) {
            textInputLayout.v(editable);
        }
        EditText editText = this.f1134b;
        int lineCount = editText.getLineCount();
        int i = this.f1133a;
        if (lineCount != i) {
            if (lineCount < i) {
                WeakHashMap weakHashMap = S.f493a;
                int minimumHeight = editText.getMinimumHeight();
                int i2 = textInputLayout.f2243t0;
                if (minimumHeight != i2) {
                    editText.setMinimumHeight(i2);
                }
            }
            this.f1133a = lineCount;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
