package g;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import com.camera.com.R;
import f.AbstractC0283a;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: g.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0308e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DialogInterfaceC0309f f2701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Window f2702c;
    public CharSequence d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AlertController$RecycleListView f2703e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Button f2704f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Button f2705g;
    public Button h;
    public NestedScrollView i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Drawable f2706j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ImageView f2707k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public TextView f2708l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public TextView f2709m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public View f2710n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ListAdapter f2711o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f2713q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f2714r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f2715s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f2716t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f2717u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final HandlerC0306c f2718v;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f2712p = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final O0.e f2719w = new O0.e(2, this);

    public C0308e(Context context, DialogInterfaceC0309f dialogInterfaceC0309f, Window window) {
        this.f2700a = context;
        this.f2701b = dialogInterfaceC0309f;
        this.f2702c = window;
        HandlerC0306c handlerC0306c = new HandlerC0306c();
        handlerC0306c.f2699a = new WeakReference(dialogInterfaceC0309f);
        this.f2718v = handlerC0306c;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC0283a.f2428e, R.attr.alertDialogStyle, 0);
        this.f2713q = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.getResourceId(2, 0);
        this.f2714r = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.f2715s = typedArrayObtainStyledAttributes.getResourceId(7, 0);
        this.f2716t = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        this.f2717u = typedArrayObtainStyledAttributes.getBoolean(6, true);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        dialogInterfaceC0309f.e().f(1);
    }

    public static ViewGroup a(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }
}
