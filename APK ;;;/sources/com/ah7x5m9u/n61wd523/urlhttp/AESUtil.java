package com.ah7x5m9u.n61wd523.urlhttp;

import C.C0001;
import C0.C0004;
import D0.C0005;
import D0.C0006;
import D0.C0007;
import E.C0008;
import G0.C0011;
import H0.C0015;
import H0.C0016;
import M0.C0018;
import M0.C0020;
import N.C0021;
import O0.C0023;
import P0.C0024;
import Q0.C0025;
import S.C0026;
import S0.C0027;
import T0.C0028;
import U0.C0029;
import W0.C0033;
import X.C0034;
import Z0.C0035;
import a0.C0036;
import android.arch.core.C0037;
import android.arch.core.C0038;
import android.arch.lifecycle.livedata.C0040;
import android.arch.lifecycle.livedata.C0041;
import android.arch.lifecycle.livedata.C0042;
import android.arch.lifecycle.livedata.core.C0039;
import android.support.annotation.C0046;
import android.support.annotation.C0047;
import android.support.asynclayoutinflater.C0048;
import android.support.compat.C0049;
import android.support.coreutils.C0050;
import android.support.design.C0063;
import android.support.design.C0064;
import android.support.design.R;
import android.support.design.card.C0056;
import android.support.design.card.C0057;
import android.support.design.chip.C0058;
import android.support.design.resources.C0061;
import android.support.design.snackbar.C0062;
import android.support.documentfile.C0065;
import android.support.documentfile.C0066;
import android.support.loader.C0068;
import android.support.localbroadcastmanager.C0069;
import android.support.v13.view.C0072;
import android.support.v4.content.C0074;
import android.support.v4.content.C0075;
import android.support.v4.content.C0076;
import android.support.v4.hardware.display.C0078;
import android.support.v4.internal.view.C0079;
import android.support.v4.internal.view.C0080;
import android.support.v4.os.C0081;
import android.support.v4.text.util.C0085;
import android.support.v4.util.C0086;
import android.support.v4.util.C0087;
import android.support.v4.view.C0089;
import android.support.v4.view.accessibility.C0088;
import android.support.v7.app.C0090;
import android.support.v7.cardview.C0092;
import android.support.v7.recyclerview.extensions.C0095;
import android.support.v7.view.C0099;
import android.support.v7.view.menu.C0098;
import android.support.v7.widget.util.C0101;
import androidx.appcompat.app.C0105;
import androidx.constraintlayout.helper.widget.C0107;
import androidx.coordinatorlayout.widget.C0108;
import androidx.core.graphics.drawable.C0110;
import androidx.core.widget.C0111;
import androidx.emoji2.text.C0112;
import androidx.navigation.fragment.C0113;
import c.C0115;
import c.C0116;
import c0.C0117;
import com.google.android.material.appbar.C0121;
import com.google.android.material.bottomappbar.C0123;
import com.google.android.material.button.C0124;
import com.google.android.material.datepicker.C0125;
import com.google.android.material.datepicker.C0126;
import com.google.android.material.search.C0127;
import com.google.android.material.sidesheet.C0129;
import com.google.android.material.timepicker.C0131;
import com.nmmedit.protect.C0133;
import com.oxjy8xm2.project.C0134;
import e.C0137;
import e.C0138;
import e.C0139;
import e0.C0140;
import f.C0141;
import f1.C0142;
import i0.C0145;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import k1.C0148;
import l1.C0150;
import m.C0151;
import n0.C0153;
import o.C0154;
import p1.C0155;
import r1.C0158;
import s0.C0159;
import s1.C0160;
import t1.C0163;
import x1.C0168;

/* JADX INFO: loaded from: classes.dex */
public class AESUtil {

