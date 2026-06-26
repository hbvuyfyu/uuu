package androidx.core.graphics.drawable;

import E.c;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Parcelable;
import androidx.versionedparcelable.CustomVersionedParcelable;

/* JADX INFO: loaded from: classes2.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final PorterDuff.Mode f1691k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f1693b;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f1698j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1692a = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f1694c = null;
    public Parcelable d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1695e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1696f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f1697g = null;
    public PorterDuff.Mode h = f1691k;
    public String i = null;

    public final String toString() {
        String str;
        int iA;
        if (this.f1692a == -1) {
            return String.valueOf(this.f1693b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.f1692a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.f1692a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f1693b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f1693b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f1698j);
                sb.append(" id=");
                int i = this.f1692a;
                if (i == -1) {
                    iA = c.a(this.f1693b);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("called getResId() on " + this);
                    }
                    iA = this.f1695e;
                }
                sb.append(String.format("0x%08x", Integer.valueOf(iA)));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f1695e);
                if (this.f1696f != 0) {
                    sb.append(" off=");
                    sb.append(this.f1696f);
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f1693b);
                break;
        }
        if (this.f1697g != null) {
            sb.append(" tint=");
            sb.append(this.f1697g);
        }
        if (this.h != f1691k) {
            sb.append(" mode=");
            sb.append(this.h);
        }
        sb.append(")");
        return sb.toString();
    }
}
