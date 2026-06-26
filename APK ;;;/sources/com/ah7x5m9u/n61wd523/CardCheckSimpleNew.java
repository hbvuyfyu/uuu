package com.ah7x5m9u.n61wd523;

import C.C0001;
import C.C0003;
import C0.C0004;
import D0.C0005;
import D0.C0006;
import D0.C0007;
import E.C0008;
import E.C0009;
import F.C0010;
import G0.C0011;
import G0.C0013;
import H.C0014;
import H0.C0015;
import H0.C0016;
import J0.C0017;
import M0.C0018;
import M0.C0019;
import M0.C0020;
import O.C0022;
import P0.C0024;
import Q0.C0025;
import S.C0026;
import S0.C0027;
import T0.C0028;
import U0.C0029;
import U0.C0030;
import V.C0031;
import W0.C0032;
import W0.C0033;
import Z0.C0035;
import a0.C0036;
import android.app.Activity;
import android.app.AlertDialog;
import android.arch.core.C0037;
import android.arch.core.C0038;
import android.arch.lifecycle.livedata.C0040;
import android.arch.lifecycle.livedata.C0041;
import android.arch.lifecycle.viewmodel.C0043;
import android.arch.lifecycle.viewmodel.C0044;
import android.arch.lifecycle.viewmodel.C0045;
import android.content.Context;
import android.content.DialogInterface;
import android.support.annotation.C0046;
import android.support.asynclayoutinflater.C0048;
import android.support.compat.C0049;
import android.support.coreutils.C0050;
import android.support.customview.C0051;
import android.support.design.C0064;
import android.support.design.bottomappbar.C0052;
import android.support.design.bottomappbar.C0053;
import android.support.design.button.C0054;
import android.support.design.canvas.C0055;
import android.support.design.card.C0057;
import android.support.design.chip.C0058;
import android.support.design.drawable.C0059;
import android.support.design.expandable.C0060;
import android.support.design.snackbar.C0062;
import android.support.documentfile.C0066;
import android.support.drawerlayout.C0067;
import android.support.loader.C0068;
import android.support.localbroadcastmanager.C0069;
import android.support.slidingpanelayout.C0070;
import android.support.transition.C0071;
import android.support.v13.view.C0072;
import android.support.v4.accessibilityservice.C0073;
import android.support.v4.content.C0074;
import android.support.v4.content.C0075;
import android.support.v4.content.C0076;
import android.support.v4.graphics.drawable.C0077;
import android.support.v4.hardware.display.C0078;
import android.support.v4.internal.view.C0079;
import android.support.v4.internal.view.C0080;
import android.support.v4.os.C0081;
import android.support.v4.text.util.C0084;
import android.support.v4.text.util.C0085;
import android.support.v4.util.C0086;
import android.support.v4.util.C0087;
import android.support.v4.view.C0089;
import android.support.v4.view.PointerIconCompat;
import android.support.v4.view.accessibility.C0088;
import android.support.v7.app.C0090;
import android.support.v7.cardview.C0091;
import android.support.v7.cardview.C0092;
import android.support.v7.content.res.C0093;
import android.support.v7.recyclerview.C0096;
import android.support.v7.recyclerview.extensions.C0095;
import android.support.v7.view.C0099;
import android.support.v7.view.menu.C0098;
import android.support.v7.viewpager.C0100;
import android.support.v7.widget.util.C0101;
import android.support.v7.widget.util.C0102;
import android.view.C0103;
import android.view.C0104;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.appcompat.app.C0105;
import androidx.appcompat.widget.C0106;
import androidx.constraintlayout.helper.widget.C0107;
import androidx.coordinatorlayout.widget.C0108;
import androidx.core.graphics.drawable.C0109;
import androidx.core.graphics.drawable.C0110;
import androidx.core.widget.C0111;
import androidx.emoji2.text.C0112;
import androidx.profileinstaller.C0114;
import c.C0115;
import c.C0116;
import c0.C0117;
import com.ah7x5m9u.n61wd523.urlhttp.CallBackUtil;
import com.ah7x5m9u.n61wd523.urlhttp.UrlHttpUtil;
import com.ah7x5m9u.n61wd523.urlhttp.WebControl;
import com.google.android.material.appbar.C0121;
import com.google.android.material.bottomappbar.C0123;
import com.google.android.material.button.C0124;
import com.google.android.material.datepicker.C0125;
import com.google.android.material.datepicker.C0126;
import com.google.android.material.search.C0127;
import com.google.android.material.sidesheet.C0128;
import com.google.android.material.sidesheet.C0129;
import com.google.android.material.snackbar.C0130;
import com.google.android.material.timepicker.C0131;
import com.nmmedit.protect.C0133;
import com.oxjy8xm2.project.C0134;
import com.xiaomi.vlive.C0136;
import com.xiaomi.vlive.ui.mine.C0135;
import e.C0137;
import e.C0139;
import e0.C0140;
import f.C0141;
import f1.C0142;
import g.C0143;
import h1.C0144;
import i0.C0145;
import i1.C0146;
import j0.C0147;
import java.util.HashMap;
import java.util.TimerTask;
import k1.C0148;
import l.C0149;
import l1.C0150;
import m.C0151;
import m0.C0152;
import n0.C0153;
import o.C0154;
import org.json.JSONObject;
import p1.C0155;
import q0.C0156;
import q0.C0157;
import r1.C0158;
import s0.C0159;
import s1.C0160;
import t0.C0161;
import t1.C0162;
import t1.C0163;
import u1.C0164;
import u1.C0165;
import w1.C0166;
import x0.C0167;
import x1.C0168;
import x1.C0169;
import y.C0170;

/* JADX INFO: loaded from: classes.dex */
public class CardCheckSimpleNew {
    private static int beatCount = 0;
    private static String cardMi = null;
    private static Activity context = null;
    private static String deviceId = null;
    private static boolean hasPop = false;
    private static boolean hasShowTips = false;
    private static boolean hasShowValidTips = false;
    private static boolean isShowUserCenter = false;

    /* JADX INFO: renamed from: short */
    private static final short[] f114short = {695, 683, 683, 687, 684, 741, 752, 752, 700, 682, 701, 698, 753, 690, 698, 694, 683, 682, 702, 689, 753, 700, 688, 690, 752, 694, 687, 685, 688, 690, 688, 683, 694, 688, 689, 752, 700, 682, 701, 698, 752, 683, 688, 700, 752, 700, 688, 690, 687, 688, 689, 698, 689, 683, 752, 701, 702, 684, 698, 752, 696, 698, 683, 652, 698, 685, 681, 698, 685, 668, 682, 685, 685, 698, 689, 683, 651, 694, 690, 698, 3114, 3121, 3125, 3131, 3120, 1820, 1819, 1811, 1818, 1132, 1143, 1139, 1149, 1142, 1187, 1198, 1194, 1209, 1215, 1193, 1198, 1194, 1215, 1086, 1084, 1084, 1072, 1066, 1073, 1067, 2250, 2267, 2249, 2249, 2253, 2261, 2248, 2270, 2391, 2374, 2379, 2374, 313, 292, 288, 296, 585, 586, 578, 586, 587, 2970, 2949, 2972, 2985, 2964, 2972, 3000, 2949, 2945, 2953, 411, 388, 413, 424, 405, 413, 425, 396, 409, 392, 1775, 1768, 1760, 1769, 1849, 1826, 1830, 1832, 1827, 26255, 28835, 1649, 1646, 1655, 18776, 29455, 24888, -28553, 18461, -1731, 530, 595, 607, 596, 597, 530, 522, 518, 512, 2350, 2347, 2366, 2347, 2504, 1971, 481, 481, 481, 481, 481, 481, 481, 481, 481, 481, 24731, 17126, 12237, 2302, 21316, 23272, 31382, 2205, 2207, 2195, 2203, 2188, 2207, 2302, 2153, 2302, 23278, 28609, 27944, -25302, 2276, 2302, 3295, 3293, 3278, 3288, 3313, 3285, 1636, 1663, 1659, 1653, 1662, 2074, 2054, 2054, 2050, 2596, -3179};
    private static String strInfo = null;
    private static String token = "";
    private static ViewGroup viewCenter;
    private static ViewGroup viewGroup;
    private static String webRoot;

    /* JADX INFO: renamed from: com.ah7x5m9u.n61wd523.CardCheckSimpleNew$1 */
    class AnonymousClass1 extends CallBackUtil {

        /* JADX INFO: renamed from: short */
        private static final short[] f115short = {654, 654, 1393, 1393, 1393, 1393, 1393, 1393, 1394, 1317, 1314, 1322, 1315, 1398, 2436, 2459, 2434, 2487, 2442, 2434, 2470, 2459, 2463, 2455, 1226, 1163, 1159, 1164, 1165, 1226, 1234, 1241, 1243, 1240, 1568, 1595, 1599, 1585, 1594};
        final Activity val$context;

