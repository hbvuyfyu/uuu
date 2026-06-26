package com.ah7x5m9u.n61wd523.urlhttp;

import G0.C0011;
import G0.C0013;
import H0.C0015;
import M0.C0019;
import O.C0022;
import O0.C0023;
import S.C0026;
import T0.C0028;
import U0.C0030;
import android.support.design.C0063;
import android.support.design.bottomappbar.C0052;
import android.support.v13.view.C0072;
import android.support.v4.util.C0086;
import android.support.v4.view.C0089;
import android.view.C0104;
import androidx.profileinstaller.C0114;
import c.C0115;
import com.google.android.material.appbar.C0121;
import com.google.android.material.bottomappbar.C0123;
import com.google.android.material.datepicker.C0125;
import com.nmmedit.protect.C0133;
import com.xiaomi.vlive.C0136;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.zip.ZipFile;
import l.C0149;
import o.C0154;
import t0.C0161;

/* JADX INFO: loaded from: classes.dex */
public class ZipUtils {
    public static final String TAG;

    /* JADX INFO: renamed from: short, reason: not valid java name */
    private static final short[] f139short;

    static {
        int iM60 = C0015.m60("ۤۧۢ");
        while (true) {
            switch (iM60) {
                case 56354:
                    if (C0133.f154 - (C0011.f11 | (-6530)) > 0) {
                        iM60 = C0136.m530("ۤۧۢ");
                    } else {
                        C0089.m354();
                        iM60 = C0019.m78("۠۠ۡ");
                    }
                    break;
                case 1750694:
                    TAG = C0136.m531(f139short, 0, C0086.f84 ^ 617, 1832);
                    iM60 = (C0063.f63 % C0161.f182) + 1751636;
                    break;
                case 1751743:
                    f139short = new short[]{1906, 1889, 1912, 301, 318, 295, 2183, 2230, 2209, 2213, 2224, 2209, 2276, 2224, 2220, 2209, 2276, 2210, 2221, 2216, 2209, 2302, 989, 974, 983, 604, 621, 634, 638, 619, 634, 575, 619, 631, 634, 575, 633, 630, 627, 634, 549};
                    if (C0013.f13 + (C0028.f28 - 5556) < 0) {
                        iM60 = (C0123.f144 ^ C0072.f72) ^ 1750986;
                    } else {
                        C0026.m104();
                        iM60 = C0022.m89("ۤۧۢ");
                    }
                    break;
                case 1751777:
                    return;
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ZipUtils() {
        /*
            r3 = this;
            r3.<init>()
            java.lang.String r3 = "ۡ۠ۥ"
            int r0 = android.support.documentfile.C0066.m265(r3)
            r1 = 0
        La:
            switch(r0) {
                case 1748646: goto L4b;
                case 1748672: goto L4a;
                case 1749579: goto L40;
                case 1752486: goto L1a;
                case 1753578: goto Le;
                case 1755369: goto L6c;
                default: goto Ld;
            }
        Ld:
            goto La
        Le:
            java.io.PrintStream r0 = java.lang.System.out
            r0.println(r1)
            java.lang.String r0 = "ۡۡ۠"
            int r0 = T0.C0028.m114(r0)
            goto La
        L1a:
            java.lang.String r0 = "KNnc"
            java.lang.String r0 = android.support.v4.text.util.C0085.m335(r0)
            java.lang.Float r1 = java.lang.Float.decode(r0)
            int r0 = android.support.v7.cardview.C0091.f89
            int r2 = com.google.android.material.search.C0127.f148
            int r2 = r2 * (-6318)
            int r0 = r0 / r2
            if (r0 == 0) goto L37
            l1.C0150.m588()
            java.lang.String r0 = "ۢ۟ۨ"
            int r0 = J0.C0017.m68(r0)
            goto La
        L37:
            int r0 = O0.C0023.f23
            int r2 = android.support.design.button.C0054.f54
            r0 = r0 ^ r2
            r2 = 1753325(0x1ac0ed, float:2.456932E-39)
            goto L84
        L40:
            int r0 = com.google.android.material.datepicker.C0125.f146
            int r2 = M0.C0020.f20
            int r0 = r0 % r2
            r2 = -1748652(0xffffffffffe55154, float:NaN)
            r0 = r0 ^ r2
            goto La
        L4a:
            return
        L4b:
            int r0 = androidx.core.widget.C0111.m433()
            if (r0 < 0) goto L6c
            int r0 = M0.C0020.f20
            int r2 = t1.C0162.f183
            r2 = r2 ^ (-144(0xffffffffffffff70, float:NaN))
            int r0 = r0 % r2
            if (r0 < 0) goto L63
            r0 = 20
            android.support.design.C0064.f64 = r0
            int r0 = H0.C0015.m60(r3)
            goto La
        L63:
            int r0 = android.support.v4.accessibilityservice.C0073.f73
            int r2 = androidx.appcompat.app.C0105.f101
            int r0 = r0 % r2
            r2 = 1753026(0x1abfc2, float:2.456513E-39)
            goto L84
        L6c:
            int r0 = android.support.v7.widget.util.C0101.f97
            int r2 = android.support.design.button.C0054.f54
            r2 = r2 | (-7166(0xffffffffffffe402, float:NaN))
            r0 = r0 | r2
            if (r0 < 0) goto L7c
            java.lang.String r0 = "ۤ۟ۦ"
            int r0 = com.bytedance.shadowhook.C0120.m465(r0)
            goto La
        L7c:
            int r0 = w1.C0166.f187
            int r2 = u1.C0164.f185
            r0 = r0 ^ r2
            r2 = 1748371(0x1aad93, float:2.44999E-39)
        L84:
            int r0 = r0 + r2
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.urlhttp.ZipUtils.<init>():void");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0010. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:104:0x016e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x018e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0174 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0183 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List<java.io.File> GetFileList(java.lang.String r10, boolean r11, boolean r12) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 496
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.urlhttp.ZipUtils.GetFileList(java.lang.String, boolean, boolean):java.util.List");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0026. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03c0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03b3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void UnZipFolder(java.io.InputStream r29, java.lang.String r30) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 1384
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.urlhttp.ZipUtils.UnZipFolder(java.io.InputStream, java.lang.String):void");
    }

    public static void UnZipFolder(String str, String str2) throws Exception {
        int iM602 = C0154.m602("ۡۥۧ");
        while (iM602 != 1748764) {
            if (iM602 == 1748803) {
                UnZipFolder(new FileInputStream(str), str2);
                if (C0121.m469() <= 0) {
                    C0114.f110 = 55;
                }
                iM602 = C0030.m122("ۡۤ۟");
            } else if (iM602 == 1753603) {
                iM602 = (C0149.f170 / C0136.f157) ^ 1748803;
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0024. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:115:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void UnZipFolder(java.lang.String r23, java.lang.String r24, java.lang.String r25) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 1164
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.urlhttp.ZipUtils.UnZipFolder(java.lang.String, java.lang.String, java.lang.String):void");
    }

    public static InputStream UpZip(String str, String str2) throws Exception {
        ZipFile zipFile;
        String str3;
        int iM211 = C0052.m211("ۤۥۢ");
        ZipFile zipFile2 = null;
        while (true) {
            if (iM211 != 1750810) {
                if (iM211 == 1751681) {
                    zipFile = new ZipFile(str);
                    str3 = "ۥۤۡ";
                    int iM449 = C0115.m449(str3);
                    zipFile2 = zipFile;
                    iM211 = iM449;
                } else if (iM211 == 1752610) {
                    return zipFile2.getInputStream(zipFile2.getEntry(str2));
                }
            } else if (C0023.m95() <= 0) {
                C0104.m405();
                ZipFile zipFile3 = zipFile2;
                str3 = "ۥۣ۠";
                zipFile = zipFile3;
                int iM4492 = C0115.m449(str3);
                zipFile2 = zipFile;
                iM211 = iM4492;
            } else {
                iM211 = (C0026.f26 | C0125.f146) + 1751891;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0327 A[PHI: r4 r25
  0x0327: PHI (r4v43 int) = (r4v34 int), (r4v44 int) binds: [B:98:0x0291, B:131:0x0325] A[DONT_GENERATE, DONT_INLINE]
  0x0327: PHI (r25v1 java.lang.String) = (r25v0 java.lang.String), (r25v2 java.lang.String) binds: [B:98:0x0291, B:131:0x0325] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0293  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void ZipFiles(java.lang.String r29, java.lang.String r30, java.util.zip.ZipOutputStream r31) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 1030
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.urlhttp.ZipUtils.ZipFiles(java.lang.String, java.lang.String, java.util.zip.ZipOutputStream):void");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0010. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0135 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x013d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void ZipFolder(java.lang.String r9, java.lang.String r10) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 382
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.urlhttp.ZipUtils.ZipFolder(java.lang.String, java.lang.String):void");
    }
}
