package W0;

import L.S;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class v extends ArrayAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ColorStateList f1114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f1115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ w f1116c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(w wVar, Context context, int i, String[] strArr) {
        super(context, i, strArr);
        this.f1116c = wVar;
        a();
    }

    public final void a() {
        ColorStateList colorStateList;
        w wVar = this.f1116c;
        ColorStateList colorStateList2 = wVar.f1122l;
        ColorStateList colorStateList3 = null;
        if (colorStateList2 != null) {
            int[] iArr = {R.attr.state_pressed};
            colorStateList = new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{colorStateList2.getColorForState(iArr, 0), 0});
        } else {
            colorStateList = null;
        }
        this.f1115b = colorStateList;
        if (wVar.f1121k != 0 && wVar.f1122l != null) {
            int[] iArr2 = {R.attr.state_hovered, -16842919};
            int[] iArr3 = {R.attr.state_selected, -16842919};
            colorStateList3 = new ColorStateList(new int[][]{iArr3, iArr2, new int[0]}, new int[]{D.a.b(wVar.f1122l.getColorForState(iArr3, 0), wVar.f1121k), D.a.b(wVar.f1122l.getColorForState(iArr2, 0), wVar.f1121k), wVar.f1121k});
        }
        this.f1114a = colorStateList3;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i, view, viewGroup);
        if (view2 instanceof TextView) {
            TextView textView = (TextView) view2;
            w wVar = this.f1116c;
            Drawable rippleDrawable = null;
            if (wVar.getText().toString().contentEquals(textView.getText()) && wVar.f1121k != 0) {
                ColorDrawable colorDrawable = new ColorDrawable(wVar.f1121k);
                if (this.f1115b != null) {
                    E.a.h(colorDrawable, this.f1114a);
                    rippleDrawable = new RippleDrawable(this.f1115b, colorDrawable, null);
                } else {
                    rippleDrawable = colorDrawable;
                }
            }
            WeakHashMap weakHashMap = S.f493a;
            textView.setBackground(rippleDrawable);
        }
        return view2;
    }
}
