package L;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;
import android.view.View;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import x0.AbstractC0541a;

/* JADX INFO: renamed from: L.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0174d implements InterfaceC0173c, InterfaceC0175e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f512c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f513e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Cloneable f514f;

    public /* synthetic */ C0174d() {
        this.f510a = 0;
    }

    @Override // L.InterfaceC0173c
    public void a(Bundle bundle) {
        this.f514f = bundle;
    }

    public void b(u0 u0Var, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if ((((i0) it.next()).f535a.c() & 8) != 0) {
                ((View) this.f513e).setTranslationY(AbstractC0541a.c(this.d, 0, r3.f535a.b()));
                return;
            }
        }
    }

    @Override // L.InterfaceC0173c
    public void c(Uri uri) {
        this.f513e = uri;
    }

    @Override // L.InterfaceC0175e
    public int d() {
        return this.f512c;
    }

    @Override // L.InterfaceC0175e
    public ClipData i() {
        return (ClipData) this.f511b;
    }

    @Override // L.InterfaceC0173c
    public C0176f k() {
        return new C0176f(new C0174d(this));
    }

    @Override // L.InterfaceC0175e
    public int n() {
        return this.d;
    }

    @Override // L.InterfaceC0175e
    public ContentInfo t() {
        return null;
    }

    public String toString() {
        String str;
        switch (this.f510a) {
            case 1:
                StringBuilder sb = new StringBuilder("ContentInfoCompat{clip=");
                sb.append(((ClipData) this.f511b).getDescription());
                sb.append(", source=");
                int i = this.f512c;
                sb.append(i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? String.valueOf(i) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP");
                sb.append(", flags=");
                int i2 = this.d;
                sb.append((i2 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i2));
                Uri uri = (Uri) this.f513e;
                if (uri == null) {
                    str = "";
                } else {
                    str = ", hasLinkUri(" + uri.toString().length() + ")";
                }
                sb.append(str);
                sb.append(((Bundle) this.f514f) != null ? ", hasExtras" : "");
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // L.InterfaceC0173c
    public void w(int i) {
        this.d = i;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [int[], java.lang.Cloneable] */
    public C0174d(View view) {
        this.f510a = 2;
        this.f514f = new int[2];
        this.f513e = view;
    }

    public C0174d(C0174d c0174d) {
        this.f510a = 1;
        ClipData clipData = (ClipData) c0174d.f511b;
        clipData.getClass();
        this.f511b = clipData;
        int i = c0174d.f512c;
        if (i < 0) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException("source is out of range of [0, 5] (too low)");
        }
        if (i <= 5) {
            this.f512c = i;
            int i2 = c0174d.d;
            if ((i2 & 1) == i2) {
                this.d = i2;
                this.f513e = (Uri) c0174d.f513e;
                this.f514f = (Bundle) c0174d.f514f;
                return;
            } else {
                throw new IllegalArgumentException("Requested flags 0x" + Integer.toHexString(i2) + ", but only 0x" + Integer.toHexString(1) + " are allowed");
            }
        }
        Locale locale2 = Locale.US;
        throw new IllegalArgumentException("source is out of range of [0, 5] (too high)");
    }
}
