package g;

import L.S;
import a.DialogC0235k;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import com.camera.com.R;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: g.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class DialogInterfaceC0309f extends DialogC0235k implements DialogInterface, InterfaceC0313j {
    public B d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C f2720e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0308e f2721f;

    public DialogInterfaceC0309f(ContextThemeWrapper contextThemeWrapper, int i) {
        int i2;
        int iG = g(contextThemeWrapper, i);
        if (iG == 0) {
            TypedValue typedValue = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i2 = typedValue.resourceId;
        } else {
            i2 = iG;
        }
        super(contextThemeWrapper, i2);
        this.f2720e = new C(this);
        p pVarE = e();
        if (iG == 0) {
            TypedValue typedValue2 = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            iG = typedValue2.resourceId;
        }
        ((B) pVarE).f2616T = iG;
        pVarE.c();
        this.f2721f = new C0308e(getContext(), this, getWindow());
    }

    public static int g(Context context, int i) {
        if (((i >>> 24) & 255) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // a.DialogC0235k, android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        c();
        B b2 = (B) e();
        b2.v();
        ((ViewGroup) b2.f2598A.findViewById(android.R.id.content)).addView(view, layoutParams);
        b2.f2632m.a(b2.f2631l.getCallback());
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        e().d();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        getWindow().getDecorView();
        C c2 = this.f2720e;
        if (c2 == null) {
            return false;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final p e() {
        if (this.d == null) {
            n nVar = p.f2736a;
            this.d = new B(getContext(), getWindow(), this, this);
        }
        return this.d;
    }

    public final void f(Bundle bundle) {
        e().a();
        super.onCreate(bundle);
        e().c();
    }

    @Override // android.app.Dialog
    public final View findViewById(int i) {
        B b2 = (B) e();
        b2.v();
        return b2.f2631l.findViewById(i);
    }

    public final void h(CharSequence charSequence) {
        super.setTitle(charSequence);
        e().j(charSequence);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        B b2 = (B) e();
        if (b2.f2634o != null) {
            b2.z();
            b2.f2634o.getClass();
            b2.A(0);
        }
    }

    @Override // a.DialogC0235k, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        int i;
        ListAdapter listAdapter;
        View viewFindViewById;
        f(bundle);
        C0308e c0308e = this.f2721f;
        c0308e.f2701b.setContentView(c0308e.f2713q);
        Window window = c0308e.f2702c;
        View viewFindViewById2 = window.findViewById(R.id.parentPanel);
        View viewFindViewById3 = viewFindViewById2.findViewById(R.id.topPanel);
        View viewFindViewById4 = viewFindViewById2.findViewById(R.id.contentPanel);
        View viewFindViewById5 = viewFindViewById2.findViewById(R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById2.findViewById(R.id.customPanel);
        window.setFlags(131072, 131072);
        viewGroup.setVisibility(8);
        View viewFindViewById6 = viewGroup.findViewById(R.id.topPanel);
        View viewFindViewById7 = viewGroup.findViewById(R.id.contentPanel);
        View viewFindViewById8 = viewGroup.findViewById(R.id.buttonPanel);
        ViewGroup viewGroupA = C0308e.a(viewFindViewById6, viewFindViewById3);
        ViewGroup viewGroupA2 = C0308e.a(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupA3 = C0308e.a(viewFindViewById8, viewFindViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(R.id.scrollView);
        c0308e.i = nestedScrollView;
        nestedScrollView.setFocusable(false);
        c0308e.i.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroupA2.findViewById(android.R.id.message);
        c0308e.f2709m = textView;
        if (textView != null) {
            textView.setVisibility(8);
            c0308e.i.removeView(c0308e.f2709m);
            if (c0308e.f2703e != null) {
                ViewGroup viewGroup2 = (ViewGroup) c0308e.i.getParent();
                int iIndexOfChild = viewGroup2.indexOfChild(c0308e.i);
                viewGroup2.removeViewAt(iIndexOfChild);
                viewGroup2.addView(c0308e.f2703e, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
            } else {
                viewGroupA2.setVisibility(8);
            }
        }
        Button button = (Button) viewGroupA3.findViewById(android.R.id.button1);
        c0308e.f2704f = button;
        O0.e eVar = c0308e.f2719w;
        button.setOnClickListener(eVar);
        if (TextUtils.isEmpty(null)) {
            c0308e.f2704f.setVisibility(8);
            i = 0;
        } else {
            c0308e.f2704f.setText((CharSequence) null);
            c0308e.f2704f.setVisibility(0);
            i = 1;
        }
        Button button2 = (Button) viewGroupA3.findViewById(android.R.id.button2);
        c0308e.f2705g = button2;
        button2.setOnClickListener(eVar);
        if (TextUtils.isEmpty(null)) {
            c0308e.f2705g.setVisibility(8);
        } else {
            c0308e.f2705g.setText((CharSequence) null);
            c0308e.f2705g.setVisibility(0);
            i |= 2;
        }
        Button button3 = (Button) viewGroupA3.findViewById(android.R.id.button3);
        c0308e.h = button3;
        button3.setOnClickListener(eVar);
        if (TextUtils.isEmpty(null)) {
            c0308e.h.setVisibility(8);
        } else {
            c0308e.h.setText((CharSequence) null);
            c0308e.h.setVisibility(0);
            i |= 4;
        }
        TypedValue typedValue = new TypedValue();
        c0308e.f2700a.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
            if (i == 1) {
                Button button4 = c0308e.f2704f;
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button4.getLayoutParams();
                layoutParams.gravity = 1;
                layoutParams.weight = 0.5f;
                button4.setLayoutParams(layoutParams);
            } else if (i == 2) {
                Button button5 = c0308e.f2705g;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button5.getLayoutParams();
                layoutParams2.gravity = 1;
                layoutParams2.weight = 0.5f;
                button5.setLayoutParams(layoutParams2);
            } else if (i == 4) {
                Button button6 = c0308e.h;
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) button6.getLayoutParams();
                layoutParams3.gravity = 1;
                layoutParams3.weight = 0.5f;
                button6.setLayoutParams(layoutParams3);
            }
        }
        if (i == 0) {
            viewGroupA3.setVisibility(8);
        }
        if (c0308e.f2710n != null) {
            viewGroupA.addView(c0308e.f2710n, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(R.id.title_template).setVisibility(8);
        } else {
            c0308e.f2707k = (ImageView) window.findViewById(android.R.id.icon);
            if (TextUtils.isEmpty(c0308e.d) || !c0308e.f2717u) {
                window.findViewById(R.id.title_template).setVisibility(8);
                c0308e.f2707k.setVisibility(8);
                viewGroupA.setVisibility(8);
            } else {
                TextView textView2 = (TextView) window.findViewById(R.id.alertTitle);
                c0308e.f2708l = textView2;
                textView2.setText(c0308e.d);
                Drawable drawable = c0308e.f2706j;
                if (drawable != null) {
                    c0308e.f2707k.setImageDrawable(drawable);
                } else {
                    c0308e.f2708l.setPadding(c0308e.f2707k.getPaddingLeft(), c0308e.f2707k.getPaddingTop(), c0308e.f2707k.getPaddingRight(), c0308e.f2707k.getPaddingBottom());
                    c0308e.f2707k.setVisibility(8);
                }
            }
        }
        boolean z2 = viewGroup.getVisibility() != 8;
        int i2 = (viewGroupA == null || viewGroupA.getVisibility() == 8) ? 0 : 1;
        boolean z3 = viewGroupA3.getVisibility() != 8;
        if (!z3 && (viewFindViewById = viewGroupA2.findViewById(R.id.textSpacerNoButtons)) != null) {
            viewFindViewById.setVisibility(0);
        }
        if (i2 != 0) {
            NestedScrollView nestedScrollView2 = c0308e.i;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            View viewFindViewById9 = c0308e.f2703e != null ? viewGroupA.findViewById(R.id.titleDividerNoCustom) : null;
            if (viewFindViewById9 != null) {
                viewFindViewById9.setVisibility(0);
            }
        } else {
            View viewFindViewById10 = viewGroupA2.findViewById(R.id.textSpacerNoTitle);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        }
        AlertController$RecycleListView alertController$RecycleListView = c0308e.f2703e;
        if (alertController$RecycleListView != null) {
            alertController$RecycleListView.getClass();
            if (!z3 || i2 == 0) {
                alertController$RecycleListView.setPadding(alertController$RecycleListView.getPaddingLeft(), i2 != 0 ? alertController$RecycleListView.getPaddingTop() : alertController$RecycleListView.f1507a, alertController$RecycleListView.getPaddingRight(), z3 ? alertController$RecycleListView.getPaddingBottom() : alertController$RecycleListView.f1508b);
            }
        }
        if (!z2) {
            View view = c0308e.f2703e;
            if (view == null) {
                view = c0308e.i;
            }
            if (view != null) {
                int i3 = (z3 ? 2 : 0) | i2;
                View viewFindViewById11 = window.findViewById(R.id.scrollIndicatorUp);
                View viewFindViewById12 = window.findViewById(R.id.scrollIndicatorDown);
                WeakHashMap weakHashMap = S.f493a;
                L.H.d(view, i3, 3);
                if (viewFindViewById11 != null) {
                    viewGroupA2.removeView(viewFindViewById11);
                }
                if (viewFindViewById12 != null) {
                    viewGroupA2.removeView(viewFindViewById12);
                }
            }
        }
        AlertController$RecycleListView alertController$RecycleListView2 = c0308e.f2703e;
        if (alertController$RecycleListView2 == null || (listAdapter = c0308e.f2711o) == null) {
            return;
        }
        alertController$RecycleListView2.setAdapter(listAdapter);
        int i4 = c0308e.f2712p;
        if (i4 > -1) {
            alertController$RecycleListView2.setItemChecked(i4, true);
            alertController$RecycleListView2.setSelection(i4);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f2721f.i;
        if (nestedScrollView == null || !nestedScrollView.i(keyEvent)) {
            return super.onKeyDown(i, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f2721f.i;
        if (nestedScrollView == null || !nestedScrollView.i(keyEvent)) {
            return super.onKeyUp(i, keyEvent);
        }
        return true;
    }

    @Override // a.DialogC0235k, android.app.Dialog
    public final void onStop() {
        super.onStop();
        B b2 = (B) e();
        b2.z();
        L l2 = b2.f2634o;
        if (l2 != null) {
            l2.f2687x = false;
            j.j jVar = l2.f2686w;
            if (jVar != null) {
                jVar.a();
            }
        }
    }

    @Override // a.DialogC0235k, android.app.Dialog
    public final void setContentView(int i) {
        c();
        e().g(i);
    }

    @Override // android.app.Dialog
    public final void setTitle(int i) {
        super.setTitle(i);
        e().j(getContext().getString(i));
    }

    @Override // a.DialogC0235k, android.app.Dialog
    public final void setContentView(View view) {
        c();
        e().h(view);
    }

    @Override // android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        h(charSequence);
        C0308e c0308e = this.f2721f;
        c0308e.d = charSequence;
        TextView textView = c0308e.f2708l;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // a.DialogC0235k, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        c();
        e().i(view, layoutParams);
    }
}
