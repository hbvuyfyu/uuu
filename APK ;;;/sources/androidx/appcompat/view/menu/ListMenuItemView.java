package androidx.appcompat.view.menu;

import L.C0182l;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.camera.com.R;
import f.AbstractC0283a;
import k.o;
import k.z;

/* JADX INFO: loaded from: classes2.dex */
public class ListMenuItemView extends LinearLayout implements z, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o f1520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ImageView f1521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RadioButton f1522c;
    public TextView d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CheckBox f1523e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f1524f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ImageView f1525g;
    public ImageView h;
    public LinearLayout i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Drawable f1526j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f1527k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Context f1528l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1529m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Drawable f1530n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f1531o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public LayoutInflater f1532p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1533q;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C0182l c0182lS = C0182l.s(getContext(), attributeSet, AbstractC0283a.f2439r, R.attr.listMenuViewStyle);
        this.f1526j = c0182lS.h(5);
        TypedArray typedArray = (TypedArray) c0182lS.f544c;
        this.f1527k = typedArray.getResourceId(1, -1);
        this.f1529m = typedArray.getBoolean(7, false);
        this.f1528l = context;
        this.f1530n = c0182lS.h(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.f1531o = typedArrayObtainStyledAttributes.hasValue(0);
        c0182lS.u();
        typedArrayObtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.f1532p == null) {
            this.f1532p = LayoutInflater.from(getContext());
        }
        return this.f1532p;
    }

    private void setSubMenuArrowVisible(boolean z2) {
        ImageView imageView = this.f1525g;
        if (imageView != null) {
            imageView.setVisibility(z2 ? 0 : 8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005e  */
    @Override // k.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(k.o r11) {
        /*
            Method dump skipped, instruction units count: 325
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.ListMenuItemView.a(k.o):void");
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.h;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.h.getLayoutParams();
        rect.top = this.h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    @Override // k.z
    public o getItemData() {
        return this.f1520a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f1526j);
        TextView textView = (TextView) findViewById(R.id.title);
        this.d = textView;
        int i = this.f1527k;
        if (i != -1) {
            textView.setTextAppearance(this.f1528l, i);
        }
        this.f1524f = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.f1525g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f1530n);
        }
        this.h = (ImageView) findViewById(R.id.group_divider);
        this.i = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.f1521b != null && this.f1529m) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f1521b.getLayoutParams();
            int i3 = layoutParams.height;
            if (i3 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i3;
            }
        }
        super.onMeasure(i, i2);
    }

    public void setCheckable(boolean z2) {
        CompoundButton compoundButton;
        View view;
        if (!z2 && this.f1522c == null && this.f1523e == null) {
            return;
        }
        if ((this.f1520a.f3075x & 4) != 0) {
            if (this.f1522c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f1522c = radioButton;
                LinearLayout linearLayout = this.i;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f1522c;
            view = this.f1523e;
        } else {
            if (this.f1523e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f1523e = checkBox;
                LinearLayout linearLayout2 = this.i;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f1523e;
            view = this.f1522c;
        }
        if (z2) {
            compoundButton.setChecked(this.f1520a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox2 = this.f1523e;
        if (checkBox2 != null) {
            checkBox2.setVisibility(8);
        }
        RadioButton radioButton2 = this.f1522c;
        if (radioButton2 != null) {
            radioButton2.setVisibility(8);
        }
    }

    public void setChecked(boolean z2) {
        CompoundButton compoundButton;
        if ((this.f1520a.f3075x & 4) != 0) {
            if (this.f1522c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f1522c = radioButton;
                LinearLayout linearLayout = this.i;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f1522c;
        } else {
            if (this.f1523e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f1523e = checkBox;
                LinearLayout linearLayout2 = this.i;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f1523e;
        }
        compoundButton.setChecked(z2);
    }

    public void setForceShowIcon(boolean z2) {
        this.f1533q = z2;
        this.f1529m = z2;
    }

    public void setGroupDividerEnabled(boolean z2) {
        ImageView imageView = this.h;
        if (imageView != null) {
            imageView.setVisibility((this.f1531o || !z2) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        this.f1520a.f3065n.getClass();
        boolean z2 = this.f1533q;
        if (z2 || this.f1529m) {
            ImageView imageView = this.f1521b;
            if (imageView == null && drawable == null && !this.f1529m) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.f1521b = imageView2;
                LinearLayout linearLayout = this.i;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.f1529m) {
                this.f1521b.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.f1521b;
            if (!z2) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.f1521b.getVisibility() != 0) {
                this.f1521b.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.d.getVisibility() != 8) {
                this.d.setVisibility(8);
            }
        } else {
            this.d.setText(charSequence);
            if (this.d.getVisibility() != 0) {
                this.d.setVisibility(0);
            }
        }
    }
}