        /* JADX WARN: Failed to find 'out' block for switch in B:53:0x000c. Please report as an issue. */
        /* JADX WARN: Removed duplicated region for block: B:67:0x0059  */
        /* JADX WARN: Removed duplicated region for block: B:68:0x005f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        AnonymousClass1(android.app.Activity r3) {
            /*
                r2 = this;
                r2.val$context = r3
                r2.<init>()
                java.lang.String r2 = "ۦۥۧ"
                int r3 = com.google.android.material.search.C0127.m494(r2)
                r0 = 0
            Lc:
                switch(r3) {
                    case 1747836: goto L85;
                    case 1748739: goto L84;
                    case 1749669: goto L66;
                    case 1753510: goto L50;
                    case 1753608: goto L2f;
                    case 1755431: goto L10;
                    default: goto Lf;
                }
            Lf:
                goto Lc
            L10:
                java.lang.String r3 = "IatbcvZZcIY06muK"
                java.lang.String r3 = a0.C0036.m144(r3)
                java.lang.Integer r0 = java.lang.Integer.decode(r3)
                int r3 = com.google.android.material.button.C0124.f145
                if (r3 > 0) goto L28
                S0.C0027.m109()
                java.lang.String r3 = "۠ۥۡ"
                int r3 = l1.C0150.m586(r3)
                goto Lc
            L28:
                java.lang.String r3 = "ۢۢۥ"
                int r3 = g.C0143.m557(r3)
                goto Lc
            L2f:
                int r3 = android.support.annotation.C0047.m190()
                if (r3 > 0) goto L50
                int r3 = android.support.transition.C0071.f71
                int r1 = X.C0034.f34
                int r1 = r1 / 1725
                r3 = r3 ^ r1
                if (r3 > 0) goto L47
                r3 = 75
                Q0.C0025.f25 = r3
                int r3 = android.support.design.snackbar.C0062.m249(r2)
                goto Lc
            L47:
                int r3 = androidx.appcompat.app.C0105.f101
                int r1 = androidx.profileinstaller.C0114.f110
                r3 = r3 | r1
                r1 = 1755432(0x1ac928, float:2.459884E-39)
                goto L82
            L50:
                int r3 = android.support.transition.C0071.f71
                int r1 = M0.C0019.f19
                int r1 = r1 / 5740
                r3 = r3 | r1
                if (r3 > 0) goto L5f
                r3 = 6
                android.support.design.resources.C0061.f61 = r3
                java.lang.String r3 = "ۤۢ۟"
                goto L61
            L5f:
                java.lang.String r3 = "ۣۡۥ"
            L61:
                int r3 = android.support.v4.util.C0087.m347(r3)
                goto Lc
            L66:
                java.io.PrintStream r3 = java.lang.System.out
                r3.println(r0)
                int r3 = n0.C0153.f174
                if (r3 < 0) goto L7a
                r3 = 54
                android.arch.lifecycle.livedata.C0042.f42 = r3
                java.lang.String r3 = "ۨۢۡ"
                int r3 = E.C0008.m34(r3)
                goto Lc
            L7a:
                int r3 = l1.C0150.f171
                int r1 = android.support.customview.C0051.f51
                int r3 = r3 / r1
                r1 = 1748739(0x1aaf03, float:2.450505E-39)
            L82:
                int r3 = r3 + r1
                goto Lc
            L84:
                return
            L85:
                int r3 = u1.C0165.f186
                int r1 = android.arch.core.C0037.f37
                int r3 = r3 + r1
                r1 = -1753745(0xffffffffffe53d6f, float:NaN)
                r3 = r3 ^ r1
                goto Lc
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.CardCheckSimpleNew.AnonymousClass1.<init>(android.app.Activity):void");
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:43:0x0007. Please report as an issue. */
        /* JADX WARN: Removed duplicated region for block: B:70:0x002b A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:71:0x0036 A[SYNTHETIC] */
        @Override // com.ah7x5m9u.n61wd523.urlhttp.CallBackUtil
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onFailure(int r2, java.lang.String r3) {
            /*
                r1 = this;
                java.lang.String r1 = "ۢۧۨ"
                int r2 = android.support.v7.recyclerview.extensions.C0095.m375(r1)
                r3 = 0
            L7:
                switch(r2) {
                    case 1746942: goto L5d;
                    case 1747684: goto L5c;
                    case 1748833: goto L45;
                    case 1749668: goto L40;
                    case 1749827: goto Lb;
                    case 1750599: goto L25;
                    default: goto La;
                }
            La:
                goto L7
            Lb:
                int r2 = M0.C0018.m72()
                if (r2 > 0) goto L25
                int r2 = android.support.design.button.C0054.f54
                if (r2 > 0) goto L1c
                r2 = 87
                x1.C0169.f190 = r2
                java.lang.String r2 = "ۢۢۤ"
                goto L64
            L1c:
                int r2 = android.support.design.resources.C0061.f61
                int r0 = j0.C0147.f168
                r2 = r2 ^ r0
                r0 = 1749289(0x1ab129, float:2.451276E-39)
                goto L3e
            L25:
                int r2 = android.support.slidingpanelayout.C0070.m281()
                if (r2 < 0) goto L36
                r2 = 13
                androidx.coordinatorlayout.widget.C0108.f104 = r2
                java.lang.String r2 = "ۥۧ"
                int r2 = W0.C0032.m130(r2)
                goto L7
            L36:
                int r2 = com.google.android.material.search.C0127.f148
                int r0 = androidx.emoji2.text.C0112.f108
                int r2 = r2 * r0
                r0 = 2118934(0x205516, float:2.969259E-39)
            L3e:
                int r2 = r2 + r0
                goto L7
            L40:
                int r2 = k1.C0148.m578(r1)
                goto L7
            L45:
                java.lang.String r2 = "FeHQrEVRnlZACxgb"
                java.lang.String r2 = f.C0141.m550(r2)
                java.lang.Long r3 = java.lang.Long.valueOf(r2)
                int r2 = x1.C0169.f190
                int r2 = android.support.design.bottomappbar.C0053.f53
                int r2 = r2 % (-1940)
                java.lang.String r2 = "۟ۧۦ"
                int r2 = android.support.v4.content.C0074.m299(r2)
                goto L7
            L5c:
                return
            L5d:
                java.io.PrintStream r2 = java.lang.System.out
                r2.println(r3)
                java.lang.String r2 = "۠۠ۤ"
            L64:
                int r2 = s1.C0160.m626(r2)
                goto L7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.CardCheckSimpleNew.AnonymousClass1.onFailure(int, java.lang.String):void");
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:156:0x0011. Please report as an issue. */
        /* JADX WARN: Removed duplicated region for block: B:258:0x013b A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:268:0x01b5 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:281:0x0147 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:282:0x01c0 A[SYNTHETIC] */
        @Override // com.ah7x5m9u.n61wd523.urlhttp.CallBackUtil
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object onParseResponse(com.ah7x5m9u.n61wd523.urlhttp.RealResponse r11) {
            /*
                Method dump skipped, instruction units count: 626
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.CardCheckSimpleNew.AnonymousClass1.onParseResponse(com.ah7x5m9u.n61wd523.urlhttp.RealResponse):java.lang.Object");
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0007. Please report as an issue. */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0048  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x004e  */
        @Override // com.ah7x5m9u.n61wd523.urlhttp.CallBackUtil
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onResponse(java.lang.Object r2) {
            /*
                r1 = this;
                java.lang.String r1 = "۟ۢ۠"
                int r1 = android.support.annotation.C0046.m184(r1)
                r2 = 0
            L7:
                switch(r1) {
                    case 56508: goto L3f;
                    case 1746781: goto L36;
                    case 1747839: goto L2c;
                    case 1748711: goto L1d;
                    case 1748833: goto Lc;
                    case 1749762: goto Lb;
                    default: goto La;
                }
            La:
                goto L7
            Lb:
                return
            Lc:
                java.lang.String r1 = "UQzU5DDrZYq7Ubfsi82SgbR"
                java.lang.String r1 = f.C0141.m550(r1)
                java.lang.Integer r2 = java.lang.Integer.decode(r1)
                java.lang.String r1 = "ۡۢۨ"
                int r1 = android.support.design.C0063.m254(r1)
                goto L7
            L1d:
                java.io.PrintStream r1 = java.lang.System.out
                r1.println(r2)
                int r1 = android.support.design.canvas.C0055.f55
                int r0 = android.arch.lifecycle.livedata.C0040.f40
                int r1 = r1 + r0
                r0 = 1749951(0x1ab3bf, float:2.452204E-39)
                r1 = r1 ^ r0
                goto L7
            L2c:
                int r1 = android.support.v4.content.C0076.f76
                int r0 = com.google.android.material.datepicker.C0126.f147
                int r1 = r1 * r0
                r0 = 2032066(0x1f01c2, float:2.847531E-39)
                int r1 = r1 + r0
                goto L7
            L36:
                int r1 = M0.C0020.m80()
                if (r1 > 0) goto L3f
                java.lang.String r1 = "ۡۦۦ"
                goto L50
            L3f:
                int r1 = e.C0138.f159
                int r0 = G0.C0011.f11
                r0 = r0 ^ 9443(0x24e3, float:1.3232E-41)
                r1 = r1 | r0
                if (r1 < 0) goto L4e
                g.C0143.m560()
                java.lang.String r1 = "ۤ۟ۤ"
                goto L50
            L4e:
                java.lang.String r1 = "ۢۥۥ"
            L50:
                int r1 = android.support.v7.cardview.C0092.m365(r1)
                goto L7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.CardCheckSimpleNew.AnonymousClass1.onResponse(java.lang.Object):void");
        }
    }

    /* JADX INFO: renamed from: com.ah7x5m9u.n61wd523.CardCheckSimpleNew$2 */
    class AnonymousClass2 extends CallBackUtil {

        /* JADX INFO: renamed from: short */
        private static final short[] f116short = {2400, 2400, 704, 704, 704, 704, 704, 704, 707, 661, 664, 668, 655, 649, 671, 664, 668, 649, 711};
        final Activity val$context;

        /* JADX WARN: Failed to find 'out' block for switch in B:54:0x000f. Please report as an issue. */
        /* JADX WARN: Removed duplicated region for block: B:84:0x0051 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:86:0x004a A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        AnonymousClass2(android.app.Activity r5) {
            /*
                r4 = this;
                r4.val$context = r5
                r4.<init>()
                java.lang.String r4 = "ۨۡۨ"
                int r5 = android.support.design.snackbar.C0062.m249(r4)
                r0 = 0
            Ld:
                java.lang.String r2 = "ۧۤ"
                switch(r5) {
                    case 56320: goto L6b;
                    case 56385: goto L56;
                    case 56476: goto L41;
                    case 56541: goto L40;
                    case 1746846: goto L23;
                    case 1755407: goto L13;
                    default: goto L12;
                }
            L12:
                goto Ld
            L13:
                int r5 = android.support.v7.recyclerview.C0096.m377()
                if (r5 > 0) goto L41
                int r5 = U0.C0030.f30
                int r2 = android.support.annotation.C0046.f46
                int r5 = r5 % r2
                r2 = 1746439(0x1aa607, float:2.447282E-39)
                r5 = r5 ^ r2
                goto Ld
            L23:
                java.lang.String r5 = "l0Dqj6KFozetxhA3DohzT"
                java.lang.String r5 = android.support.customview.C0051.m207(r5)
                long r0 = java.lang.Long.parseLong(r5)
                int r5 = androidx.emoji2.text.C0112.m438()
                if (r5 < 0) goto L39
                r5 = 66
                androidx.core.widget.C0111.f107 = r5
                r5 = r4
                goto L3b
            L39:
                java.lang.String r5 = "ۣۢ"
            L3b:
                int r5 = android.support.coreutils.C0050.m201(r5)
                goto Ld
            L40:
                return
            L41:
                int r5 = com.xiaomi.vlive.C0136.f157
                int r3 = android.support.v7.widget.util.C0101.f97
                int r3 = r3 + (-4284)
                int r5 = r5 + r3
                if (r5 < 0) goto L51
                java.lang.String r5 = "ۦۢۡ"
                int r5 = android.support.v7.view.C0099.m387(r5)
                goto Ld
            L51:
                int r5 = android.support.v7.widget.util.C0101.m393(r2)
                goto Ld
            L56:
                java.io.PrintStream r5 = java.lang.System.out
                r5.println(r0)
                int r5 = r1.C0158.m618()
                if (r5 > 0) goto L79
                r5 = 6
                android.arch.lifecycle.livedata.C0040.f40 = r5
                java.lang.String r5 = "۠۠"
                int r5 = android.support.design.card.C0057.m230(r5)
                goto Ld
            L6b:
                int r5 = p1.C0155.f176
                int r2 = com.google.android.material.datepicker.C0125.f146
                int r2 = r2 + (-6262)
                int r5 = r5 + r2
                if (r5 < 0) goto L7e
                android.arch.lifecycle.livedata.C0041.m165()
                java.lang.String r2 = "ۤۥۧ"
            L79:
                int r5 = c0.C0117.m459(r2)
                goto Ld
            L7e:
                int r5 = o.C0154.m602(r4)
                goto Ld
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.CardCheckSimpleNew.AnonymousClass2.<init>(android.app.Activity):void");
        }

        @Override // com.ah7x5m9u.n61wd523.urlhttp.CallBackUtil
        public void onFailure(int i, String str) {
            int iM122 = C0030.m122("ۦۥۧ");
            while (iM122 != 56325) {
                if (iM122 != 56571) {
                    if (iM122 == 1753608) {
                        CardCheckSimpleNew.access$600(this.val$context);
                        if (C0137.m534() >= 0) {
                            C0091.f89 = 72;
                        }
                        iM122 = C0043.m173("۠ۥ");
                    }
                } else if (C0087.m345() <= 0) {
                    C0072.f72 = 8;
                    iM122 = C0096.m380("ۤ۟ۥ");
                } else {
                    iM122 = C0076.f76 + C0095.f92 + 1753890;
                }
            }
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:114:0x000e. Please report as an issue. */
        /* JADX WARN: Removed duplicated region for block: B:158:0x013b  */
        /* JADX WARN: Removed duplicated region for block: B:159:0x013e  */
        /* JADX WARN: Removed duplicated region for block: B:195:0x0101 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:198:0x010d A[SYNTHETIC] */
        @Override // com.ah7x5m9u.n61wd523.urlhttp.CallBackUtil
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Object onParseResponse(com.ah7x5m9u.n61wd523.urlhttp.RealResponse r9) {
            /*
                Method dump skipped, instruction units count: 440
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.CardCheckSimpleNew.AnonymousClass2.onParseResponse(com.ah7x5m9u.n61wd523.urlhttp.RealResponse):java.lang.Object");
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:54:0x0009. Please report as an issue. */
        /* JADX WARN: Removed duplicated region for block: B:90:0x0053 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:92:0x0049 A[SYNTHETIC] */
        @Override // com.ah7x5m9u.n61wd523.urlhttp.CallBackUtil
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onResponse(java.lang.Object r4) {
            /*
                r3 = this;
                java.lang.String r3 = "ۣۤ۟"
                int r4 = android.arch.lifecycle.livedata.core.C0039.m158(r3)
                r0 = 0
            L7:
                java.lang.String r1 = "ۥۧۧ"
                switch(r4) {
                    case 1746970: goto L67;
                    case 1747803: goto L57;
                    case 1748617: goto L56;
                    case 1749671: goto L45;
                    case 1751616: goto L28;
                    case 1752709: goto Ld;
                    default: goto Lc;
                }
            Lc:
                goto L7
            Ld:
                java.io.PrintStream r4 = java.lang.System.out
                r4.println(r0)
                int r4 = G0.C0012.m50()
                if (r4 > 0) goto L1e
                D0.C0005.m23()
                java.lang.String r1 = "ۣ۟ۨ"
                goto L62
            L1e:
                int r4 = l1.C0150.f171
                int r1 = G0.C0013.f13
                int r4 = r4 % r1
                r1 = 1748514(0x1aae22, float:2.45019E-39)
            L26:
                int r4 = r4 + r1
                goto L7
            L28:
                int r4 = W0.C0032.m128()
                if (r4 > 0) goto L45
                int r4 = l.C0149.f170
                int r2 = android.support.transition.C0071.f71
                r2 = r2 ^ 2500(0x9c4, float:3.503E-42)
                int r4 = r4 - r2
                if (r4 < 0) goto L3c
                int r4 = android.support.v7.recyclerview.extensions.C0095.m375(r1)
                goto L7
            L3c:
                int r4 = android.support.v4.accessibilityservice.C0073.f73
                int r1 = android.support.design.resources.C0061.f61
                int r4 = r4 * r1
                r1 = 1693263(0x19d64f, float:2.372767E-39)
                goto L26
            L45:
                int r4 = androidx.coordinatorlayout.widget.C0108.f104
                if (r4 < 0) goto L53
                com.google.android.material.behavior.C0122.m475()
                java.lang.String r4 = "ۢۢ"
                int r4 = P0.C0024.m97(r4)
                goto L7
            L53:
                java.lang.String r4 = "ۡ۟ۧ"
                goto L71
            L56:
                return
            L57:
                java.lang.String r4 = "XtkPxkm9yPNclVoff"
                java.lang.String r4 = android.support.documentfile.C0065.m263(r4)
                int r4 = java.lang.Integer.parseInt(r4)
                r0 = r4
            L62:
                int r4 = x1.C0168.m657(r1)
                goto L7
            L67:
                int r4 = com.google.android.material.button.C0124.m482()
                if (r4 > 0) goto L70
                java.lang.String r4 = "ۨ۟ۧ"
                goto L71
            L70:
                r4 = r3
            L71:
                int r4 = D0.C0005.m20(r4)
                goto L7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.CardCheckSimpleNew.AnonymousClass2.onResponse(java.lang.Object):void");
        }
    }

    /* JADX INFO: renamed from: com.ah7x5m9u.n61wd523.CardCheckSimpleNew$3 */
    class AnonymousClass3 extends CallBackUtil {

        /* JADX INFO: renamed from: short */
        private static final short[] f117short = {26289, 31835, 29664, 29293, -26200, -30882, 28327, -29516, 28436, 24402, 23425, 23537, 27576, -30882, -3139, -30906, -29467, 28746, 23031, 22279, -31406, 23810, 28673, 21493, 3196, 3196, 3196, 3196, 3196, 3199, 3117, 3118, 3110, 3118, 3119, 2587, 2565, 2577, 1852, 1840, 1851, 1850, 2183, 2177, 988, 990, 990, 1505, 1440, 1442, 1457, 1447, 1421, 1452, 1505};
        final Activity val$context;

        /* JADX INFO: renamed from: com.ah7x5m9u.n61wd523.CardCheckSimpleNew$3$1 */
        class AnonymousClass1 implements DialogInterface.OnClickListener {
            final AnonymousClass3 this$0;

            /* JADX WARN: Failed to find 'out' block for switch in B:47:0x000c. Please report as an issue. */
            /* JADX WARN: Removed duplicated region for block: B:78:0x0070 A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:80:0x0066 A[SYNTHETIC] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            AnonymousClass1(com.ah7x5m9u.n61wd523.CardCheckSimpleNew.AnonymousClass3 r3) {
                /*
                    r2 = this;
                    r2.this$0 = r3
                    r2.<init>()
                    java.lang.String r2 = "ۨۥۥ"
                    int r3 = android.arch.lifecycle.viewmodel.C0045.m180(r2)
                    r0 = 0
                Lc:
                    switch(r3) {
                        case 1746719: goto L79;
                        case 1747657: goto L62;
                        case 1754442: goto L50;
                        case 1754469: goto L3c;
                        case 1755528: goto L1f;
                        case 1755615: goto L10;
                        default: goto Lf;
                    }
                Lf:
                    goto Lc
                L10:
                    java.io.PrintStream r3 = java.lang.System.out
                    r3.println(r0)
                    int r3 = W0.C0033.f33
                    int r1 = android.support.documentfile.C0066.f66
                    int r3 = r3 - r1
                    r1 = 1747204(0x1aa904, float:2.448354E-39)
                L1d:
                    int r3 = r3 + r1
                    goto Lc
                L1f:
                    int r3 = android.support.v4.text.util.C0084.m333()
                    if (r3 > 0) goto L62
                    int r3 = r1.C0158.m618()
                    if (r3 > 0) goto L33
                    android.support.design.drawable.C0059.m238()
                    int r3 = android.support.v4.internal.view.C0080.m325(r2)
                    goto Lc
                L33:
                    int r3 = android.support.v4.text.util.C0085.f83
                    int r1 = android.arch.lifecycle.viewmodel.C0045.f45
                    int r3 = r3 * r1
                    r1 = 1829750(0x1beb76, float:2.564026E-39)
                    goto L1d
                L3c:
                    java.lang.String r3 = "CMGfeKaUam"
                    java.lang.String r3 = android.support.v4.view.accessibility.C0088.m349(r3)
                    java.lang.Long r0 = java.lang.Long.decode(r3)
                    int r3 = t0.C0161.f182
                    int r1 = g.C0143.f164
                    int r3 = r3 / r1
                    r1 = -1755616(0xffffffffffe53620, float:NaN)
                L4e:
                    r3 = r3 ^ r1
                    goto Lc
                L50:
                    int r3 = G0.C0012.m50()
                    if (r3 > 0) goto L5c
                    r3 = 6
                    G0.C0011.f11 = r3
                    java.lang.String r3 = "ۤۦۥ"
                    goto L5d
                L5c:
                    r3 = r2
                L5d:
                    int r3 = androidx.core.widget.C0111.m434(r3)
                    goto Lc
                L62:
                    int r3 = android.support.v7.view.C0099.f95
                    if (r3 < 0) goto L70
                    r3 = 2
                    k1.C0148.f169 = r3
                    java.lang.String r3 = "ۦۣۥ"
                    int r3 = M0.C0018.m73(r3)
                    goto Lc
                L70:
                    int r3 = android.support.compat.C0049.f49
                    int r1 = D0.C0006.f6
                    r3 = r3 | r1
                    r1 = -1746712(0xffffffffffe558e8, float:NaN)
                    goto L4e
                L79:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.CardCheckSimpleNew.AnonymousClass3.AnonymousClass1.<init>(com.ah7x5m9u.n61wd523.CardCheckSimpleNew$3):void");
            }

            /* JADX WARN: Failed to find 'out' block for switch in B:67:0x000c. Please report as an issue. */
            /* JADX WARN: Removed duplicated region for block: B:112:0x0084 A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:114:0x008f A[SYNTHETIC] */
            @Override // android.content.DialogInterface.OnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void onClick(android.content.DialogInterface r5, int r6) {
                /*
                    Method dump skipped, instruction units count: 202
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.CardCheckSimpleNew.AnonymousClass3.AnonymousClass1.onClick(android.content.DialogInterface, int):void");
            }
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:51:0x000c. Please report as an issue. */
        /* JADX WARN: Removed duplicated region for block: B:85:0x0076 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:87:0x006b A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        AnonymousClass3(android.app.Activity r3) {
            /*
                r2 = this;
                r2.val$context = r3
                r2.<init>()
                java.lang.String r2 = "ۤۥۦ"
                int r3 = android.support.v4.view.accessibility.C0088.m351(r2)
                r0 = 0
            Lc:
                switch(r3) {
                    case 1746972: goto L7d;
                    case 1748798: goto L65;
                    case 1750662: goto L54;
                    case 1750754: goto L45;
                    case 1751685: goto L27;
                    case 1754506: goto L10;
                    default: goto Lf;
                }
            Lf:
                goto Lc
            L10:
                java.lang.String r3 = "MOyi78iLLiUKHYUCTSs1r"
                java.lang.String r3 = android.support.v4.os.C0081.m327(r3)
                java.lang.Long r0 = java.lang.Long.valueOf(r3)
                int r3 = y.C0170.m668()
                if (r3 < 0) goto L34
                java.lang.String r3 = "ۣۣۦ"
                int r3 = android.support.documentfile.C0065.m260(r3)
                goto Lc
            L27:
                int r3 = android.support.v4.text.util.C0084.m333()
                if (r3 > 0) goto L65
                int r3 = android.support.v4.content.C0076.f76
                if (r3 > 0) goto L3b
                G0.C0013.m54()
            L34:
                java.lang.String r3 = "ۣۦۥ"
                int r3 = q0.C0156.m609(r3)
                goto Lc
            L3b:
                int r3 = D0.C0006.f6
                int r1 = android.arch.lifecycle.viewmodel.C0045.f45
                int r3 = r3 * r1
                r1 = 1781813(0x1b3035, float:2.496852E-39)
                int r3 = r3 + r1
                goto Lc
            L45:
                java.io.PrintStream r3 = java.lang.System.out
                r3.println(r0)
                int r3 = M0.C0020.f20
                int r1 = android.support.v7.content.res.C0093.f91
                r3 = r3 | r1
                r1 = -1746997(0xffffffffffe557cb, float:NaN)
                r3 = r3 ^ r1
                goto Lc
            L54:
                int r3 = android.support.design.bottomappbar.C0052.f52
                int r1 = android.support.design.chip.C0058.f58
                int r1 = r1 + 6933
                int r3 = r3 + r1
                if (r3 > 0) goto L63
                android.support.v4.hardware.display.C0078.m316()
                java.lang.String r3 = "ۤۥۢ"
                goto L78
            L63:
                r3 = r2
                goto L78
            L65:
                int r3 = m.C0151.m592()
                if (r3 < 0) goto L76
                r3 = 85
                i0.C0145.f166 = r3
                java.lang.String r3 = "ۢ۟ۤ"
                int r3 = G0.C0012.m49(r3)
                goto Lc
            L76:
                java.lang.String r3 = "۟ۨۥ"
            L78:
                int r3 = android.support.design.bottomappbar.C0053.m214(r3)
                goto Lc
            L7d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.CardCheckSimpleNew.AnonymousClass3.<init>(android.app.Activity):void");
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:56:0x000e. Please report as an issue. */
        @Override // com.ah7x5m9u.n61wd523.urlhttp.CallBackUtil
        public void onFailure(int i, String str) {
            int i2;
            int i3;
            int iM114 = C0028.m114("ۣۦ");
            AlertDialog alertDialogCreate = null;
            AlertDialog.Builder cancelable = null;
            AnonymousClass1 anonymousClass1 = null;
            while (true) {
                String str2 = "ۥۤۥ";
                String str3 = "۟۟ۧ";
                switch (iM114) {
                    case 56419:
                        AlertDialog.Builder builder = new AlertDialog.Builder(this.val$context);
                        short[] sArr = f117short;
                        str2 = "۟ۡۨ";
                        cancelable = builder.setTitle(C0064.m256(sArr, 0, C0130.f151 ^ 275, 1377)).setMessage(C0109.m426(sArr, 2, C0026.f26 ^ 54, 3249)).setCancelable(false);
                        iM114 = C0090.m360(str2);
                        break;
                    case 56452:
                        alertDialogCreate.setCancelable(false);
                        if (C0084.f82 - (C0148.f169 - 4831) > 0) {
                            i2 = C0080.f80 ^ C0140.f161;
                            i3 = 1752671;
                            iM114 = i2 ^ i3;
                        } else {
                            C0018.m72();
                            str2 = "ۤۨ";
                        }
                        break;
                    case 1746695:
                        break;
                    case 1746758:
                        anonymousClass1 = new DialogInterface.OnClickListener
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x004f: CONSTRUCTOR (r1v2 'anonymousClass1' com.ah7x5m9u.n61wd523.CardCheckSimpleNew$3$1) = (r6v0 'this' com.ah7x5m9u.n61wd523.CardCheckSimpleNew$3 A[IMMUTABLE_TYPE, THIS]) A[MD:(com.ah7x5m9u.n61wd523.CardCheckSimpleNew$3):void (m)] call: com.ah7x5m9u.n61wd523.CardCheckSimpleNew.3.1.<init>(com.ah7x5m9u.n61wd523.CardCheckSimpleNew$3):void type: CONSTRUCTOR in method: com.ah7x5m9u.n61wd523.CardCheckSimpleNew.3.onFailure(int, java.lang.String):void, file: classes.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:267)
                            	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:88)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:175)
                            	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:171)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:305)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:284)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:412)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:303)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                            	at java.base/java.util.ArrayList.forEach(Unknown Source)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                            	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                            	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                            	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:299)
                            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:288)
                            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:272)
                            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:159)
                            	at jadx.core.codegen.ClassGen.addInnerClass(ClassGen.java:312)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:301)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                            	at java.base/java.util.ArrayList.forEach(Unknown Source)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                            	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                            	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                            	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:299)
                            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:288)
                            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:272)
                            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:159)
                            	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:103)
                            	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                            	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                            	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                            	at jadx.core.ProcessClass.process(ProcessClass.java:88)
                            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:126)
                            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:405)
                            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:393)
                            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:311)
                            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.setCodeVar(jadx.core.dex.instructions.args.CodeVar)" because the return value of "jadx.core.dex.instructions.args.RegisterArg.getSVar()" is null
                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:836)
                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                            	... 64 more
                            */
                        /*
                            Method dump skipped, instruction units count: 226
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.CardCheckSimpleNew.AnonymousClass3.onFailure(int, java.lang.String):void");
                    }

                    /* JADX WARN: Removed duplicated region for block: B:517:0x0337 A[SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:519:0x032d A[SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:523:0x0253 A[SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:524:0x0272 A[SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:528:0x025b A[SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:535:0x027d A[SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:541:0x00f7 A[SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:543:0x00eb A[SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:551:0x0382 A[SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:554:0x0377 A[SYNTHETIC] */
                    @Override // com.ah7x5m9u.n61wd523.urlhttp.CallBackUtil
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public java.lang.Object onParseResponse(com.ah7x5m9u.n61wd523.urlhttp.RealResponse r21) {
                        /*
                            Method dump skipped, instruction units count: 1074
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.CardCheckSimpleNew.AnonymousClass3.onParseResponse(com.ah7x5m9u.n61wd523.urlhttp.RealResponse):java.lang.Object");
                    }

                    @Override // com.ah7x5m9u.n61wd523.urlhttp.CallBackUtil
                    public void onResponse(Object obj) {
                        int iM568 = C0145.m568("ۡۦۣ");
                        while (iM568 != 1748830) {
                            if (iM568 == 1749827) {
                                iM568 = (C0130.f151 - C0003.f3) + 1748921;
                            }
                        }
                    }
                }

                /* JADX INFO: renamed from: com.ah7x5m9u.n61wd523.CardCheckSimpleNew$4 */
                class AnonymousClass4 implements Runnable {
                    final Activity val$context;

                    /* JADX WARN: Failed to find 'out' block for switch in B:38:0x000d. Please report as an issue. */
                    AnonymousClass4(Activity activity) {
                        int i;
                        int i2;
                        String str;
                        this.val$context = activity;
                        int iM453 = C0116.m453("ۣۤ");
                        long j2 = 0;
                        while (true) {
                            switch (iM453) {
                                case 56417:
                                    if (C0035.m142() > 0) {
                                        i = C0009.f9 - C0087.f85;
                                        i2 = 1753173;
                                        iM453 = i ^ i2;
                                    } else {
                                        int i3 = C0102.f98;
                                        iM453 = C0077.m313("۠ۧۦ");
                                    }
                                    break;
                                case 1747903:
                                    j2 = Long.parseLong(C0134.m521("H0fsNDR8D0lqZ0Wugf02"));
                                    if (C0143.m560() >= 0) {
                                        C0108.f104 = 38;
                                    }
                                    iM453 = C0001.m4("ۣۢۥ");
                                    break;
                                case 1750630:
                                    System.out.println(j2);
                                    i = C0101.f97 ^ C0024.f24;
                                    i2 = 1753519;
                                    iM453 = i ^ i2;
                                    break;
                                case 1752490:
                                    if (C0096.m377() <= 0) {
                                        C0010.m42();
                                        str = "ۣۤۡ";
                                    } else {
                                        str = "ۣۤ";
                                    }
                                    iM453 = C0168.m657(str);
                                    break;
                                case 1752678:
                                    i = C0009.f9 - C0087.f85;
                                    i2 = 1753173;
                                    iM453 = i ^ i2;
                                    break;
                                case 1753666:
                                    break;
                            }
                            return;
                        }
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        int iM635 = C0162.m635("ۢۨۨ");
                        while (true) {
                            if (iM635 == 1746880) {
                                iM635 = (C0031.f31 - C0165.f186) + 1749912;
                            } else if (iM635 == 1749858) {
                                CardCheckSimpleNew.showKami(this.val$context, CardCheckSimpleNew.strInfo);
                                C0075.m303();
                                iM635 = C0032.m130("ۣۨۧ");
                            } else if (iM635 == 1750818) {
                                return;
                            }
                        }
                    }
                }

                /* JADX INFO: renamed from: com.ah7x5m9u.n61wd523.CardCheckSimpleNew$5 */
                class AnonymousClass5 extends CallBackUtil {

                    /* JADX INFO: renamed from: short */
                    private static final short[] f118short = {31192, 30805, -27760, -29338, -1659, -29314, -30377, 25900, 31192, 30805, 21127, 30830, 30820, 657, 727, 722, 711, 722, 657, 1160, 1165, 1176, 1165, 26342, 28874, -29200, 24393, 25515, 24913, 21186, 25528, -27718, 18499, 27949, 32288, -1726, -29255, 21058, 27947, 25528, -27718, 21056, 30889, 30883, 30716, 30321, -25164, -31934, -2143, -31910, -30861, 27400, 30716, 30321, 23715, 30282, 30272};
                    final Activity val$context;

                    /* JADX INFO: renamed from: com.ah7x5m9u.n61wd523.CardCheckSimpleNew$5$1 */
                    class AnonymousClass1 extends TimerTask {
                        final AnonymousClass5 this$0;

                        /* JADX WARN: Failed to find 'out' block for switch in B:54:0x000c. Please report as an issue. */
                        /* JADX WARN: Removed duplicated region for block: B:84:0x008f A[SYNTHETIC] */
                        /* JADX WARN: Removed duplicated region for block: B:88:0x007d A[SYNTHETIC] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct code enable 'Show inconsistent code' option in preferences
                        */
                        AnonymousClass1(com.ah7x5m9u.n61wd523.CardCheckSimpleNew.AnonymousClass5 r4) {
                            /*
                                r3 = this;
                                r3.this$0 = r4
                                r3.<init>()
                                java.lang.String r3 = "ۧۡۨ"
                                int r4 = N.C0021.m86(r3)
                                r0 = 0
                            Lc:
                                switch(r4) {
                                    case 1746787: goto L77;
                                    case 1749731: goto L61;
                                    case 1749791: goto L60;
                                    case 1751554: goto L41;
                                    case 1754446: goto L1e;
                                    case 1755557: goto L10;
                                    default: goto Lf;
                                }
                            Lf:
                                goto Lc
                            L10:
                                java.lang.String r4 = "Srvm0OK"
                                java.lang.String r4 = android.support.annotation.C0047.m188(r4)
                                java.lang.Double r4 = java.lang.Double.valueOf(r4)
                                java.lang.String r0 = "ۤۡ۟"
                                goto L86
                            L1e:
                                int r4 = q0.C0156.m612()
                                if (r4 > 0) goto L77
                                int r4 = com.nmmedit.protect.C0133.f154
                                int r1 = androidx.appcompat.widget.C0106.f102
                                int r1 = r1 % 4038
                                int r4 = r4 % r1
                                if (r4 > 0) goto L37
                                i1.C0146.m571()
                                java.lang.String r4 = "ۢۤۥ"
                                int r4 = android.support.customview.C0051.m205(r4)
                                goto Lc
                            L37:
                                int r4 = android.support.v7.content.res.C0093.f91
                                int r1 = Z0.C0035.f35
                                int r4 = r4 % r1
                                r1 = 1755407(0x1ac90f, float:2.459849E-39)
                                r4 = r4 ^ r1
                                goto Lc
                            L41:
                                java.io.PrintStream r4 = java.lang.System.out
                                r4.println(r0)
                                int r4 = l1.C0150.f171
                                int r1 = android.support.v7.view.menu.C0098.f94
                                r1 = r1 ^ (-3652(0xfffffffffffff1bc, float:NaN))
                                int r4 = r4 - r1
                                if (r4 > 0) goto L57
                                android.support.v4.internal.view.C0079.m322()
                                int r4 = x0.C0167.m653(r3)
                                goto Lc
                            L57:
                                int r4 = P0.C0024.f24
                                int r1 = android.arch.lifecycle.livedata.C0041.f41
                                int r4 = r4 / r1
                                r1 = 1749789(0x1ab31d, float:2.451977E-39)
                                goto L97
                            L60:
                                return
                            L61:
                                int r4 = q0.C0157.m613()
                                if (r4 > 0) goto L6e
                                java.lang.String r4 = "ۨ۠ۤ"
                                int r4 = x0.C0167.m653(r4)
                                goto Lc
                            L6e:
                                int r4 = l1.C0150.f171
                                int r1 = y.C0170.f191
                                int r4 = r4 % r1
                                r1 = 1754343(0x1ac4e7, float:2.458358E-39)
                                goto L97
                            L77:
                                int r4 = f.C0141.m549()
                                if (r4 > 0) goto L8f
                                r4 = 47
                                androidx.core.widget.C0111.f107 = r4
                                java.lang.String r4 = "ۣۦۤ"
                                r2 = r0
                                r0 = r4
                                r4 = r2
                            L86:
                                int r0 = f.C0141.m551(r0)
                                r2 = r0
                                r0 = r4
                                r4 = r2
                                goto Lc
                            L8f:
                                int r4 = x1.C0169.f190
                                int r1 = h1.C0144.f165
                                r4 = r4 ^ r1
                                r1 = 1749162(0x1ab0aa, float:2.451098E-39)
                            L97:
                                int r4 = r4 + r1
                                goto Lc
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.CardCheckSimpleNew.AnonymousClass5.AnonymousClass1.<init>(com.ah7x5m9u.n61wd523.CardCheckSimpleNew$5):void");
                        }

                        @Override // java.util.TimerTask, java.lang.Runnable
                        public void run() {
                            String str;
                            int iM272 = C0068.m272("ۡۢ");
                            while (true) {
                                if (iM272 == 56353) {
                                    CardCheckSimpleNew.access$800(this.this$0.val$context);
                                    if (C0092.f90 * (C0026.f26 - 4880) >= 0) {
                                        C0011.f11 = 85;
                                        iM272 = C0003.m15("ۤۥ۟");
                                    } else {
                                        iM272 = (C0054.f54 / C0145.f166) ^ (-1748674);
                                    }
                                } else {
                                    if (iM272 == 1748674) {
                                        return;
                                    }
                                    if (iM272 == 1751678) {
                                        if (C0036.m145() <= 0) {
                                            C0092.m367();
                                            str = "ۨۤۤ";
                                        } else {
                                            str = "ۡۢ";
                                        }
                                        iM272 = C0141.m551(str);
                                    }
                                }
                            }
                        }
                    }

                    /* JADX WARN: Failed to find 'out' block for switch in B:46:0x000c. Please report as an issue. */
                    /* JADX WARN: Removed duplicated region for block: B:75:0x004c A[SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:76:0x0042 A[SYNTHETIC] */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    AnonymousClass5(android.app.Activity r3) {
                        /*
                            r2 = this;
                            r2.val$context = r3
                            r2.<init>()
                            java.lang.String r2 = "ۨۧۨ"
                            int r3 = com.google.android.material.snackbar.C0130.m507(r2)
                            r0 = 0
                        Lc:
                            switch(r3) {
                                case 1746906: goto L78;
                                case 1749572: goto L56;
                                case 1749852: goto L39;
                                case 1750533: goto L38;
                                case 1755406: goto L1f;
                                case 1755593: goto L10;
                                default: goto Lf;
                            }
                        Lf:
                            goto Lc
                        L10:
                            int r3 = t0.C0161.m631()
                            if (r3 > 0) goto L39
                            int r3 = android.support.design.bottomappbar.C0053.f53
                            int r1 = Q0.C0025.f25
                            int r3 = r3 * r1
                            r1 = 1829540(0x1beaa4, float:2.563732E-39)
                            goto L80
                        L1f:
                            java.io.PrintStream r3 = java.lang.System.out
                            r3.println(r0)
                            int r3 = com.ah7x5m9u.n61wd523.urlhttp.C0119.f140
                            int r1 = com.google.android.material.bottomappbar.C0123.f144
                            int r1 = r1 * 755
                            int r3 = r3 / r1
                            if (r3 == 0) goto L31
                            r3 = 43
                            com.xiaomi.vlive.ui.mine.C0135.f156 = r3
                        L31:
                            java.lang.String r3 = "ۣ۟ۡ"
                            int r3 = android.support.v4.graphics.drawable.C0077.m313(r3)
                            goto Lc
                        L38:
                            return
                        L39:
                            int r3 = android.support.v7.app.C0090.f88
                            int r1 = h1.C0144.f165
                            int r1 = r1 * 3729
                            int r3 = r3 % r1
                            if (r3 > 0) goto L4c
                            e.C0139.m542()
                            java.lang.String r3 = "ۨۤۤ"
                            int r3 = J0.C0017.m68(r3)
                            goto Lc
                        L4c:
                            int r3 = android.support.v4.view.C0089.f87
                            int r1 = c0.C0117.f113
                            int r3 = r3 / r1
                            r1 = 1750533(0x1ab605, float:2.453019E-39)
                        L54:
                            int r3 = r3 + r1
                            goto Lc
                        L56:
                            java.lang.String r3 = "Lm0JndW24IYPrQdzOrPJQSeEf1"
                            java.lang.String r3 = com.xiaomi.vlive.ui.mine.C0135.m527(r3)
                            java.lang.Float r0 = java.lang.Float.decode(r3)
                            int r3 = android.arch.lifecycle.livedata.C0041.m165()
                            if (r3 < 0) goto L6f
                            r3 = 89
                            M0.C0018.f18 = r3
                            int r3 = T0.C0028.m114(r2)
                            goto Lc
                        L6f:
                            int r3 = s1.C0160.f181
                            int r1 = e.C0139.f160
                            int r3 = r3 % r1
                            r1 = 1755414(0x1ac916, float:2.459859E-39)
                            goto L54
                        L78:
                            int r3 = G0.C0013.f13
                            int r1 = a0.C0036.f36
                            int r3 = r3 / r1
                            r1 = 1755593(0x1ac9c9, float:2.46011E-39)
                        L80:
                            r3 = r3 ^ r1
                            goto Lc
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.CardCheckSimpleNew.AnonymousClass5.<init>(android.app.Activity):void");
                    }

                    /* JADX WARN: Failed to find 'out' block for switch in B:51:0x0007. Please report as an issue. */
                    /* JADX WARN: Removed duplicated region for block: B:81:0x007b A[SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:88:0x0085 A[SYNTHETIC] */
                    @Override // com.ah7x5m9u.n61wd523.urlhttp.CallBackUtil
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public void onFailure(int r5, java.lang.String r6) {
                        /*
                            r4 = this;
                            java.lang.String r5 = "ۡۦ۠"
                            int r5 = android.support.v7.recyclerview.extensions.C0095.m375(r5)
                            r6 = 0
                        L7:
                            switch(r5) {
                                case 56384: goto L9b;
                                case 1747842: goto L8e;
                                case 1748673: goto L53;
                                case 1748736: goto L75;
                                case 1748827: goto L37;
                                case 1750750: goto L1f;
                                case 1752490: goto Lb;
                                default: goto La;
                            }
                        La:
                            goto L7
                        Lb:
                            java.lang.String r5 = "gNNmls8Dd7GVLYhvqGB"
                            java.lang.String r5 = android.support.v4.os.C0081.m327(r5)
                            java.lang.Long r6 = java.lang.Long.valueOf(r5)
                            int r5 = i0.C0145.f166
                            int r0 = android.support.v4.internal.view.C0080.f80
                            r5 = r5 ^ r0
                            r0 = 1747947(0x1aabeb, float:2.449395E-39)
                        L1d:
                            r5 = r5 ^ r0
                            goto L7
                        L1f:
                            int r5 = s1.C0160.f181
                            int r0 = W0.C0033.f33
                            int r0 = r0 % (-8615)
                            int r5 = r5 / r0
                            if (r5 == 0) goto L2e
                            android.support.v7.widget.util.C0101.m395()
                            java.lang.String r5 = "ۦۥ"
                            goto L95
                        L2e:
                            int r5 = V.C0031.f31
                            int r0 = android.arch.lifecycle.livedata.C0042.f42
                            int r5 = r5 * r0
                            r0 = -1696245(0xffffffffffe61e0b, float:NaN)
                            goto L1d
                        L37:
                            android.app.Activity r5 = r4.val$context
                            short[] r0 = com.ah7x5m9u.n61wd523.CardCheckSimpleNew.AnonymousClass5.f118short
                            int r1 = m.C0151.f172
                            r1 = r1 ^ (-654(0xfffffffffffffd72, float:NaN))
                            r2 = 1673(0x689, float:2.344E-42)
                            r3 = 0
                            java.lang.String r0 = E.C0009.m39(r0, r3, r1, r2)
                            com.ah7x5m9u.n61wd523.urlhttp.WebControl.showToastAndExit(r5, r0)
                            int r5 = G0.C0013.f13
                            int r0 = android.support.design.resources.C0061.f61
                            int r5 = r5 * r0
                            r0 = 1762409(0x1ae469, float:2.469661E-39)
                        L51:
                            int r5 = r5 + r0
                            goto L7
                        L53:
                            int r5 = android.support.documentfile.C0065.m261()
                            if (r5 < 0) goto L75
                            int r5 = l.C0149.f170
                            int r0 = com.google.android.material.sidesheet.C0129.f150
                            int r0 = r0 + (-1539)
                            int r5 = r5 + r0
                            if (r5 < 0) goto L6c
                            i0.C0145.m566()
                            java.lang.String r5 = "ۣۦۡ"
                            int r5 = f1.C0142.m554(r5)
                            goto L7
                        L6c:
                            int r5 = android.support.design.snackbar.C0062.f62
                            int r0 = x0.C0167.f188
                            int r5 = r5 * r0
                            r0 = 1265730(0x135042, float:1.773666E-39)
                            goto L51
                        L75:
                            int r5 = android.support.localbroadcastmanager.C0069.m279()
                            if (r5 < 0) goto L85
                            android.support.v4.content.C0075.m303()
                            java.lang.String r5 = "۠ۦۤ"
                            int r5 = android.support.design.drawable.C0059.m237(r5)
                            goto L7
                        L85:
                            int r5 = android.support.v7.widget.util.C0102.f98
                            int r0 = android.support.design.resources.C0061.f61
                            r5 = r5 | r0
                            r0 = -56389(0xffffffffffff23bb, float:NaN)
                            goto L1d
                        L8e:
                            java.io.PrintStream r5 = java.lang.System.out
                            r5.println(r6)
                            java.lang.String r5 = "ۢۢ"
                        L95:
                            int r5 = android.arch.lifecycle.livedata.core.C0039.m158(r5)
                            goto L7
                        L9b:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.CardCheckSimpleNew.AnonymousClass5.onFailure(int, java.lang.String):void");
                    }

                    /* JADX WARN: Removed duplicated region for block: B:304:0x021e A[SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:309:0x0213 A[SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:311:0x0172 A[SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:325:0x017e A[SYNTHETIC] */
                    @Override // com.ah7x5m9u.n61wd523.urlhttp.CallBackUtil
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public java.lang.Object onParseResponse(com.ah7x5m9u.n61wd523.urlhttp.RealResponse r18) {
                        /*
                            Method dump skipped, instruction units count: 668
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.CardCheckSimpleNew.AnonymousClass5.onParseResponse(com.ah7x5m9u.n61wd523.urlhttp.RealResponse):java.lang.Object");
                    }

                    /* JADX WARN: Failed to find 'out' block for switch in B:55:0x0009. Please report as an issue. */
                    /* JADX WARN: Removed duplicated region for block: B:90:0x007b A[SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:91:0x0071 A[SYNTHETIC] */
                    @Override // com.ah7x5m9u.n61wd523.urlhttp.CallBackUtil
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public void onResponse(java.lang.Object r4) {
                        /*
                            r3 = this;
                            java.lang.String r3 = "ۦۡۧ"
                            int r4 = android.support.v4.content.C0075.m304(r3)
                            r0 = 0
                        L7:
                            java.lang.String r1 = "ۤۨۧ"
                            switch(r4) {
                                case 1750783: goto L6b;
                                case 1751678: goto L6a;
                                case 1751779: goto L56;
                                case 1752550: goto L3d;
                                case 1753484: goto L26;
                                case 1753609: goto Ld;
                                default: goto Lc;
                            }
                        Lc:
                            goto L7
                        Ld:
                            java.io.PrintStream r4 = java.lang.System.out
                            r4.println(r0)
                            int r4 = android.support.v4.os.C0081.m329()
                            if (r4 < 0) goto L1d
                            int r4 = H0.C0016.m67(r1)
                            goto L7
                        L1d:
                            int r4 = android.support.design.C0064.f64
                            int r1 = android.support.loader.C0068.f68
                            int r4 = r4 % r1
                            r1 = 1751670(0x1aba76, float:2.454612E-39)
                            goto L68
                        L26:
                            int r4 = android.support.documentfile.C0066.m267()
                            if (r4 > 0) goto L6b
                            int r4 = u1.C0165.f186
                            int r2 = D0.C0006.f6
                            int r2 = r2 + (-2830)
                            int r4 = r4 - r2
                            if (r4 > 0) goto L76
                            T0.C0028.m113()
                            int r4 = android.support.loader.C0068.m272(r3)
                            goto L7
                        L3d:
                            int r4 = android.support.design.bottomappbar.C0053.m213()
                            if (r4 > 0) goto L4d
                            V.C0031.m126()
                            java.lang.String r4 = "ۡۧۡ"
                            int r4 = q0.C0156.m609(r4)
                            goto L7
                        L4d:
                            int r4 = android.support.design.canvas.C0055.f55
                            int r1 = n0.C0153.f174
                            int r4 = r4 / r1
                            r1 = 1753500(0x1ac19c, float:2.457177E-39)
                            goto L68
                        L56:
                            java.lang.String r4 = "XJjovDaFqadU"
                            java.lang.String r4 = android.arch.core.C0038.m153(r4)
                            java.lang.Long r0 = java.lang.Long.decode(r4)
                            int r4 = android.support.coreutils.C0050.f50
                            int r1 = D0.C0007.f7
                            r4 = r4 ^ r1
                            r1 = 1752990(0x1abf9e, float:2.456462E-39)
                        L68:
                            int r4 = r4 + r1
                            goto L7
                        L6a:
                            return
                        L6b:
                            int r4 = p1.C0155.m605()
                            if (r4 < 0) goto L7b
                            f.C0141.m549()
                            java.lang.String r1 = "۟ۦ"
                        L76:
                            int r4 = u1.C0165.m648(r1)
                            goto L7
                        L7b:
                            int r4 = android.arch.lifecycle.livedata.C0041.f41
                            int r1 = android.support.v7.view.menu.C0098.f94
                            int r4 = r4 % r1
                            r1 = 1751817(0x1abb09, float:2.454818E-39)
                            r4 = r4 ^ r1
                            goto L7
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.CardCheckSimpleNew.AnonymousClass5.onResponse(java.lang.Object):void");
                    }
                }

                /* JADX INFO: renamed from: com.ah7x5m9u.n61wd523.CardCheckSimpleNew$6 */
                class AnonymousClass6 implements Runnable {

                    /* JADX INFO: renamed from: short */
                    private static final short[] f119short = {23204, 28952, 20541, 32192, -1238, 30998, 27762, 24403, 29358, -3004, 1436, 1504, 1442, 1455, 1463, 1441, 1467, 1466, 1504, 1445, 1455, 1443, 1447, 1425, 1465, 1451, 1442, 1453, 1441, 1443, 1451, 2906, 2854, 2913, 2924, 2854, 2916, 2913, 2918, 2915, 2873, 2346, 2390, 2321, 2332, 2390, 2324, 2321, 2326, 2323, 2378, 1515, 1431, 1488, 1501, 1431, 1493, 1488, 1495, 1490, 1418, 1984, 1980, 2043, 2038, 1980, 2032, 2022, 2044, 1997, 2033, 2046, 2045, 2017, 2039, 2702, 2802, 2741, 2744, 2802, 2741, 2751, 2739, 2738, 546, 606, 537, 532, 606, 529, 512, 512, 542, 529, 541, 533, 1792, 1916, 1851, 1846, 1916, 1828, 1847, 1824, 1825, 1851, 1853, 1852, 1254, 1178, 1245, 1232, 1178, 1216, 1218, 1259, 1245, 1242, 1234, 1243, 2012, 1952, 2023, 2026, 1952, 2042, 2038, 2042, 1989, 2031, 2019, 2023, 2977, 3037, 2970, 2967, 3037, 2967, 2970, 2949, 2999, 2970, 2962, 2975, 2972, 2964, 1171, 30451, 25495, 22348, -1119, 400};
                    final Activity val$context;
                    final String val$finalLink;
                    final String val$finalTitile;

                    /* JADX INFO: renamed from: com.ah7x5m9u.n61wd523.CardCheckSimpleNew$6$1 */
                    class AnonymousClass1 implements View.OnClickListener {
                        final AnonymousClass6 this$0;

                        /* JADX WARN: Failed to find 'out' block for switch in B:56:0x000e. Please report as an issue. */
                        /* JADX WARN: Removed duplicated region for block: B:89:0x0046 A[SYNTHETIC] */
                        /* JADX WARN: Removed duplicated region for block: B:92:0x0034 A[SYNTHETIC] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct code enable 'Show inconsistent code' option in preferences
                        */
                        AnonymousClass1(com.ah7x5m9u.n61wd523.CardCheckSimpleNew.AnonymousClass6 r4) {
                            /*
                                r3 = this;
                                r3.this$0 = r4
                                r3.<init>()
                                java.lang.String r3 = "ۣۨۨ"
                                int r4 = androidx.appcompat.widget.C0106.m415(r3)
                                r0 = 0
                            Lc:
                                java.lang.String r1 = "ۣۦۡ"
                                switch(r4) {
                                    case 56296: goto L6d;
                                    case 1746720: goto L4b;
                                    case 1746721: goto L3b;
                                    case 1750750: goto L3a;
                                    case 1752676: goto L2b;
                                    case 1755469: goto L12;
                                    default: goto L11;
                                }
                            L11:
                                goto Lc
                            L12:
                                int r4 = androidx.core.graphics.drawable.C0109.m428()
                                if (r4 > 0) goto L2b
                                int r4 = android.support.design.chip.C0058.f58
                                int r1 = android.arch.lifecycle.viewmodel.C0045.f45
                                r1 = r1 ^ (-2664(0xfffffffffffff598, float:NaN))
                                int r4 = r4 / r1
                                if (r4 == 0) goto L24
                                android.support.v4.util.C0086.m342()
                            L24:
                                java.lang.String r4 = "۟ۧ"
                                int r4 = android.support.v7.widget.util.C0101.m393(r4)
                                goto Lc
                            L2b:
                                int r4 = com.google.android.material.timepicker.C0131.f152
                                int r2 = l.C0149.f170
                                r2 = r2 ^ (-9299(0xffffffffffffdbad, float:NaN))
                                int r4 = r4 + r2
                                if (r4 < 0) goto L46
                                x0.C0167.m654()
                                java.lang.String r4 = "ۦۥۧ"
                                goto L87
                            L3a:
                                return
                            L3b:
                                int r4 = android.support.design.chip.C0058.f58
                                if (r4 < 0) goto L45
                                g.C0143.m560()
                                java.lang.String r1 = "ۧ۠۠"
                                goto L46
                            L45:
                                r1 = r3
                            L46:
                                int r4 = U0.C0029.m119(r1)
                                goto Lc
                            L4b:
                                java.io.PrintStream r4 = java.lang.System.out
                                r4.println(r0)
                                int r4 = com.xiaomi.vlive.ui.mine.C0135.f156
                                int r1 = com.google.android.material.timepicker.C0131.f152
                                int r1 = r1 % (-9194)
                                r4 = r4 ^ r1
                                if (r4 < 0) goto L63
                                D0.C0006.m26()
                                java.lang.String r4 = "ۥۦۥ"
                                int r4 = android.support.v4.accessibilityservice.C0073.m293(r4)
                                goto Lc
                            L63:
                                int r4 = android.support.design.C0063.f63
                                int r1 = com.google.android.material.datepicker.C0126.f147
                                int r4 = r4 % r1
                                r1 = 1750247(0x1ab4e7, float:2.452618E-39)
                                int r4 = r4 + r1
                                goto Lc
                            L6d:
                                java.lang.String r4 = "YyqXD4R8BU"
                                java.lang.String r0 = android.support.v7.cardview.C0091.m364(r4)
                                int r4 = o.C0154.f175
                                int r2 = u1.C0165.f186
                                int r2 = r2 / (-7744)
                                r4 = r4 | r2
                                if (r4 < 0) goto L85
                                r4 = 83
                                com.google.android.material.sidesheet.C0129.f150 = r4
                                int r4 = android.view.C0103.m402(r1)
                                goto Lc
                            L85:
                                java.lang.String r4 = "۟۠ۡ"
                            L87:
                                int r4 = com.google.android.material.appbar.C0121.m471(r4)
                                goto Lc
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.CardCheckSimpleNew.AnonymousClass6.AnonymousClass1.<init>(com.ah7x5m9u.n61wd523.CardCheckSimpleNew$6):void");
                        }

                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            String str;
                            int iM133 = C0033.m133("۠ۦۡ");
                            while (iM133 != 1746690) {
                                if (iM133 == 1747867) {
                                    System.exit(0);
                                    if (C0088.m352() >= 0) {
                                        C0024.f24 = 63;
                                        str = "۠ۦۡ";
                                    } else {
                                        str = "۟۟ۢ";
                                    }
                                    iM133 = C0130.m507(str);
                                } else if (iM133 == 1752672) {
                                    iM133 = (C0145.f166 | C0105.f101) ^ (-1747868);
                                }
                            }
                        }
                    }

                    /* JADX INFO: renamed from: com.ah7x5m9u.n61wd523.CardCheckSimpleNew$6$2 */
                    class AnonymousClass2 implements View.OnClickListener {

                        /* JADX INFO: renamed from: short */
                        private static final short[] f120short = {914, 912, 899, 917, 956, 920};
                        final AnonymousClass6 this$0;
                        final EditText val$txtKami;

                        /* JADX WARN: Failed to find 'out' block for switch in B:42:0x000e. Please report as an issue. */
                        AnonymousClass2(AnonymousClass6 anonymousClass6, EditText editText) {
                            int i;
                            int i2;
                            String str;
                            int i3;
                            int i4;
                            this.this$0 = anonymousClass6;
                            this.val$txtKami = editText;
                            int iM511 = C0131.m511("ۦۡۤ");
                            Float fValueOf = null;
                            while (true) {
                                switch (iM511) {
                                    case 1748702:
                                        i3 = C0147.f168 ^ C0029.f29;
                                        i4 = 1752354;
                                        iM511 = i3 ^ i4;
                                        break;
                                    case 1749575:
                                        i = C0067.f67 * C0067.f67;
                                        i2 = 1492360;
                                        iM511 = i + i2;
                                        break;
                                    case 1752518:
                                        break;
                                    case 1752552:
                                        fValueOf = Float.valueOf(C0128.m497("o5TAT0k0xboVJV3vViodd2mu"));
                                        if (C0003.f3 > 0) {
                                            str = "ۣۧۡ";
                                            iM511 = C0031.m127(str);
                                        } else {
                                            C0073.m296();
                                            iM511 = C0084.m332("ۣۧۡ");
                                        }
                                        break;
                                    case 1753481:
                                        if (C0008.m32() < 0) {
                                            i3 = C0147.f168 ^ C0029.f29;
                                            i4 = 1752354;
                                            iM511 = i3 ^ i4;
                                        } else if (C0123.f144 / (C0050.f50 + 1169) == 0) {
                                            i3 = C0035.f35 + C0109.f105;
                                            i4 = 1752471;
                                            iM511 = i3 ^ i4;
                                        } else {
                                            C0004.m17();
                                            str = "ۢ۟ۤ";
                                            iM511 = C0031.m127(str);
                                        }
                                        break;
                                    case 1754501:
                                        System.out.println(fValueOf);
                                        i = C0155.f176 * C0037.f37;
                                        i2 = 1963458;
                                        iM511 = i + i2;
                                        break;
                                }
                                return;
                            }
                        }

                        /* JADX WARN: Failed to find 'out' block for switch in B:54:0x000b. Please report as an issue. */
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            int i;
                            int i2;
                            int iM97 = C0024.m97("ۢ۟۠");
                            while (true) {
                                String str = "۠۠ۢ";
                                switch (iM97) {
                                    case 56415:
                                        CardCheckSimpleNew.access$1202(this.val$txtKami.getText().toString());
                                        if (C0101.f97 * (C0055.f55 ^ 8689) > 0) {
                                            i = C0093.f91 % C0153.f174;
                                            i2 = 1754588;
                                            iM97 = i + i2;
                                        } else {
                                            C0020.m80();
                                            iM97 = C0024.m97("۠۠ۢ");
                                        }
                                        break;
                                    case 1747682:
                                        CardCheckSimpleNew.access$502(false);
                                        str = "ۣۢ";
                                        break;
                                    case 1749571:
                                        CardCheckSimpleNew.access$1102(false);
                                        iM97 = C0133.f154 + (C0013.f13 ^ (-3115)) < 0 ? C0103.m402(str) : C0133.m517("ۣۢ");
                                        break;
                                    case 1751589:
                                        CardCheckSimpleNew.access$200(this.this$0.val$context);
                                        iM97 = C0155.m606("ۧۥۥ");
                                        break;
                                    case 1751647:
                                        if (C0148.f169 * C0016.f16 * (-801) > 0) {
                                            iM97 = (C0169.f190 ^ C0075.f75) ^ (-1749495);
                                        } else {
                                            str = "ۡ۟ۥ";
                                        }
                                        break;
                                    case 1754567:
                                        break;
                                    case 1754601:
                                        WebControl.setConfig(this.this$0.val$context, C0032.m131(f120short, 0, C0007.f7 ^ (-125), PointerIconCompat.TYPE_VERTICAL_TEXT), CardCheckSimpleNew.cardMi);
                                        if (C0017.f17 + (C0103.f99 / (-4724)) < 0) {
                                            i = C0167.f188 - C0010.f10;
                                            i2 = 1751362;
                                            iM97 = i + i2;
                                        } else {
                                            C0044.f44 = 37;
                                            iM97 = C0040.m161("ۢ۟۠");
                                        }
                                        break;
                                }
                                return;
                            }
                        }
                    }

                    /* JADX INFO: renamed from: com.ah7x5m9u.n61wd523.CardCheckSimpleNew$6$3 */
                    class AnonymousClass3 implements View.OnClickListener {
                        final AnonymousClass6 this$0;

                        /* JADX WARN: Failed to find 'out' block for switch in B:48:0x000e. Please report as an issue. */
                        AnonymousClass3(AnonymousClass6 anonymousClass6) {
                            int i;
                            int i2;
                            this.this$0 = anonymousClass6;
                            int iM106 = C0026.m106("ۧۦ۟");
                            Double dValueOf = null;
                            while (true) {
                                String str = "ۣۢ۟";
                                switch (iM106) {
                                    case 1748609:
                                        dValueOf = Double.valueOf(C0140.m547("RVG5paikoBBcKBGlklPQ"));
                                        iM106 = C0093.m371("ۦ۠ۧ");
                                        break;
                                    case 1749574:
                                        break;
                                    case 1750596:
                                        if (C0041.f41 > 0) {
                                            i = C0035.f35 ^ C0143.f164;
                                            i2 = 1755098;
                                            iM106 = i + i2;
                                        } else {
                                            str = "ۥۥۨ";
                                            iM106 = C0140.m546(str);
                                        }
                                        break;
                                    case 1753453:
                                        System.out.println(dValueOf);
                                        if (C0164.f185 > 0) {
                                            iM106 = C0140.m546(str);
                                        } else {
                                            C0029.m116();
                                            iM106 = C0121.m471("ۣۢ۟");
                                        }
                                        break;
                                    case 1754592:
                                        if (C0029.m116() < 0) {
                                            iM106 = C0140.m546(str);
                                        } else if ((C0137.f158 ^ (C0106.f102 / 6438)) < 0) {
                                            i = C0160.f181 % C0062.f62;
                                            i2 = 1748617;
                                            iM106 = i + i2;
                                        } else {
                                            C0053.f53 = 65;
                                            iM106 = C0093.m371("ۦ۠ۧ");
                                        }
                                        break;
                                    case 1754660:
                                        iM106 = C0140.m546(str);
                                        break;
                                }
                                return;
                            }
                        }

                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            String str;
                            int iM27 = C0006.m27("ۥۤ۟");
                            double d = 0.0d;
                            while (true) {
                                String str2 = "۠۠ۥ";
                                switch (iM27) {
                                    case 56507:
                                        if (C0022.m88() >= 0) {
                                            iM27 = (C0127.f148 ^ C0081.f81) + 1752745;
                                        }
                                        break;
                                    case 1747685:
                                        return;
                                    case 1747896:
                                        System.out.println(d);
                                        C0161.m631();
                                        iM27 = C0081.m330("۠۠ۥ");
                                        continue;
                                    case 1749668:
                                        break;
                                    case 1752453:
                                        d = Double.parseDouble(C0079.m319("7JPfDTgINIIMqvdzODvkWtSVQnA"));
                                        iM27 = (C0141.f162 * C0009.f9) ^ 2084423;
                                        continue;
                                    case 1752608:
                                        Common.openUrl(this.this$0.val$context, this.this$0.val$finalLink);
                                        if (C0019.f19 % (C0169.f190 ^ 7662) <= 0) {
                                            C0095.f92 = 56;
                                            str = "۠ۧ۟";
                                        } else {
                                            str = "ۦۡ";
                                        }
                                        iM27 = C0136.m530(str);
                                        continue;
                                    case 1754596:
                                        if (C0110.f106 < 0) {
                                            str2 = "ۥۤ۟";
                                        } else {
                                            C0169.m662();
                                            str2 = "ۢ۟ۢ";
                                        }
                                        break;
                                }
                                iM27 = C0102.m398(str2);
                            }
                        }
                    }

                    /* JADX INFO: renamed from: com.ah7x5m9u.n61wd523.CardCheckSimpleNew$6$4 */
                    class AnonymousClass4 implements View.OnClickListener {
                        final AnonymousClass6 this$0;

                        /* JADX WARN: Failed to find 'out' block for switch in B:48:0x000c. Please report as an issue. */
                        /* JADX WARN: Removed duplicated region for block: B:79:0x0075 A[SYNTHETIC] */
                        /* JADX WARN: Removed duplicated region for block: B:82:0x0068 A[SYNTHETIC] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct code enable 'Show inconsistent code' option in preferences
                        */
                        AnonymousClass4(com.ah7x5m9u.n61wd523.CardCheckSimpleNew.AnonymousClass6 r4) {
                            /*
                                r3 = this;
                                r3.this$0 = r4
                                r3.<init>()
                                java.lang.String r3 = "ۡۤۧ"
                                int r4 = android.support.v4.internal.view.C0080.m325(r3)
                                r0 = 0
                            Lc:
                                switch(r4) {
                                    case 1747839: goto L5f;
                                    case 1748772: goto L50;
                                    case 1751616: goto L44;
                                    case 1752492: goto L43;
                                    case 1752672: goto L29;
                                    case 1754660: goto L10;
                                    default: goto Lf;
                                }
                            Lf:
                                goto Lc
                            L10:
                                int r4 = f.C0141.f162
                                if (r4 > 0) goto L1f
                                r4 = 16
                                android.support.v7.widget.util.C0102.f98 = r4
                                java.lang.String r4 = "ۧۧ۟"
                                int r4 = com.xiaomi.vlive.C0136.m530(r4)
                                goto Lc
                            L1f:
                                int r4 = com.google.android.material.timepicker.C0131.f152
                                int r1 = O0.C0023.f23
                                int r4 = r4 - r1
                                r1 = -1748565(0xffffffffffe551ab, float:NaN)
                                r4 = r4 ^ r1
                                goto Lc
                            L29:
                                java.lang.String r4 = "8qa6dRQNCyWm2WKmZrI"
                                java.lang.String r4 = B.C0000.m0(r4)
                                java.lang.Integer r4 = java.lang.Integer.decode(r4)
                                int r0 = W0.C0032.m128()
                                if (r0 > 0) goto L40
                                r0 = 67
                                android.support.design.C0064.f64 = r0
                                r0 = r4
                                r4 = r3
                                goto L4b
                            L40:
                                java.lang.String r0 = "ۣۤ۟"
                                goto L6d
                            L43:
                                return
                            L44:
                                java.io.PrintStream r4 = java.lang.System.out
                                r4.println(r0)
                                java.lang.String r4 = "ۥ۠ۧ"
                            L4b:
                                int r4 = android.support.v4.internal.view.C0080.m325(r4)
                                goto Lc
                            L50:
                                int r4 = e.C0138.m538()
                                if (r4 < 0) goto L5f
                                int r4 = S0.C0027.f27
                                int r1 = C.C0001.f265
                                r4 = r4 ^ r1
                                r1 = 1753033(0x1abfc9, float:2.456522E-39)
                                goto L7d
                            L5f:
                                int r4 = android.support.v4.text.util.C0084.f82
                                int r1 = u1.C0164.f185
                                int r1 = r1 + (-2701)
                                int r4 = r4 - r1
                                if (r4 > 0) goto L75
                                java.lang.String r4 = "ۧۦۡ"
                                r2 = r0
                                r0 = r4
                                r4 = r2
                            L6d:
                                int r0 = G0.C0012.m49(r0)
                                r2 = r0
                                r0 = r4
                                r4 = r2
                                goto Lc
                            L75:
                                int r4 = android.support.v4.view.C0089.f87
                                int r1 = android.support.slidingpanelayout.C0070.f70
                                r4 = r4 | r1
                                r1 = 1752525(0x1abdcd, float:2.45581E-39)
                            L7d:
                                int r4 = r4 + r1
                                goto Lc
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.CardCheckSimpleNew.AnonymousClass6.AnonymousClass4.<init>(com.ah7x5m9u.n61wd523.CardCheckSimpleNew$6):void");
                        }

                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            int iM578 = C0148.m578("ۤۥ۟");
                            while (true) {
                                if (iM578 != 56541) {
                                    if (iM578 == 1751678) {
                                        System.exit(0);
                                        if (C0054.f54 <= 0) {
                                            C0124.f145 = 98;
                                        }
                                        iM578 = C0059.m237("ۨۧۧ");
                                    } else if (iM578 == 1755592) {
                                        return;
                                    }
                                } else if (C0145.m566() <= 0) {
                                    C0125.f146 = 18;
                                    iM578 = C0128.m500("ۤۤ۠");
                                } else {
                                    iM578 = (C0066.f66 - C0014.f14) + 1751101;
                                }
                            }
                        }
                    }

                    /* JADX WARN: Failed to find 'out' block for switch in B:54:0x0010. Please report as an issue. */
                    /* JADX WARN: Removed duplicated region for block: B:85:0x003e A[SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:88:0x0049 A[SYNTHETIC] */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    AnonymousClass6(android.app.Activity r1, java.lang.String r2, java.lang.String r3) {
                        /*
                            r0 = this;
                            r0.val$context = r1
                            r0.val$finalLink = r2
                            r0.val$finalTitile = r3
                            r0.<init>()
                            java.lang.String r0 = "ۨۡۡ"
                            int r1 = M0.C0020.m81(r0)
                            r2 = 0
                        L10:
                            switch(r1) {
                                case 1747809: goto L71;
                                case 1749826: goto L70;
                                case 1750689: goto L53;
                                case 1752736: goto L3a;
                                case 1754536: goto L30;
                                case 1755400: goto L14;
                                default: goto L13;
                            }
                        L13:
                            goto L10
                        L14:
                            int r1 = android.support.design.C0064.m259()
                            if (r1 > 0) goto L3a
                            int r1 = com.xiaomi.vlive.ui.mine.C0135.m528()
                            if (r1 > 0) goto L27
                            java.lang.String r1 = "ۣۤۢ"
                            int r1 = C.C0003.m15(r1)
                            goto L10
                        L27:
                            int r1 = H0.C0016.f16
                            int r3 = Z0.C0035.f35
                            int r1 = r1 + r3
                            r3 = 1747896(0x1aabb8, float:2.449324E-39)
                            goto L51
                        L30:
                            int r1 = android.support.v7.viewpager.C0100.f96
                            int r3 = android.arch.lifecycle.livedata.core.C0039.f39
                            r1 = r1 | r3
                            r3 = 1755730(0x1aca52, float:2.460302E-39)
                            r1 = r1 ^ r3
                            goto L10
                        L3a:
                            int r1 = N.C0021.f21
                            if (r1 > 0) goto L49
                            r1 = 17
                            U0.C0029.f29 = r1
                            java.lang.String r1 = "ۢۨ۠"
                            int r1 = M0.C0020.m81(r1)
                            goto L10
                        L49:
                            int r1 = android.support.v7.widget.util.C0102.f98
                            int r3 = o.C0154.f175
                            r1 = r1 | r3
                            r3 = 1749839(0x1ab34f, float:2.452047E-39)
                        L51:
                            int r1 = r1 + r3
                            goto L10
                        L53:
                            java.io.PrintStream r1 = java.lang.System.out
                            r1.println(r2)
                            int r1 = androidx.constraintlayout.helper.widget.C0107.f103
                            int r3 = G0.C0011.f11
                            int r3 = r3 + 4893
                            int r1 = r1 / r3
                            if (r1 == 0) goto L69
                            android.support.v7.content.res.C0093.m369()
                            int r1 = androidx.navigation.fragment.C0113.m441(r0)
                            goto L10
                        L69:
                            java.lang.String r1 = "ۢۧۧ"
                            int r1 = android.support.v4.os.C0081.m330(r1)
                            goto L10
                        L70:
                            return
                        L71:
                            java.lang.String r1 = "NDnUjFTzT60Qp7UuMPKWfBT"
                            java.lang.String r1 = S0.C0027.m111(r1)
                            int r2 = java.lang.Integer.parseInt(r1)
                            int r1 = com.google.android.material.button.C0124.f145
                            if (r1 > 0) goto L89
                            S0.C0027.m109()
                            java.lang.String r1 = "ۥۣۨ"
                            int r1 = android.support.v4.hardware.display.C0078.m315(r1)
                            goto L10
                        L89:
                            int r1 = android.support.v4.internal.view.C0079.f79
                            int r3 = u1.C0165.f186
                            r1 = r1 | r3
                            r3 = 1749702(0x1ab2c6, float:2.451855E-39)
                            goto L51
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.CardCheckSimpleNew.AnonymousClass6.<init>(android.app.Activity, java.lang.String, java.lang.String):void");
                    }

                    /*  JADX ERROR: Type inference failed with stack overflow
                        jadx.core.utils.exceptions.JadxOverflowException
                        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
                        */
                    @Override // java.lang.Runnable
                    public void run() {
                        /*
                            Method dump skipped, instruction units count: 4352
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.CardCheckSimpleNew.AnonymousClass6.run():void");
                    }
                }

                /* JADX INFO: renamed from: com.ah7x5m9u.n61wd523.CardCheckSimpleNew$7 */
                class AnonymousClass7 implements Runnable {
                    final Activity val$context;

                    /* JADX WARN: Failed to find 'out' block for switch in B:45:0x000c. Please report as an issue. */
                    AnonymousClass7(Activity activity) {
                        String str;
                        String str2;
                        this.val$context = activity;
                        int iM602 = C0154.m602("ۧۢۨ");
                        int i = 0;
                        while (true) {
                            switch (iM602) {
                                case 1746783:
                                    if (C0146.f167 >= 0) {
                                        C0095.f92 = 11;
                                        str = "ۢۡۨ";
                                    } else {
                                        str = "ۧۢۨ";
                                    }
                                    iM602 = C0026.m106(str);
                                    break;
                                case 1749732:
                                    i = Integer.parseInt(C0139.m544("DZIXIyF"));
                                    if (C0158.m618() > 0) {
                                        iM602 = (C0133.f154 / C0027.f27) + 1754439;
                                    } else {
                                        C0017.f17 = 98;
                                        str2 = "۟ۢۢ";
                                        iM602 = C0037.m148(str2);
                                    }
                                    break;
                                case 1751647:
                                    str = "ۧ۠ۥ";
                                    iM602 = C0026.m106(str);
                                    break;
                                case 1754412:
                                    break;
                                case 1754439:
                                    System.out.println(i);
                                    if (C0154.f175 + (C0143.f164 * (-7445)) < 0) {
                                        iM602 = (C0028.f28 / C0064.f64) ^ (-1754485);
                                    } else {
                                        C0086.f84 = 82;
                                        str = "ۤۤ۟";
                                        iM602 = C0026.m106(str);
                                    }
                                    break;
                                case 1754477:
                                    if (C0001.m7() < 0) {
                                        str = "ۧ۠ۥ";
                                        iM602 = C0026.m106(str);
                                    } else {
                                        str2 = "ۢۤۦ";
                                        iM602 = C0037.m148(str2);
                                    }
                                    break;
                            }
                            return;
                        }
                    }

                    /* JADX WARN: Failed to find 'out' block for switch in B:107:0x000d. Please report as an issue. */
                    /* JADX WARN: Removed duplicated region for block: B:159:0x012a  */
                    /* JADX WARN: Removed duplicated region for block: B:179:0x005d A[SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:182:0x0068 A[SYNTHETIC] */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public void run() {
                        /*
                            Method dump skipped, instruction units count: 368
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.CardCheckSimpleNew.AnonymousClass7.run():void");
                    }
                }

                /* JADX WARN: Failed to find 'out' block for switch in B:58:0x000c. Please report as an issue. */
                /* JADX WARN: Removed duplicated region for block: B:94:0x0064 A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:96:0x0061 A[SYNTHETIC] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public CardCheckSimpleNew() {
                    /*
                        r4 = this;
                        r4.<init>()
                        java.lang.String r4 = "ۢ۟۟"
                        int r0 = com.google.android.material.datepicker.C0125.m486(r4)
                        r1 = 0
                    La:
                        java.lang.String r2 = "ۦۦ"
                        switch(r0) {
                            case 56512: goto L84;
                            case 1746693: goto L69;
                            case 1747714: goto L5b;
                            case 1747872: goto L37;
                            case 1749570: goto L21;
                            case 1751775: goto L10;
                            default: goto Lf;
                        }
                    Lf:
                        goto La
                    L10:
                        int r0 = android.support.documentfile.C0066.f66
                        if (r0 < 0) goto L1b
                        r0 = 84
                        s0.C0159.f180 = r0
                        java.lang.String r0 = "ۧۢ"
                        goto L1c
                    L1b:
                        r0 = r4
                    L1c:
                        int r0 = androidx.emoji2.text.C0112.m440(r0)
                        goto La
                    L21:
                        int r0 = N.C0021.m85()
                        if (r0 > 0) goto L5b
                        int r0 = android.support.design.button.C0054.m216()
                        if (r0 < 0) goto L4a
                        q0.C0156.m612()
                        java.lang.String r0 = "ۣۤۨ"
                        int r0 = android.support.design.card.C0057.m230(r0)
                        goto La
                    L37:
                        java.lang.String r0 = "LGuCs2PYgJu1AwbFO0bHy0rYz"
                        java.lang.String r0 = com.google.android.material.bottomappbar.C0123.m477(r0)
                        java.lang.Double r1 = java.lang.Double.decode(r0)
                        int r0 = Z0.C0035.f35
                        int r2 = F.C0010.f10
                        int r2 = r2 / (-1471)
                        r0 = r0 ^ r2
                        if (r0 < 0) goto L51
                    L4a:
                        java.lang.String r0 = "۠ۦۦ"
                        int r0 = w1.C0166.m649(r0)
                        goto La
                    L51:
                        int r0 = android.arch.lifecycle.livedata.C0041.f41
                        int r2 = android.support.v7.view.menu.C0098.f94
                        r0 = r0 | r2
                        r2 = 1745678(0x1aa30e, float:2.446216E-39)
                        int r0 = r0 + r2
                        goto La
                    L5b:
                        int r0 = M0.C0018.m72()
                        if (r0 > 0) goto L64
                        java.lang.String r2 = "ۢۦۤ"
                        goto L7f
                    L64:
                        int r0 = android.support.v4.graphics.drawable.C0077.m313(r2)
                        goto La
                    L69:
                        java.io.PrintStream r0 = java.lang.System.out
                        r0.println(r1)
                        int r0 = k1.C0148.f169
                        int r3 = M0.C0019.f19
                        int r3 = r3 + 2990
                        r0 = r0 ^ r3
                        if (r0 < 0) goto L7f
                        android.support.documentfile.C0066.m267()
                        int r0 = D0.C0007.m29(r2)
                        goto La
                    L7f:
                        int r0 = androidx.emoji2.text.C0112.m440(r2)
                        goto La
                    L84:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.CardCheckSimpleNew.<init>():void");
                }

                static /* synthetic */ String access$002(String str) {
                    String str2;
                    int iM193 = C0048.m193("ۦۡۥ");
                    while (true) {
                        if (iM193 != 1747836) {
                            if (iM193 == 1748833) {
                                return str;
                            }
                            if (iM193 == 1753482) {
                                token = str;
                                if ((C0133.f154 ^ (C0099.f95 + 8010)) <= 0) {
                                    C0149.m583();
                                    str2 = "ۦۡۥ";
                                } else {
                                    str2 = "ۡۦۦ";
                                }
                                iM193 = C0073.m293(str2);
                            }
                        } else if (C0059.m238() <= 0) {
                            C0144.f165 = 92;
                            iM193 = C0087.m347("ۣ۟ۢ");
                        } else {
                            iM193 = (C0052.f52 | C0049.f49) ^ 1753702;
                        }
                    }
                }

                static /* synthetic */ void access$100(Activity activity, JSONObject jSONObject, boolean z2) {
                    int iM201 = C0050.m201("۠ۥ۟");
                    while (true) {
                        if (iM201 == 56387) {
                            iM201 = (C0170.f191 ^ (C0089.f87 | 2544)) <= 0 ? C0084.m332("ۦ۠") : (C0167.f188 - C0163.f184) ^ 1747334;
                        } else if (iM201 == 1747834) {
                            loginSuccess(activity, jSONObject, z2);
                            iM201 = C0066.f66 - (C0130.f151 ^ 5916) >= 0 ? C0156.m609("۠ۥ۟") : (C0080.f80 | C0101.f97) + 1750854;
                        } else if (iM201 == 1750723) {
                            return;
                        }
                    }
                }

                static /* synthetic */ ViewGroup access$1000() {
                    return viewGroup;
                }

                static /* synthetic */ ViewGroup access$1002(ViewGroup viewGroup2) {
                    int iM336 = C0085.m336("ۦۢ۟");
                    while (true) {
                        if (iM336 == 1753507) {
                            viewGroup = viewGroup2;
                            if (C0017.f17 - (C0103.f99 * (-832)) <= 0) {
                                C0006.f6 = 7;
                            }
                            iM336 = C0078.m315("ۧۡۦ");
                        } else {
                            if (iM336 == 1754444) {
                                return viewGroup2;
                            }
                            if (iM336 == 1755496) {
                                iM336 = (C0157.f178 / C0032.f32) + 1753507;
                            }
                        }
                    }
                }

                static /* synthetic */ boolean access$1102(boolean z2) {
                    String str;
                    int iM551 = C0141.m551("ۣۧۤ");
                    while (iM551 != 1746781) {
                        if (iM551 != 1751714) {
                            if (iM551 == 1754504) {
                                hasShowValidTips = z2;
                                if (C0142.f163 - (C0161.f182 + 3603) >= 0) {
                                    C0055.m221();
                                    iM551 = C0145.m568("ۣۧۤ");
                                } else {
                                    str = "۟ۢ۠";
                                    iM551 = C0076.m307(str);
                                }
                            }
                        } else if ((C0127.f148 ^ (C0111.f107 * (-1390))) >= 0) {
                            C0156.m612();
                            str = "ۡۡۡ";
                            iM551 = C0076.m307(str);
                        } else {
                            iM551 = (C0100.f96 % C0038.f38) + 1754458;
                        }
                    }
                    return z2;
                }

                static /* synthetic */ String access$1202(String str) {
                    String str2;
                    int iM68 = C0017.m68("ۤۢۤ");
                    while (true) {
                        if (iM68 == 1751500) {
                            if (C0053.m213() <= 0) {
                                C0029.m116();
                                str2 = "ۨۧ";
                            } else {
                                str2 = "ۤۢۤ";
                            }
                            iM68 = C0040.m161(str2);
                        } else if (iM68 == 1751590) {
                            cardMi = str;
                            iM68 = C0044.f44 <= 0 ? C0045.m180("ۤۢۤ") : C0026.m106("ۧۡۢ");
                        } else if (iM68 == 1754440) {
                            return str;
                        }
                    }
                }

                static /* synthetic */ void access$200(Activity activity) {
                    int iM230 = C0057.m230("ۣ۠ۥ");
                    while (true) {
                        if (iM230 == 1746877) {
                            iM230 = (C0166.f187 % C0127.f148) ^ 1750871;
                        } else if (iM230 == 1750568) {
                            login(activity);
                            if (C0149.m583() >= 0) {
                                C0046.m185();
                            }
                            iM230 = C0111.m434("ۨۡۧ");
                        } else if (iM230 == 1755406) {
                            return;
                        }
                    }
                }

                static /* synthetic */ int access$302(int i) {
                    int iM449 = C0115.m449("۟ۤۨ");
                    while (true) {
                        if (iM449 == 1746851) {
                            beatCount = i;
                            if (C0166.f187 * (C0035.f35 | (-8733)) >= 0) {
                                C0169.f190 = 16;
                                iM449 = C0158.m617("ۦۤۡ");
                            } else {
                                iM449 = C0064.m258("ۣ۟ۧ");
                            }
                        } else {
                            if (iM449 == 1746939) {
                                return i;
                            }
                            if (iM449 == 1753571) {
                                iM449 = (C0121.f142 ^ C0057.f57) + 1747439;
                            }
                        }
                    }
                }

                static /* synthetic */ int access$308() {
                    int i;
                    int i2;
                    int iM68 = C0017.m68("ۦۢۥ");
                    int i3 = 0;
                    while (true) {
                        switch (iM68) {
                            case 1750753:
                                beatCount = (C0036.f36 ^ (-270)) + i3;
                                i = C0080.f80 | C0004.f4;
                                i2 = 1752582;
                                break;
                            case 1752579:
                                return i3;
                            case 1753513:
                                i3 = beatCount;
                                if (C0052.f52 <= 0) {
                                    C0098.m384();
                                }
                                iM68 = C0031.m127("ۣۦۤ");
                                continue;
                            case 1754570:
                                if ((C0102.f98 ^ (C0022.f22 ^ 2052)) > 0) {
                                    i = C0070.f70 - C0150.f171;
                                    i2 = 1753667;
                                } else {
                                    C0066.f66 = 16;
                                    iM68 = C0167.m653("ۣۨۤ");
                                }
                                break;
                        }
                        iM68 = i + i2;
                    }
                }

                static /* synthetic */ boolean access$402(boolean z2) {
                    int iM486 = C0125.m486("ۣۢ۠");
                    while (true) {
                        if (iM486 == 1746968) {
                            iM486 = (C0105.f101 | C0084.f82) + 1750626;
                        } else {
                            if (iM486 == 1749575) {
                                return z2;
                            }
                            if (iM486 == 1750625) {
                                hasShowTips = z2;
                                int i = C0036.f36;
                                int i2 = C0158.f179;
                                iM486 = C0092.m365("ۢ۟ۤ");
                            }
                        }
                    }
                }

                static /* synthetic */ boolean access$502(boolean z2) {
                    String str;
                    int iM237 = C0059.m237("ۣۨ");
                    while (true) {
                        if (iM237 == 56571) {
                            hasPop = z2;
                            if (C0152.f173 % (C0035.f35 | (-2805)) >= 0) {
                                iM237 = C0114.m447("ۣۨ");
                            } else {
                                str = "ۥۥ۟";
                                iM237 = C0159.m624(str);
                            }
                        } else if (iM237 != 1752488) {
                            if (iM237 == 1752639) {
                                return z2;
                            }
                        } else if (C0011.f11 / (C0088.f86 % (-1162)) <= 0) {
                            C0080.f80 = 7;
                            str = "ۣۣۤ";
                            iM237 = C0159.m624(str);
                        } else {
                            iM237 = (C0152.f173 | C0074.f74) + 57116;
                        }
                    }
                }

                /* JADX WARN: Failed to find 'out' block for switch in B:52:0x0007. Please report as an issue. */
                /* JADX WARN: Removed duplicated region for block: B:87:0x0079 A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:88:0x0084 A[SYNTHETIC] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                static /* synthetic */ void access$600(android.app.Activity r4) {
                    /*
                        java.lang.String r0 = "ۥۤۦ"
                        int r1 = q0.C0157.m616(r0)
                        r2 = 0
                    L7:
                        switch(r1) {
                            case 1746847: goto L70;
                            case 1747838: goto L6f;
                            case 1747899: goto L56;
                            case 1750691: goto L47;
                            case 1750787: goto L26;
                            case 1752615: goto L15;
                            case 1754535: goto Lb;
                            default: goto La;
                        }
                    La:
                        goto L7
                    Lb:
                        int r1 = M0.C0020.f20
                        int r3 = android.support.slidingpanelayout.C0070.f70
                        int r1 = r1 + r3
                        r3 = 1752723(0x1abe93, float:2.456088E-39)
                    L13:
                        int r1 = r1 + r3
                        goto L7
                    L15:
                        inputKami(r4)
                        int r1 = android.arch.lifecycle.viewmodel.C0044.f44
                        if (r1 > 0) goto L1f
                        r1 = 6
                        android.support.v7.recyclerview.C0096.f93 = r1
                    L1f:
                        java.lang.String r1 = "۠ۧۢ"
                        int r1 = C.C0002.m10(r1)
                        goto L7
                    L26:
                        java.lang.String r1 = "sa2MNXxm874eHOQ"
                        java.lang.String r1 = android.arch.lifecycle.livedata.C0042.m169(r1)
                        java.lang.Float r2 = java.lang.Float.decode(r1)
                        int r1 = e0.C0140.f161
                        int r3 = u1.C0165.f186
                        int r3 = r3 * 6792
                        int r1 = r1 / r3
                        if (r1 == 0) goto L3e
                        int r1 = J0.C0017.m68(r0)
                        goto L7
                    L3e:
                        int r1 = S.C0026.f26
                        int r3 = android.support.v4.graphics.drawable.C0077.f77
                        int r1 = r1 - r3
                        r3 = 1751248(0x1ab8d0, float:2.454021E-39)
                        goto L13
                    L47:
                        java.io.PrintStream r1 = java.lang.System.out
                        r1.println(r2)
                        int r1 = h1.C0144.f165
                        int r3 = androidx.core.graphics.drawable.C0110.f106
                        int r1 = r1 % r3
                        r3 = 1747725(0x1aab0d, float:2.449084E-39)
                    L54:
                        r1 = r1 ^ r3
                        goto L7
                    L56:
                        int r1 = android.support.v7.view.C0099.m385()
                        if (r1 > 0) goto L70
                        int r1 = android.support.coreutils.C0050.f50
                        int r3 = l1.C0150.f171
                        int r3 = r3 + (-9313)
                        r1 = r1 | r3
                        if (r1 < 0) goto L68
                        Z0.C0035.m142()
                    L68:
                        java.lang.String r1 = "ۣۧۧ"
                        int r1 = android.arch.lifecycle.viewmodel.C0043.m173(r1)
                        goto L7
                    L6f:
                        return
                    L70:
                        int r1 = android.support.customview.C0051.f51
                        int r3 = D0.C0006.f6
                        int r3 = r3 * 9076
                        r1 = r1 ^ r3
                        if (r1 < 0) goto L84
                        r1 = 57
                        t0.C0161.f182 = r1
                        java.lang.String r1 = "ۣ۟ۨ"
                        int r1 = android.support.design.card.C0056.m227(r1)
                        goto L7
                    L84:
                        int r1 = android.arch.lifecycle.livedata.core.C0039.f39
                        int r3 = p1.C0155.f176
                        r1 = r1 | r3
                        r3 = 1747495(0x1aaa27, float:2.448762E-39)
                        goto L54
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.CardCheckSimpleNew.access$600(android.app.Activity):void");
                }

                static /* synthetic */ void access$800(Activity activity) {
                    String str;
                    int iM365 = C0092.m365("ۦۧ");
                    while (true) {
                        if (iM365 == 56513) {
                            heartbeat(activity);
                            iM365 = C0059.m238() <= 0 ? C0102.m398("ۦۧ") : (C0078.f78 / C0031.f31) ^ 1746937;
                        } else {
                            if (iM365 == 1746936) {
                                return;
                            }
                            if (iM365 == 1747904) {
                                if (C0057.f57 * C0108.f104 * 632 >= 0) {
                                    C0104.f100 = 95;
                                    str = "ۤۦۨ";
                                } else {
                                    str = "ۦۧ";
                                }
                                iM365 = C0161.m629(str);
                            }
                        }
                    }
                }

                static /* synthetic */ ViewGroup access$900() {
                    return viewCenter;
                }

                static /* synthetic */ ViewGroup access$902(ViewGroup viewGroup2) {
                    String str;
                    int iM4 = C0001.m4("ۣۨۧ");
                    while (iM4 != 1749665) {
                        if (iM4 != 1751560) {
                            if (iM4 == 1755468) {
                                viewCenter = viewGroup2;
                                if ((C0129.f150 | C0126.f147 | 3999) >= 0) {
                                    C0130.f151 = 25;
                                    iM4 = C0155.m606("ۤۡۥ");
                                } else {
                                    str = "ۢۢۡ";
                                    iM4 = C0109.m427(str);
                                }
                            }
                        } else if (C0058.f58 - (C0022.f22 - 2754) <= 0) {
                            str = "ۥۣ۟";
                            iM4 = C0109.m427(str);
                        } else {
                            iM4 = (C0098.f94 * C0148.f169) ^ (-1254769);
                        }
                    }
                    return viewGroup2;
                }

                public static void checkTime(Activity activity) {
                    int iM517 = C0133.m517("ۣۥۥ");
                    AnonymousClass5 anonymousClass5 = null;
                    while (true) {
                        switch (iM517) {
                            case 56414:
                                if (C0087.f85 + (C0031.f31 ^ 7645) > 0) {
                                    iM517 = (C0128.f149 / C0134.f155) + 1750723;
                                } else {
                                    C0151.m592();
                                    iM517 = C0001.m4("ۣۧۡ");
                                }
                                break;
                            case 1749604:
                                UrlHttpUtil.get(C0005.m22(f114short, 0, C0168.f189 ^ 331, 735), anonymousClass5);
                                if (C0003.f3 <= 0) {
                                    C0136.f157 = 87;
                                }
                                iM517 = C0044.m179("ۤ۠ۨ");
                                break;
                            case 1750723:
                                anonymousClass5 = new AnonymousClass5(activity);
                                iM517 = (C0143.f164 % C0102.f98) ^ 1749605;
                                break;
                            case 1751532:
                                return;
                        }
                    }
                }

                /* JADX WARN: Failed to find 'out' block for switch in B:55:0x000a. Please report as an issue. */
                private static void getinfo(Activity activity) {
                    int i;
                    int i2;
                    int iM511 = C0131.m511("ۨۦۢ");
                    StringBuilder sb = null;
                    HashMap map = null;
                    while (true) {
                        switch (iM511) {
                            case 56384:
                                sb.append(webRoot);
                                if ((C0029.f29 ^ (C0004.f4 - 3251)) < 0) {
                                    i = C0115.f111 - C0006.f6;
                                    i2 = -1755301;
                                    iM511 = i ^ i2;
                                } else {
                                    iM511 = C0053.m214("ۢۢ");
                                }
                                break;
                            case 56545:
                                i = C0037.f37 - C0129.f150;
                                i2 = -1756302;
                                iM511 = i ^ i2;
                                break;
                            case 1746972:
                                break;
                            case 1747869:
                                map.put(C0168.m658(f114short, 80, C0037.f37 ^ (-799), 3166), token);
                                iM511 = C0018.f18 / (C0015.f15 % 9832) > 0 ? C0075.m304("ۤ۠ۦ") : C0027.m110("ۨۦۢ");
                                break;
                            case 1751530:
                                sb = new StringBuilder();
                                iM511 = C0054.m218("ۢۢ");
                                break;
                            case 1752741:
                                UrlHttpUtil.post(sb.toString(), map, new CallBackUtil
                                /*  JADX ERROR: Method code generation error
                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0052: INVOKE 
                                      (wrap:java.lang.String:0x0049: INVOKE (r2v1 'sb' java.lang.StringBuilder) VIRTUAL call: java.lang.StringBuilder.toString():java.lang.String A[MD:():java.lang.String (c), WRAPPED])
                                      (r3v1 'map' java.util.HashMap)
                                      (wrap:com.ah7x5m9u.n61wd523.CardCheckSimpleNew$1:0x004f: CONSTRUCTOR (r7v0 'activity' android.app.Activity) A[MD:(android.app.Activity):void (m), WRAPPED] call: com.ah7x5m9u.n61wd523.CardCheckSimpleNew.1.<init>(android.app.Activity):void type: CONSTRUCTOR)
                                     STATIC call: com.ah7x5m9u.n61wd523.urlhttp.UrlHttpUtil.post(java.lang.String, java.util.Map, com.ah7x5m9u.n61wd523.urlhttp.CallBackUtil):void A[MD:(java.lang.String, java.util.Map<java.lang.String, java.lang.String>, com.ah7x5m9u.n61wd523.urlhttp.CallBackUtil):void (m)] in method: com.ah7x5m9u.n61wd523.CardCheckSimpleNew.getinfo(android.app.Activity):void, file: classes.dex
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:267)
                                    	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:88)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:175)
                                    	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:171)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:305)
                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:284)
                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:412)
                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:303)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                                    	at java.base/java.util.ArrayList.forEach(Unknown Source)
                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                                    	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                                    	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                                    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                                    	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                                    	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:299)
                                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:288)
                                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:272)
                                    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:159)
                                    	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:103)
                                    	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                                    	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                                    	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                                    	at jadx.core.ProcessClass.process(ProcessClass.java:88)
                                    	at jadx.core.ProcessClass.generateCode(ProcessClass.java:126)
                                    	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:405)
                                    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:393)
                                    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:311)
                                    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.setCodeVar(jadx.core.dex.instructions.args.CodeVar)" because the return value of "jadx.core.dex.instructions.args.RegisterArg.getSVar()" is null
                                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:836)
                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                    	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                                    	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                    	... 47 more
                                    */
                                /*
                                    Method dump skipped, instruction units count: 226
                                    To view this dump change 'Code comments level' option to 'DEBUG'
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.CardCheckSimpleNew.getinfo(android.app.Activity):void");
                            }

                            /* JADX WARN: Failed to find 'out' block for switch in B:91:0x000c. Please report as an issue. */
                            /* JADX WARN: Removed duplicated region for block: B:153:0x0059 A[SYNTHETIC] */
                            /* JADX WARN: Removed duplicated region for block: B:154:0x0056 A[SYNTHETIC] */
                            /* JADX WARN: Removed duplicated region for block: B:157:0x00a8 A[SYNTHETIC] */
                            /* JADX WARN: Removed duplicated region for block: B:162:0x00b0 A[SYNTHETIC] */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct code enable 'Show inconsistent code' option in preferences
                            */
                            private static void heartbeat(android.app.Activity r7) {
                                /*
                                    Method dump skipped, instruction units count: 338
                                    To view this dump change 'Code comments level' option to 'DEBUG'
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.CardCheckSimpleNew.heartbeat(android.app.Activity):void");
                            }

                            /* JADX WARN: Failed to find 'out' block for switch in B:90:0x0008. Please report as an issue. */
                            /* JADX WARN: Removed duplicated region for block: B:148:0x003a A[SYNTHETIC] */
                            /* JADX WARN: Removed duplicated region for block: B:153:0x0045 A[SYNTHETIC] */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct code enable 'Show inconsistent code' option in preferences
                            */
                            private static void hide() {
                                /*
                                    Method dump skipped, instruction units count: 304
                                    To view this dump change 'Code comments level' option to 'DEBUG'
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.CardCheckSimpleNew.hide():void");
                            }

                            /* JADX WARN: Failed to find 'out' block for switch in B:77:0x000d. Please report as an issue. */
                            private static void inputKami(Activity activity) {
                                String str;
                                int i;
                                int i2;
                                int iM101 = C0025.m101("۠ۥۥ");
                                Float fValueOf = null;
                                while (true) {
                                    String str2 = "ۣ۟ۡ";
                                    switch (iM101) {
                                        case 1746813:
                                            System.out.println(fValueOf);
                                            if (C0115.f111 < 0) {
                                                str = "ۧۨ۟";
                                                iM101 = C0079.m320(str);
                                            } else {
                                                iM101 = C0060.m243("ۣۧۦ");
                                            }
                                            break;
                                        case 1747840:
                                            hasPop = true;
                                            if ((C0102.f98 | (C0135.f156 * (-1367))) < 0) {
                                                iM101 = C0156.m609("ۥۦۤ");
                                            } else {
                                                str2 = "ۨۧۨ";
                                                iM101 = C0029.m119(str2);
                                            }
                                            break;
                                        case 1750786:
                                            fValueOf = Float.valueOf(C0126.m491("IQlf9DHa8mYhe7iLELhO26uG09nVY"));
                                            if (C0017.m70() > 0) {
                                                iM101 = C0029.m119(str2);
                                            } else {
                                                C0013.f13 = 71;
                                                iM101 = C0043.m173("ۦۤۨ");
                                            }
                                            break;
                                        case 1751687:
                                            i = C0085.f83 | C0009.f9;
                                            i2 = 1748107;
                                            iM101 = i + i2;
                                            break;
                                        case 1752522:
                                            activity.runOnUiThread(new Runnable(activity) { // from class: com.ah7x5m9u.n61wd523.CardCheckSimpleNew.4
                                                final Activity val$context;

                                                /* JADX WARN: Failed to find 'out' block for switch in B:38:0x000d. Please report as an issue. */
                                                AnonymousClass4(Activity activity2) {
                                                    int i3;
                                                    int i22;
                                                    String str3;
                                                    this.val$context = activity2;
                                                    int iM453 = C0116.m453("ۣۤ");
                                                    long j2 = 0;
                                                    while (true) {
                                                        switch (iM453) {
                                                            case 56417:
                                                                if (C0035.m142() > 0) {
                                                                    i3 = C0009.f9 - C0087.f85;
                                                                    i22 = 1753173;
                                                                    iM453 = i3 ^ i22;
                                                                } else {
                                                                    int i32 = C0102.f98;
                                                                    iM453 = C0077.m313("۠ۧۦ");
                                                                }
                                                                break;
                                                            case 1747903:
                                                                j2 = Long.parseLong(C0134.m521("H0fsNDR8D0lqZ0Wugf02"));
                                                                if (C0143.m560() >= 0) {
                                                                    C0108.f104 = 38;
                                                                }
                                                                iM453 = C0001.m4("ۣۢۥ");
                                                                break;
                                                            case 1750630:
                                                                System.out.println(j2);
                                                                i3 = C0101.f97 ^ C0024.f24;
                                                                i22 = 1753519;
                                                                iM453 = i3 ^ i22;
                                                                break;
                                                            case 1752490:
                                                                if (C0096.m377() <= 0) {
                                                                    C0010.m42();
                                                                    str3 = "ۣۤۡ";
                                                                } else {
                                                                    str3 = "ۣۤ";
                                                                }
                                                                iM453 = C0168.m657(str3);
                                                                break;
                                                            case 1752678:
                                                                i3 = C0009.f9 - C0087.f85;
                                                                i22 = 1753173;
                                                                iM453 = i3 ^ i22;
                                                                break;
                                                            case 1753666:
                                                                break;
                                                        }
                                                        return;
                                                    }
                                                }

                                                @Override // java.lang.Runnable
                                                public void run() {
                                                    int iM635 = C0162.m635("ۢۨۨ");
                                                    while (true) {
                                                        if (iM635 == 1746880) {
                                                            iM635 = (C0031.f31 - C0165.f186) + 1749912;
                                                        } else if (iM635 == 1749858) {
                                                            CardCheckSimpleNew.showKami(this.val$context, CardCheckSimpleNew.strInfo);
                                                            C0075.m303();
                                                            iM635 = C0032.m130("ۣۨۧ");
                                                        } else if (iM635 == 1750818) {
                                                            return;
                                                        }
                                                    }
                                                }
                                            });
                                            iM101 = C0107.f103 <= 0 ? C0003.m15("ۣ۟ۡ") : (C0152.f173 * C0088.f86) ^ (-1680752);
                                            break;
                                        case 1752675:
                                            token = "";
                                            if (C0124.f145 / (C0089.f87 + 853) == 0) {
                                                i = C0166.f187 / C0052.f52;
                                                i2 = 1753578;
                                                iM101 = i + i2;
                                            } else {
                                                str = "ۤۥۨ";
                                                iM101 = C0079.m320(str);
                                            }
                                            break;
                                        case 1753578:
                                            hasShowTips = false;
                                            i = C0100.f96 / C0144.f165;
                                            i2 = 1752516;
                                            iM101 = i + i2;
                                            break;
                                        case 1753668:
                                            if (C0086.m342() > 0) {
                                                i = C0105.f101 - C0027.f27;
                                                i2 = 1753337;
                                                iM101 = i + i2;
                                            } else if (C0018.m72() > 0) {
                                                str2 = "ۣۧۦ";
                                                iM101 = C0029.m119(str2);
                                            } else {
                                                C0030.f30 = 66;
                                                iM101 = C0139.m543("ۥۦۤ");
                                            }
                                            break;
                                        case 1754654:
                                            break;
                                        case 1755593:
                                            i = C0105.f101 - C0027.f27;
                                            i2 = 1753337;
                                            iM101 = i + i2;
                                            break;
                                    }
                                    return;
                                }
                            }

                            /* JADX WARN: Failed to find 'out' block for switch in B:66:0x0009. Please report as an issue. */
                            public static boolean isLandscapeOrientation(Context context2) {
                                boolean z2;
                                String str;
                                int i;
                                int i2;
                                String str2;
                                int i3;
                                int i4;
                                String str3;
                                int iM288 = C0071.m288("ۡۧۤ");
                                boolean z3 = false;
                                boolean z4 = false;
                                while (true) {
                                    switch (iM288) {
                                        case 1747905:
                                            if (C0161.f182 / (C0022.f22 ^ (-739)) != 0) {
                                                C0116.f112 = 96;
                                                z2 = z4;
                                                str = "ۢ۠ۢ";
                                            } else {
                                                z2 = z4;
                                                str = "ۡۧۤ";
                                            }
                                            iM288 = C0165.m648(str);
                                            z4 = z2;
                                            break;
                                        case 1747935:
                                        case 1749822:
                                            i = C0005.f5 - C0134.f155;
                                            i2 = 1751599;
                                            iM288 = i ^ i2;
                                            break;
                                        case 1748649:
                                            str = "ۧۤۦ";
                                            z2 = true;
                                            if (C0030.f30 > 0) {
                                                iM288 = C0165.m648(str);
                                                z4 = z2;
                                            } else {
                                                str2 = "ۧۤۦ";
                                                z4 = true;
                                                iM288 = C0036.m146(str2);
                                            }
                                            break;
                                        case 1748862:
                                            if (context2.getResources().getConfiguration().orientation != 2) {
                                                i = C0147.f168 | C0105.f101;
                                                i2 = 1754654;
                                                iM288 = i ^ i2;
                                            } else {
                                                i3 = C0103.f99 | C0086.f84;
                                                i4 = 1748026;
                                                iM288 = i3 + i4;
                                            }
                                            break;
                                        case 1749577:
                                            if (C0151.f172 >= 0) {
                                                C0117.m460();
                                                str3 = "۠ۧۨ";
                                            } else {
                                                str3 = "ۥۦۨ";
                                            }
                                            iM288 = C0139.m543(str3);
                                            z3 = false;
                                            break;
                                        case 1750625:
                                            i3 = C0129.f150 * C0014.f14;
                                            i4 = 2132750;
                                            iM288 = i3 + i4;
                                            break;
                                        case 1750656:
                                            i = C0147.f168 | C0105.f101;
                                            i2 = 1754654;
                                            iM288 = i ^ i2;
                                            break;
                                        case 1752679:
                                            break;
                                        case 1754537:
                                            if (C0041.f41 > 0) {
                                                str2 = "ۣۢ۠";
                                                z3 = z4;
                                                iM288 = C0036.m146(str2);
                                            } else {
                                                C0038.f38 = 36;
                                                iM288 = C0089.m355("ۣۣ۠");
                                                z3 = z4;
                                            }
                                            break;
                                        case 1754597:
                                            if ((C0130.f151 | (C0018.f18 - 1692)) < 0) {
                                                i = C0130.f151 + C0031.f31;
                                                i2 = 1749271;
                                                iM288 = i ^ i2;
                                            } else {
                                                C0020.m80();
                                                iM288 = C0159.m624("ۡۧۤ");
                                            }
                                            break;
                                    }
                                    return z3;
                                }
                            }

                            /* JADX WARN: Removed duplicated region for block: B:299:0x0112 A[SYNTHETIC] */
                            /* JADX WARN: Removed duplicated region for block: B:301:0x0180 A[SYNTHETIC] */
                            /* JADX WARN: Removed duplicated region for block: B:315:0x0221 A[SYNTHETIC] */
                            /* JADX WARN: Removed duplicated region for block: B:323:0x0188 A[SYNTHETIC] */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct code enable 'Show inconsistent code' option in preferences
                            */
                            private static void login(android.app.Activity r11) {
                                /*
                                    Method dump skipped, instruction units count: 698
                                    To view this dump change 'Code comments level' option to 'DEBUG'
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.CardCheckSimpleNew.login(android.app.Activity):void");
                            }

                            /* JADX WARN: Removed duplicated region for block: B:546:0x03c1  */
                            /* JADX WARN: Removed duplicated region for block: B:548:0x03cc  */
                            /* JADX WARN: Removed duplicated region for block: B:661:0x0688  */
                            /* JADX WARN: Removed duplicated region for block: B:662:0x068f  */
                            /* JADX WARN: Removed duplicated region for block: B:691:0x0769  */
                            /* JADX WARN: Removed duplicated region for block: B:692:0x0772  */
                            /* JADX WARN: Removed duplicated region for block: B:769:0x028f A[SYNTHETIC] */
                            /* JADX WARN: Removed duplicated region for block: B:803:0x0283 A[SYNTHETIC] */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct code enable 'Show inconsistent code' option in preferences
                            */
                            private static void loginSuccess(android.app.Activity r43, org.json.JSONObject r44, boolean r45) {
                                /*
                                    Method dump skipped, instruction units count: 2226
                                    To view this dump change 'Code comments level' option to 'DEBUG'
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.CardCheckSimpleNew.loginSuccess(android.app.Activity, org.json.JSONObject, boolean):void");
                            }

                            /* JADX WARN: Failed to find 'out' block for switch in B:62:0x0008. Please report as an issue. */
                            public static void show(Activity activity, String str, String str2) {
                                int i;
                                int i2;
                                int iM276 = C0069.m276("ۣۡۡ");
                                while (true) {
                                    switch (iM276) {
                                        case 56576:
                                            deviceId = WebControl.getUniqueId(activity);
                                            if (C0166.f187 - (C0154.f175 + 4509) < 0) {
                                                iM276 = C0006.m27("ۨۧۦ");
                                            } else {
                                                C0150.m588();
                                                iM276 = C0046.m184("ۧۡۦ");
                                            }
                                            break;
                                        case 1748675:
                                            webRoot = str;
                                            iM276 = C0051.m205("ۨۨ");
                                            break;
                                        case 1748891:
                                            checkTime(activity);
                                            if (C0071.f71 > 0) {
                                                i = C0093.f91 * C0099.f95;
                                                i2 = -1910560;
                                                iM276 = i ^ i2;
                                            } else {
                                                iM276 = C0051.m205("ۨۨ");
                                            }
                                            break;
                                        case 1749696:
                                            if (C0155.f176 + (C0009.f9 ^ (-7118)) < 0) {
                                                i = C0135.f156 + C0027.f27;
                                                i2 = -1748300;
                                                iM276 = i ^ i2;
                                            } else {
                                                C0075.f75 = 53;
                                                iM276 = C0011.m44("ۣ۠۠");
                                            }
                                            break;
                                        case 1754384:
                                            break;
                                        case 1754444:
                                            cardMi = WebControl.getConfig(activity, C0152.m596(f114short, 218, C0166.f187 ^ 377, 3260), "");
                                            iM276 = C0156.m609("ۧۢۤ");
                                            break;
                                        case 1754473:
                                            token = WebControl.getConfig(activity, C0126.m490(f114short, 224, C0040.f40 ^ (-525), 1552), "");
                                            if (C0052.f52 / (C0129.f150 | 9171) == 0) {
                                                i = C0022.f22 - C0104.f100;
                                                i2 = 1748907;
                                                iM276 = i ^ i2;
                                            } else {
                                                iM276 = C0156.m609("ۧۢۤ");
                                            }
                                            break;
                                        case 1755591:
                                            strInfo = str2;
                                            if (C0140.f161 * (C0010.f10 ^ 5413) < 0) {
                                                i = C0116.f112 | C0073.f73;
                                                i2 = -1754445;
                                                iM276 = i ^ i2;
                                            } else {
                                                C0112.f108 = 20;
                                                iM276 = C0006.m27("ۨۧۦ");
                                            }
                                            break;
                                    }
                                    return;
                                }
                            }

                            /* JADX WARN: Failed to find 'out' block for switch in B:155:0x001c. Please report as an issue. */
                            /* JADX WARN: Removed duplicated region for block: B:193:0x00f7  */
                            /* JADX WARN: Removed duplicated region for block: B:195:0x0103  */
                            /* JADX WARN: Removed duplicated region for block: B:201:0x011e  */
                            /* JADX WARN: Removed duplicated region for block: B:202:0x0125  */
                            /* JADX WARN: Removed duplicated region for block: B:223:0x01ae  */
                            /* JADX WARN: Removed duplicated region for block: B:224:0x01b9  */
                            /* JADX WARN: Removed duplicated region for block: B:254:0x0270  */
                            /* JADX WARN: Removed duplicated region for block: B:255:0x027a  */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct code enable 'Show inconsistent code' option in preferences
                            */
                            public static void showKami(android.app.Activity r17, java.lang.String r18) {
                                /*
                                    Method dump skipped, instruction units count: 808
                                    To view this dump change 'Code comments level' option to 'DEBUG'
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.CardCheckSimpleNew.showKami(android.app.Activity, java.lang.String):void");
                            }
                        }
