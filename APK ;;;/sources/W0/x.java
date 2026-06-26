package W0;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.camera.com.R;

/* JADX INFO: loaded from: classes2.dex */
public final class x extends q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public EditText f1124f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ViewOnClickListenerC0197a f1125g;

    public x(p pVar, int i) {
        super(pVar);
        this.f1123e = R.drawable.design_password_eye;
        this.f1125g = new ViewOnClickListenerC0197a(2, this);
        if (i != 0) {
            this.f1123e = i;
        }
    }

    @Override // W0.q
    public final void b() {
        q();
    }

    @Override // W0.q
    public final int c() {
        return R.string.password_toggle_content_description;
    }

    @Override // W0.q
    public final int d() {
        return this.f1123e;
    }

    @Override // W0.q
    public final View.OnClickListener f() {
        return this.f1125g;
    }

    @Override // W0.q
    public final boolean k() {
        return true;
    }

    @Override // W0.q
    public final boolean l() {
        EditText editText = this.f1124f;
        return !(editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod));
    }

    @Override // W0.q
    public final void m(EditText editText) {
        this.f1124f = editText;
        q();
    }

    @Override // W0.q
    public final void r() {
        EditText editText = this.f1124f;
        if (editText != null) {
            if (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224) {
                this.f1124f.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
    }

    @Override // W0.q
    public final void s() {
        EditText editText = this.f1124f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
