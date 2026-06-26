package com.ah7x5m9u.n61wd523.urlhttp;

import B.C0000;
import C.C0001;
import C.C0002;
import C.C0003;
import D0.C0005;
import D0.C0006;
import E.C0008;
import E.C0009;
import F.C0010;
import G0.C0011;
import G0.C0012;
import G0.C0013;
import H.C0014;
import H0.C0015;
import H0.C0016;
import J0.C0017;
import M0.C0018;
import M0.C0019;
import M0.C0020;
import O0.C0023;
import P0.C0024;
import Q0.C0025;
import S0.C0027;
import T0.C0028;
import U0.C0029;
import U0.C0030;
import V.C0031;
import W0.C0032;
import X.C0034;
import Z0.C0035;
import a0.C0036;
import android.arch.core.C0037;
import android.arch.core.C0038;
import android.arch.lifecycle.livedata.C0040;
import android.arch.lifecycle.livedata.C0041;
import android.arch.lifecycle.livedata.core.C0039;
import android.arch.lifecycle.viewmodel.C0043;
import android.arch.lifecycle.viewmodel.C0044;
import android.arch.lifecycle.viewmodel.C0045;
import android.support.annotation.C0046;
import android.support.annotation.C0047;
import android.support.asynclayoutinflater.C0048;
import android.support.compat.C0049;
import android.support.customview.C0051;
import android.support.design.C0063;
import android.support.design.C0064;
import android.support.design.R;
import android.support.design.bottomappbar.C0052;
import android.support.design.bottomappbar.C0053;
import android.support.design.button.C0054;
import android.support.design.canvas.C0055;
import android.support.design.card.C0056;
import android.support.design.card.C0057;
import android.support.design.drawable.C0059;
import android.support.design.expandable.C0060;
import android.support.design.resources.C0061;
import android.support.documentfile.C0065;
import android.support.loader.C0068;
import android.support.localbroadcastmanager.C0069;
import android.support.transition.C0071;
import android.support.v4.accessibilityservice.C0073;
import android.support.v4.content.C0074;
import android.support.v4.content.C0076;
import android.support.v4.graphics.drawable.C0077;
import android.support.v4.hardware.display.C0078;
import android.support.v4.internal.view.C0079;
import android.support.v4.internal.view.C0080;
import android.support.v4.util.C0086;
import android.support.v4.util.C0087;
import android.support.v4.view.C0089;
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
import androidx.appcompat.app.C0105;
import androidx.appcompat.widget.C0106;
import androidx.constraintlayout.helper.widget.C0107;
import androidx.core.graphics.drawable.C0110;
import androidx.emoji2.text.C0112;
import androidx.navigation.fragment.C0113;
import androidx.profileinstaller.C0114;
import c.C0115;
import c.C0116;
import c0.C0117;
import com.bytedance.shadowhook.C0120;
import com.google.android.material.appbar.C0121;
import com.google.android.material.behavior.C0122;
import com.google.android.material.button.C0124;
import com.google.android.material.datepicker.C0125;
import com.google.android.material.datepicker.C0126;
import com.google.android.material.search.C0127;
import com.google.android.material.sidesheet.C0128;
import com.google.android.material.sidesheet.C0129;
import com.google.android.material.snackbar.C0130;
import com.google.android.material.timepicker.C0131;
import com.kusu.loadingbutton.C0132;
import com.nmmedit.protect.C0133;
import com.oxjy8xm2.project.C0134;
import e.C0137;
import e.C0138;
import e.C0139;
import e0.C0140;
import f.C0141;
import f1.C0142;
import g.C0143;
import h1.C0144;
import i0.C0145;
import j0.C0147;
import java.io.File;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import k1.C0148;
import l.C0149;
import l1.C0150;
import m.C0151;
import m0.C0152;
import n0.C0153;
import o.C0154;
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
import x1.C0168;
import x1.C0169;
import y.C0170;

/* JADX INFO: loaded from: classes.dex */
class RealRequest {
    private static final String BOUNDARY;
    public static final HostnameVerifier DO_NOT_VERIFY;
    private static final String LINE_END;
    private static final String TWO_HYPHENS;

