package com.xiaomi.vlive.ui.home;

import C.j;
import U.t;
import U.v;
import Y.AbstractComponentCallbacksC0222x;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.text.Html;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.B;
import androidx.lifecycle.T;
import androidx.lifecycle.V;
import c0.e;
import com.camera.com.R;
import com.xiaomi.vlive.App;
import com.xiaomi.vlive.ui.home.HomeFragment;
import g1.c;
import java.io.File;
import l.AbstractC0437z;
import q1.b;
import q1.d;
import q1.i;

/* JADX INFO: loaded from: classes2.dex */
public class HomeFragment extends AbstractComponentCallbacksC0222x {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public j f2351W;

    @Override // Y.AbstractComponentCallbacksC0222x
    public final View u(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        V vC = c();
        T tI = i();
        e eVarA = a();
        d.e(tI, "factory");
        v vVar = new v(vC, tI, eVarA);
        b bVarA = i.a(c.class);
        String strS = t.s(bVarA);
        if (strS == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        View viewInflate = layoutInflater.inflate(R.layout.fragment_home, viewGroup, false);
        int i = R.id.contact;
        TextView textView = (TextView) AbstractC0437z.i(viewInflate, R.id.contact);
        if (textView != null) {
            i = R.id.notice;
            TextView textView2 = (TextView) AbstractC0437z.i(viewInflate, R.id.notice);
            if (textView2 != null) {
                i = R.id.textView;
                if (((TextView) AbstractC0437z.i(viewInflate, R.id.textView)) != null) {
                    i = R.id.textView3;
                    if (((TextView) AbstractC0437z.i(viewInflate, R.id.textView3)) != null) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
                        this.f2351W = new j(constraintLayout, textView, textView2);
                        App app = (App) G().getApplication();
                        final int i2 = 0;
                        app.h.d(l(), new B(this) { // from class: g1.a

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final /* synthetic */ HomeFragment f2760b;

                            {
                                this.f2760b = this;
                            }

                            @Override // androidx.lifecycle.B
                            public final void a(Object obj) {
                                String str = (String) obj;
                                switch (i2) {
                                    case 0:
                                        HomeFragment homeFragment = this.f2760b;
                                        ((TextView) homeFragment.f2351W.f241b).setText(Html.fromHtml(str, 0));
                                        ((TextView) homeFragment.f2351W.f241b).setMovementMethod(LinkMovementMethod.getInstance());
                                        break;
                                    default:
                                        HomeFragment homeFragment2 = this.f2760b;
                                        ((TextView) homeFragment2.f2351W.f242c).setText(Html.fromHtml(str, 0));
                                        ((TextView) homeFragment2.f2351W.f242c).setMovementMethod(LinkMovementMethod.getInstance());
                                        break;
                                }
                            }
                        });
                        final int i3 = 1;
                        app.i.d(l(), new B(this) { // from class: g1.a

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final /* synthetic */ HomeFragment f2760b;

                            {
                                this.f2760b = this;
                            }

                            @Override // androidx.lifecycle.B
                            public final void a(Object obj) {
                                String str = (String) obj;
                                switch (i3) {
                                    case 0:
                                        HomeFragment homeFragment = this.f2760b;
                                        ((TextView) homeFragment.f2351W.f241b).setText(Html.fromHtml(str, 0));
                                        ((TextView) homeFragment.f2351W.f241b).setMovementMethod(LinkMovementMethod.getInstance());
                                        break;
                                    default:
                                        HomeFragment homeFragment2 = this.f2760b;
                                        ((TextView) homeFragment2.f2351W.f242c).setText(Html.fromHtml(str, 0));
                                        ((TextView) homeFragment2.f2351W.f242c).setMovementMethod(LinkMovementMethod.getInstance());
                                        break;
                                }
                            }
                        });
                        if (!new File("/data/camera/libshadowhook.so").exists() && !new File("/data/samera/libshadowhook.so").exists()) {
                            return constraintLayout;
                        }
                        Y.B b2 = this.f1380t;
                        final int i4 = 0;
                        AlertDialog.Builder positiveButton = new AlertDialog.Builder(b2 == null ? null : b2.f1140e).setTitle("警告").setMessage("检测到系统存在其他虚拟相机\n卸载后也会有残留容易触发风控\n是否需要清理残留?").setPositiveButton("确定", new DialogInterface.OnClickListener() { // from class: g1.b
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i5) {
                                switch (i4) {
                                    case 0:
                                        t.q("chattr -i /data/camera");
                                        t.q("rm -r /data/camera");
                                        t.q("rm -r /data/samera");
                                        t.g("已删除");
                                        break;
                                    default:
                                        dialogInterface.dismiss();
                                        break;
                                }
                            }
                        });
                        final int i5 = 1;
                        positiveButton.setNegativeButton("取消", new DialogInterface.OnClickListener() { // from class: g1.b
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i52) {
                                switch (i5) {
                                    case 0:
                                        t.q("chattr -i /data/camera");
                                        t.q("rm -r /data/camera");
                                        t.q("rm -r /data/samera");
                                        t.g("已删除");
                                        break;
                                    default:
                                        dialogInterface.dismiss();
                                        break;
                                }
                            }
                        }).show();
                        return constraintLayout;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // Y.AbstractComponentCallbacksC0222x
    public final void v() {
        this.f1347D = true;
        this.f2351W = null;
    }
}
