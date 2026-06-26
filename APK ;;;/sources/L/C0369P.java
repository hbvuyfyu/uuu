package l;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import com.camera.com.R;
import k.ViewTreeObserverOnGlobalLayoutListenerC0336d;

/* JADX INFO: renamed from: l.P, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0369P extends C0346D0 implements InterfaceC0374S {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public CharSequence f3189A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public C0365N f3190B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final Rect f3191C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public int f3192D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final /* synthetic */ C0376T f3193E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0369P(C0376T c0376t, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle);
        this.f3193E = c0376t;
        this.f3191C = new Rect();
        this.f3139o = c0376t;
        this.f3149y = true;
        this.f3150z.setFocusable(true);
        this.f3140p = new W0.u(1, this);
    }

    @Override // l.InterfaceC0374S
    public final CharSequence b() {
        return this.f3189A;
    }

    @Override // l.InterfaceC0374S
    public final void g(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        C0345D c0345d = this.f3150z;
        boolean zIsShowing = c0345d.isShowing();
        q();
        this.f3150z.setInputMethodMode(2);
        show();
        C0420q0 c0420q0 = this.f3130c;
        c0420q0.setChoiceMode(1);
        c0420q0.setTextDirection(i);
        c0420q0.setTextAlignment(i2);
        C0376T c0376t = this.f3193E;
        int selectedItemPosition = c0376t.getSelectedItemPosition();
        C0420q0 c0420q02 = this.f3130c;
        if (c0345d.isShowing() && c0420q02 != null) {
            c0420q02.setListSelectionHidden(false);
            c0420q02.setSelection(selectedItemPosition);
            if (c0420q02.getChoiceMode() != 0) {
                c0420q02.setItemChecked(selectedItemPosition, true);
            }
        }
        if (zIsShowing || (viewTreeObserver = c0376t.getViewTreeObserver()) == null) {
            return;
        }
        ViewTreeObserverOnGlobalLayoutListenerC0336d viewTreeObserverOnGlobalLayoutListenerC0336d = new ViewTreeObserverOnGlobalLayoutListenerC0336d(3, this);
        viewTreeObserver.addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC0336d);
        this.f3150z.setOnDismissListener(new C0367O(this, viewTreeObserverOnGlobalLayoutListenerC0336d));
    }

    @Override // l.InterfaceC0374S
    public final void h(CharSequence charSequence) {
        this.f3189A = charSequence;
    }

    @Override // l.C0346D0, l.InterfaceC0374S
    public final void m(ListAdapter listAdapter) {
        super.m(listAdapter);
        this.f3190B = (C0365N) listAdapter;
    }

    @Override // l.InterfaceC0374S
    public final void n(int i) {
        this.f3192D = i;
    }

    public final void q() {
        int i;
        C0345D c0345d = this.f3150z;
        Drawable background = c0345d.getBackground();
        C0376T c0376t = this.f3193E;
        if (background != null) {
            background.getPadding(c0376t.h);
            int layoutDirection = c0376t.getLayoutDirection();
            Rect rect = c0376t.h;
            i = layoutDirection == 1 ? rect.right : -rect.left;
        } else {
            Rect rect2 = c0376t.h;
            rect2.right = 0;
            rect2.left = 0;
            i = 0;
        }
        int paddingLeft = c0376t.getPaddingLeft();
        int paddingRight = c0376t.getPaddingRight();
        int width = c0376t.getWidth();
        int i2 = c0376t.f3210g;
        if (i2 == -2) {
            int iA = c0376t.a(this.f3190B, c0345d.getBackground());
            int i3 = c0376t.getContext().getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = c0376t.h;
            int i4 = (i3 - rect3.left) - rect3.right;
            if (iA > i4) {
                iA = i4;
            }
            p(Math.max(iA, (width - paddingLeft) - paddingRight));
        } else if (i2 == -1) {
            p((width - paddingLeft) - paddingRight);
        } else {
            p(i2);
        }
        this.f3132f = c0376t.getLayoutDirection() == 1 ? (((width - paddingRight) - this.f3131e) - this.f3192D) + i : paddingLeft + this.f3192D + i;
    }
}
