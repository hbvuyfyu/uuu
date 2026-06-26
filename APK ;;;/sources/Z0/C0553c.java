package z0;

import M0.m;
import Z0.i;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Xml;
import com.camera.com.R;
import java.io.IOException;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;
import w0.AbstractC0539a;

/* JADX INFO: renamed from: z0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0553c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0552b f4456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0552b f4457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4458c;
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f4459e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f4460f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f4461g;
    public final float h;
    public final int i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f4462j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f4463k;

    public C0553c(Context context, C0552b c0552b) {
        AttributeSet attributeSet;
        int styleAttribute;
        int next;
        C0552b c0552b2 = new C0552b();
        c0552b2.i = 255;
        c0552b2.f4440k = -2;
        c0552b2.f4441l = -2;
        c0552b2.f4442m = -2;
        c0552b2.f4449t = Boolean.TRUE;
        this.f4457b = c0552b2;
        int i = c0552b.f4433a;
        if (i != 0) {
            try {
                XmlResourceParser xml = context.getResources().getXml(i);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                if (!TextUtils.equals(xml.getName(), "badge")) {
                    throw new XmlPullParserException("Must have a <" + ((Object) "badge") + "> start tag");
                }
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                attributeSet = attributeSetAsAttributeSet;
                styleAttribute = attributeSetAsAttributeSet.getStyleAttribute();
            } catch (IOException | XmlPullParserException e2) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load badge resource ID #0x" + Integer.toHexString(i));
                notFoundException.initCause(e2);
                throw notFoundException;
            }
        } else {
            attributeSet = null;
            styleAttribute = 0;
        }
        TypedArray typedArrayG = m.g(context, attributeSet, AbstractC0539a.f4340a, R.attr.badgeStyle, styleAttribute == 0 ? R.style.Widget_MaterialComponents_Badge : styleAttribute, new int[0]);
        Resources resources = context.getResources();
        this.f4458c = typedArrayG.getDimensionPixelSize(4, -1);
        this.i = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_horizontal_edge_offset);
        this.f4462j = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_text_horizontal_edge_offset);
        this.d = typedArrayG.getDimensionPixelSize(14, -1);
        this.f4459e = typedArrayG.getDimension(12, resources.getDimension(R.dimen.m3_badge_size));
        this.f4461g = typedArrayG.getDimension(17, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.f4460f = typedArrayG.getDimension(3, resources.getDimension(R.dimen.m3_badge_size));
        this.h = typedArrayG.getDimension(13, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.f4463k = typedArrayG.getInt(24, 1);
        C0552b c0552b3 = this.f4457b;
        int i2 = c0552b.i;
        c0552b3.i = i2 == -2 ? 255 : i2;
        int i3 = c0552b.f4440k;
        if (i3 != -2) {
            c0552b3.f4440k = i3;
        } else if (typedArrayG.hasValue(23)) {
            this.f4457b.f4440k = typedArrayG.getInt(23, 0);
        } else {
            this.f4457b.f4440k = -1;
        }
        String str = c0552b.f4439j;
        if (str != null) {
            this.f4457b.f4439j = str;
        } else if (typedArrayG.hasValue(7)) {
            this.f4457b.f4439j = typedArrayG.getString(7);
        }
        C0552b c0552b4 = this.f4457b;
        c0552b4.f4444o = c0552b.f4444o;
        CharSequence charSequence = c0552b.f4445p;
        c0552b4.f4445p = charSequence == null ? context.getString(R.string.mtrl_badge_numberless_content_description) : charSequence;
        C0552b c0552b5 = this.f4457b;
        int i4 = c0552b.f4446q;
        c0552b5.f4446q = i4 == 0 ? R.plurals.mtrl_badge_content_description : i4;
        int i5 = c0552b.f4447r;
        c0552b5.f4447r = i5 == 0 ? R.string.mtrl_exceed_max_badge_number_content_description : i5;
        Boolean bool = c0552b.f4449t;
        c0552b5.f4449t = Boolean.valueOf(bool == null || bool.booleanValue());
        C0552b c0552b6 = this.f4457b;
        int i6 = c0552b.f4441l;
        c0552b6.f4441l = i6 == -2 ? typedArrayG.getInt(21, -2) : i6;
        C0552b c0552b7 = this.f4457b;
        int i7 = c0552b.f4442m;
        c0552b7.f4442m = i7 == -2 ? typedArrayG.getInt(22, -2) : i7;
        C0552b c0552b8 = this.f4457b;
        Integer num = c0552b.f4436e;
        c0552b8.f4436e = Integer.valueOf(num == null ? typedArrayG.getResourceId(5, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num.intValue());
        C0552b c0552b9 = this.f4457b;
        Integer num2 = c0552b.f4437f;
        c0552b9.f4437f = Integer.valueOf(num2 == null ? typedArrayG.getResourceId(6, 0) : num2.intValue());
        C0552b c0552b10 = this.f4457b;
        Integer num3 = c0552b.f4438g;
        c0552b10.f4438g = Integer.valueOf(num3 == null ? typedArrayG.getResourceId(15, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num3.intValue());
        C0552b c0552b11 = this.f4457b;
        Integer num4 = c0552b.h;
        c0552b11.h = Integer.valueOf(num4 == null ? typedArrayG.getResourceId(16, 0) : num4.intValue());
        C0552b c0552b12 = this.f4457b;
        Integer num5 = c0552b.f4434b;
        c0552b12.f4434b = Integer.valueOf(num5 == null ? i.x(context, typedArrayG, 1).getDefaultColor() : num5.intValue());
        C0552b c0552b13 = this.f4457b;
        Integer num6 = c0552b.d;
        c0552b13.d = Integer.valueOf(num6 == null ? typedArrayG.getResourceId(8, R.style.TextAppearance_MaterialComponents_Badge) : num6.intValue());
        Integer num7 = c0552b.f4435c;
        if (num7 != null) {
            this.f4457b.f4435c = num7;
        } else if (typedArrayG.hasValue(9)) {
            this.f4457b.f4435c = Integer.valueOf(i.x(context, typedArrayG, 9).getDefaultColor());
        } else {
            int iIntValue = this.f4457b.d.intValue();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iIntValue, AbstractC0539a.f4336C);
            typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
            ColorStateList colorStateListX = i.x(context, typedArrayObtainStyledAttributes, 3);
            i.x(context, typedArrayObtainStyledAttributes, 4);
            i.x(context, typedArrayObtainStyledAttributes, 5);
            typedArrayObtainStyledAttributes.getInt(2, 0);
            typedArrayObtainStyledAttributes.getInt(1, 1);
            int i8 = typedArrayObtainStyledAttributes.hasValue(12) ? 12 : 10;
            typedArrayObtainStyledAttributes.getResourceId(i8, 0);
            typedArrayObtainStyledAttributes.getString(i8);
            typedArrayObtainStyledAttributes.getBoolean(14, false);
            i.x(context, typedArrayObtainStyledAttributes, 6);
            typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
            typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
            typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iIntValue, AbstractC0539a.f4355s);
            typedArrayObtainStyledAttributes2.hasValue(0);
            typedArrayObtainStyledAttributes2.getFloat(0, 0.0f);
            typedArrayObtainStyledAttributes2.recycle();
            this.f4457b.f4435c = Integer.valueOf(colorStateListX.getDefaultColor());
        }
        C0552b c0552b14 = this.f4457b;
        Integer num8 = c0552b.f4448s;
        c0552b14.f4448s = Integer.valueOf(num8 == null ? typedArrayG.getInt(2, 8388661) : num8.intValue());
        C0552b c0552b15 = this.f4457b;
        Integer num9 = c0552b.f4450u;
        c0552b15.f4450u = Integer.valueOf(num9 == null ? typedArrayG.getDimensionPixelSize(11, resources.getDimensionPixelSize(R.dimen.mtrl_badge_long_text_horizontal_padding)) : num9.intValue());
        C0552b c0552b16 = this.f4457b;
        Integer num10 = c0552b.f4451v;
        c0552b16.f4451v = Integer.valueOf(num10 == null ? typedArrayG.getDimensionPixelSize(10, resources.getDimensionPixelSize(R.dimen.m3_badge_with_text_vertical_padding)) : num10.intValue());
        C0552b c0552b17 = this.f4457b;
        Integer num11 = c0552b.f4452w;
        c0552b17.f4452w = Integer.valueOf(num11 == null ? typedArrayG.getDimensionPixelOffset(18, 0) : num11.intValue());
        C0552b c0552b18 = this.f4457b;
        Integer num12 = c0552b.f4453x;
        c0552b18.f4453x = Integer.valueOf(num12 == null ? typedArrayG.getDimensionPixelOffset(25, 0) : num12.intValue());
        C0552b c0552b19 = this.f4457b;
        Integer num13 = c0552b.f4454y;
        c0552b19.f4454y = Integer.valueOf(num13 == null ? typedArrayG.getDimensionPixelOffset(19, c0552b19.f4452w.intValue()) : num13.intValue());
        C0552b c0552b20 = this.f4457b;
        Integer num14 = c0552b.f4455z;
        c0552b20.f4455z = Integer.valueOf(num14 == null ? typedArrayG.getDimensionPixelOffset(26, c0552b20.f4453x.intValue()) : num14.intValue());
        C0552b c0552b21 = this.f4457b;
        Integer num15 = c0552b.f4431C;
        c0552b21.f4431C = Integer.valueOf(num15 == null ? typedArrayG.getDimensionPixelOffset(20, 0) : num15.intValue());
        C0552b c0552b22 = this.f4457b;
        Integer num16 = c0552b.f4429A;
        c0552b22.f4429A = Integer.valueOf(num16 == null ? 0 : num16.intValue());
        C0552b c0552b23 = this.f4457b;
        Integer num17 = c0552b.f4430B;
        c0552b23.f4430B = Integer.valueOf(num17 == null ? 0 : num17.intValue());
        C0552b c0552b24 = this.f4457b;
        Boolean bool2 = c0552b.f4432D;
        c0552b24.f4432D = Boolean.valueOf(bool2 == null ? typedArrayG.getBoolean(0, false) : bool2.booleanValue());
        typedArrayG.recycle();
        Locale locale = c0552b.f4443n;
        if (locale == null) {
            this.f4457b.f4443n = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            this.f4457b.f4443n = locale;
        }
        this.f4456a = c0552b;
    }
}
