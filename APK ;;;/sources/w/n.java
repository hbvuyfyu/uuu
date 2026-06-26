package w;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.support.design.R;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.xmlpull.v1.XmlPullParserException;
import r.AbstractC0485e;
import s.AbstractC0487a;
import t.C0489a;
import v.AbstractC0528a;

/* JADX INFO: loaded from: classes2.dex */
public final class n {
    public static final int[] d = {0, 4, 8};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final SparseIntArray f4321e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final SparseIntArray f4322f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f4323a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4324b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f4325c = new HashMap();

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f4321e = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        f4322f = sparseIntArray2;
        sparseIntArray.append(82, 25);
        sparseIntArray.append(83, 26);
        sparseIntArray.append(85, 29);
        sparseIntArray.append(86, 30);
        sparseIntArray.append(92, 36);
        sparseIntArray.append(91, 35);
        sparseIntArray.append(63, 4);
        sparseIntArray.append(62, 3);
        sparseIntArray.append(58, 1);
        sparseIntArray.append(60, 91);
        sparseIntArray.append(59, 92);
        sparseIntArray.append(101, 6);
        sparseIntArray.append(102, 7);
        sparseIntArray.append(70, 17);
        sparseIntArray.append(71, 18);
        sparseIntArray.append(72, 19);
        sparseIntArray.append(54, 99);
        sparseIntArray.append(0, 27);
        sparseIntArray.append(87, 32);
        sparseIntArray.append(88, 33);
        sparseIntArray.append(69, 10);
        sparseIntArray.append(68, 9);
        sparseIntArray.append(106, 13);
        sparseIntArray.append(109, 16);
        sparseIntArray.append(107, 14);
        sparseIntArray.append(104, 11);
        sparseIntArray.append(108, 15);
        sparseIntArray.append(105, 12);
        sparseIntArray.append(95, 40);
        sparseIntArray.append(80, 39);
        sparseIntArray.append(79, 41);
        sparseIntArray.append(94, 42);
        sparseIntArray.append(78, 20);
        sparseIntArray.append(93, 37);
        sparseIntArray.append(67, 5);
        sparseIntArray.append(81, 87);
        sparseIntArray.append(90, 87);
        sparseIntArray.append(84, 87);
        sparseIntArray.append(61, 87);
        sparseIntArray.append(57, 87);
        sparseIntArray.append(5, 24);
        sparseIntArray.append(7, 28);
        sparseIntArray.append(23, 31);
        sparseIntArray.append(24, 8);
        sparseIntArray.append(6, 34);
        sparseIntArray.append(8, 2);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(4, 21);
        sparseIntArray.append(96, 95);
        sparseIntArray.append(73, 96);
        sparseIntArray.append(2, 22);
        sparseIntArray.append(13, 43);
        sparseIntArray.append(26, 44);
        sparseIntArray.append(21, 45);
        sparseIntArray.append(22, 46);
        sparseIntArray.append(20, 60);
        sparseIntArray.append(18, 47);
        sparseIntArray.append(19, 48);
        sparseIntArray.append(14, 49);
        sparseIntArray.append(15, 50);
        sparseIntArray.append(16, 51);
        sparseIntArray.append(17, 52);
        sparseIntArray.append(25, 53);
        sparseIntArray.append(97, 54);
        sparseIntArray.append(74, 55);
        sparseIntArray.append(98, 56);
        sparseIntArray.append(75, 57);
        sparseIntArray.append(99, 58);
        sparseIntArray.append(76, 59);
        sparseIntArray.append(64, 61);
        sparseIntArray.append(66, 62);
        sparseIntArray.append(65, 63);
        sparseIntArray.append(28, 64);
        sparseIntArray.append(121, 65);
        sparseIntArray.append(35, 66);
        sparseIntArray.append(122, 67);
        sparseIntArray.append(R.styleable.AppCompatTheme_windowActionModeOverlay, 79);
        sparseIntArray.append(1, 38);
        sparseIntArray.append(R.styleable.AppCompatTheme_windowActionBarOverlay, 68);
        sparseIntArray.append(100, 69);
        sparseIntArray.append(77, 70);
        sparseIntArray.append(R.styleable.AppCompatTheme_windowActionBar, 97);
        sparseIntArray.append(32, 71);
        sparseIntArray.append(30, 72);
        sparseIntArray.append(31, 73);
        sparseIntArray.append(33, 74);
        sparseIntArray.append(29, 75);
        sparseIntArray.append(R.styleable.AppCompatTheme_windowFixedHeightMajor, 76);
        sparseIntArray.append(89, 77);
        sparseIntArray.append(123, 78);
        sparseIntArray.append(56, 80);
        sparseIntArray.append(55, 81);
        sparseIntArray.append(R.styleable.AppCompatTheme_windowFixedWidthMajor, 82);
        sparseIntArray.append(R.styleable.AppCompatTheme_windowNoTitle, 83);
        sparseIntArray.append(R.styleable.AppCompatTheme_windowMinWidthMinor, 84);
        sparseIntArray.append(R.styleable.AppCompatTheme_windowMinWidthMajor, 85);
        sparseIntArray.append(R.styleable.AppCompatTheme_windowFixedWidthMinor, 86);
        sparseIntArray2.append(85, 6);
        sparseIntArray2.append(85, 7);
        sparseIntArray2.append(0, 27);
        sparseIntArray2.append(89, 13);
        sparseIntArray2.append(92, 16);
        sparseIntArray2.append(90, 14);
        sparseIntArray2.append(87, 11);
        sparseIntArray2.append(91, 15);
        sparseIntArray2.append(88, 12);
        sparseIntArray2.append(78, 40);
        sparseIntArray2.append(71, 39);
        sparseIntArray2.append(70, 41);
        sparseIntArray2.append(77, 42);
        sparseIntArray2.append(69, 20);
        sparseIntArray2.append(76, 37);
        sparseIntArray2.append(60, 5);
        sparseIntArray2.append(72, 87);
        sparseIntArray2.append(75, 87);
        sparseIntArray2.append(73, 87);
        sparseIntArray2.append(57, 87);
        sparseIntArray2.append(56, 87);
        sparseIntArray2.append(5, 24);
        sparseIntArray2.append(7, 28);
        sparseIntArray2.append(23, 31);
        sparseIntArray2.append(24, 8);
        sparseIntArray2.append(6, 34);
        sparseIntArray2.append(8, 2);
        sparseIntArray2.append(3, 23);
        sparseIntArray2.append(4, 21);
        sparseIntArray2.append(79, 95);
        sparseIntArray2.append(64, 96);
        sparseIntArray2.append(2, 22);
        sparseIntArray2.append(13, 43);
        sparseIntArray2.append(26, 44);
        sparseIntArray2.append(21, 45);
        sparseIntArray2.append(22, 46);
        sparseIntArray2.append(20, 60);
        sparseIntArray2.append(18, 47);
        sparseIntArray2.append(19, 48);
        sparseIntArray2.append(14, 49);
        sparseIntArray2.append(15, 50);
        sparseIntArray2.append(16, 51);
        sparseIntArray2.append(17, 52);
        sparseIntArray2.append(25, 53);
        sparseIntArray2.append(80, 54);
        sparseIntArray2.append(65, 55);
        sparseIntArray2.append(81, 56);
        sparseIntArray2.append(66, 57);
        sparseIntArray2.append(82, 58);
        sparseIntArray2.append(67, 59);
        sparseIntArray2.append(59, 62);
        sparseIntArray2.append(58, 63);
        sparseIntArray2.append(28, 64);
        sparseIntArray2.append(105, 65);
        sparseIntArray2.append(34, 66);
        sparseIntArray2.append(106, 67);
        sparseIntArray2.append(96, 79);
        sparseIntArray2.append(1, 38);
        sparseIntArray2.append(97, 98);
        sparseIntArray2.append(95, 68);
        sparseIntArray2.append(83, 69);
        sparseIntArray2.append(68, 70);
        sparseIntArray2.append(32, 71);
        sparseIntArray2.append(30, 72);
        sparseIntArray2.append(31, 73);
        sparseIntArray2.append(33, 74);
        sparseIntArray2.append(29, 75);
        sparseIntArray2.append(98, 76);
        sparseIntArray2.append(74, 77);
        sparseIntArray2.append(107, 78);
        sparseIntArray2.append(55, 80);
        sparseIntArray2.append(54, 81);
        sparseIntArray2.append(100, 82);
        sparseIntArray2.append(104, 83);
        sparseIntArray2.append(103, 84);
        sparseIntArray2.append(102, 85);
        sparseIntArray2.append(101, 86);
        sparseIntArray2.append(94, 97);
    }

    public static int[] c(C0529a c0529a, String str) {
        int iIntValue;
        String[] strArrSplit = str.split(",");
        Context context = c0529a.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i = 0;
        int i2 = 0;
        while (i < strArrSplit.length) {
            String strTrim = strArrSplit[i].trim();
            Object obj = null;
            try {
                iIntValue = q.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && c0529a.isInEditMode() && (c0529a.getParent() instanceof ConstraintLayout)) {
                ConstraintLayout constraintLayout = (ConstraintLayout) c0529a.getParent();
                if (strTrim != null) {
                    HashMap map = constraintLayout.f1662m;
                    if (map != null && map.containsKey(strTrim)) {
                        obj = constraintLayout.f1662m.get(strTrim);
                    }
                } else {
                    constraintLayout.getClass();
                }
                if (obj != null && (obj instanceof Integer)) {
                    iIntValue = ((Integer) obj).intValue();
                }
            }
            iArr[i2] = iIntValue;
            i++;
            i2++;
        }
        return i2 != strArrSplit.length ? Arrays.copyOf(iArr, i2) : iArr;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:126:0x05fc. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x0088. Please report as an issue. */
    public static C0537i d(Context context, AttributeSet attributeSet, boolean z2) {
        int i;
        String str;
        String str2;
        int i2;
        int i3;
        C0537i c0537i = new C0537i();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z2 ? r.f4329c : r.f4327a);
        int[] iArr = d;
        String[] strArr = AbstractC0487a.f3771a;
        SparseIntArray sparseIntArray = f4321e;
        l lVar = c0537i.f4233b;
        m mVar = c0537i.f4235e;
        k kVar = c0537i.f4234c;
        C0538j c0538j = c0537i.d;
        String str3 = "ConstraintSet";
        if (z2) {
            C0536h c0536h = new C0536h();
            c0536h.f4223a = new int[10];
            c0536h.f4224b = new int[10];
            c0536h.f4225c = 0;
            c0536h.d = new int[10];
            c0536h.f4226e = new float[10];
            c0536h.f4227f = 0;
            c0536h.f4228g = new int[5];
            c0536h.h = new String[5];
            c0536h.i = 0;
            c0536h.f4229j = new int[4];
            c0536h.f4230k = new boolean[4];
            c0536h.f4231l = 0;
            kVar.getClass();
            c0538j.getClass();
            mVar.getClass();
            int i4 = 0;
            for (int indexCount = typedArrayObtainStyledAttributes.getIndexCount(); i4 < indexCount; indexCount = i3) {
                int index = typedArrayObtainStyledAttributes.getIndex(i4);
                int i5 = i4;
                switch (f4322f.get(index)) {
                    case 2:
                        i3 = indexCount;
                        c0536h.b(2, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0538j.f4245I));
                        break;
                    case 3:
                    case 4:
                    case 9:
                    case 10:
                    case 25:
                    case 26:
                    case 29:
                    case 30:
                    case 32:
                    case 33:
                    case 35:
                    case 36:
                    case 61:
                    case 88:
                    case 89:
                    case 90:
                    case 91:
                    case 92:
                    default:
                        StringBuilder sb = new StringBuilder("Unknown attribute 0x");
                        i3 = indexCount;
                        sb.append(Integer.toHexString(index));
                        sb.append("   ");
                        sb.append(sparseIntArray.get(index));
                        Log.w("ConstraintSet", sb.toString());
                        break;
                    case 5:
                        i3 = indexCount;
                        c0536h.d(typedArrayObtainStyledAttributes.getString(index), 5);
                        break;
                    case 6:
                        i3 = indexCount;
                        c0536h.b(6, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0538j.f4240C));
                        break;
                    case 7:
                        i3 = indexCount;
                        c0536h.b(7, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0538j.f4241D));
                        break;
                    case 8:
                        i3 = indexCount;
                        c0536h.b(8, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0538j.f4246J));
                        break;
                    case 11:
                        i3 = indexCount;
                        c0536h.b(11, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0538j.f4252P));
                        break;
                    case 12:
                        i3 = indexCount;
                        c0536h.b(12, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0538j.f4253Q));
                        break;
                    case 13:
                        i3 = indexCount;
                        c0536h.b(13, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0538j.f4249M));
                        break;
                    case 14:
                        i3 = indexCount;
                        c0536h.b(14, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0538j.f4251O));
                        break;
                    case 15:
                        i3 = indexCount;
                        c0536h.b(15, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0538j.f4254R));
                        break;
                    case 16:
                        i3 = indexCount;
                        c0536h.b(16, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0538j.f4250N));
                        break;
                    case 17:
                        i3 = indexCount;
                        c0536h.b(17, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0538j.d));
                        break;
                    case 18:
                        i3 = indexCount;
                        c0536h.b(18, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0538j.f4269e));
                        break;
                    case 19:
                        i3 = indexCount;
                        c0536h.a(19, typedArrayObtainStyledAttributes.getFloat(index, c0538j.f4271f));
                        break;
                    case 20:
                        i3 = indexCount;
                        c0536h.a(20, typedArrayObtainStyledAttributes.getFloat(index, c0538j.f4296w));
                        break;
                    case 21:
                        i3 = indexCount;
                        c0536h.b(21, typedArrayObtainStyledAttributes.getLayoutDimension(index, c0538j.f4266c));
                        break;
                    case 22:
                        i3 = indexCount;
                        c0536h.b(22, iArr[typedArrayObtainStyledAttributes.getInt(index, lVar.f4307a)]);
                        break;
                    case 23:
                        i3 = indexCount;
                        c0536h.b(23, typedArrayObtainStyledAttributes.getLayoutDimension(index, c0538j.f4265b));
                        break;
                    case 24:
                        i3 = indexCount;
                        c0536h.b(24, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0538j.f4243F));
                        break;
                    case 27:
                        i3 = indexCount;
                        c0536h.b(27, typedArrayObtainStyledAttributes.getInt(index, c0538j.f4242E));
                        break;
                    case 28:
                        i3 = indexCount;
                        c0536h.b(28, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0538j.G));
                        break;
                    case 31:
                        i3 = indexCount;
                        c0536h.b(31, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0538j.f4247K));
                        break;
                    case 34:
                        i3 = indexCount;
                        c0536h.b(34, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0538j.f4244H));
                        break;
                    case 37:
                        i3 = indexCount;
                        c0536h.a(37, typedArrayObtainStyledAttributes.getFloat(index, c0538j.f4297x));
                        break;
                    case 38:
                        i3 = indexCount;
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, c0537i.f4232a);
                        c0537i.f4232a = resourceId;
                        c0536h.b(38, resourceId);
                        break;
                    case 39:
                        i3 = indexCount;
                        c0536h.a(39, typedArrayObtainStyledAttributes.getFloat(index, c0538j.f4257U));
                        break;
                    case 40:
                        i3 = indexCount;
                        c0536h.a(40, typedArrayObtainStyledAttributes.getFloat(index, c0538j.f4256T));
                        break;
                    case 41:
                        i3 = indexCount;
                        c0536h.b(41, typedArrayObtainStyledAttributes.getInt(index, c0538j.f4258V));
                        break;
                    case 42:
                        i3 = indexCount;
                        c0536h.b(42, typedArrayObtainStyledAttributes.getInt(index, c0538j.f4259W));
                        break;
                    case 43:
                        i3 = indexCount;
                        c0536h.a(43, typedArrayObtainStyledAttributes.getFloat(index, lVar.f4309c));
                        break;
                    case 44:
                        i3 = indexCount;
                        c0536h.c(44, true);
                        c0536h.a(44, typedArrayObtainStyledAttributes.getDimension(index, mVar.f4320m));
                        break;
                    case 45:
                        i3 = indexCount;
                        c0536h.a(45, typedArrayObtainStyledAttributes.getFloat(index, mVar.f4312b));
                        break;
                    case 46:
                        i3 = indexCount;
                        c0536h.a(46, typedArrayObtainStyledAttributes.getFloat(index, mVar.f4313c));
                        break;
                    case 47:
                        i3 = indexCount;
                        c0536h.a(47, typedArrayObtainStyledAttributes.getFloat(index, mVar.d));
                        break;
                    case 48:
                        i3 = indexCount;
                        c0536h.a(48, typedArrayObtainStyledAttributes.getFloat(index, mVar.f4314e));
                        break;
                    case 49:
                        i3 = indexCount;
                        c0536h.a(49, typedArrayObtainStyledAttributes.getDimension(index, mVar.f4315f));
                        break;
                    case 50:
                        i3 = indexCount;
                        c0536h.a(50, typedArrayObtainStyledAttributes.getDimension(index, mVar.f4316g));
                        break;
                    case 51:
                        i3 = indexCount;
                        c0536h.a(51, typedArrayObtainStyledAttributes.getDimension(index, mVar.i));
                        break;
                    case 52:
                        i3 = indexCount;
                        c0536h.a(52, typedArrayObtainStyledAttributes.getDimension(index, mVar.f4317j));
                        break;
                    case 53:
                        i3 = indexCount;
                        c0536h.a(53, typedArrayObtainStyledAttributes.getDimension(index, mVar.f4318k));
                        break;
                    case 54:
                        i3 = indexCount;
                        c0536h.b(54, typedArrayObtainStyledAttributes.getInt(index, c0538j.f4260X));
                        break;
                    case 55:
                        i3 = indexCount;
                        c0536h.b(55, typedArrayObtainStyledAttributes.getInt(index, c0538j.f4261Y));
                        break;
                    case 56:
                        i3 = indexCount;
                        c0536h.b(56, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0538j.f4262Z));
                        break;
                    case 57:
                        i3 = indexCount;
                        c0536h.b(57, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0538j.f4264a0));
                        break;
                    case 58:
                        i3 = indexCount;
                        c0536h.b(58, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0538j.b0));
                        break;
                    case 59:
                        i3 = indexCount;
                        c0536h.b(59, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0538j.f4267c0));
                        break;
                    case 60:
                        i3 = indexCount;
                        c0536h.a(60, typedArrayObtainStyledAttributes.getFloat(index, mVar.f4311a));
                        break;
                    case 62:
                        i3 = indexCount;
                        c0536h.b(62, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0538j.f4238A));
                        break;
                    case 63:
                        i3 = indexCount;
                        c0536h.a(63, typedArrayObtainStyledAttributes.getFloat(index, c0538j.f4239B));
                        break;
                    case 64:
                        i3 = indexCount;
                        c0536h.b(64, f(typedArrayObtainStyledAttributes, index, kVar.f4301a));
                        break;
                    case 65:
                        i3 = indexCount;
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            c0536h.d(typedArrayObtainStyledAttributes.getString(index), 65);
                        } else {
                            c0536h.d(strArr[typedArrayObtainStyledAttributes.getInteger(index, 0)], 65);
                        }
                        break;
                    case 66:
                        i3 = indexCount;
                        c0536h.b(66, typedArrayObtainStyledAttributes.getInt(index, 0));
                        break;
                    case 67:
                        i3 = indexCount;
                        c0536h.a(67, typedArrayObtainStyledAttributes.getFloat(index, kVar.f4304e));
                        break;
                    case 68:
                        i3 = indexCount;
                        c0536h.a(68, typedArrayObtainStyledAttributes.getFloat(index, lVar.d));
                        break;
                    case 69:
                        i3 = indexCount;
                        c0536h.a(69, typedArrayObtainStyledAttributes.getFloat(index, 1.0f));
                        break;
                    case 70:
                        i3 = indexCount;
                        c0536h.a(70, typedArrayObtainStyledAttributes.getFloat(index, 1.0f));
                        break;
                    case 71:
                        i3 = indexCount;
                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                        break;
                    case 72:
                        i3 = indexCount;
                        c0536h.b(72, typedArrayObtainStyledAttributes.getInt(index, c0538j.f4272f0));
                        break;
                    case 73:
                        i3 = indexCount;
                        c0536h.b(73, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0538j.f4274g0));
                        break;
                    case 74:
                        i3 = indexCount;
                        c0536h.d(typedArrayObtainStyledAttributes.getString(index), 74);
                        break;
                    case 75:
                        i3 = indexCount;
                        c0536h.c(75, typedArrayObtainStyledAttributes.getBoolean(index, c0538j.f4286n0));
                        break;
                    case 76:
                        i3 = indexCount;
                        c0536h.b(76, typedArrayObtainStyledAttributes.getInt(index, kVar.f4303c));
                        break;
                    case 77:
                        i3 = indexCount;
                        c0536h.d(typedArrayObtainStyledAttributes.getString(index), 77);
                        break;
                    case 78:
                        i3 = indexCount;
                        c0536h.b(78, typedArrayObtainStyledAttributes.getInt(index, lVar.f4308b));
                        break;
                    case 79:
                        i3 = indexCount;
                        c0536h.a(79, typedArrayObtainStyledAttributes.getFloat(index, kVar.d));
                        break;
                    case R.styleable.AppCompatTheme_panelBackground /* 80 */:
                        i3 = indexCount;
                        c0536h.c(80, typedArrayObtainStyledAttributes.getBoolean(index, c0538j.f4282l0));
                        break;
                    case 81:
                        i3 = indexCount;
                        c0536h.c(81, typedArrayObtainStyledAttributes.getBoolean(index, c0538j.f4284m0));
                        break;
                    case 82:
                        i3 = indexCount;
                        c0536h.b(82, typedArrayObtainStyledAttributes.getInteger(index, kVar.f4302b));
                        break;
                    case 83:
                        i3 = indexCount;
                        c0536h.b(83, f(typedArrayObtainStyledAttributes, index, mVar.h));
                        break;
                    case 84:
                        i3 = indexCount;
                        c0536h.b(84, typedArrayObtainStyledAttributes.getInteger(index, kVar.f4306g));
                        break;
                    case 85:
                        i3 = indexCount;
                        c0536h.a(85, typedArrayObtainStyledAttributes.getFloat(index, kVar.f4305f));
                        break;
                    case 86:
                        i3 = indexCount;
                        int i6 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i6 == 1) {
                            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            kVar.i = resourceId2;
                            c0536h.b(89, resourceId2);
                            if (kVar.i != -1) {
                                c0536h.b(88, -2);
                            }
                        } else if (i6 == 3) {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            kVar.h = string;
                            c0536h.d(string, 90);
                            if (kVar.h.indexOf("/") > 0) {
                                int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                kVar.i = resourceId3;
                                c0536h.b(89, resourceId3);
                                c0536h.b(88, -2);
                            } else {
                                c0536h.b(88, -1);
                            }
                        } else {
                            c0536h.b(88, typedArrayObtainStyledAttributes.getInteger(index, kVar.i));
                        }
                        break;
                    case 87:
                        i3 = indexCount;
                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                        break;
                    case 93:
                        i3 = indexCount;
                        c0536h.b(93, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0538j.f4248L));
                        break;
                    case 94:
                        i3 = indexCount;
                        c0536h.b(94, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0538j.f4255S));
                        break;
                    case 95:
                        i3 = indexCount;
                        g(c0536h, typedArrayObtainStyledAttributes, index, 0);
                        break;
                    case 96:
                        i3 = indexCount;
                        g(c0536h, typedArrayObtainStyledAttributes, index, 1);
                        break;
                    case 97:
                        i3 = indexCount;
                        c0536h.b(97, typedArrayObtainStyledAttributes.getInt(index, c0538j.f4288o0));
                        break;
                    case 98:
                        i3 = indexCount;
                        int i7 = AbstractC0528a.f4135q;
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            c0537i.f4232a = typedArrayObtainStyledAttributes.getResourceId(index, c0537i.f4232a);
                        }
                        break;
                    case 99:
                        i3 = indexCount;
                        c0536h.c(99, typedArrayObtainStyledAttributes.getBoolean(index, c0538j.f4273g));
                        break;
                }
                i4 = i5 + 1;
            }
        } else {
            String str4 = "CURRENTLY UNSUPPORTED";
            int i8 = 1;
            int i9 = 0;
            for (int indexCount2 = typedArrayObtainStyledAttributes.getIndexCount(); i9 < indexCount2; indexCount2 = i) {
                int index2 = typedArrayObtainStyledAttributes.getIndex(i9);
                if (index2 != i8 && 23 != index2) {
                    if (24 != index2) {
                        kVar.getClass();
                        c0538j.getClass();
                        mVar.getClass();
                    }
                }
                switch (sparseIntArray.get(index2)) {
                    case 1:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4289p = f(typedArrayObtainStyledAttributes, index2, c0538j.f4289p);
                        i2 = 1;
                        break;
                    case 2:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4245I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0538j.f4245I);
                        i2 = 1;
                        break;
                    case 3:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4287o = f(typedArrayObtainStyledAttributes, index2, c0538j.f4287o);
                        i2 = 1;
                        break;
                    case 4:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4285n = f(typedArrayObtainStyledAttributes, index2, c0538j.f4285n);
                        i2 = 1;
                        break;
                    case 5:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4298y = typedArrayObtainStyledAttributes.getString(index2);
                        i2 = 1;
                        break;
                    case 6:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4240C = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, c0538j.f4240C);
                        i2 = 1;
                        break;
                    case 7:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4241D = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, c0538j.f4241D);
                        i2 = 1;
                        break;
                    case 8:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4246J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0538j.f4246J);
                        i2 = 1;
                        break;
                    case 9:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4295v = f(typedArrayObtainStyledAttributes, index2, c0538j.f4295v);
                        i2 = 1;
                        break;
                    case 10:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4294u = f(typedArrayObtainStyledAttributes, index2, c0538j.f4294u);
                        i2 = 1;
                        break;
                    case 11:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4252P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0538j.f4252P);
                        i2 = 1;
                        break;
                    case 12:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4253Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0538j.f4253Q);
                        i2 = 1;
                        break;
                    case 13:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4249M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0538j.f4249M);
                        i2 = 1;
                        break;
                    case 14:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4251O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0538j.f4251O);
                        i2 = 1;
                        break;
                    case 15:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4254R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0538j.f4254R);
                        i2 = 1;
                        break;
                    case 16:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4250N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0538j.f4250N);
                        i2 = 1;
                        break;
                    case 17:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, c0538j.d);
                        i2 = 1;
                        break;
                    case 18:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4269e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, c0538j.f4269e);
                        i2 = 1;
                        break;
                    case 19:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4271f = typedArrayObtainStyledAttributes.getFloat(index2, c0538j.f4271f);
                        i2 = 1;
                        break;
                    case 20:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4296w = typedArrayObtainStyledAttributes.getFloat(index2, c0538j.f4296w);
                        i2 = 1;
                        break;
                    case 21:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4266c = typedArrayObtainStyledAttributes.getLayoutDimension(index2, c0538j.f4266c);
                        i2 = 1;
                        break;
                    case 22:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        int i10 = typedArrayObtainStyledAttributes.getInt(index2, lVar.f4307a);
                        lVar.f4307a = i10;
                        lVar.f4307a = iArr[i10];
                        i2 = 1;
                        break;
                    case 23:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4265b = typedArrayObtainStyledAttributes.getLayoutDimension(index2, c0538j.f4265b);
                        i2 = 1;
                        break;
                    case 24:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4243F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0538j.f4243F);
                        i2 = 1;
                        break;
                    case 25:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.h = f(typedArrayObtainStyledAttributes, index2, c0538j.h);
                        i2 = 1;
                        break;
                    case 26:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.i = f(typedArrayObtainStyledAttributes, index2, c0538j.i);
                        i2 = 1;
                        break;
                    case 27:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4242E = typedArrayObtainStyledAttributes.getInt(index2, c0538j.f4242E);
                        i2 = 1;
                        break;
                    case 28:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0538j.G);
                        i2 = 1;
                        break;
                    case 29:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4277j = f(typedArrayObtainStyledAttributes, index2, c0538j.f4277j);
                        i2 = 1;
                        break;
                    case 30:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4279k = f(typedArrayObtainStyledAttributes, index2, c0538j.f4279k);
                        i2 = 1;
                        break;
                    case 31:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4247K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0538j.f4247K);
                        i2 = 1;
                        break;
                    case 32:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4292s = f(typedArrayObtainStyledAttributes, index2, c0538j.f4292s);
                        i2 = 1;
                        break;
                    case 33:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4293t = f(typedArrayObtainStyledAttributes, index2, c0538j.f4293t);
                        i2 = 1;
                        break;
                    case 34:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4244H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0538j.f4244H);
                        i2 = 1;
                        break;
                    case 35:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4283m = f(typedArrayObtainStyledAttributes, index2, c0538j.f4283m);
                        i2 = 1;
                        break;
                    case 36:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4281l = f(typedArrayObtainStyledAttributes, index2, c0538j.f4281l);
                        i2 = 1;
                        break;
                    case 37:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4297x = typedArrayObtainStyledAttributes.getFloat(index2, c0538j.f4297x);
                        i2 = 1;
                        break;
                    case 38:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0537i.f4232a = typedArrayObtainStyledAttributes.getResourceId(index2, c0537i.f4232a);
                        i2 = 1;
                        break;
                    case 39:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4257U = typedArrayObtainStyledAttributes.getFloat(index2, c0538j.f4257U);
                        i2 = 1;
                        break;
                    case 40:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4256T = typedArrayObtainStyledAttributes.getFloat(index2, c0538j.f4256T);
                        i2 = 1;
                        break;
                    case 41:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4258V = typedArrayObtainStyledAttributes.getInt(index2, c0538j.f4258V);
                        i2 = 1;
                        break;
                    case 42:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4259W = typedArrayObtainStyledAttributes.getInt(index2, c0538j.f4259W);
                        i2 = 1;
                        break;
                    case 43:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        lVar.f4309c = typedArrayObtainStyledAttributes.getFloat(index2, lVar.f4309c);
                        i2 = 1;
                        break;
                    case 44:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        mVar.f4319l = true;
                        mVar.f4320m = typedArrayObtainStyledAttributes.getDimension(index2, mVar.f4320m);
                        i2 = 1;
                        break;
                    case 45:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        mVar.f4312b = typedArrayObtainStyledAttributes.getFloat(index2, mVar.f4312b);
                        i2 = 1;
                        break;
                    case 46:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        mVar.f4313c = typedArrayObtainStyledAttributes.getFloat(index2, mVar.f4313c);
                        i2 = 1;
                        break;
                    case 47:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        mVar.d = typedArrayObtainStyledAttributes.getFloat(index2, mVar.d);
                        i2 = 1;
                        break;
                    case 48:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        mVar.f4314e = typedArrayObtainStyledAttributes.getFloat(index2, mVar.f4314e);
                        i2 = 1;
                        break;
                    case 49:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        mVar.f4315f = typedArrayObtainStyledAttributes.getDimension(index2, mVar.f4315f);
                        i2 = 1;
                        break;
                    case 50:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        mVar.f4316g = typedArrayObtainStyledAttributes.getDimension(index2, mVar.f4316g);
                        i2 = 1;
                        break;
                    case 51:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        mVar.i = typedArrayObtainStyledAttributes.getDimension(index2, mVar.i);
                        i2 = 1;
                        break;
                    case 52:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        mVar.f4317j = typedArrayObtainStyledAttributes.getDimension(index2, mVar.f4317j);
                        i2 = 1;
                        break;
                    case 53:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        mVar.f4318k = typedArrayObtainStyledAttributes.getDimension(index2, mVar.f4318k);
                        i2 = 1;
                        break;
                    case 54:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4260X = typedArrayObtainStyledAttributes.getInt(index2, c0538j.f4260X);
                        i2 = 1;
                        break;
                    case 55:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4261Y = typedArrayObtainStyledAttributes.getInt(index2, c0538j.f4261Y);
                        i2 = 1;
                        break;
                    case 56:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4262Z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0538j.f4262Z);
                        i2 = 1;
                        break;
                    case 57:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4264a0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0538j.f4264a0);
                        i2 = 1;
                        break;
                    case 58:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0538j.b0);
                        i2 = 1;
                        break;
                    case 59:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4267c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0538j.f4267c0);
                        i2 = 1;
                        break;
                    case 60:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        mVar.f4311a = typedArrayObtainStyledAttributes.getFloat(index2, mVar.f4311a);
                        i2 = 1;
                        break;
                    case 61:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4299z = f(typedArrayObtainStyledAttributes, index2, c0538j.f4299z);
                        i2 = 1;
                        break;
                    case 62:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4238A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0538j.f4238A);
                        i2 = 1;
                        break;
                    case 63:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        c0538j.f4239B = typedArrayObtainStyledAttributes.getFloat(index2, c0538j.f4239B);
                        i2 = 1;
                        break;
                    case 64:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        kVar.f4301a = f(typedArrayObtainStyledAttributes, index2, kVar.f4301a);
                        i2 = 1;
                        break;
                    case 65:
                        i = indexCount2;
                        str = str4;
                        str2 = str3;
                        if (typedArrayObtainStyledAttributes.peekValue(index2).type == 3) {
                            typedArrayObtainStyledAttributes.getString(index2);
                            kVar.getClass();
                            i2 = 1;
                        } else {
                            String str5 = strArr[typedArrayObtainStyledAttributes.getInteger(index2, 0)];
                            kVar.getClass();
                            i2 = 1;
                        }
                        break;
                    case 66:
                        i = indexCount2;
                        str = str4;
                        typedArrayObtainStyledAttributes.getInt(index2, 0);
                        kVar.getClass();
                        str2 = str3;
                        i2 = 1;
                        break;
                    case 67:
                        i = indexCount2;
                        str = str4;
                        kVar.f4304e = typedArrayObtainStyledAttributes.getFloat(index2, kVar.f4304e);
                        str2 = str3;
                        i2 = 1;
                        break;
                    case 68:
                        i = indexCount2;
                        str = str4;
                        lVar.d = typedArrayObtainStyledAttributes.getFloat(index2, lVar.d);
                        str2 = str3;
                        i2 = 1;
                        break;
                    case 69:
                        i = indexCount2;
                        str = str4;
                        c0538j.f4268d0 = typedArrayObtainStyledAttributes.getFloat(index2, 1.0f);
                        str2 = str3;
                        i2 = 1;
                        break;
                    case 70:
                        i = indexCount2;
                        str = str4;
                        c0538j.f4270e0 = typedArrayObtainStyledAttributes.getFloat(index2, 1.0f);
                        str2 = str3;
                        i2 = 1;
                        break;
                    case 71:
                        i = indexCount2;
                        str = str4;
                        Log.e(str3, str);
                        str2 = str3;
                        i2 = 1;
                        break;
                    case 72:
                        i = indexCount2;
                        c0538j.f4272f0 = typedArrayObtainStyledAttributes.getInt(index2, c0538j.f4272f0);
                        str = str4;
                        i2 = 1;
                        str2 = str3;
                        break;
                    case 73:
                        i = indexCount2;
                        c0538j.f4274g0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0538j.f4274g0);
                        str = str4;
                        i2 = 1;
                        str2 = str3;
                        break;
                    case 74:
                        i = indexCount2;
                        c0538j.f4278j0 = typedArrayObtainStyledAttributes.getString(index2);
                        str = str4;
                        i2 = 1;
                        str2 = str3;
                        break;
                    case 75:
                        i = indexCount2;
                        c0538j.f4286n0 = typedArrayObtainStyledAttributes.getBoolean(index2, c0538j.f4286n0);
                        str = str4;
                        i2 = 1;
                        str2 = str3;
                        break;
                    case 76:
                        i = indexCount2;
                        kVar.f4303c = typedArrayObtainStyledAttributes.getInt(index2, kVar.f4303c);
                        str = str4;
                        i2 = 1;
                        str2 = str3;
                        break;
                    case 77:
                        i = indexCount2;
                        c0538j.f4280k0 = typedArrayObtainStyledAttributes.getString(index2);
                        str = str4;
                        i2 = 1;
                        str2 = str3;
                        break;
                    case 78:
                        i = indexCount2;
                        lVar.f4308b = typedArrayObtainStyledAttributes.getInt(index2, lVar.f4308b);
                        str = str4;
                        i2 = 1;
                        str2 = str3;
                        break;
                    case 79:
                        i = indexCount2;
                        kVar.d = typedArrayObtainStyledAttributes.getFloat(index2, kVar.d);
                        str = str4;
                        i2 = 1;
                        str2 = str3;
                        break;
                    case R.styleable.AppCompatTheme_panelBackground /* 80 */:
                        i = indexCount2;
                        c0538j.f4282l0 = typedArrayObtainStyledAttributes.getBoolean(index2, c0538j.f4282l0);
                        str = str4;
                        i2 = 1;
                        str2 = str3;
                        break;
                    case 81:
                        i = indexCount2;
                        c0538j.f4284m0 = typedArrayObtainStyledAttributes.getBoolean(index2, c0538j.f4284m0);
                        str = str4;
                        i2 = 1;
                        str2 = str3;
                        break;
                    case 82:
                        i = indexCount2;
                        kVar.f4302b = typedArrayObtainStyledAttributes.getInteger(index2, kVar.f4302b);
                        str = str4;
                        i2 = 1;
                        str2 = str3;
                        break;
                    case 83:
                        i = indexCount2;
                        mVar.h = f(typedArrayObtainStyledAttributes, index2, mVar.h);
                        str = str4;
                        i2 = 1;
                        str2 = str3;
                        break;
                    case 84:
                        i = indexCount2;
                        kVar.f4306g = typedArrayObtainStyledAttributes.getInteger(index2, kVar.f4306g);
                        str = str4;
                        i2 = 1;
                        str2 = str3;
                        break;
                    case 85:
                        i = indexCount2;
                        kVar.f4305f = typedArrayObtainStyledAttributes.getFloat(index2, kVar.f4305f);
                        str = str4;
                        i2 = 1;
                        str2 = str3;
                        break;
                    case 86:
                        i = indexCount2;
                        int i11 = typedArrayObtainStyledAttributes.peekValue(index2).type;
                        if (i11 == 1) {
                            kVar.i = typedArrayObtainStyledAttributes.getResourceId(index2, -1);
                        } else if (i11 == 3) {
                            String string2 = typedArrayObtainStyledAttributes.getString(index2);
                            kVar.h = string2;
                            if (string2.indexOf("/") > 0) {
                                kVar.i = typedArrayObtainStyledAttributes.getResourceId(index2, -1);
                            }
                        } else {
                            typedArrayObtainStyledAttributes.getInteger(index2, kVar.i);
                        }
                        str = str4;
                        i2 = 1;
                        str2 = str3;
                        break;
                    case 87:
                        i = indexCount2;
                        Log.w(str3, "unused attribute 0x" + Integer.toHexString(index2) + "   " + sparseIntArray.get(index2));
                        str = str4;
                        i2 = 1;
                        str2 = str3;
                        break;
                    case 88:
                    case 89:
                    case 90:
                    default:
                        StringBuilder sb2 = new StringBuilder("Unknown attribute 0x");
                        i = indexCount2;
                        sb2.append(Integer.toHexString(index2));
                        sb2.append("   ");
                        sb2.append(sparseIntArray.get(index2));
                        Log.w(str3, sb2.toString());
                        str = str4;
                        i2 = 1;
                        str2 = str3;
                        break;
                    case 91:
                        i = indexCount2;
                        c0538j.f4290q = f(typedArrayObtainStyledAttributes, index2, c0538j.f4290q);
                        str = str4;
                        i2 = 1;
                        str2 = str3;
                        break;
                    case 92:
                        i = indexCount2;
                        c0538j.f4291r = f(typedArrayObtainStyledAttributes, index2, c0538j.f4291r);
                        str = str4;
                        i2 = 1;
                        str2 = str3;
                        break;
                    case 93:
                        i = indexCount2;
                        c0538j.f4248L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0538j.f4248L);
                        str = str4;
                        i2 = 1;
                        str2 = str3;
                        break;
                    case 94:
                        i = indexCount2;
                        c0538j.f4255S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c0538j.f4255S);
                        str = str4;
                        i2 = 1;
                        str2 = str3;
                        break;
                    case 95:
                        i = indexCount2;
                        g(c0538j, typedArrayObtainStyledAttributes, index2, 0);
                        str = str4;
                        i2 = 1;
                        str2 = str3;
                        break;
                    case 96:
                        i = indexCount2;
                        g(c0538j, typedArrayObtainStyledAttributes, index2, 1);
                        i2 = 1;
                        str = str4;
                        str2 = str3;
                        break;
                    case 97:
                        i = indexCount2;
                        c0538j.f4288o0 = typedArrayObtainStyledAttributes.getInt(index2, c0538j.f4288o0);
                        str = str4;
                        i2 = 1;
                        str2 = str3;
                        break;
                }
                i9++;
                i8 = i2;
                str3 = str2;
                str4 = str;
            }
            if (c0538j.f4278j0 != null) {
                c0538j.f4276i0 = null;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return c0537i;
    }

    public static int f(TypedArray typedArray, int i, int i2) {
        int resourceId = typedArray.getResourceId(i, i2);
        return resourceId == -1 ? typedArray.getInt(i, -1) : resourceId;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void g(java.lang.Object r7, android.content.res.TypedArray r8, int r9, int r10) {
        /*
            Method dump skipped, instruction units count: 370
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: w.n.g(java.lang.Object, android.content.res.TypedArray, int, int):void");
    }

    public static void h(C0533e c0533e, String str) {
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            byte b2 = -1;
            int i = 0;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                if (strSubstring.equalsIgnoreCase("W")) {
                    b2 = 0;
                } else if (strSubstring.equalsIgnoreCase("H")) {
                    b2 = 1;
                }
                i = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i);
                    if (strSubstring2.length() > 0) {
                        Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f2 = Float.parseFloat(strSubstring3);
                        float f3 = Float.parseFloat(strSubstring4);
                        if (f2 > 0.0f && f3 > 0.0f) {
                            if (b2 == 1) {
                                Math.abs(f3 / f2);
                            } else {
                                Math.abs(f2 / f3);
                            }
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        c0533e.G = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void a(ConstraintLayout constraintLayout) {
        HashSet hashSet;
        int i;
        HashSet hashSet2;
        String str;
        int i2;
        String resourceEntryName;
        n nVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap map = nVar.f4325c;
        HashSet<Integer> hashSet3 = new HashSet(map.keySet());
        int i3 = 0;
        while (i3 < childCount) {
            View childAt = constraintLayout.getChildAt(i3);
            int id = childAt.getId();
            if (!map.containsKey(Integer.valueOf(id))) {
                StringBuilder sb = new StringBuilder("id unknown ");
                try {
                    resourceEntryName = childAt.getContext().getResources().getResourceEntryName(childAt.getId());
                } catch (Exception unused) {
                    resourceEntryName = "UNKNOWN";
                }
                sb.append(resourceEntryName);
                Log.w("ConstraintSet", sb.toString());
            } else {
                if (nVar.f4324b && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1) {
                    if (map.containsKey(Integer.valueOf(id))) {
                        hashSet3.remove(Integer.valueOf(id));
                        C0537i c0537i = (C0537i) map.get(Integer.valueOf(id));
                        if (c0537i != null) {
                            if (childAt instanceof C0529a) {
                                C0538j c0538j = c0537i.d;
                                c0538j.f4275h0 = 1;
                                C0529a c0529a = (C0529a) childAt;
                                c0529a.setId(id);
                                c0529a.setType(c0538j.f4272f0);
                                c0529a.setMargin(c0538j.f4274g0);
                                c0529a.setAllowsGoneWidget(c0538j.f4286n0);
                                int[] iArr = c0538j.f4276i0;
                                if (iArr != null) {
                                    c0529a.setReferencedIds(iArr);
                                } else {
                                    String str2 = c0538j.f4278j0;
                                    if (str2 != null) {
                                        int[] iArrC = c(c0529a, str2);
                                        c0538j.f4276i0 = iArrC;
                                        c0529a.setReferencedIds(iArrC);
                                    }
                                }
                            }
                            C0533e c0533e = (C0533e) childAt.getLayoutParams();
                            c0533e.a();
                            c0537i.a(c0533e);
                            HashMap map2 = c0537i.f4236f;
                            Class<?> cls = childAt.getClass();
                            for (String str3 : map2.keySet()) {
                                C0530b c0530b = (C0530b) map2.get(str3);
                                if (c0530b.f4137a) {
                                    hashSet2 = hashSet3;
                                    str = str3;
                                } else {
                                    hashSet2 = hashSet3;
                                    str = "set" + str3;
                                }
                                try {
                                    int iA = AbstractC0485e.a(c0530b.f4138b);
                                    Class cls2 = Float.TYPE;
                                    Class cls3 = Integer.TYPE;
                                    switch (iA) {
                                        case 0:
                                            i2 = i3;
                                            cls.getMethod(str, cls3).invoke(childAt, Integer.valueOf(c0530b.f4139c));
                                            break;
                                        case 1:
                                            i2 = i3;
                                            cls.getMethod(str, cls2).invoke(childAt, Float.valueOf(c0530b.d));
                                            break;
                                        case 2:
                                            i2 = i3;
                                            cls.getMethod(str, cls3).invoke(childAt, Integer.valueOf(c0530b.f4142g));
                                            break;
                                        case 3:
                                            Method method = cls.getMethod(str, Drawable.class);
                                            i2 = i3;
                                            try {
                                                ColorDrawable colorDrawable = new ColorDrawable();
                                                colorDrawable.setColor(c0530b.f4142g);
                                                method.invoke(childAt, colorDrawable);
                                            } catch (IllegalAccessException e2) {
                                                e = e2;
                                                StringBuilder sbE = D.f.e(" Custom Attribute \"", str3, "\" not found on ");
                                                sbE.append(cls.getName());
                                                Log.e("TransitionLayout", sbE.toString(), e);
                                            } catch (NoSuchMethodException e3) {
                                                e = e3;
                                                Log.e("TransitionLayout", cls.getName() + " must have a method " + str, e);
                                            } catch (InvocationTargetException e4) {
                                                e = e4;
                                                StringBuilder sbE2 = D.f.e(" Custom Attribute \"", str3, "\" not found on ");
                                                sbE2.append(cls.getName());
                                                Log.e("TransitionLayout", sbE2.toString(), e);
                                            }
                                            break;
                                        case 4:
                                            cls.getMethod(str, CharSequence.class).invoke(childAt, c0530b.f4140e);
                                            i2 = i3;
                                            break;
                                        case 5:
                                            cls.getMethod(str, Boolean.TYPE).invoke(childAt, Boolean.valueOf(c0530b.f4141f));
                                            i2 = i3;
                                            break;
                                        case 6:
                                            cls.getMethod(str, cls2).invoke(childAt, Float.valueOf(c0530b.d));
                                            i2 = i3;
                                            break;
                                        case 7:
                                            cls.getMethod(str, cls3).invoke(childAt, Integer.valueOf(c0530b.f4139c));
                                            i2 = i3;
                                            break;
                                        default:
                                            i2 = i3;
                                            break;
                                    }
                                } catch (IllegalAccessException e5) {
                                    e = e5;
                                    i2 = i3;
                                } catch (NoSuchMethodException e6) {
                                    e = e6;
                                    i2 = i3;
                                } catch (InvocationTargetException e7) {
                                    e = e7;
                                    i2 = i3;
                                }
                                hashSet3 = hashSet2;
                                i3 = i2;
                            }
                            hashSet = hashSet3;
                            i = i3;
                            childAt.setLayoutParams(c0533e);
                            l lVar = c0537i.f4233b;
                            if (lVar.f4308b == 0) {
                                childAt.setVisibility(lVar.f4307a);
                            }
                            childAt.setAlpha(lVar.f4309c);
                            m mVar = c0537i.f4235e;
                            childAt.setRotation(mVar.f4311a);
                            childAt.setRotationX(mVar.f4312b);
                            childAt.setRotationY(mVar.f4313c);
                            childAt.setScaleX(mVar.d);
                            childAt.setScaleY(mVar.f4314e);
                            if (mVar.h != -1) {
                                if (((View) childAt.getParent()).findViewById(mVar.h) != null) {
                                    float bottom = (r1.getBottom() + r1.getTop()) / 2.0f;
                                    float right = (r1.getRight() + r1.getLeft()) / 2.0f;
                                    if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                        childAt.setPivotX(right - childAt.getLeft());
                                        childAt.setPivotY(bottom - childAt.getTop());
                                    }
                                }
                            } else {
                                if (!Float.isNaN(mVar.f4315f)) {
                                    childAt.setPivotX(mVar.f4315f);
                                }
                                if (!Float.isNaN(mVar.f4316g)) {
                                    childAt.setPivotY(mVar.f4316g);
                                }
                            }
                            childAt.setTranslationX(mVar.i);
                            childAt.setTranslationY(mVar.f4317j);
                            childAt.setTranslationZ(mVar.f4318k);
                            if (mVar.f4319l) {
                                childAt.setElevation(mVar.f4320m);
                            }
                        }
                    } else {
                        hashSet = hashSet3;
                        i = i3;
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                    }
                }
                i3 = i + 1;
                nVar = this;
                hashSet3 = hashSet;
            }
            hashSet = hashSet3;
            i = i3;
            i3 = i + 1;
            nVar = this;
            hashSet3 = hashSet;
        }
        for (Integer num : hashSet3) {
            C0537i c0537i2 = (C0537i) map.get(num);
            if (c0537i2 != null) {
                C0538j c0538j2 = c0537i2.d;
                if (c0538j2.f4275h0 == 1) {
                    Context context = constraintLayout.getContext();
                    C0529a c0529a2 = new C0529a(context);
                    c0529a2.f4143a = new int[32];
                    c0529a2.f4148g = new HashMap();
                    c0529a2.f4145c = context;
                    C0489a c0489a = new C0489a();
                    c0489a.f3856s0 = 0;
                    c0489a.f3857t0 = true;
                    c0489a.f3858u0 = 0;
                    c0489a.v0 = false;
                    c0529a2.f4136j = c0489a;
                    c0529a2.d = c0489a;
                    c0529a2.i();
                    c0529a2.setVisibility(8);
                    c0529a2.setId(num.intValue());
                    int[] iArr2 = c0538j2.f4276i0;
                    if (iArr2 != null) {
                        c0529a2.setReferencedIds(iArr2);
                    } else {
                        String str4 = c0538j2.f4278j0;
                        if (str4 != null) {
                            int[] iArrC2 = c(c0529a2, str4);
                            c0538j2.f4276i0 = iArrC2;
                            c0529a2.setReferencedIds(iArrC2);
                        }
                    }
                    c0529a2.setType(c0538j2.f4272f0);
                    c0529a2.setMargin(c0538j2.f4274g0);
                    C0533e c0533eG = ConstraintLayout.g();
                    c0529a2.i();
                    c0537i2.a(c0533eG);
                    constraintLayout.addView(c0529a2, c0533eG);
                }
                if (c0538j2.f4263a) {
                    View pVar = new p(constraintLayout.getContext());
                    pVar.setId(num.intValue());
                    C0533e c0533eG2 = ConstraintLayout.g();
                    c0537i2.a(c0533eG2);
                    constraintLayout.addView(pVar, c0533eG2);
                }
            }
        }
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt2 = constraintLayout.getChildAt(i4);
            if (childAt2 instanceof AbstractC0531c) {
                ((AbstractC0531c) childAt2).e(constraintLayout);
            }
        }
    }

    public final void b(ConstraintLayout constraintLayout) {
        int i;
        HashMap map;
        int i2;
        HashMap map2;
        int i3;
        n nVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap map3 = nVar.f4325c;
        map3.clear();
        int i4 = 0;
        while (i4 < childCount) {
            View childAt = constraintLayout.getChildAt(i4);
            C0533e c0533e = (C0533e) childAt.getLayoutParams();
            int id = childAt.getId();
            if (nVar.f4324b && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!map3.containsKey(Integer.valueOf(id))) {
                map3.put(Integer.valueOf(id), new C0537i());
            }
            C0537i c0537i = (C0537i) map3.get(Integer.valueOf(id));
            if (c0537i == null) {
                i = childCount;
                map = map3;
                i2 = i4;
            } else {
                HashMap map4 = nVar.f4323a;
                HashMap map5 = new HashMap();
                Class<?> cls = childAt.getClass();
                for (String str : map4.keySet()) {
                    C0530b c0530b = (C0530b) map4.get(str);
                    int i5 = childCount;
                    try {
                        if (str.equals("BackgroundColor")) {
                            map2 = map3;
                            try {
                                map5.put(str, new C0530b(c0530b, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                                i3 = i4;
                            } catch (IllegalAccessException e2) {
                                e = e2;
                                i3 = i4;
                                StringBuilder sbE = D.f.e(" Custom Attribute \"", str, "\" not found on ");
                                sbE.append(cls.getName());
                                Log.e("TransitionLayout", sbE.toString(), e);
                            } catch (NoSuchMethodException e3) {
                                e = e3;
                                i3 = i4;
                                Log.e("TransitionLayout", cls.getName() + " must have a method " + str, e);
                            } catch (InvocationTargetException e4) {
                                e = e4;
                                i3 = i4;
                                StringBuilder sbE2 = D.f.e(" Custom Attribute \"", str, "\" not found on ");
                                sbE2.append(cls.getName());
                                Log.e("TransitionLayout", sbE2.toString(), e);
                            }
                        } else {
                            map2 = map3;
                            i3 = i4;
                            try {
                                map5.put(str, new C0530b(c0530b, cls.getMethod("getMap" + str, new Class[0]).invoke(childAt, new Object[0])));
                            } catch (IllegalAccessException e5) {
                                e = e5;
                                StringBuilder sbE3 = D.f.e(" Custom Attribute \"", str, "\" not found on ");
                                sbE3.append(cls.getName());
                                Log.e("TransitionLayout", sbE3.toString(), e);
                            } catch (NoSuchMethodException e6) {
                                e = e6;
                                Log.e("TransitionLayout", cls.getName() + " must have a method " + str, e);
                            } catch (InvocationTargetException e7) {
                                e = e7;
                                StringBuilder sbE22 = D.f.e(" Custom Attribute \"", str, "\" not found on ");
                                sbE22.append(cls.getName());
                                Log.e("TransitionLayout", sbE22.toString(), e);
                            }
                        }
                    } catch (IllegalAccessException e8) {
                        e = e8;
                        map2 = map3;
                    } catch (NoSuchMethodException e9) {
                        e = e9;
                        map2 = map3;
                    } catch (InvocationTargetException e10) {
                        e = e10;
                        map2 = map3;
                    }
                    i4 = i3;
                    childCount = i5;
                    map3 = map2;
                }
                i = childCount;
                map = map3;
                i2 = i4;
                c0537i.f4236f = map5;
                c0537i.f4232a = id;
                int i6 = c0533e.f4181e;
                C0538j c0538j = c0537i.d;
                c0538j.h = i6;
                c0538j.i = c0533e.f4183f;
                c0538j.f4277j = c0533e.f4185g;
                c0538j.f4279k = c0533e.h;
                c0538j.f4281l = c0533e.i;
                c0538j.f4283m = c0533e.f4189j;
                c0538j.f4285n = c0533e.f4191k;
                c0538j.f4287o = c0533e.f4193l;
                c0538j.f4289p = c0533e.f4195m;
                c0538j.f4290q = c0533e.f4197n;
                c0538j.f4291r = c0533e.f4199o;
                c0538j.f4292s = c0533e.f4205s;
                c0538j.f4293t = c0533e.f4206t;
                c0538j.f4294u = c0533e.f4207u;
                c0538j.f4295v = c0533e.f4208v;
                c0538j.f4296w = c0533e.f4154E;
                c0538j.f4297x = c0533e.f4155F;
                c0538j.f4298y = c0533e.G;
                c0538j.f4299z = c0533e.f4201p;
                c0538j.f4238A = c0533e.f4203q;
                c0538j.f4239B = c0533e.f4204r;
                c0538j.f4240C = c0533e.f4168T;
                c0538j.f4241D = c0533e.f4169U;
                c0538j.f4242E = c0533e.f4170V;
                c0538j.f4271f = c0533e.f4178c;
                c0538j.d = c0533e.f4175a;
                c0538j.f4269e = c0533e.f4177b;
                c0538j.f4265b = ((ViewGroup.MarginLayoutParams) c0533e).width;
                c0538j.f4266c = ((ViewGroup.MarginLayoutParams) c0533e).height;
                c0538j.f4243F = ((ViewGroup.MarginLayoutParams) c0533e).leftMargin;
                c0538j.G = ((ViewGroup.MarginLayoutParams) c0533e).rightMargin;
                c0538j.f4244H = ((ViewGroup.MarginLayoutParams) c0533e).topMargin;
                c0538j.f4245I = ((ViewGroup.MarginLayoutParams) c0533e).bottomMargin;
                c0538j.f4248L = c0533e.f4153D;
                c0538j.f4256T = c0533e.f4157I;
                c0538j.f4257U = c0533e.f4156H;
                c0538j.f4259W = c0533e.f4159K;
                c0538j.f4258V = c0533e.f4158J;
                c0538j.f4282l0 = c0533e.f4171W;
                c0538j.f4284m0 = c0533e.f4172X;
                c0538j.f4260X = c0533e.f4160L;
                c0538j.f4261Y = c0533e.f4161M;
                c0538j.f4262Z = c0533e.f4164P;
                c0538j.f4264a0 = c0533e.f4165Q;
                c0538j.b0 = c0533e.f4162N;
                c0538j.f4267c0 = c0533e.f4163O;
                c0538j.f4268d0 = c0533e.f4166R;
                c0538j.f4270e0 = c0533e.f4167S;
                c0538j.f4280k0 = c0533e.f4173Y;
                c0538j.f4250N = c0533e.f4210x;
                c0538j.f4252P = c0533e.f4212z;
                c0538j.f4249M = c0533e.f4209w;
                c0538j.f4251O = c0533e.f4211y;
                c0538j.f4254R = c0533e.f4150A;
                c0538j.f4253Q = c0533e.f4151B;
                c0538j.f4255S = c0533e.f4152C;
                c0538j.f4288o0 = c0533e.f4174Z;
                c0538j.f4246J = c0533e.getMarginEnd();
                c0538j.f4247K = c0533e.getMarginStart();
                int visibility = childAt.getVisibility();
                l lVar = c0537i.f4233b;
                lVar.f4307a = visibility;
                lVar.f4309c = childAt.getAlpha();
                float rotation = childAt.getRotation();
                m mVar = c0537i.f4235e;
                mVar.f4311a = rotation;
                mVar.f4312b = childAt.getRotationX();
                mVar.f4313c = childAt.getRotationY();
                mVar.d = childAt.getScaleX();
                mVar.f4314e = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    mVar.f4315f = pivotX;
                    mVar.f4316g = pivotY;
                }
                mVar.i = childAt.getTranslationX();
                mVar.f4317j = childAt.getTranslationY();
                mVar.f4318k = childAt.getTranslationZ();
                if (mVar.f4319l) {
                    mVar.f4320m = childAt.getElevation();
                }
                if (childAt instanceof C0529a) {
                    C0529a c0529a = (C0529a) childAt;
                    c0538j.f4286n0 = c0529a.getAllowsGoneWidget();
                    c0538j.f4276i0 = c0529a.getReferencedIds();
                    c0538j.f4272f0 = c0529a.getType();
                    c0538j.f4274g0 = c0529a.getMargin();
                }
            }
            i4 = i2 + 1;
            nVar = this;
            childCount = i;
            map3 = map;
        }
    }

    public final void e(Context context, int i) {
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    C0537i c0537iD = d(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        c0537iD.d.f4263a = true;
                    }
                    this.f4325c.put(Integer.valueOf(c0537iD.f4232a), c0537iD);
                }
            }
        } catch (IOException e2) {
            Log.e("ConstraintSet", "Error parsing resource: " + i, e2);
        } catch (XmlPullParserException e3) {
            Log.e("ConstraintSet", "Error parsing resource: " + i, e3);
        }
    }
}
