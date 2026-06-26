package com.ah7x5m9u.n61wd523.urlhttp;

import B.C0000;
import C.C0001;
import C.C0002;
import C0.C0004;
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
import N.C0021;
import O.C0022;
import P0.C0024;
import Q0.C0025;
import S.C0026;
import S0.C0027;
import T0.C0028;
import U0.C0029;
import V.C0031;
import W0.C0032;
import W0.C0033;
import Z0.C0035;
import android.arch.core.C0038;
import android.arch.lifecycle.livedata.C0040;
import android.arch.lifecycle.livedata.C0041;
import android.arch.lifecycle.livedata.C0042;
import android.arch.lifecycle.viewmodel.C0044;
import android.arch.lifecycle.viewmodel.C0045;
import android.support.annotation.C0046;
import android.support.annotation.C0047;
import android.support.asynclayoutinflater.C0048;
import android.support.compat.C0049;
import android.support.coreutils.C0050;
import android.support.design.C0063;
import android.support.design.bottomappbar.C0052;
import android.support.design.bottomappbar.C0053;
import android.support.design.button.C0054;
import android.support.design.canvas.C0055;
import android.support.design.card.C0056;
import android.support.design.chip.C0058;
import android.support.design.drawable.C0059;
import android.support.design.expandable.C0060;
import android.support.design.snackbar.C0062;
import android.support.documentfile.C0065;
import android.support.documentfile.C0066;
import android.support.loader.C0068;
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
import android.support.v4.view.accessibility.C0088;
import android.support.v7.cardview.C0092;
import android.support.v7.content.res.C0093;
import android.support.v7.recyclerview.C0096;
import android.support.v7.view.menu.C0098;
import android.support.v7.viewpager.C0100;
import android.support.v7.widget.util.C0101;
import android.support.v7.widget.util.C0102;
import android.view.C0103;
import android.view.C0104;
import androidx.appcompat.app.C0105;
import androidx.appcompat.widget.C0106;
import androidx.constraintlayout.helper.widget.C0107;
import androidx.core.graphics.drawable.C0109;
import androidx.core.graphics.drawable.C0110;
import androidx.navigation.fragment.C0113;
import c.C0115;
import c.C0116;
import com.ah7x5m9u.n61wd523.urlhttp.CallBackUtil;
import com.bytedance.shadowhook.C0120;
import com.google.android.material.appbar.C0121;
import com.google.android.material.behavior.C0122;
import com.google.android.material.bottomappbar.C0123;
import com.google.android.material.button.C0124;
import com.google.android.material.sidesheet.C0129;
import com.kusu.loadingbutton.C0132;
import com.oxjy8xm2.project.C0134;
import com.xiaomi.vlive.C0136;
import com.xiaomi.vlive.ui.mine.C0135;
import e.C0137;
import e.C0138;
import f.C0141;
import f1.C0142;
import g.C0143;
import i0.C0145;
import java.io.File;
import java.util.List;
import java.util.Map;
import k1.C0148;
import l1.C0150;
import m.C0151;
import m0.C0152;
import n0.C0153;
import p1.C0155;
import q0.C0156;
import q0.C0157;
import r1.C0158;
import s1.C0160;
import t0.C0161;
import t1.C0162;
import t1.C0163;
import u1.C0164;
import w1.C0166;
import x0.C0167;
import x1.C0168;

/* JADX INFO: loaded from: classes.dex */
public class UrlHttpUtil {
    public static final String FILE_TYPE_AUDIO;
    public static final String FILE_TYPE_FILE;
    public static final String FILE_TYPE_IMAGE;
    public static final String FILE_TYPE_VIDEO;
    private static final String METHOD_GET;
    private static final String METHOD_POST;

    /* JADX INFO: renamed from: short */
    private static final short[] f131short;

