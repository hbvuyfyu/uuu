package l;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: renamed from: l.B, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0341B extends ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i0.l f3120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C.d f3121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3122c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0341B(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        AbstractC0372Q0.a(context);
        this.f3122c = false;
        AbstractC0370P0.a(this, getContext());
        i0.l lVar = new i0.l(this);
        this.f3120a = lVar;
        lVar.d(attributeSet, i);
        C.d dVar = new C.d(this);
        this.f3121b = dVar;
        dVar.d(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        i0.l lVar = this.f3120a;
        if (lVar != null) {
            lVar.a();
        }
        C.d dVar = this.f3121b;
        if (dVar != null) {
            dVar.a();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        i0.l lVar = this.f3120a;
        if (lVar != null) {
            return lVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        i0.l lVar = this.f3120a;
        if (lVar != null) {
            return lVar.c();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        C0373R0 c0373r0;
        C.d dVar = this.f3121b;
        if (dVar == null || (c0373r0 = (C0373R0) dVar.f231c) == null) {
            return null;
        }
        return c0373r0.f3202a;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        C0373R0 c0373r0;
        C.d dVar = this.f3121b;
        if (dVar == null || (c0373r0 = (C0373R0) dVar.f231c) == null) {
            return null;
        }
        return c0373r0.f3203b;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.f3121b.f230b).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        i0.l lVar = this.f3120a;
        if (lVar != null) {
            lVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        i0.l lVar = this.f3120a;
        if (lVar != null) {
            lVar.f(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C.d dVar = this.f3121b;
        if (dVar != null) {
            dVar.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        C.d dVar = this.f3121b;
        if (dVar != null && drawable != null && !this.f3122c) {
            dVar.f229a = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (dVar != null) {
            dVar.a();
            if (this.f3122c) {
                return;
            }
            ImageView imageView = (ImageView) dVar.f230b;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(dVar.f229a);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.f3122c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        C.d dVar = this.f3121b;
        if (dVar != null) {
            ImageView imageView = (ImageView) dVar.f230b;
            if (i != 0) {
                Drawable drawableU = U.t.u(imageView.getContext(), i);
                if (drawableU != null) {
                    AbstractC0408k0.a(drawableU);
                }
                imageView.setImageDrawable(drawableU);
            } else {
                imageView.setImageDrawable(null);
            }
            dVar.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C.d dVar = this.f3121b;
        if (dVar != null) {
            dVar.a();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        i0.l lVar = this.f3120a;
        if (lVar != null) {
            lVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        i0.l lVar = this.f3120a;
        if (lVar != null) {
            lVar.i(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        C.d dVar = this.f3121b;
        if (dVar != null) {
            if (((C0373R0) dVar.f231c) == null) {
                dVar.f231c = new C0373R0();
            }
            C0373R0 c0373r0 = (C0373R0) dVar.f231c;
            c0373r0.f3202a = colorStateList;
            c0373r0.d = true;
            dVar.a();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C.d dVar = this.f3121b;
        if (dVar != null) {
            if (((C0373R0) dVar.f231c) == null) {
                dVar.f231c = new C0373R0();
            }
            C0373R0 c0373r0 = (C0373R0) dVar.f231c;
            c0373r0.f3203b = mode;
            c0373r0.f3204c = true;
            dVar.a();
        }
    }
}
