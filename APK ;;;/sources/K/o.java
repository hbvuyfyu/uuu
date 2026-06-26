package k;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class o implements F.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public p f3052A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public MenuItem.OnActionExpandListener f3053B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3057c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f3058e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f3059f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Intent f3060g;
    public char h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public char f3061j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f3063l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final m f3065n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public E f3066o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public MenuItem.OnMenuItemClickListener f3067p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f3068q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CharSequence f3069r;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f3076y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public View f3077z;
    public int i = 4096;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3062k = 4096;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3064m = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ColorStateList f3070s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public PorterDuff.Mode f3071t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f3072u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f3073v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f3074w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f3075x = 16;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f3054C = false;

    public o(m mVar, int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        this.f3065n = mVar;
        this.f3055a = i2;
        this.f3056b = i;
        this.f3057c = i3;
        this.d = i4;
        this.f3058e = charSequence;
        this.f3076y = i5;
    }

    public static void c(int i, int i2, String str, StringBuilder sb) {
        if ((i & i2) == i2) {
            sb.append(str);
        }
    }

    @Override // F.a
    public final p a() {
        return this.f3052A;
    }

    @Override // F.a
    public final F.a b(p pVar) {
        this.f3077z = null;
        this.f3052A = pVar;
        this.f3065n.p(true);
        p pVar2 = this.f3052A;
        if (pVar2 != null) {
            pVar2.f3078a = new A0.c(22, this);
            pVar2.f3079b.setVisibilityListener(pVar2);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.f3076y & 8) == 0) {
            return false;
        }
        if (this.f3077z == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f3053B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f3065n.d(this);
        }
        return false;
    }

    public final Drawable d(Drawable drawable) {
        if (drawable != null && this.f3074w && (this.f3072u || this.f3073v)) {
            drawable = drawable.mutate();
            if (this.f3072u) {
                E.a.h(drawable, this.f3070s);
            }
            if (this.f3073v) {
                E.a.i(drawable, this.f3071t);
            }
            this.f3074w = false;
        }
        return drawable;
    }

    public final boolean e() {
        p pVar;
        if ((this.f3076y & 8) != 0) {
            if (this.f3077z == null && (pVar = this.f3052A) != null) {
                this.f3077z = pVar.f3079b.onCreateActionView(this);
            }
            if (this.f3077z != null) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        if (!e()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f3053B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f3065n.f(this);
        }
        return false;
    }

    public final void f(boolean z2) {
        this.f3075x = (z2 ? 4 : 0) | (this.f3075x & (-5));
    }

    public final void g(boolean z2) {
        if (z2) {
            this.f3075x |= 32;
        } else {
            this.f3075x &= -33;
        }
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        View view = this.f3077z;
        if (view != null) {
            return view;
        }
        p pVar = this.f3052A;
        if (pVar == null) {
            return null;
        }
        View viewOnCreateActionView = pVar.f3079b.onCreateActionView(this);
        this.f3077z = viewOnCreateActionView;
        return viewOnCreateActionView;
    }

    @Override // F.a, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f3062k;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f3061j;
    }

    @Override // F.a, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f3068q;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f3056b;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.f3063l;
        if (drawable != null) {
            return d(drawable);
        }
        int i = this.f3064m;
        if (i == 0) {
            return null;
        }
        Drawable drawableU = U.t.u(this.f3065n.f3028a, i);
        this.f3064m = 0;
        this.f3063l = drawableU;
        return d(drawableU);
    }

    @Override // F.a, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f3070s;
    }

    @Override // F.a, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f3071t;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f3060g;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return this.f3055a;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // F.a, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.i;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.h;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f3057c;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.f3066o;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f3058e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f3059f;
        return charSequence != null ? charSequence : this.f3058e;
    }

    @Override // F.a, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f3069r;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.f3066o != null;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.f3054C;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f3075x & 1) == 1;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f3075x & 2) == 2;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f3075x & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        p pVar = this.f3052A;
        return (pVar == null || !pVar.f3079b.overridesItemVisibility()) ? (this.f3075x & 8) == 0 : (this.f3075x & 8) == 0 && this.f3052A.f3079b.isVisible();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        int i;
        this.f3077z = view;
        this.f3052A = null;
        if (view != null && view.getId() == -1 && (i = this.f3055a) > 0) {
            view.setId(i);
        }
        m mVar = this.f3065n;
        mVar.f3035k = true;
        mVar.p(true);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c2) {
        if (this.f3061j == c2) {
            return this;
        }
        this.f3061j = Character.toLowerCase(c2);
        this.f3065n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z2) {
        int i = this.f3075x;
        int i2 = (z2 ? 1 : 0) | (i & (-2));
        this.f3075x = i2;
        if (i != i2) {
            this.f3065n.p(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z2) {
        int i = this.f3075x;
        if ((i & 4) == 0) {
            int i2 = (i & (-3)) | (z2 ? 2 : 0);
            this.f3075x = i2;
            if (i != i2) {
                this.f3065n.p(false);
            }
            return this;
        }
        m mVar = this.f3065n;
        mVar.getClass();
        ArrayList arrayList = mVar.f3032f;
        int size = arrayList.size();
        mVar.w();
        for (int i3 = 0; i3 < size; i3++) {
            o oVar = (o) arrayList.get(i3);
            if (oVar.f3056b == this.f3056b && (oVar.f3075x & 4) != 0 && oVar.isCheckable()) {
                boolean z3 = oVar == this;
                int i4 = oVar.f3075x;
                int i5 = (z3 ? 2 : 0) | (i4 & (-3));
                oVar.f3075x = i5;
                if (i4 != i5) {
                    oVar.f3065n.p(false);
                }
            }
        }
        mVar.v();
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z2) {
        if (z2) {
            this.f3075x |= 16;
        } else {
            this.f3075x &= -17;
        }
        this.f3065n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f3064m = 0;
        this.f3063l = drawable;
        this.f3074w = true;
        this.f3065n.p(false);
        return this;
    }

    @Override // F.a, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f3070s = colorStateList;
        this.f3072u = true;
        this.f3074w = true;
        this.f3065n.p(false);
        return this;
    }

    @Override // F.a, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f3071t = mode;
        this.f3073v = true;
        this.f3074w = true;
        this.f3065n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f3060g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c2) {
        if (this.h == c2) {
            return this;
        }
        this.h = c2;
        this.f3065n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f3053B = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f3067p = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c2, char c3) {
        this.h = c2;
        this.f3061j = Character.toLowerCase(c3);
        this.f3065n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i) {
        int i2 = i & 3;
        if (i2 != 0 && i2 != 1 && i2 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f3076y = i;
        m mVar = this.f3065n;
        mVar.f3035k = true;
        mVar.p(true);
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i) {
        setShowAsAction(i);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f3058e = charSequence;
        this.f3065n.p(false);
        E e2 = this.f3066o;
        if (e2 != null) {
            e2.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f3059f = charSequence;
        this.f3065n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z2) {
        int i = this.f3075x;
        int i2 = (z2 ? 0 : 8) | (i & (-9));
        this.f3075x = i2;
        if (i != i2) {
            m mVar = this.f3065n;
            mVar.h = true;
            mVar.p(true);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.f3058e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // F.a, android.view.MenuItem
    public final F.a setContentDescription(CharSequence charSequence) {
        this.f3068q = charSequence;
        this.f3065n.p(false);
        return this;
    }

    @Override // F.a, android.view.MenuItem
    public final F.a setTooltipText(CharSequence charSequence) {
        this.f3069r = charSequence;
        this.f3065n.p(false);
        return this;
    }

    @Override // F.a, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c2, int i) {
        if (this.f3061j == c2 && this.f3062k == i) {
            return this;
        }
        this.f3061j = Character.toLowerCase(c2);
        this.f3062k = KeyEvent.normalizeMetaState(i);
        this.f3065n.p(false);
        return this;
    }

    @Override // F.a, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c2, int i) {
        if (this.h == c2 && this.i == i) {
            return this;
        }
        this.h = c2;
        this.i = KeyEvent.normalizeMetaState(i);
        this.f3065n.p(false);
        return this;
    }

    @Override // F.a, android.view.MenuItem
    public final MenuItem setShortcut(char c2, char c3, int i, int i2) {
        this.h = c2;
        this.i = KeyEvent.normalizeMetaState(i);
        this.f3061j = Character.toLowerCase(c3);
        this.f3062k = KeyEvent.normalizeMetaState(i2);
        this.f3065n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i) {
        this.f3063l = null;
        this.f3064m = i;
        this.f3074w = true;
        this.f3065n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i) {
        setTitle(this.f3065n.f3028a.getString(i));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i) {
        int i2;
        Context context = this.f3065n.f3028a;
        View viewInflate = LayoutInflater.from(context).inflate(i, (ViewGroup) new LinearLayout(context), false);
        this.f3077z = viewInflate;
        this.f3052A = null;
        if (viewInflate != null && viewInflate.getId() == -1 && (i2 = this.f3055a) > 0) {
            viewInflate.setId(i2);
        }
        m mVar = this.f3065n;
        mVar.f3035k = true;
        mVar.p(true);
        return this;
    }
}