    /* JADX INFO: renamed from: short, reason: not valid java name */
    private static final short[] f123short = {2586, 2587, 2569, 2658, 2679, 2361, 2360, 2350, 2328, 2329, 2328, 1151, 1150, 1128, 1118, 1119, 1118, 1044, 1150, 1144, 1145, 1044, 1131, 1136, 1144, 1128, 1038, 1131, 1114, 1119, 1119, 1106, 1109, 1116, 1681, 1685, 1667, 1791, 1683, 1682, 1683, 1791, 1664, 1691, 1683, 1667, 1765, 1664, 1713, 1716, 1716, 1721, 1726, 1719, 1263, 1259, 1277, 3317, 3316, 3302, 3213, 3224, 2456, 2457, 2443, 2528, 2549, 2768, 2769, 2759, 2801, 2800, 2801, 1638, 1639, 1649, 1607, 1606, 1607, 1549, 1639, 1633, 1632, 1549, 1650, 1641, 1633, 1649, 1559, 1650, 1603, 1606, 1606, 1611, 1612, 1605, 1503, 1499, 1485, 1457, 1501, 1500, 1501, 1457, 1486, 1493, 1501, 1485, 1451, 1486, 1535, 1530, 1530, 1527, 1520, 1529, 2375, 2374, 2388, 2367, 2346, 2450, 2454, 2432, 1152};

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000b. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public AESUtil() {
        /*
            r4 = this;
            r4.<init>()
            java.lang.String r4 = "ۤۦۤ"
            int r0 = O.C0022.m89(r4)
            r1 = 0
        Lb:
            switch(r0) {
                case 1747651: goto L8e;
                case 1748889: goto L73;
                case 1751555: goto L5a;
                case 1751714: goto L45;
                case 1753476: goto L2d;
                case 1755407: goto Lf;
                default: goto Le;
            }
        Le:
            goto Lb
        Lf:
            java.lang.String r0 = "WEYDnrHSw2IfxzqPvDE7"
            java.lang.String r0 = com.xiaomi.vlive.ui.mine.C0135.m527(r0)
            long r1 = java.lang.Long.parseLong(r0)
            int r0 = android.arch.lifecycle.livedata.C0040.f40
            int r3 = android.support.design.drawable.C0059.f59
            int r3 = r3 * 1383
            int r0 = r0 - r3
            java.lang.String r3 = "ۦۡ۟"
            if (r0 > 0) goto L69
            r0 = 40
            androidx.appcompat.widget.C0106.f102 = r0
            int r0 = g.C0143.m557(r3)
            goto Lb
        L2d:
            java.io.PrintStream r0 = java.lang.System.out
            r0.println(r1)
            int r0 = D0.C0007.m30()
            if (r0 < 0) goto L42
            android.support.design.bottomappbar.C0053.m213()
            java.lang.String r0 = "ۡۨ۠"
            int r0 = com.ah7x5m9u.n61wd523.urlhttp.C0119.m461(r0)
            goto Lb
        L42:
            java.lang.String r0 = "۠۟ۢ"
            goto L7e
        L45:
            int r0 = android.support.v7.recyclerview.extensions.C0095.m376()
            if (r0 > 0) goto L73
            int r0 = e.C0137.f158
            if (r0 < 0) goto L57
            J0.C0017.m70()
            int r0 = W0.C0033.m133(r4)
            goto Lb
        L57:
            java.lang.String r3 = "ۨۡۨ"
            goto L69
        L5a:
            int r0 = android.support.v4.text.util.C0084.f82
            int r3 = android.support.v7.widget.util.C0102.f98
            r3 = r3 ^ (-3968(0xfffffffffffff080, float:NaN))
            int r0 = r0 % r3
            if (r0 < 0) goto L6e
            r0 = 33
            r1.C0158.f179 = r0
            java.lang.String r3 = "ۢۦۡ"
        L69:
            int r0 = androidx.core.graphics.drawable.C0109.m427(r3)
            goto Lb
        L6e:
            int r0 = l.C0149.m582(r4)
            goto Lb
        L73:
            int r0 = com.bytedance.shadowhook.C0120.f141
            int r3 = S0.C0027.f27
            r3 = r3 ^ (-5702(0xffffffffffffe9ba, float:NaN))
            int r0 = r0 - r3
            if (r0 < 0) goto L83
            java.lang.String r0 = "ۤۧۧ"
        L7e:
            int r0 = f.C0141.m551(r0)
            goto Lb
        L83:
            int r0 = android.support.loader.C0068.f68
            int r3 = u1.C0165.f186
            int r0 = r0 % r3
            r3 = 1747466(0x1aaa0a, float:2.448721E-39)
            int r0 = r0 + r3
            goto Lb
        L8e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.urlhttp.AESUtil.<init>():void");
    }

    public static String decodeECB(String str, String str2) {
        String str3;
        int i;
        int i2;
        int i3;
        int i4;
        int iM624 = C0159.m624("ۣۨۨ");
        Cipher cipher = null;
        String str4 = null;
        String strM386 = null;
        SecretKeySpec secretKeySpec = null;
        while (true) {
            String str5 = "ۦ۟ۦ";
            switch (iM624) {
                case 56474:
                    str5 = C0027.f27 >= 0 ? "ۣ۟ۥ" : "ۣۨۨ";
                    iM624 = C0011.m44(str5);
                    break;
                case 1748826:
                    str4 = new String(cipher.doFinal(parseHexStr2Byte(str)), strM386);
                    if (C0006.f6 < 0) {
                        iM624 = C0011.m44(str5);
                    } else {
                        C0153.f174 = 46;
                        iM624 = C0168.m657("ۥ۟");
                    }
                    break;
                case 1750533:
                    secretKeySpec = new SecretKeySpec(str2.getBytes(strM386), C0153.m598(f123short, 5, C0066.f66 ^ (-145), 2429));
                    if (C0078.f78 * (C0111.f107 + 1669) > 0) {
                        str3 = "ۣۦۢ";
                        iM624 = C0020.m81(str3);
                    } else {
                        C0151.m592();
                        iM624 = C0018.m73("ۦ۟ۦ");
                    }
                    break;
                case 1750751:
                    cipher = Cipher.getInstance(C0050.m200(f123short, 11, C0123.f144 ^ R.styleable.AppCompatTheme_windowMinWidthMinor, 1083));
                    if ((C0159.f180 ^ (C0101.f97 / (-2525))) < 0) {
                        i = C0061.f61 - C0133.f154;
                        i2 = 1753298;
                        iM624 = i + i2;
                    } else {
                        C0026.m104();
                        iM624 = C0076.m307("ۣۨۨ");
                    }
                    break;
                case 1751775:
                    if (C0050.f50 / (C0047.f47 % (-6378)) < 0) {
                        i3 = C0116.f112 + C0029.f29;
                        i4 = 1749799;
                        iM624 = i3 ^ i4;
                    } else {
                        str3 = "ۥ۠ۡ";
                        iM624 = C0020.m81(str3);
                    }
                    break;
                case 1752709:
                    try {
                        cipher.init(C0134.f155 ^ (-685), secretKeySpec);
                        i3 = C0105.f101 + C0080.f80;
                        i4 = 1748266;
                        iM624 = i3 ^ i4;
                    } catch (Exception unused) {
                        return "";
                    }
                    break;
                case 1753421:
                    return str4;
                case 1755376:
                    if (C0158.f179 - (C0131.f152 * 6449) < 0) {
                        iM624 = C0011.m44(str5);
                    } else {
                        C0058.f58 = 15;
                        iM624 = C0048.m193("۠ۡۢ");
                    }
                    break;
                case 1755619:
                    strM386 = C0099.m386(f123short, 0, C0148.f169 ^ (-702), 2639);
                    if (C0112.f108 > 0) {
                        i = C0046.f46 / C0079.f79;
                        i2 = 1750534;
                        iM624 = i + i2;
                    } else {
                        C0112.f108 = 64;
                        iM624 = C0098.m382("ۨ۠ۨ");
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x000f. Please report as an issue. */
    public static byte[] decryptData(byte[] bArr, String str, String str2) throws Exception {
        int i;
        int i2;
        int i3;
        int i4;
        int iM97 = C0024.m97("ۥۢ۠");
        Cipher cipher = null;
        byte[] bArrDecode = null;
        SecretKeySpec secretKeySpec = null;
        IvParameterSpec ivParameterSpec = null;
        byte[] bArrDoFinal = null;
        while (true) {
            String str3 = "ۨۦۣ";
            switch (iM97) {
                case 1746693:
                    i = C0074.f74 * C0107.f103;
                    i2 = -1940211;
                    iM97 = i ^ i2;
                    break;
                case 1749756:
                    cipher = Cipher.getInstance(C0089.m356(f123short, 34, C0037.f37 ^ (-784), 1744));
                    iM97 = C0069.m276(str3);
                    break;
                case 1749822:
                    ivParameterSpec = new IvParameterSpec(str2.getBytes());
                    if (C0111.f107 * C0028.f28 * (-9645) < 0) {
                        i3 = C0034.f34 + C0111.f107;
                        i4 = 1751786;
                        iM97 = i3 + i4;
                    } else {
                        C0034.m138();
                        str3 = "ۣۢۧ";
                        iM97 = C0069.m276(str3);
                    }
                    break;
                case 1750686:
                    i3 = C0121.f142 + C0105.f101;
                    i4 = 1752268;
                    iM97 = i3 + i4;
                    break;
                case 1751743:
                    cipher.init(C0099.f95 ^ (-562), secretKeySpec, ivParameterSpec);
                    i3 = C0116.f112 / C0081.f81;
                    i4 = 1753571;
                    iM97 = i3 + i4;
                    break;
                case 1752493:
                    i3 = C0064.f64 ^ C0087.f85;
                    i4 = 1749590;
                    iM97 = i3 + i4;
                    break;
                case 1752547:
                    if (C0160.f181 + (C0065.f65 - 5034) < 0) {
                        i = C0038.f38 | C0063.f63;
                        i2 = -1749757;
                        iM97 = i ^ i2;
                    } else {
                        C0005.f5 = 52;
                        iM97 = C0062.m249("ۥۥۨ");
                    }
                    break;
                case 1752648:
                    break;
                case 1753572:
                    bArrDoFinal = cipher.doFinal(bArr);
                    iM97 = C0127.m494("ۧۨۧ");
                    break;
                case 1754662:
                    bArrDecode = Base64.getDecoder().decode(bArrDoFinal);
                    if (C0007.f7 * (C0026.f26 / 335) != 0) {
                        C0139.f160 = 69;
                    } else {
                        str3 = "ۥۥۨ";
                    }
                    iM97 = C0125.m486(str3);
                    break;
                case 1755557:
                    secretKeySpec = new SecretKeySpec(str.getBytes(), C0111.m435(f123short, 54, C0066.f66 ^ (-150), 1198));
                    if (C0141.m549() > 0) {
                        i = C0131.f152 % C0068.f68;
                        i2 = 1749719;
                        iM97 = i ^ i2;
                    } else {
                        iM97 = C0117.m459("ۢۥ۟");
                    }
                    break;
            }
            return bArrDecode;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0013. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0066 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x005e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String desEncry(java.lang.String r13, java.lang.String r14) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 410
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.urlhttp.AESUtil.desEncry(java.lang.String, java.lang.String):java.lang.String");
    }

    public static String encodeECB(String str, String str2) {
        int i;
        int i2;
        String str3;
        int iM227 = C0056.m227("ۤۡۤ");
        String byte2HexStr = null;
        Cipher cipher = null;
        SecretKeySpec secretKeySpec = null;
        String strM535 = null;
        while (true) {
            String str4 = "ۢۥ۟";
            switch (iM227) {
                case 1747717:
                    cipher = Cipher.getInstance(C0127.m496(f123short, 73, C0126.f147 ^ (-756), 1570));
                    if (C0168.f189 > 0) {
                        i = C0036.f36 / C0124.f145;
                        i2 = 1753449;
                        iM227 = i + i2;
                    } else {
                        iM227 = C0004.m18("ۥۡۨ");
                    }
                    break;
                case 1749636:
                    if (C0042.f42 >= 0) {
                        C0116.m456();
                        str4 = "ۦۥۧ";
                    } else {
                        str4 = "ۤۡۤ";
                    }
                    iM227 = C0039.m158(str4);
                    break;
                case 1749756:
                    return byte2HexStr;
                case 1751559:
                    strM535 = C0137.m535(f123short, 62, C0040.f40 ^ (-525), 2509);
                    if (C0050.f50 < 0) {
                        str3 = "ۥ۠ۢ";
                        iM227 = C0123.m478(str3);
                    } else {
                        C0021.f21 = 38;
                        iM227 = C0023.m94("ۢۥ۟");
                    }
                    break;
                case 1752487:
                    secretKeySpec = new SecretKeySpec(str2.getBytes(strM535), C0047.m189(f123short, 67, C0041.f41 ^ 369, 2708));
                    if (C0131.f152 > 0) {
                        str3 = "۠ۡۦ";
                        iM227 = C0123.m478(str3);
                    } else {
                        C0125.m485();
                        iM227 = C0145.m568("ۤۡۤ");
                    }
                    break;
                case 1752524:
                    iM227 = C0039.m158(str4);
                    break;
                case 1753448:
                    cipher.init(1, secretKeySpec);
                    int i3 = C0140.f161;
                    int i4 = C0018.f18;
                    iM227 = C0090.m360("ۧ۟ۢ");
                    break;
                case 1754378:
                    try {
                        byte2HexStr = parseByte2HexStr(cipher.doFinal(str.getBytes(strM535)));
                        if ((C0026.f26 ^ (C0042.f42 / 5502)) > 0) {
                            iM227 = (C0008.f8 + C0088.f86) ^ (-1749088);
                        } else {
                            C0095.m376();
                            str3 = "۠ۡۦ";
                            iM227 = C0123.m478(str3);
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        return "";
                    }
                    break;
                case 1754413:
                    if (C0007.f7 - (C0029.f29 % (-1635)) < 0) {
                        i = C0159.f180 + C0020.f20;
                        i2 = 1752767;
                        iM227 = i + i2;
                    } else {
                        C0116.f112 = 40;
                        iM227 = C0119.m461("ۨۨ۟");
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0013. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0111 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String encry(java.lang.String r13, java.lang.String r14) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 410
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.urlhttp.AESUtil.encry(java.lang.String, java.lang.String):java.lang.String");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x000f. Please report as an issue. */
    public static byte[] encryptData(String str, String str2, String str3) throws Exception {
        int i;
        int i2;
        int i3;
        int i4;
        String str4;
        IvParameterSpec ivParameterSpec;
        int iM307 = C0076.m307("ۣۨۨ");
        byte[] bArrDoFinal = null;
        byte[] bArrEncode = null;
        Cipher cipher = null;
        byte[] bArr = null;
        SecretKeySpec secretKeySpec = null;
        IvParameterSpec ivParameterSpec2 = null;
        byte[] bytes = null;
        while (true) {
            String str5 = "۟ۥۡ";
            switch (iM307) {
                case 56388:
                    break;
                case 56445:
                    iM307 = C0057.m228() <= 0 ? C0063.m254("ۧۡۢ") : (C0085.f83 ^ C0110.f106) ^ 1750540;
                    break;
                case 1746693:
                    bArr = new byte[bArrEncode.length];
                    iM307 = C0004.m18((C0163.f184 | (C0092.f90 | (-3046))) >= 0 ? "۟۟ۥ" : "ۥۤ۠");
                    break;
                case 1746875:
                    bytes = str.getBytes(C0049.m196(f123short, R.styleable.AppCompatTheme_windowFixedWidthMajor, C0139.f160 ^ 517, 2322));
                    if (C0121.m469() > 0) {
                        iM307 = C0016.m67("ۥۦ۟");
                    } else {
                        C0092.m367();
                        iM307 = C0001.m4("ۢۡۧ");
                    }
                    break;
                case 1747650:
                    bArrDoFinal = cipher.doFinal(bArr);
                    i = C0092.f90 - C0113.f109;
                    i2 = 56950;
                    iM307 = i ^ i2;
                    break;
                case 1747865:
                    if (C0089.m354() < 0) {
                        i3 = C0025.f25 % C0035.f35;
                        i4 = 56727;
                        iM307 = i3 + i4;
                    } else {
                        str5 = "ۣ۟ۧ";
                        iM307 = C0115.m449(str5);
                    }
                    break;
                case 1749640:
                    i = C0121.f142 / C0015.f15;
                    i2 = -1749826;
                    iM307 = i ^ i2;
                    break;
                case 1749825:
                    cipher = Cipher.getInstance(C0138.m539(f123short, 96, C0101.f97 ^ 72, 1438));
                    if (C0086.f84 % (C0085.f83 + 9507) > 0) {
                        iM307 = C0115.m449(str5);
                    } else {
                        IvParameterSpec ivParameterSpec3 = ivParameterSpec2;
                        str4 = "ۨۢۨ";
                        ivParameterSpec = ivParameterSpec3;
                        int iM422 = C0108.m422(str4);
                        ivParameterSpec2 = ivParameterSpec;
                        iM307 = iM422;
                    }
                    break;
                case 1750719:
                    secretKeySpec = new SecretKeySpec(str2.getBytes(), C0155.m607(f123short, 121, C0072.f72 ^ 271, 2515));
                    if ((C0154.f175 ^ (C0145.f166 % (-8421))) > 0) {
                        IvParameterSpec ivParameterSpec32 = ivParameterSpec2;
                        str4 = "ۨۢۨ";
                        ivParameterSpec = ivParameterSpec32;
                        int iM4222 = C0108.m422(str4);
                        ivParameterSpec2 = ivParameterSpec;
                        iM307 = iM4222;
                    } else {
                        C0075.m303();
                    }
                    break;
                case 1750819:
                    iM307 = C0024.f24 <= 0 ? C0062.m249("۠ۦ۟") : C0050.m201("ۢۧۦ");
                    break;
                case 1752609:
                    System.arraycopy(bArrEncode, 0, bArr, 0, bArrEncode.length);
                    i3 = C0033.f33 - C0150.f171;
                    i4 = 1751458;
                    iM307 = i3 + i4;
                    break;
                case 1752670:
                    bArrEncode = Base64.getEncoder().encode(bytes);
                    i = C0066.f66 * C0142.f163;
                    i2 = 1727555;
                    iM307 = i ^ i2;
                    break;
                case 1755438:
                    ivParameterSpec = new IvParameterSpec(str3.getBytes());
                    if (C0056.f56 * C0034.f34 * (-4580) < 0) {
                        str4 = "ۨۥۨ";
                        int iM42222 = C0108.m422(str4);
                        ivParameterSpec2 = ivParameterSpec;
                        iM307 = iM42222;
                    } else {
                        ivParameterSpec2 = ivParameterSpec;
                        iM307 = C0016.m67("ۥۦ۟");
                    }
                    break;
                case 1755531:
                    cipher.init(1, secretKeySpec, ivParameterSpec2);
                    str5 = "۠۟ۡ";
                    iM307 = C0018.f18 % (C0101.f97 % (-3920)) > 0 ? C0090.m360(str5) : C0129.m504("۠۟ۡ");
                    break;
            }
            return bArrDoFinal;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0017. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String parseByte2HexStr(byte[] r14) {
        /*
            Method dump skipped, instruction units count: 490
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.urlhttp.AESUtil.parseByte2HexStr(byte[]):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0119 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0124 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00da A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] parseHexStr2Byte(java.lang.String r19) {
        /*
            Method dump skipped, instruction units count: 522
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.urlhttp.AESUtil.parseHexStr2Byte(java.lang.String):byte[]");
    }
}