    /* JADX WARN: Failed to find 'out' block for switch in B:64:0x000c. Please report as an issue. */
    static {
        int i;
        int i2;
        int iM595 = C0152.m595("ۥ۟۟");
        while (true) {
            String str = "ۡۢۦ";
            String str2 = "۠۟ۥ";
            String str3 = "ۣۤۡ";
            switch (iM595) {
                case 56452:
                    METHOD_POST = C0028.m115(f131short, 30, C0024.f24 ^ 949, 1780);
                    if (C0028.m113() < 0) {
                        i = C0068.f68 / C0052.f52;
                        i2 = 1750569;
                        iM595 = i + i2;
                    } else {
                        C0001.m7();
                        iM595 = C0110.m429("ۣۤۡ");
                    }
                    break;
                case 1746817:
                    str3 = C0038.f38 >= 0 ? "ۣ۠ۤ" : "ۥ۟۟";
                    iM595 = C0168.m657(str3);
                    break;
                case 1747654:
                    METHOD_GET = C0028.m115(f131short, 27, C0058.f58 ^ (-822), 2973);
                    if (C0106.f102 > 0) {
                        str = "ۤۨ";
                        iM595 = C0116.m453(str);
                    } else {
                        C0141.f162 = 97;
                        iM595 = C0009.m38("۠۟ۥ");
                    }
                    break;
                case 1748709:
                    FILE_TYPE_IMAGE = C0119.m463(f131short, 13, C0007.f7 ^ (-126), 2741);
                    if (C0137.f158 + (C0115.f111 / 4547) >= 0) {
                        C0026.f26 = 85;
                        iM595 = C0063.m254("ۡۢۦ");
                    } else {
                        iM595 = C0044.m179("ۥۧۧ");
                    }
                    break;
                case 1750570:
                    break;
                case 1750688:
                    FILE_TYPE_AUDIO = C0143.m559(f131short, 0, C0072.f72 ^ 267, 2082);
                    i = C0029.f29 | C0151.f172;
                    i2 = 1753342;
                    iM595 = i + i2;
                    break;
                case 1752453:
                    f131short = new short[]{2115, 2135, 2118, 2123, 2125, 2061, 2056, 1834, 1829, 1824, 1833, 1891, 1894, 2780, 2776, 2772, 2770, 2768, 2714, 2719, 1713, 1710, 1699, 1698, 1704, 1768, 1773, 3034, 3032, 3017, 1700, 1723, 1703, 1696, 2842, 2840, 2825, 1848, 1831, 1851, 1852};
                    iM595 = C0168.m657(str3);
                    break;
                case 1752701:
                    FILE_TYPE_FILE = C0056.m226(f131short, 7, C0136.f157 ^ (-874), 1868);
                    if ((C0074.f74 ^ (C0093.f91 * (-439))) <= 0) {
                        C0062.f62 = 12;
                        str = "ۤۨ";
                    }
                    iM595 = C0116.m453(str);
                    break;
                case 1752709:
                    FILE_TYPE_VIDEO = C0161.m630(f131short, 20, C0145.f166 ^ (-229), 1735);
                    if (C0101.f97 - (C0119.f140 % 9125) >= 0) {
                        C0102.m397();
                        str2 = "ۣ۟ۥ";
                    }
                    iM595 = C0045.m180(str2);
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:47:0x000a. Please report as an issue. */
    public UrlHttpUtil() {
        int i;
        int i2;
        int i3;
        int i4;
        int iM288 = C0071.m288("ۣ۟ۡ");
        Long lDecode = null;
        while (true) {
            switch (iM288) {
                case 1746753:
                    if (C0104.m405() < 0) {
                        i = C0124.f145 | C0096.f93;
                        i2 = 1750119;
                        iM288 = i + i2;
                    } else if (C0167.f188 > 0) {
                        i = C0098.f94 | C0092.f90;
                        i2 = 1748707;
                        iM288 = i + i2;
                    } else {
                        C0068.f68 = 90;
                        iM288 = C0038.m152("ۢۦۤ");
                    }
                    break;
                case 1749728:
                    lDecode = Long.decode(C0079.m319("5fxzAJD"));
                    if (C0041.f41 > 0) {
                        iM288 = C0038.m152("ۢۦۤ");
                    } else {
                        C0085.m337();
                        iM288 = C0122.m476("ۣۧۢ");
                    }
                    break;
                case 1749792:
                    System.out.println(lDecode);
                    if (C0073.m296() < 0) {
                        i3 = C0107.f103 / C0062.f62;
                        i4 = 1749797;
                        iM288 = i3 ^ i4;
                    } else {
                        iM288 = C0104.m407("ۢۤۢ");
                    }
                    break;
                case 1749796:
                    break;
                case 1750782:
                    i = C0124.f145 | C0096.f93;
                    i2 = 1750119;
                    iM288 = i + i2;
                    break;
                case 1753571:
                    i3 = C0129.f150 | C0056.f56;
                    i4 = -1746497;
                    iM288 = i3 ^ i4;
                    break;
            }
            return;
        }
    }

    public static void downloadFile(String str, CallBackUtil.CallBackFile callBackFile) {
        int iM234 = C0058.m234("ۦۧۤ");
        while (iM234 != 1751593) {
            if (iM234 == 1753667) {
                downloadFile(str, null, callBackFile);
                iM234 = C0168.m657("ۤۢۧ");
            } else if (iM234 == 1754658) {
                iM234 = C0103.m401() <= 0 ? C0104.m407("ۧۡۨ") : C0136.m530("ۦۧۤ");
            }
        }
    }

    public static void downloadFile(String str, Map<String, String> map, CallBackUtil.CallBackFile callBackFile) {
        int iM34 = C0008.m34("ۤ۠ۥ");
        while (true) {
            if (iM34 == 1750539) {
                iM34 = C0042.m171("ۤ۠ۥ");
            } else if (iM34 == 1751529) {
                downloadFile(str, map, null, callBackFile);
                if (C0007.f7 + (C0011.f11 % 9878) <= 0) {
                    C0000.m2();
                    iM34 = C0021.m86("ۤ۠ۥ");
                } else {
                    iM34 = (C0156.f177 | C0092.f90) ^ 1752957;
                }
            } else if (iM34 == 1752454) {
                return;
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:57:0x000b. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0078 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void downloadFile(java.lang.String r5, java.util.Map<java.lang.String, java.lang.String> r6, java.util.Map<java.lang.String, java.lang.String> r7, com.ah7x5m9u.n61wd523.urlhttp.CallBackUtil.CallBackFile r8) {
        /*
            java.lang.String r0 = "ۤۤ۟"
            int r1 = s0.C0159.m624(r0)
            r2 = 0
        L7:
            java.lang.String r3 = "ۥ۠ۦ"
            java.lang.String r4 = "ۣۡۧ"
            switch(r1) {
                case 1748741: goto L5f;
                case 1748890: goto L3f;
                case 1751647: goto L37;
                case 1752491: goto L36;
                case 1752616: goto L24;
                case 1753544: goto Lf;
                case 1754565: goto L6f;
                default: goto Le;
            }
        Le:
            goto L7
        Lf:
            java.io.PrintStream r1 = java.lang.System.out
            r1.println(r2)
            int r1 = c0.C0117.m460()
            if (r1 > 0) goto L1f
            int r1 = com.google.android.material.datepicker.C0126.m492(r4)
            goto L7
        L1f:
            int r1 = C.C0001.m4(r3)
            goto L7
        L24:
            int r1 = C.C0001.f265
            int r3 = y.C0170.f191
            int r3 = r3 * 4564
            int r1 = r1 - r3
            if (r1 > 0) goto L34
            r1 = 29
            android.support.v4.content.C0074.f74 = r1
            java.lang.String r4 = "ۡۥۤ"
            goto L3a
        L34:
            r4 = r0
            goto L3a
        L36:
            return
        L37:
            get(r5, r6, r7, r8)
        L3a:
            int r1 = x0.C0167.m653(r4)
            goto L7
        L3f:
            java.lang.String r1 = "HDs49UVmo5nADhNbwFcUB4"
            java.lang.String r1 = s1.C0160.m625(r1)
            java.lang.Long r2 = java.lang.Long.valueOf(r1)
            int r1 = g.C0143.f164
            if (r1 > 0) goto L56
            r1 = 22
            android.support.annotation.C0046.f46 = r1
            int r1 = com.bytedance.shadowhook.C0120.m465(r0)
            goto L7
        L56:
            int r1 = E.C0009.f9
            int r3 = com.google.android.material.search.C0127.f148
            r1 = r1 | r3
            r3 = 1753579(0x1ac1eb, float:2.457288E-39)
            goto L6d
        L5f:
            int r1 = android.support.localbroadcastmanager.C0069.m279()
            if (r1 < 0) goto L6f
            int r1 = c0.C0117.f113
            int r3 = android.support.design.button.C0054.f54
            r1 = r1 ^ r3
            r3 = 1748019(0x1aac33, float:2.449496E-39)
        L6d:
            int r1 = r1 + r3
            goto L7
        L6f:
            int r1 = x1.C0169.f190
            int r4 = android.support.v4.content.C0075.f75
            int r4 = r4 / (-9338)
            r1 = r1 | r4
            if (r1 > 0) goto L82
            com.google.android.material.sidesheet.C0129.m501()
            java.lang.String r1 = "ۡۦ۠"
            int r1 = D0.C0007.m29(r1)
            goto L7
        L82:
            int r1 = android.support.drawerlayout.C0067.m268(r3)
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.urlhttp.UrlHttpUtil.downloadFile(java.lang.String, java.util.Map, java.util.Map, com.ah7x5m9u.n61wd523.urlhttp.CallBackUtil$CallBackFile):void");
    }

    public static void get(String str, CallBackUtil callBackUtil) {
        int i;
        int i2;
        int iM380 = C0096.m380("ۤۤ۟");
        while (true) {
            if (iM380 == 1751647) {
                get(str, null, null, callBackUtil);
                i = C0050.f50 % C0052.f52;
                i2 = -1755525;
            } else if (iM380 != 1755524) {
                if (iM380 == 1755617) {
                    return;
                }
            } else if (C0166.f187 - (C0075.f75 % 4432) <= 0) {
                C0040.f40 = 39;
                iM380 = C0093.m371("۠ۧۤ");
            } else {
                i = C0076.f76 + C0006.f6;
                i2 = 1751655;
            }
            iM380 = i ^ i2;
        }
    }

    public static void get(String str, Map<String, String> map, CallBackUtil callBackUtil) {
        String str2;
        int iM325 = C0080.m325("ۨۦۨ");
        while (true) {
            if (iM325 != 1751616) {
                if (iM325 == 1754375) {
                    return;
                }
                if (iM325 == 1755562) {
                    get(str, map, null, callBackUtil);
                    str2 = "ۧ۟۟";
                    iM325 = C0044.m179(str2);
                }
            } else if (C0155.m605() >= 0) {
                C0092.f90 = 71;
                str2 = "ۣۡۤ";
                iM325 = C0044.m179(str2);
            } else {
                iM325 = (C0104.f100 / C0047.f47) ^ (-1755563);
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:40:0x001e. Please report as an issue. */
    public static void get(String str, Map<String, String> map, Map<String, String> map2, CallBackUtil callBackUtil) {
        int i;
        int i2;
        new RequestUtil(C0053.m212(f131short, 34, C0106.f102 ^ 654, 2909), str, map, map2, callBackUtil);
        int iM211 = C0052.m211("ۥۧ");
        Float fDecode = null;
        while (true) {
            switch (iM211) {
                case 56482:
                    if (C0155.m605() < 0) {
                        i = C0054.f54 + C0164.f185;
                        i2 = 1746884;
                        iM211 = i + i2;
                    } else if (C0150.f171 * (C0021.f21 | 2177) > 0) {
                        i = C0101.f97 + C0029.f29;
                        i2 = 1755174;
                        iM211 = i + i2;
                    }
                    break;
                case 56536:
                    iM211 = (C0049.f49 | C0138.f159) ^ (-56490);
                    break;
                case 1747901:
                    break;
                case 1750754:
                    i = C0054.f54 + C0164.f185;
                    i2 = 1746884;
                    iM211 = i + i2;
                    break;
                case 1755496:
                    System.out.println(fDecode);
                    C0073.m296();
                    iM211 = C0107.m417("۠ۧۤ");
                    break;
                case 1755593:
                    fDecode = Float.decode(C0010.m43("1FJsTRopDoqm5GG6Zn"));
                    iM211 = C0062.f62 % (C0074.f74 - 5485) > 0 ? C0002.m10("ۨۤۤ") : C0135.m526("ۧ۟");
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:42:0x0008. Please report as an issue. */
    public static void getBitmap(String str, CallBackUtil.CallBackBitmap callBackBitmap) {
        String str2;
        int i;
        int i2;
        int iM265 = C0066.m265("ۤۢ۟");
        Double dValueOf = null;
        while (true) {
            switch (iM265) {
                case 1746723:
                    i = C0055.f55 ^ C0029.f29;
                    i2 = 1754504;
                    iM265 = i + i2;
                    break;
                case 1747872:
                    if (C0054.m216() < 0) {
                        iM265 = C0058.m234("ۤۢ۟");
                    } else {
                        str2 = "ۢۧۢ";
                        iM265 = C0132.m513(str2);
                    }
                    break;
                case 1749761:
                    dValueOf = Double.valueOf(C0138.m537("bAdCw5XrUQyjfugwT2i6Q9ELSax"));
                    if (C0142.f163 < 0) {
                        i = C0110.f106 - C0008.f8;
                        i2 = 1753444;
                        iM265 = i + i2;
                    } else {
                        iM265 = C0015.m60("ۤۢ۟");
                    }
                    break;
                case 1749826:
                    if (C0032.m128() <= 0) {
                        i = C0022.f22 - C0033.f33;
                        i2 = 1749599;
                    } else {
                        i = C0055.f55 ^ C0029.f29;
                        i2 = 1754504;
                    }
                    iM265 = i + i2;
                    break;
                case 1751585:
                    getBitmap(str, null, callBackBitmap);
                    str2 = "ۢۧۧ";
                    iM265 = C0132.m513(str2);
                    break;
                case 1753694:
                    System.out.println(dValueOf);
                    i = C0109.f105 % C0016.f16;
                    i2 = 1755186;
                    iM265 = i + i2;
                    break;
                case 1755400:
                    break;
            }
            return;
        }
    }

    public static void getBitmap(String str, Map<String, String> map, CallBackUtil.CallBackBitmap callBackBitmap) {
        int iM127 = C0031.m127("ۣۧۤ");
        while (true) {
            if (iM127 == 1746694) {
                iM127 = (C0040.f40 ^ C0160.f181) + 1753978;
            } else {
                if (iM127 == 1752555) {
                    return;
                }
                if (iM127 == 1754504) {
                    get(str, map, null, callBackBitmap);
                    iM127 = (C0157.f178 * C0087.f85) ^ 1721497;
                }
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:53:0x0008. Please report as an issue. */
    public static void post(String str, CallBackUtil callBackUtil) {
        String str2;
        int i;
        int i2;
        int iM10 = C0002.m10("ۢۧۧ");
        double d = 0.0d;
        while (true) {
            switch (iM10) {
                case 1746907:
                    i = C0100.f96 % C0054.f54;
                    i2 = 1751916;
                    iM10 = i + i2;
                    break;
                case 1747750:
                    System.out.println(d);
                    if (C0011.m47() > 0) {
                        str2 = "ۥۧ۠";
                        iM10 = C0059.m237(str2);
                    } else {
                        C0006.f6 = 66;
                        str2 = "ۡۦۥ";
                        iM10 = C0059.m237(str2);
                    }
                    break;
                case 1748832:
                    if (C0101.m395() > 0) {
                        i = C0100.f96 % C0054.f54;
                        i2 = 1751916;
                        iM10 = i + i2;
                    } else if (C0017.m70() > 0) {
                        i = C0079.f79 * C0055.f55;
                        i2 = 1504773;
                        iM10 = i + i2;
                    } else {
                        iM10 = C0065.m260("۠ۢۨ");
                    }
                    break;
                case 1749826:
                    post(str, null, callBackUtil);
                    str2 = "ۡۦۥ";
                    iM10 = C0059.m237(str2);
                    break;
                case 1750779:
                    d = Double.parseDouble(C0079.m319("TSf82JN9kMShbpcjQQ"));
                    if (C0119.f140 * C0015.f15 * (-5918) < 0) {
                        iM10 = C0065.m260("۠ۢۨ");
                    } else {
                        C0124.f145 = 99;
                        iM10 = C0002.m10("ۢۧۧ");
                    }
                    break;
                case 1752702:
                    break;
                case 1754445:
                    iM10 = C0084.m333() <= 0 ? C0056.m227("ۢۦۨ") : (C0052.f52 - C0027.f27) ^ 1749140;
                    break;
            }
            return;
        }
    }

    public static void post(String str, Map<String, String> map, CallBackUtil callBackUtil) {
        int iM41 = C0010.m41("ۣۨۤ");
        while (iM41 != 1749792) {
            if (iM41 != 1750563) {
                if (iM41 == 1755495) {
                    post(str, map, null, callBackUtil);
                    if ((C0107.f103 ^ (C0162.f183 % 192)) <= 0) {
                        C0100.f96 = 55;
                    }
                    iM41 = C0137.m536("ۢۦۤ");
                }
            } else if (C0018.f18 <= 0) {
                C0046.f46 = 61;
                iM41 = C0031.m127("ۣۣ۟");
            } else {
                iM41 = (C0088.f86 / C0077.f77) ^ 1755495;
            }
        }
    }

    public static void post(String str, Map<String, String> map, Map<String, String> map2, CallBackUtil callBackUtil) {
        new RequestUtil(C0100.m390(f131short, 37, C0153.f174 ^ (-47), 1896), str, map, map2, callBackUtil);
        int iM330 = C0081.m330("ۦۥۥ");
        while (iM330 != 1753606) {
            if (iM330 == 1755531) {
                iM330 = (C0019.f19 * C0021.f21) + 1713706;
            }
        }
    }

    public static void postJson(String str, String str2, CallBackUtil callBackUtil) {
        int iM193 = C0048.m193("ۤ۟۠");
        while (iM193 != 1746753) {
            if (iM193 == 1748863) {
                iM193 = C0054.m218("ۤ۟۠");
            } else if (iM193 == 1751493) {
                postJson(str, str2, null, callBackUtil);
                iM193 = C0044.f44 <= 0 ? C0166.m649("ۤ۟۠") : (C0121.f142 * C0033.f33) + 1438929;
            }
        }
    }

    public static void postJson(String str, String str2, Map<String, String> map, CallBackUtil callBackUtil) {
        new RequestUtil(str, str2, map, callBackUtil);
        int iM595 = C0152.m595("ۣۢۧ");
        while (true) {
            if (iM595 != 1749637) {
                if (iM595 == 1749702) {
                    return;
                }
            } else if (C0143.f164 <= 0) {
                C0142.m555();
                iM595 = C0116.m453("ۣ۠ۥ");
            } else {
                iM595 = C0100.f96 + C0096.f93 + 1749399;
            }
        }
    }

    public static void uploadFile(String str, File file, String str2, String str3, CallBackUtil callBackUtil) {
        String str4;
        int iM380 = C0096.m380("ۨۦۢ");
        while (iM380 != 1749574) {
            if (iM380 == 1750722) {
                iM380 = C0134.m523("ۨۦۢ");
            } else if (iM380 == 1755556) {
                uploadFile(str, file, str2, str3, null, callBackUtil);
                if ((C0088.f86 ^ (C0074.f74 / 9153)) <= 0) {
                    C0016.f16 = 50;
                    str4 = "ۣۥۤ";
                } else {
                    str4 = "ۣۢ۟";
                }
                iM380 = C0077.m313(str4);
            }
        }
    }

    public static void uploadFile(String str, File file, String str2, String str3, Map<String, String> map, CallBackUtil callBackUtil) {
        int iM578 = C0148.m578("ۦۢۦ");
        while (iM578 != 1749697) {
            if (iM578 != 1750662) {
                if (iM578 == 1753514) {
                    uploadFile(str, file, str2, str3, map, null, callBackUtil);
                    if (C0121.f142 >= 0) {
                        C0120.f141 = 1;
                        iM578 = C0078.m315("ۦۢۦ");
                    } else {
                        iM578 = (C0138.f159 ^ C0163.f184) ^ (-1749167);
                    }
                }
            } else if (C0017.m70() <= 0) {
                C0020.f20 = 26;
                iM578 = C0027.m110("ۣۤۤ");
            } else {
                iM578 = (C0153.f174 ^ C0120.f141) + 1752501;
            }
        }
    }

    public static void uploadFile(String str, File file, String str2, String str3, Map<String, String> map, Map<String, String> map2, CallBackUtil callBackUtil) {
        new RequestUtil(str, file, null, null, str2, str3, map, map2, callBackUtil);
        int iM635 = C0162.m635("ۡۢۨ");
        while (iM635 != 1748711) {
            if (iM635 == 1750600) {
                iM635 = (C0113.f109 - C0054.f54) ^ (-1748409);
            }
        }
    }

    public static void uploadListFile(String str, List<File> list, String str2, String str3, CallBackUtil callBackUtil) {
        int iM288 = C0071.m288("ۣۨۧ");
        while (iM288 != 1746749) {
            if (iM288 != 1748866) {
                if (iM288 == 1755588) {
                    uploadListFile(str, list, str2, str3, null, callBackUtil);
                    iM288 = (C0017.f17 | C0098.f94) ^ (-1746816);
                }
            } else if (C0120.m467() >= 0) {
                C0167.m654();
                iM288 = C0119.m461("ۥۡۥ");
            } else {
                iM288 = (C0086.f84 * C0143.f164) + 1668450;
            }
        }
    }

    public static void uploadListFile(String str, List<File> list, String str2, String str3, Map<String, String> map, CallBackUtil callBackUtil) {
        int iM557 = C0143.m557("ۤۤۢ");
        while (iM557 != 56356) {
            if (iM557 == 1750720) {
                iM557 = C0141.m551(C0158.f179 - (C0089.f87 ^ 8986) <= 0 ? "ۡۦۨ" : "ۤۤۢ");
            } else if (iM557 == 1751650) {
                uploadListFile(str, list, str2, str3, map, null, callBackUtil);
                if (C0056.f56 * C0004.f4 * (-5133) <= 0) {
                    C0014.f14 = 14;
                    iM557 = C0162.m635("ۣۥۢ");
                } else {
                    iM557 = (C0035.f35 | C0151.f172) ^ (-56357);
                }
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:53:0x0015. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0067 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x005d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void uploadListFile(java.lang.String r10, java.util.List<java.io.File> r11, java.lang.String r12, java.lang.String r13, java.util.Map<java.lang.String, java.lang.String> r14, java.util.Map<java.lang.String, java.lang.String> r15, com.ah7x5m9u.n61wd523.urlhttp.CallBackUtil r16) {
        /*
            com.ah7x5m9u.n61wd523.urlhttp.RequestUtil r0 = new com.ah7x5m9u.n61wd523.urlhttp.RequestUtil
            r2 = 0
            r4 = 0
            r1 = r10
            r3 = r11
            r5 = r12
            r6 = r13
            r7 = r14
            r8 = r15
            r9 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            java.lang.String r0 = "ۦۣۤ"
            int r1 = W0.C0033.m133(r0)
        L15:
            switch(r1) {
                case 1746851: goto L71;
                case 1746966: goto L59;
                case 1748764: goto L58;
                case 1753422: goto L48;
                case 1753543: goto L2b;
                case 1753664: goto L19;
                default: goto L18;
            }
        L18:
            goto L15
        L19:
            int r1 = t1.C0162.m636()
            if (r1 > 0) goto L25
            r1 = 4
            m.C0151.f172 = r1
            java.lang.String r1 = "ۨۧۡ"
            goto L26
        L25:
            r1 = r0
        L26:
            int r1 = g.C0143.m557(r1)
            goto L15
        L2b:
            int r1 = android.support.v4.internal.view.C0080.m326()
            if (r1 > 0) goto L59
            int r1 = e.C0138.f159
            if (r1 < 0) goto L3f
            android.support.v7.content.res.C0093.m369()
            java.lang.String r1 = "ۦۧۡ"
            int r1 = android.support.v4.accessibilityservice.C0073.m293(r1)
            goto L15
        L3f:
            int r1 = com.nmmedit.protect.C0133.f154
            int r3 = C.C0001.f265
            int r1 = r1 * r3
            r3 = 1340347(0x1473bb, float:1.878226E-39)
            goto L8e
        L48:
            java.io.PrintStream r1 = java.lang.System.out
            r1.println(r2)
            int r1 = V.C0031.f31
            int r1 = V.C0031.f31
            java.lang.String r1 = "ۡۤ۟"
            int r1 = O0.C0023.m94(r1)
            goto L15
        L58:
            return
        L59:
            int r1 = android.support.design.card.C0056.f56
            if (r1 < 0) goto L67
            H.C0014.m59()
            java.lang.String r1 = "ۧۧۨ"
            int r1 = android.support.v4.internal.view.C0080.m325(r1)
            goto L15
        L67:
            int r1 = android.support.v4.os.C0081.f81
            int r3 = androidx.constraintlayout.helper.widget.C0107.f103
            int r1 = r1 % r3
            r3 = 1748794(0x1aaf3a, float:2.450582E-39)
            r1 = r1 ^ r3
            goto L15
        L71:
            java.lang.String r1 = "zL5L8j"
            java.lang.String r1 = D0.C0006.m25(r1)
            java.lang.Long r2 = java.lang.Long.decode(r1)
            int r1 = android.support.v7.recyclerview.extensions.C0095.f92
            if (r1 < 0) goto L86
            java.lang.String r1 = "۟ۤۨ"
            int r1 = android.support.v7.cardview.C0092.m365(r1)
            goto L15
        L86:
            int r1 = android.arch.lifecycle.livedata.C0042.f42
            int r3 = android.support.v7.widget.util.C0102.f98
            r1 = r1 | r3
            r3 = 1753436(0x1ac15c, float:2.457087E-39)
        L8e:
            int r1 = r1 + r3
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.urlhttp.UrlHttpUtil.uploadListFile(java.lang.String, java.util.List, java.lang.String, java.lang.String, java.util.Map, java.util.Map, com.ah7x5m9u.n61wd523.urlhttp.CallBackUtil):void");
    }

    public static void uploadMapFile(String str, Map<String, File> map, String str2, CallBackUtil callBackUtil) {
        String str3;
        int iM57 = C0014.m57("ۧۧۢ");
        while (iM57 != 1749669) {
            if (iM57 == 1754626) {
                uploadMapFile(str, map, str2, null, callBackUtil);
                if (C0162.f183 <= 0) {
                    C0060.f60 = 87;
                    iM57 = C0105.m412("ۢۢۥ");
                } else {
                    str3 = "ۢۢۥ";
                    iM57 = C0134.m523(str3);
                }
            } else if (iM57 == 1755344) {
                if (C0124.f145 - (C0025.f25 * (-9475)) >= 0) {
                    C0058.m233();
                    str3 = "ۡۦۤ";
                } else {
                    str3 = "ۧۧۢ";
                }
                iM57 = C0134.m523(str3);
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:64:0x0009. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:105:0x009b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x008f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void uploadMapFile(java.lang.String r8, java.util.Map<java.lang.String, java.io.File> r9, java.lang.String r10, java.util.Map<java.lang.String, java.lang.String> r11, com.ah7x5m9u.n61wd523.urlhttp.CallBackUtil r12) {
        /*
            java.lang.String r0 = "ۦۦۣ"
            int r0 = D0.C0006.m27(r0)
            r1 = 0
        L7:
            java.lang.String r2 = "ۦۧۧ"
            switch(r0) {
                case 56350: goto L8b;
                case 1749794: goto L74;
                case 1750752: goto L56;
                case 1752555: goto L3b;
                case 1752671: goto L3a;
                case 1753635: goto L1c;
                case 1753670: goto Ld;
                default: goto Lc;
            }
        Lc:
            goto L7
        Ld:
            java.io.PrintStream r0 = java.lang.System.out
            r0.println(r1)
            int r0 = S0.C0027.f27
            int r2 = O.C0022.f22
            int r0 = r0 + r2
            r2 = -1751645(0xffffffffffe545a3, float:NaN)
            r0 = r0 ^ r2
            goto L7
        L1c:
            r6 = 0
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r7 = r12
            uploadMapFile(r2, r3, r4, r5, r6, r7)
            int r0 = com.google.android.material.bottomappbar.C0123.f144
            int r2 = android.arch.core.C0038.f38
            int r2 = r2 + (-9352)
            int r0 = r0 / r2
            if (r0 == 0) goto L33
            r0 = 30
            android.support.design.C0064.f64 = r0
            goto L4f
        L33:
            java.lang.String r0 = "ۥۢۨ"
            int r0 = u1.C0164.m643(r0)
            goto L7
        L3a:
            return
        L3b:
            int r0 = O.C0022.m88()
            if (r0 < 0) goto L8b
            int r0 = Q0.C0025.f25
            int r3 = android.support.coreutils.C0050.f50
            int r3 = r3 * 7424
            int r0 = r0 * r3
            if (r0 < 0) goto L4f
            int r0 = u1.C0164.m643(r2)
            goto L7
        L4f:
            java.lang.String r0 = "ۣۦۣ"
            int r0 = O0.C0023.m94(r0)
            goto L7
        L56:
            java.lang.String r0 = "QlExNwfA9EE4JvLo9"
            java.lang.String r0 = android.support.design.snackbar.C0062.m251(r0)
            java.lang.Float r1 = java.lang.Float.valueOf(r0)
            int r0 = android.support.design.resources.C0061.f61
            int r3 = a0.C0036.f36
            int r3 = r3 / (-6856)
            r0 = r0 ^ r3
            if (r0 < 0) goto L95
            r0 = 83
            com.google.android.material.bottomappbar.C0123.f144 = r0
            java.lang.String r0 = "ۢۦۦ"
            int r0 = E.C0009.m38(r0)
            goto L7
        L74:
            int r0 = com.google.android.material.sidesheet.C0128.f149
            if (r0 < 0) goto L82
            S.C0026.m104()
            java.lang.String r0 = "ۥۥۦ"
            int r0 = android.view.C0104.m407(r0)
            goto L7
        L82:
            int r0 = i1.C0146.f167
            int r2 = android.arch.core.C0037.f37
            int r0 = r0 % r2
            r2 = 1754413(0x1ac52d, float:2.458456E-39)
            goto La3
        L8b:
            int r0 = android.support.v4.text.util.C0085.f83
            if (r0 < 0) goto L9b
            r0 = 63
            f1.C0142.f163 = r0
            java.lang.String r2 = "ۣۡۧ"
        L95:
            int r0 = q0.C0156.m609(r2)
            goto L7
        L9b:
            int r0 = e0.C0140.f161
            int r2 = D0.C0005.f5
            r0 = r0 ^ r2
            r2 = 1752971(0x1abf8b, float:2.456436E-39)
        La3:
            int r0 = r0 + r2
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.urlhttp.UrlHttpUtil.uploadMapFile(java.lang.String, java.util.Map, java.lang.String, java.util.Map, com.ah7x5m9u.n61wd523.urlhttp.CallBackUtil):void");
    }

    public static void uploadMapFile(String str, Map<String, File> map, String str2, Map<String, String> map2, Map<String, String> map3, CallBackUtil callBackUtil) {
        new RequestUtil(str, null, null, map, null, str2, map2, map3, callBackUtil);
        int iM97 = C0024.m97("۟۠ۧ");
        while (iM97 != 1746726) {
            if (iM97 == 1754663) {
                iM97 = C0013.m54() >= 0 ? C0022.m89("ۦۨۨ") : (C0001.f265 | C0123.f144) + 1745861;
            }
        }
    }
}