    /* JADX INFO: renamed from: short, reason: not valid java name */
    private static final short[] f127short;

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    static {
        int i;
        int i2;
        String str;
        String str2;
        int iM355 = C0089.m355("ۡۨۨ");
        while (true) {
            switch (iM355) {
                case 56350:
                    TWO_HYPHENS = C0107.m420(f127short, 2, C0156.f177 ^ 192, 1587);
                    i = C0091.f89 - C0068.f68;
                    i2 = 1749492;
                    iM355 = i + i2;
                    break;
                case 1747687:
                    BOUNDARY = UUID.randomUUID().toString();
                    if (C0161.f182 - (C0059.f59 | (-2500)) > 0) {
                        str = "ۣۦۡ";
                        iM355 = C0087.m347(str);
                    } else {
                        C0005.f5 = 24;
                        iM355 = C0015.m60("ۣۦۡ");
                    }
                    break;
                case 1748897:
                    f127short = new short[]{1985, 1990, 1566, 1566, 2278, 2250, 2251, 2257, 2240, 2251, 2257, 2184, 2281, 2240, 2251, 2242, 2257, 2253, 636, 635, 604, 604, 2134, 2129, 2921, 2885, 2884, 2910, 2895, 2884, 2910, 2823, 2926, 2883, 2905, 2906, 2885, 2905, 2883, 2910, 2883, 2885, 2884, 2832, 2826, 2892, 2885, 2904, 2887, 2823, 2894, 2891, 2910, 2891, 2833, 2826, 2884, 2891, 2887, 2895, 2839, 2824, 1772, 1781, 1774, 1704, 1703, 1698, 1707, 1696, 1711, 1699, 1707, 1779, 1772, 1834, 2775, 2811, 2810, 2784, 2801, 2810, 2784, 2745, 2752, 2797, 2788, 2801, 2734, 2740, 3299, 3279, 3278, 3284, 3269, 3278, 3284, 3213, 3308, 3269, 3278, 3271, 3272, 3284, 3226, 3200, 2029, 2026, 2029, 2026, 2309, 2329, 2329, 2333, 2334, 3229, 3229, 2308, 2307, 2858, 2822, 2823, 2845, 2828, 2823, 2845, 2884, 2861, 2816, 2842, 2841, 2822, 2842, 2816, 2845, 2816, 2822, 2823, 2899, 2889, 2831, 2822, 2843, 2820, 2884, 2829, 2824, 2845, 2824, 2898, 2889, 2823, 2824, 2820, 2828, 2900, 2891, 1510, 3002, 3005, 3060, 3032, 3033, 3011, 3026, 3033, 3011, 2970, 3043, 3022, 3015, 3026, 2957, 2967, 3011, 3026, 3023, 3011, 2968, 3015, 3035, 3030, 3038, 3033, 3002, 3005, 992, 972, 973, 983, 966, 973, 983, 910, 1007, 966, 973, 964, 971, 983, 921, 899, 2907, 2908, 2907, 2908, 3190, 3157, 3161, 3163, 3150, 3155, 3157, 3156, 1416, 1418, 1435, 1757, 1777, 1776, 1776, 1787, 1789, 1770, 1783, 1777, 1776, 565, 539, 539, 526, 595, 575, 530, 535, 520, 539, 2664, 2627, 2634, 2649, 2648, 2638, 2655, 1246, 1247, 1229, 1190, 1203, 905, 913, 904, 912, 909, 916, 901, 918, 912, 971, 898, 907, 918, 905, 969, 896, 901, 912, 901, 991, 964, 934, 939, 945, 938, 928, 933, 950, 957, 985, 2293, 2265, 2264, 2242, 2259, 2264, 2242, 2203, 2274, 2255, 2246, 2259, 2532, 2556, 2531, 1087, 1085, 1068, 2500, 2534, 2534, 2528, 2549, 2545, 2472, 2496, 2539, 2534, 2538, 2529, 2540, 2539, 2530, 1718, 1723, 1722, 1713, 1707, 1718, 1707, 1702, 1764, 1787, 1767, 1760, 1239, 1275, 1274, 1248, 1265, 1274, 1248, 1209, 1216, 1261, 1252, 1265, 1890, 1891, 1905, 1818, 1807, 553, 566, 554, 557, 620, 619, 588, 588, 1241, 1241, 2485, 2482};
                    if (C0073.f73 < 0) {
                        i = C0165.f186 * C0126.f147;
                        i2 = 2227187;
                        iM355 = i + i2;
                    } else {
                        iM355 = C0144.m563("ۦۣۧ");
                    }
                    break;
                case 1750724:
                    LINE_END = C0156.m610(f127short, 0, C0152.f173 ^ (-887), 1996);
                    if (C0163.m640() > 0) {
                        i = C0006.f6 + C0079.f79;
                        i2 = 56333;
                        iM355 = i + i2;
                    } else {
                        C0059.m238();
                        iM355 = C0121.m471("۠۠ۧ");
                    }
                    break;
                case 1750750:
                    DO_NOT_VERIFY = new HostnameVerifier() { // from class: com.ah7x5m9u.n61wd523.urlhttp.RealRequest.1
                        /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
                        /* JADX WARN: Removed duplicated region for block: B:39:0x0088 A[SYNTHETIC] */
                        /* JADX WARN: Removed duplicated region for block: B:44:0x0093 A[SYNTHETIC] */
                        {
                            /*
                                r3 = this;
                                r3.<init>()
                                java.lang.String r3 = "ۣۣ۠"
                                int r0 = C0.C0004.m18(r3)
                                r1 = 0
                            La:
                                switch(r0) {
                                    case 56383: goto L9e;
                                    case 1747776: goto L69;
                                    case 1748671: goto L44;
                                    case 1754570: goto L2d;
                                    case 1755558: goto Le;
                                    case 1755586: goto L7f;
                                    default: goto Ld;
                                }
                            Ld:
                                goto La
                            Le:
                                java.io.PrintStream r0 = java.lang.System.out
                                r0.println(r1)
                                int r0 = n0.C0153.f174
                                int r2 = android.support.v7.cardview.C0091.f89
                                int r2 = r2 + 9741
                                int r0 = r0 % r2
                                if (r0 < 0) goto L23
                                java.lang.String r0 = "ۨۧۡ"
                                int r0 = S0.C0027.m110(r0)
                                goto La
                            L23:
                                int r0 = android.support.v4.text.util.C0084.f82
                                int r2 = G0.C0011.f11
                                int r0 = r0 / r2
                                r2 = 56383(0xdc3f, float:7.901E-41)
                                goto L9b
                            L2d:
                                int r0 = androidx.core.widget.C0111.f107
                                if (r0 < 0) goto L3b
                                android.arch.lifecycle.livedata.C0042.m170()
                                java.lang.String r0 = "ۥۣۥ"
                                int r0 = M0.C0020.m81(r0)
                                goto La
                            L3b:
                                int r0 = q0.C0157.f178
                                int r2 = android.support.v4.content.C0074.f74
                                int r0 = r0 - r2
                                r2 = 1746864(0x1aa7b0, float:2.447878E-39)
                                goto L67
                            L44:
                                java.lang.String r0 = "Qd1pwlbsH3Cn8uzR"
                                java.lang.String r0 = com.xiaomi.vlive.C0136.m529(r0)
                                java.lang.Double r1 = java.lang.Double.decode(r0)
                                int r0 = android.support.v4.content.C0074.f74
                                int r2 = M0.C0018.f18
                                int r2 = r2 * (-6814)
                                int r0 = r0 / r2
                                if (r0 == 0) goto L5f
                                android.support.v7.cardview.C0091.m361()
                                int r0 = android.arch.core.C0038.m152(r3)
                                goto La
                            L5f:
                                int r0 = android.support.v7.cardview.C0091.f89
                                int r2 = android.support.drawerlayout.C0067.f67
                                int r0 = r0 / r2
                                r2 = 1755557(0x1ac9a5, float:2.46006E-39)
                            L67:
                                int r0 = r0 + r2
                                goto La
                            L69:
                                int r0 = r1.C0158.m618()
                                if (r0 > 0) goto L7f
                                int r0 = android.support.v4.util.C0086.m342()
                                if (r0 > 0) goto L78
                                android.arch.lifecycle.livedata.core.C0039.m157()
                            L78:
                                java.lang.String r0 = "ۡۡ۟"
                                int r0 = android.support.v7.view.C0099.m387(r0)
                                goto La
                            L7f:
                                int r0 = androidx.emoji2.text.C0112.f108
                                int r2 = M0.C0018.f18
                                r2 = r2 ^ 6045(0x179d, float:8.471E-42)
                                int r0 = r0 % r2
                                if (r0 > 0) goto L93
                                androidx.profileinstaller.C0114.m446()
                                java.lang.String r0 = "ۨۦۣ"
                                int r0 = S.C0026.m106(r0)
                                goto La
                            L93:
                                int r0 = f1.C0142.f163
                                int r2 = android.support.v13.view.C0072.f72
                                r0 = r0 | r2
                                r2 = -56479(0xffffffffffff2361, float:NaN)
                            L9b:
                                r0 = r0 ^ r2
                                goto La
                            L9e:
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.urlhttp.RealRequest.AnonymousClass1.<init>():void");
                        }

                        @Override // javax.net.ssl.HostnameVerifier
                        public boolean verify(String str3, SSLSession sSLSession) {
                            int iM272 = C0068.m272("۠ۨۤ");
                            while (iM272 != 1747932) {
                                if (iM272 == 1748708) {
                                    iM272 = C0092.f90 <= 0 ? C0046.m184("ۣ۠ۤ") : (C0130.f151 * C0162.f183) + 1723635;
                                }
                            }
                            return true;
                        }
                    };
                    C0152.m594();
                    str = "ۧۨۡ";
                    iM355 = C0087.m347(str);
                    break;
                case 1753546:
                    if (C0071.f71 / (C0037.f37 - 3586) != 0) {
                        C0134.f155 = 49;
                        str2 = "ۤ۟ۨ";
                    } else {
                        str2 = "ۡۨۨ";
                    }
                    iM355 = C0099.m387(str2);
                    break;
                case 1754656:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x000d. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    RealRequest() {
        /*
            r3 = this;
            r3.<init>()
            java.lang.String r3 = "ۥۢۧ"
            int r3 = f1.C0142.m554(r3)
            r0 = 0
        Lb:
            java.lang.String r2 = "ۥ۠ۡ"
            switch(r3) {
                case 56568: goto L56;
                case 1746904: goto L3b;
                case 1751557: goto L32;
                case 1752486: goto L31;
                case 1752548: goto L27;
                case 1752554: goto L11;
                default: goto L10;
            }
        L10:
            goto Lb
        L11:
            int r3 = c.C0116.m456()
            if (r3 > 0) goto L27
            int r3 = android.support.compat.C0049.f49
            if (r3 > 0) goto L20
            int r3 = android.support.v7.cardview.C0091.m363(r2)
            goto Lb
        L20:
            java.lang.String r3 = "ۨ۠"
            int r3 = P0.C0024.m97(r3)
            goto Lb
        L27:
            int r3 = c0.C0117.f113
            if (r3 > 0) goto L51
            android.arch.core.C0037.m151()
            java.lang.String r2 = "ۢۧ"
            goto L51
        L31:
            return
        L32:
            int r3 = android.arch.lifecycle.livedata.C0040.f40
            int r2 = N.C0021.f21
            r3 = r3 ^ r2
            r2 = 1753360(0x1ac110, float:2.45698E-39)
            goto L68
        L3b:
            java.io.PrintStream r3 = java.lang.System.out
            r3.println(r0)
            int r3 = com.google.android.material.datepicker.C0126.m489()
            if (r3 > 0) goto L51
            r3 = 51
            e.C0138.f159 = r3
            java.lang.String r3 = "ۤۡۢ"
            int r3 = M0.C0020.m81(r3)
            goto Lb
        L51:
            int r3 = com.google.android.material.timepicker.C0131.m511(r2)
            goto Lb
        L56:
            java.lang.String r3 = "aBL"
            java.lang.String r3 = e0.C0140.m547(r3)
            double r0 = java.lang.Double.parseDouble(r3)
            int r3 = i0.C0145.f166
            int r2 = android.support.design.button.C0054.f54
            r3 = r3 | r2
            r2 = 1746969(0x1aa819, float:2.448025E-39)
        L68:
            int r3 = r3 + r2
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.urlhttp.RealRequest.<init>():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x00ef A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00db A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ec A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private long getContentSize(java.net.HttpURLConnection r11) {
        /*
            Method dump skipped, instruction units count: 372
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.urlhttp.RealRequest.getContentSize(java.net.HttpURLConnection):long");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0007. Please report as an issue. */
    private RealResponse getExceptonResponse(HttpURLConnection httpURLConnection, Exception exc) {
        int i;
        int i2;
        String str;
        int iM4 = C0001.m4("۠ۨ۠");
        RealResponse realResponse = null;
        while (true) {
            switch (iM4) {
                case 1747688:
                    realResponse = new RealResponse();
                    int i3 = C0039.f39;
                    iM4 = C0129.m504("ۤۦ۠");
                    break;
                case 1747842:
                    i = C0095.f92 - C0149.f170;
                    i2 = 1754907;
                    iM4 = i + i2;
                    break;
                case 1747928:
                    if (httpURLConnection != null) {
                        i = C0013.f13 + C0115.f111;
                        i2 = 1752426;
                    } else {
                        i = C0095.f92 - C0149.f170;
                        i2 = 1754907;
                    }
                    iM4 = i + i2;
                    break;
                case 1748702:
                    if (C0045.f45 * C0010.f10 * 8832 <= 0) {
                        C0155.f176 = 79;
                        str = "ۢۡ۟";
                    } else {
                        str = "۠ۨ۠";
                    }
                    iM4 = C0047.m191(str);
                    break;
                case 1751710:
                    realResponse.exception = exc;
                    i = C0032.f32 / C0048.f48;
                    i2 = 1755562;
                    iM4 = i + i2;
                    break;
                case 1751771:
                    httpURLConnection.disconnect();
                    if (C0131.f152 > 0) {
                        str = "ۦۦۢ";
                        iM4 = C0047.m191(str);
                    } else {
                        C0048.f48 = 36;
                        iM4 = C0134.m523("۠ۨ۠");
                    }
                    break;
                case 1753634:
                    exc.printStackTrace();
                    if (C0016.f16 - (C0110.f106 | 1871) > 0) {
                        i = C0077.f77 / C0025.f25;
                        i2 = 1747688;
                        iM4 = i + i2;
                    } else {
                        C0061.f61 = 27;
                        iM4 = C0130.m507("ۤۨ۟");
                    }
                    break;
                case 1755562:
                    break;
            }
            return realResponse;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0019. Please report as an issue. */
    private String getFileParamsString(File file, String str, String str2) {
        int i;
        int i2;
        int i3;
        int i4;
        int iM543 = C0139.m543("۠ۡ۟");
        StringBuilder sb = null;
        StringBuffer stringBuffer = null;
        String str3 = null;
        StringBuilder sb2 = null;
        StringBuilder sb3 = null;
        while (true) {
            String str4 = "۟ۡ۠";
            String str5 = "ۧ۟";
            String str6 = "ۣۧۢ";
            String str7 = "ۣۤۨ";
            String str8 = "۠ۦۥ";
            switch (iM543) {
                case 56288:
                    sb.append(file.getName());
                    if (C0078.f78 + (C0105.f101 ^ (-8303)) < 0) {
                        i = C0088.f86 / C0020.f20;
                        i2 = 1746886;
                        iM543 = i + i2;
                    } else {
                        C0000.m2();
                        iM543 = C0092.m365(str8);
                    }
                    break;
                case 56536:
                    stringBuffer.append(str3);
                    if (C0073.f73 < 0) {
                        iM543 = C0015.m60(str6);
                    } else {
                        C0043.m172();
                        iM543 = C0003.m15("۠۠ۤ");
                    }
                    break;
                case 56574:
                    stringBuffer.append(BOUNDARY);
                    if (C0096.f93 < 0) {
                        str8 = "ۥۣۦ";
                        iM543 = C0092.m365(str8);
                    } else {
                        iM543 = C0098.m382("ۧ۟");
                    }
                    break;
                case 1746750:
                    stringBuffer.append(str3);
                    i = C0037.f37 / C0170.f191;
                    i2 = 1747680;
                    iM543 = i + i2;
                    break;
                case 1746882:
                    sb.append(C0117.m457(f127short, 75, 1, 1800));
                    i = C0055.f55 % C0102.f98;
                    i2 = 1748726;
                    iM543 = i + i2;
                    break;
                case 1747650:
                    sb2.append(file.length());
                    if (C0064.f64 - (C0145.f166 ^ 5725) > 0) {
                        str6 = "ۤۨۥ";
                        iM543 = C0015.m60(str6);
                    } else {
                        C0113.m443();
                        iM543 = C0087.m347(str7);
                    }
                    break;
                case 1747681:
                    sb3 = new StringBuilder(C0120.m466(f127short, 76, C0089.f87 ^ (-168), 2708));
                    str5 = "۠ۦۥ";
                    iM543 = C0122.m476(str5);
                    break;
                case 1747684:
                    i = C0035.f35 - C0112.f108;
                    i2 = 1748633;
                    iM543 = i + i2;
                    break;
                case 1747710:
                    stringBuffer = new StringBuffer(C0102.m399(f127short, 18, C0041.f41 ^ 371, 625));
                    iM543 = C0141.m551("ۨۦ");
                    break;
                case 1747868:
                    sb.append(C0113.m444(f127short, 62, C0159.f180 ^ (-212), 1742));
                    if (C0049.f49 > 0) {
                        str4 = "۟۟";
                        iM543 = C0047.m191(str4);
                    } else {
                        C0019.m79();
                        iM543 = C0013.m55("۟ۡ۠");
                    }
                    break;
                case 1747871:
                    sb3.append(str2);
                    if (C0151.f172 < 0) {
                        iM543 = (C0068.f68 - C0089.f87) ^ 1751364;
                    } else {
                        str6 = "ۤۨۥ";
                        iM543 = C0015.m60(str6);
                    }
                    break;
                case 1747897:
                    break;
                case 1748737:
                    stringBuffer.append(sb.toString());
                    if (C0063.f63 + (C0166.f187 - 8600) >= 0) {
                        str4 = "۟۟";
                    }
                    iM543 = C0047.m191(str4);
                    break;
                case 1751501:
                    stringBuffer.append(str3);
                    iM543 = (C0116.f112 ^ (C0080.f80 / (-4560))) <= 0 ? C0095.m375("ۤ۟ۨ") : C0028.f28 + C0157.f178 + 1754912;
                    break;
                case 1751714:
                    stringBuffer.append(sb3.toString());
                    iM543 = C0055.f55 <= 0 ? C0143.m557("۟ۥۨ") : C0125.m486("ۤ۟ۨ");
                    break;
                case 1751775:
                    sb.append(str);
                    str4 = "۠ۦۢ";
                    iM543 = C0047.m191(str4);
                    break;
                case 1751777:
                    stringBuffer.append(sb2.toString());
                    if (C0049.f49 > 0) {
                        i3 = C0165.f186 - C0132.f153;
                        i4 = 1752148;
                        iM543 = i3 + i4;
                    } else {
                        iM543 = C0043.m173("۠ۧ۠");
                    }
                    break;
                case 1752520:
                    stringBuffer.append(C0086.m343(f127short, 106, C0031.f31 ^ 585, 2016));
                    if (C0087.f85 > 0) {
                        str7 = "۠ۧ۠";
                        iM543 = C0087.m347(str7);
                    } else {
                        iM543 = C0127.m494("ۣۧۢ");
                    }
                    break;
                case 1752584:
                    String strM196 = C0049.m196(f127short, 22, C0169.f190 ^ 516, 2139);
                    if (C0138.f159 >= 0) {
                        C0141.m549();
                        str5 = "۠ۡ۟";
                    }
                    str3 = strM196;
                    iM543 = C0122.m476(str5);
                    break;
                case 1754472:
                    sb = new StringBuilder(C0133.m518(f127short, 24, C0125.f146 ^ (-216), 2858));
                    iM543 = C0012.m49("ۣۤۨ");
                    break;
                case 1754562:
                    sb2 = new StringBuilder(C0038.m155(f127short, 90, C0164.f185 ^ 66, 3232));
                    if (C0013.f13 * C0112.f108 * (-8498) < 0) {
                        i3 = C0157.f178 / C0116.f112;
                        i4 = 1747650;
                        iM543 = i3 + i4;
                    } else {
                        iM543 = C0002.m10("ۤۦۤ");
                    }
                    break;
            }
            return stringBuffer.toString();
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0010. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0116 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0119 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.net.HttpURLConnection getHttpURLConnection(java.lang.String r12, java.lang.String r13) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 440
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.urlhttp.RealRequest.getHttpURLConnection(java.lang.String, java.lang.String):java.net.HttpURLConnection");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0014. Please report as an issue. */
    private String getParamsString(Map<String, String> map) {
        int i;
        int i2;
        String str;
        int i3;
        int i4;
        int iM392 = C0100.m392("ۣۨ۠");
        StringBuffer stringBuffer = null;
        String strM396 = null;
        String next = null;
        StringBuilder sb = null;
        Iterator<String> it = null;
        StringBuilder sb2 = null;
        while (true) {
            String str2 = "ۣۨ۟";
            String str3 = "ۣۡۦ";
            switch (iM392) {
                case 56294:
                    String str4 = C0020.m80() <= 0 ? "ۢۨۨ" : "ۤۦۧ";
                    iM392 = C0074.m299(str4);
                    break;
                case 56512:
                    if ((C0001.f265 | (C0100.f96 * (-5458))) < 0) {
                        i = C0170.f191 + C0169.f190;
                        i2 = 1755363;
                        iM392 = i ^ i2;
                    } else {
                        C0134.m524();
                        str3 = "ۡۦۧ";
                        iM392 = C0040.m161(str3);
                    }
                    break;
                case 1746725:
                    stringBuffer.append(strM396);
                    iM392 = C0001.m4(C0045.m181() < 0 ? "ۢۦۦ" : "۟ۥ");
                    break;
                case 1746939:
                    stringBuffer.append(map.get(next));
                    i = C0169.f190 + C0116.f112;
                    i2 = 1749860;
                    iM392 = i ^ i2;
                    break;
                case 1747655:
                    stringBuffer.append(sb.toString());
                    if ((C0120.f141 ^ (C0122.f143 + 4753)) < 0) {
                        iM392 = C0137.m536(str2);
                    } else {
                        str = "ۧ۠ۧ";
                        iM392 = C0107.m417(str);
                    }
                    break;
                case 1747904:
                    it = map.keySet().iterator();
                    iM392 = C0120.m465(str3);
                    break;
                case 1748734:
                    sb2 = new StringBuilder(C0025.m100(f127short, 186, C0051.f51 ^ 779, 931));
                    if (C0103.m401() > 0) {
                        iM392 = C0126.m492("ۢۡۤ");
                    } else {
                        C0104.m405();
                        iM392 = C0095.m375("ۣۨ۠");
                    }
                    break;
                case 1748740:
                    if (!it.hasNext()) {
                        iM392 = C0037.m148("ۨۡۡ");
                    } else if (C0043.f43 > 0) {
                        iM392 = C0074.m299(str4);
                    } else {
                        iM392 = C0126.m492("ۢۡۤ");
                    }
                    break;
                case 1749637:
                    sb2.append(map.get(next).length());
                    if (C0060.m240() > 0) {
                        i = C0029.f29 ^ C0153.f174;
                        i2 = -1750928;
                        iM392 = i ^ i2;
                    } else {
                        C0000.m2();
                        iM392 = C0145.m568("ۨۢۧ");
                    }
                    break;
                case 1749794:
                    sb = new StringBuilder(C0036.m147(f127short, R.styleable.AppCompatTheme_windowMinWidthMinor, C0119.f140 ^ 707, 2921));
                    if (C0069.m279() < 0) {
                        iM392 = C0076.m307("ۣۤۥ");
                    } else {
                        C0114.f110 = 59;
                        iM392 = C0133.m517("ۣۦۥ");
                    }
                    break;
                case 1749858:
                    next = it.next();
                    if (C0127.m495() < 0) {
                        str2 = "ۤۨۤ";
                        iM392 = C0137.m536(str2);
                    } else {
                        iM392 = C0063.m254("ۣۡۦ");
                    }
                    break;
                case 1750661:
                    stringBuffer.append(strM396);
                    if (C0002.f2 < 0) {
                        iM392 = C0023.m94("۟ۥ");
                    } else {
                        C0030.m120();
                        str3 = "ۨۨۦ";
                        iM392 = C0120.m465(str3);
                    }
                    break;
                case 1750754:
                    stringBuffer.append(sb2.toString());
                    if ((C0056.f56 ^ (C0100.f96 | (-3555))) > 0) {
                        str = "ۧ۠ۧ";
                        iM392 = C0107.m417(str);
                    } else {
                        C0092.m367();
                        iM392 = C0154.m602("۠۟ۦ");
                    }
                    break;
                case 1750818:
                    strM396 = C0101.m396(f127short, R.styleable.AppCompatTheme_windowFixedWidthMinor, C0107.f103 ^ 857, 2313);
                    if (C0003.f3 * (C0128.f149 - 4106) < 0) {
                        i3 = C0060.f60 / C0049.f49;
                        i4 = 1746725;
                        iM392 = i3 + i4;
                    } else {
                        C0044.f44 = 80;
                        iM392 = C0027.m110("ۣۨۧ");
                    }
                    break;
                case 1751622:
                    sb.append(next);
                    iM392 = C0087.m347(C0020.f20 / (C0046.f46 | (-534)) != 0 ? "ۣۡ۠" : "ۨۢۧ");
                    break;
                case 1751717:
                case 1751778:
                    if ((C0117.f113 ^ (C0130.f151 / (-3715))) > 0) {
                        iM392 = C0040.m161(str3);
                    } else {
                        C0089.m354();
                        str2 = "ۥۣ۠";
                        iM392 = C0137.m536(str2);
                    }
                    break;
                case 1751776:
                    stringBuffer.append(C0034.m137(f127short, R.styleable.AppCompatTheme_windowFixedHeightMinor, C0142.f163 ^ (-428), 3248));
                    str = "ۥۣۧ";
                    if ((C0010.f10 ^ (C0089.f87 / (-9964))) > 0) {
                        iM392 = C0107.m417(str);
                    } else {
                        C0090.f88 = 54;
                        iM392 = C0052.m211("ۥۣۧ");
                    }
                    break;
                case 1752705:
                    stringBuffer.append(BOUNDARY);
                    i3 = C0018.f18 ^ C0116.f112;
                    i4 = 1750167;
                    iM392 = i3 + i4;
                    break;
                case 1754414:
                    stringBuffer.append(C0060.m241(f127short, 202, C0053.f53 ^ (-128), 2902));
                    if (C0069.m279() < 0) {
                        str3 = "ۣ۟ۧ";
                        iM392 = C0040.m161(str3);
                    } else {
                        C0121.m469();
                        iM392 = C0076.m307("ۣۤۥ");
                    }
                    break;
                case 1755340:
                    stringBuffer.append(C0059.m239(f127short, 158, C0151.f172 ^ (-669), 2999));
                    if (C0106.m413() > 0) {
                        i3 = C0018.f18 ^ C0147.f168;
                        i4 = 1748491;
                        iM392 = i3 + i4;
                    } else {
                        iM392 = C0016.m67("ۣۨ۟");
                    }
                    break;
                case 1755371:
                    stringBuffer = new StringBuffer();
                    if (C0086.m342() > 0) {
                        i3 = C0150.f171 - C0106.f102;
                        i4 = 1748454;
                        iM392 = i3 + i4;
                    } else {
                        iM392 = C0112.m440("ۣۣۥ");
                    }
                    break;
                case 1755400:
                    break;
                case 1755437:
                    sb.append(C0091.m362(f127short, 157, 1, 1476));
                    i3 = C0170.f191 - C0110.f106;
                    i4 = 1747487;
                    iM392 = i3 + i4;
                    break;
                case 1755622:
                    iM392 = C0037.m148("ۨۡۡ");
                    break;
            }
            return stringBuffer.toString();
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0010. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01b2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01ba A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.ah7x5m9u.n61wd523.urlhttp.RealResponse getRealResponse(java.net.HttpURLConnection r11) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 614
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.urlhttp.RealRequest.getRealResponse(java.net.HttpURLConnection):com.ah7x5m9u.n61wd523.urlhttp.RealResponse");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x000f. Please report as an issue. */
    private void setConnection(HttpURLConnection httpURLConnection) throws ProtocolException {
        int i;
        int i2;
        int iM375 = C0095.m375("ۨۧۢ");
        String string = null;
        StringBuilder sb = null;
        while (true) {
            String str = "ۨ۟۟";
            switch (iM375) {
                case 56327:
                    short[] sArr = f127short;
                    httpURLConnection.setRequestProperty(C0060.m241(sArr, 237, C0139.f160 ^ 519, 2603), C0160.m628(sArr, 244, C0040.f40 ^ (-525), 1163));
                    if ((C0017.f17 ^ (C0078.f78 - 6136)) > 0) {
                        i = C0131.f152 * C0047.f47;
                        i2 = 1600063;
                        iM375 = i + i2;
                    } else {
                        C0138.f159 = 33;
                        iM375 = C0008.m34("ۢۦۣ");
                    }
                    break;
                case 1747741:
                    sb = new StringBuilder(C0140.m545(f127short, 249, C0166.f187 ^ 353, 996));
                    i = C0015.f15 % C0078.f78;
                    i2 = 1750344;
                    iM375 = i + i2;
                    break;
                case 1748645:
                    httpURLConnection.setRequestProperty(C0001.m6(f127short, 279, C0098.f94 ^ 937, 2230), string);
                    iM375 = C0124.m481("ۦۦۣ");
                    break;
                case 1749791:
                    httpURLConnection.setDoInput(true);
                    str = "ۣۨۤ";
                    iM375 = C0113.m441(str);
                    break;
                case 1750658:
                    sb.append(BOUNDARY);
                    if (C0152.f173 < 0) {
                        iM375 = C0011.m44("ۨۥ۠");
                    } else {
                        C0131.m512();
                        iM375 = C0113.m441(str);
                    }
                    break;
                case 1750815:
                    httpURLConnection.setUseCaches(false);
                    iM375 = C0117.f113 * (C0048.f48 / 5382) == 0 ? C0059.m237(str) : C0145.m568("ۡ۠ۤ");
                    break;
                case 1753635:
                    break;
                case 1753662:
                    if (C0131.m512() < 0) {
                        i = C0127.f148 + C0005.f5;
                        i2 = 1755853;
                        iM375 = i + i2;
                    } else {
                        C0116.m456();
                        str = "ۧ۟ۥ";
                    }
                    break;
                case 1755336:
                    short[] sArr2 = f127short;
                    httpURLConnection.setRequestProperty(C0168.m658(sArr2, 217, C0057.f57 ^ 930, 1694), C0009.m39(sArr2, 227, C0148.f169 ^ (-691), 638));
                    iM375 = (C0093.f91 - C0143.f164) ^ 57088;
                    break;
                case 1755523:
                    string = sb.toString();
                    if (C0043.f43 <= 0) {
                        C0037.m151();
                        iM375 = C0116.m453("ۨۧۢ");
                    }
                    break;
                case 1755587:
                    httpURLConnection.setDoOutput(true);
                    iM375 = C0045.m180(C0124.f145 <= 0 ? "ۣۨۤ" : "ۢۦۣ");
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0010. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0123 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x011b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void setHeader(java.net.HttpURLConnection r7, java.util.Map<java.lang.String, java.lang.String> r8) {
        /*
            Method dump skipped, instruction units count: 364
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.urlhttp.RealRequest.setHeader(java.net.HttpURLConnection, java.util.Map):void");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x000c. Please report as an issue. */
    public static void trustAllHosts() {
        int i;
        int i2;
        int i3;
        int i4;
        int iM57 = C0014.m57("ۣ۟۠");
        SSLContext sSLContext = null;
        X509TrustManager x509TrustManager = null;
        SecureRandom secureRandom = null;
        while (true) {
            switch (iM57) {
                case 56296:
                    if (C0088.f86 > 0) {
                        i = C0091.f89 + C0047.f47;
                        i2 = 1751301;
                        iM57 = i + i2;
                    } else {
                        C0141.m549();
                        iM57 = C0025.m101("۟ۧ");
                    }
                    break;
                case 1748646:
                    secureRandom = new SecureRandom();
                    iM57 = C0159.f180 + C0092.f90 + 1749321;
                    break;
                case 1749731:
                    sSLContext.init(null, new TrustManager[]{x509TrustManager}, secureRandom);
                    if ((C0038.f38 ^ (C0008.f8 - 6069)) > 0) {
                        iM57 = C0045.m180("ۨۢۧ");
                    } else {
                        C0051.m206();
                        iM57 = C0151.m590("ۥۢ۟");
                    }
                    break;
                case 1750532:
                    x509TrustManager = new X509TrustManager() { // from class: com.ah7x5m9u.n61wd523.urlhttp.RealRequest.2
                        /* JADX WARN: Failed to find 'out' block for switch in B:4:0x000c. Please report as an issue. */
                        /* JADX WARN: Removed duplicated region for block: B:36:0x0073 A[SYNTHETIC] */
                        /* JADX WARN: Removed duplicated region for block: B:38:0x0069 A[SYNTHETIC] */
                        {
                            /*
                                r3 = this;
                                r3.<init>()
                                java.lang.String r3 = "ۣ۟۠"
                                int r3 = O0.C0023.m94(r3)
                                r0 = 0
                            La:
                                java.lang.String r1 = "ۡۡۡ"
                                switch(r3) {
                                    case 56570: goto L60;
                                    case 1748673: goto L51;
                                    case 1748828: goto L36;
                                    case 1750532: goto L19;
                                    case 1752460: goto L18;
                                    case 1753479: goto L10;
                                    default: goto Lf;
                                }
                            Lf:
                                goto La
                            L10:
                                java.lang.String r3 = "E6aZ7r20ilP4KJM"
                                java.lang.String r3 = r1.C0158.m619(r3)
                                r0 = r3
                                goto L42
                            L18:
                                return
                            L19:
                                int r3 = F.C0010.m42()
                                if (r3 > 0) goto L60
                                int r3 = android.support.design.bottomappbar.C0053.f53
                                int r2 = android.support.v4.text.util.C0085.f83
                                int r2 = r2 / (-983)
                                r3 = r3 ^ r2
                                if (r3 < 0) goto L2d
                                int r3 = android.support.design.card.C0056.m227(r1)
                                goto La
                            L2d:
                                int r3 = H0.C0015.f15
                                int r1 = B.C0000.f217
                                r3 = r3 ^ r1
                                r1 = 1754061(0x1ac3cd, float:2.457963E-39)
                                goto L4f
                            L36:
                                int r3 = M0.C0018.m72()
                                if (r3 > 0) goto L47
                                r3 = 96
                                androidx.core.graphics.drawable.C0109.f105 = r3
                                java.lang.String r1 = "۟ۢۦ"
                            L42:
                                int r3 = j0.C0147.m574(r1)
                                goto La
                            L47:
                                int r3 = i1.C0146.f167
                                int r1 = p1.C0155.f176
                                r3 = r3 ^ r1
                                r1 = 1751045(0x1ab805, float:2.453737E-39)
                            L4f:
                                int r3 = r3 + r1
                                goto La
                            L51:
                                java.io.PrintStream r3 = java.lang.System.out
                                r3.println(r0)
                                int r3 = android.arch.lifecycle.livedata.C0042.f42
                                int r1 = android.support.design.C0064.f64
                                r3 = r3 | r1
                                r1 = -1752300(0xffffffffffe54314, float:NaN)
                                r3 = r3 ^ r1
                                goto La
                            L60:
                                int r3 = android.support.design.chip.C0058.f58
                                int r1 = android.support.v4.accessibilityservice.C0073.f73
                                int r1 = r1 % 4723
                                int r3 = r3 / r1
                                if (r3 > 0) goto L73
                                T0.C0028.m113()
                                java.lang.String r3 = "۠ۥۤ"
                                int r3 = t1.C0163.m637(r3)
                                goto La
                            L73:
                                java.lang.String r3 = "ۥ۟ۦ"
                                int r3 = com.xiaomi.vlive.ui.mine.C0135.m526(r3)
                                goto La
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.urlhttp.RealRequest.AnonymousClass2.<init>():void");
                        }

                        @Override // javax.net.ssl.X509TrustManager
                        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
                            int iM315 = C0078.m315("۠۟۠");
                            while (true) {
                                if (iM315 != 1746688) {
                                    if (iM315 == 1747649) {
                                        return;
                                    }
                                } else if (C0164.f185 <= 0) {
                                    C0024.m99();
                                    iM315 = C0134.m523("ۧ۠ۧ");
                                } else {
                                    iM315 = C0144.m563("۠۟۠");
                                }
                            }
                        }

                        @Override // javax.net.ssl.X509TrustManager
                        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
                            int iM230 = C0057.m230("ۢ۟ۥ");
                            while (iM230 != 1749576) {
                                if (iM230 == 1754408) {
                                    iM230 = C0110.f106 + (C0163.f184 + (-8627)) >= 0 ? C0149.m582("ۢۢۦ") : (C0099.f95 - C0049.f49) ^ (-1750976);
                                }
                            }
                        }

                        @Override // javax.net.ssl.X509TrustManager
                        public X509Certificate[] getAcceptedIssuers() {
                            return new X509Certificate[0];
                        }
                    };
                    iM57 = C0064.m258(C0164.m641() >= 0 ? "ۤۦۦ" : "ۤۨۡ");
                    break;
                case 1750626:
                case 1755530:
                    if (C0054.m216() < 0) {
                        i3 = C0131.f152 - C0100.f96;
                        i4 = -1752267;
                        iM57 = i3 ^ i4;
                    } else {
                        iM57 = C0092.m365("ۣۧ۠");
                    }
                    break;
                case 1751716:
                    i = C0063.f63 / C0101.f97;
                    i2 = 56291;
                    iM57 = i + i2;
                    break;
                case 1751773:
                    sSLContext = SSLContext.getInstance(C0039.m159(f127short, 291, C0110.f106 ^ (-679), 2480));
                    iM57 = C0010.m41("ۡ۠ۥ");
                    break;
                case 1752546:
                    break;
                case 1753422:
                    if ((C0041.f41 ^ (C0127.f148 + 1836)) > 0) {
                        i3 = C0036.f36 - C0088.f86;
                        i4 = -1750029;
                        iM57 = i3 ^ i4;
                    } else {
                        iM57 = C0158.m617("ۧۡ۠");
                    }
                    break;
                case 1754442:
                    iM57 = C0039.m158("ۤۨۡ");
                    break;
                case 1755437:
                    try {
                        HttpsURLConnection.setDefaultSSLSocketFactory(sSLContext.getSocketFactory());
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        i = C0061.f61 | C0065.f65;
                        i2 = 1755595;
                        iM57 = i + i2;
                    }
                    if ((C0162.f183 | (C0132.f153 ^ (-4284))) < 0) {
                        iM57 = C0025.m101("۟ۧ");
                    } else {
                        C0128.f149 = 26;
                        iM57 = C0045.m180("ۨۢۧ");
                    }
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0015. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0125 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0129 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x015f A[PHI: r8 r19
  0x015f: PHI (r8v69 java.lang.String) = (r8v19 java.lang.String), (r8v0 java.lang.String) binds: [B:74:0x01a7, B:60:0x0156] A[DONT_GENERATE, DONT_INLINE]
  0x015f: PHI (r19v8 long) = (r19v3 long), (r19v1 long) binds: [B:74:0x01a7, B:60:0x0156] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void writeFile(java.io.File r22, java.lang.String r23, java.lang.String r24, java.io.DataOutputStream r25, com.ah7x5m9u.n61wd523.urlhttp.CallBackUtil r26) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 560
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.urlhttp.RealRequest.writeFile(java.io.File, java.lang.String, java.lang.String, java.io.DataOutputStream, com.ah7x5m9u.n61wd523.urlhttp.CallBackUtil):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0181 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x018c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    com.ah7x5m9u.n61wd523.urlhttp.RealResponse getData(java.lang.String r11, java.util.Map<java.lang.String, java.lang.String> r12) {
        /*
            Method dump skipped, instruction units count: 512
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.urlhttp.RealRequest.getData(java.lang.String, java.util.Map):com.ah7x5m9u.n61wd523.urlhttp.RealResponse");
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x00b3 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    com.ah7x5m9u.n61wd523.urlhttp.RealResponse postData(java.lang.String r22, java.lang.String r23, java.lang.String r24, java.util.Map<java.lang.String, java.lang.String> r25) {
        /*
            Method dump skipped, instruction units count: 1102
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.urlhttp.RealRequest.postData(java.lang.String, java.lang.String, java.lang.String, java.util.Map):com.ah7x5m9u.n61wd523.urlhttp.RealResponse");
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0249 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0169 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0161 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0251 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    com.ah7x5m9u.n61wd523.urlhttp.RealResponse uploadFile(java.lang.String r24, java.io.File r25, java.util.List<java.io.File> r26, java.util.Map<java.lang.String, java.io.File> r27, java.lang.String r28, java.lang.String r29, java.util.Map<java.lang.String, java.lang.String> r30, java.util.Map<java.lang.String, java.lang.String> r31, com.ah7x5m9u.n61wd523.urlhttp.CallBackUtil r32) {
        /*
            Method dump skipped, instruction units count: 1556
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.urlhttp.RealRequest.uploadFile(java.lang.String, java.io.File, java.util.List, java.util.Map, java.lang.String, java.lang.String, java.util.Map, java.util.Map, com.ah7x5m9u.n61wd523.urlhttp.CallBackUtil):com.ah7x5m9u.n61wd523.urlhttp.RealResponse");
    }
}
