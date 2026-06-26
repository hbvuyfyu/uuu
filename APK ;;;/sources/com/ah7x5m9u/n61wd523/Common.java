package com.ah7x5m9u.n61wd523;

import B.C0000;
import C.C0001;
import C.C0002;
import G0.C0011;
import M0.C0018;
import O0.C0023;
import S0.C0027;
import W0.C0033;
import android.arch.lifecycle.livedata.C0042;
import android.arch.lifecycle.livedata.core.C0039;
import android.arch.lifecycle.viewmodel.C0045;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.support.annotation.C0046;
import android.support.customview.C0051;
import android.support.design.C0064;
import android.support.design.card.C0056;
import android.support.design.snackbar.C0062;
import android.support.localbroadcastmanager.C0069;
import android.support.v4.accessibilityservice.C0073;
import android.support.v4.content.C0076;
import android.support.v4.graphics.drawable.C0077;
import android.support.v4.hardware.display.C0078;
import android.support.v4.internal.view.C0080;
import android.support.v4.text.util.C0085;
import android.support.v4.util.C0086;
import android.support.v4.util.C0087;
import android.support.v7.app.C0090;
import android.support.v7.content.res.C0093;
import android.support.v7.recyclerview.C0096;
import android.support.v7.view.C0099;
import android.support.v7.widget.util.C0101;
import android.support.v7.widget.util.C0102;
import android.text.style.ClickableSpan;
import android.util.TypedValue;
import android.view.C0103;
import android.view.View;
import androidx.appcompat.widget.C0106;
import androidx.constraintlayout.helper.widget.C0107;
import androidx.core.graphics.drawable.C0109;
import androidx.core.graphics.drawable.C0110;
import androidx.core.widget.C0111;
import c.C0116;
import com.ah7x5m9u.n61wd523.urlhttp.C0119;
import com.bytedance.shadowhook.C0120;
import com.google.android.material.appbar.C0121;
import com.google.android.material.button.C0124;
import com.google.android.material.search.C0127;
import com.xiaomi.vlive.ui.mine.C0135;
import e.C0138;
import e.C0139;
import f.C0141;
import h1.C0144;
import k1.C0148;
import m.C0151;
import s1.C0160;
import u1.C0165;
import x1.C0169;

/* JADX INFO: loaded from: classes.dex */
public class Common {

    /* JADX INFO: renamed from: short, reason: not valid java name */
    private static final short[] f121short = {1947, 3184, 2727, 2745, 1126, 2289, 696, 2567, 1239, 1240, 1234, 1220, 1241, 1247, 1234, 1230, 1176, 1237, 1241, 1220, 1235, 1176, 1237, 1241, 1240, 1218, 1235, 1240, 1218, 1176, 1264, 1247, 1242, 1235, 1254, 1220, 1241, 1216, 1247, 1234, 1235, 1220, 3180, 3171, 3177, 3199, 3170, 3172, 3177, 3107, 3198, 3192, 3197, 3197, 3170, 3199, 3193, 3107, 3195, 3129, 3107, 3182, 3170, 3171, 3193, 3176, 3171, 3193, 3107, 3147, 3172, 3169, 3176, 3165, 3199, 3170, 3195, 3172, 3177, 3176, 3199, 1187, 1187, 1187, 1187, 1187, 1187, 1187, 1187, 1187, 1187, 1187, 1187, 1187, 1184, 1377, 1405, 1405, 1401, 1331, 1318, 1318, 1406, 1406, 1406, 1319, 1388, 1393, 1384, 1380, 1401, 1381, 1388, 1319, 1386, 1382, 1380, 827, 820, 830, 808, 821, 819, 830, 884, 819, 820, 814, 831, 820, 814, 884, 827, 825, 814, 819, 821, 820, 884, 780, 787, 799, 781, 1934, 2044, 2832, 2844, 2846, 2909, 2832, 2834, 2846, 2838, 2817, 2834, 2909, 2832, 2844, 2846, 2936, 2935, 2941, 2923, 2934, 2928, 2941, 2871, 2928, 2935, 2925, 2940, 2935, 2925, 2871, 2936, 2938, 2925, 2928, 2934, 2935, 2871, 2895, 2896, 2908, 2894, 1075, 1087, 1085, 1150, 1073, 1086, 1076, 1058, 1087, 1081, 1076, 1150, 1075, 1080, 1058, 1087, 1085, 1077, 1608, 1604, 1606, 1541, 1610, 1605, 1615, 1625, 1604, 1602, 1615, 1541, 1609, 1625, 1604, 1628, 1624, 1614, 1625, 681, 677, 679, 740, 703, 681, 740, 680, 696, 677, 701, 697, 687, 696, 2629, 2633, 2635, 2568, 2633, 2646, 2627, 2644, 2631, 2568, 2635, 2639, 2632, 2639, 2568, 2631, 2632, 2626, 2644, 2633, 2639, 2626, 2937, 2933, 2935, 2868, 2926, 2943, 2932, 2937, 2943, 2932, 2926, 2868, 2935, 2926, 2926, 3271, 3272, 3266, 3284, 3273, 3279, 3266, 3208, 3279, 3272, 3282, 3267, 3272, 3282, 3208, 3271, 3269, 3282, 3279, 3273, 3272, 3208, 3312, 3311, 3299, 3313};

    private static class MyURLSpan extends ClickableSpan {

        /* JADX INFO: renamed from: short, reason: not valid java name */
        private static final short[] f122short = {1473, 1486, 1476, 1490, 1487, 1481, 1476, 1422, 1481, 1486, 1492, 1477, 1486, 1492, 1422, 1473, 1475, 1492, 1481, 1487, 1486, 1422, 1526, 1513, 1509, 1527};
        private Context mContext;
        private String mUrl;

        /* JADX WARN: Failed to find 'out' block for switch in B:4:0x000d. Please report as an issue. */
        MyURLSpan(String str, Context context) {
            String str2;
            int iM110 = C0027.m110("ۢۡۡ");
            long j2 = 0;
            while (true) {
                switch (iM110) {
                    case 1747713:
                        if (C0080.m326() > 0) {
                            iM110 = (C0165.f186 % C0093.f91) + 1750882;
                        } else if ((C0107.f103 | (C0110.f106 - 3993)) >= 0) {
                            C0001.m7();
                            iM110 = C0116.m453("۠ۡۢ");
                        } else {
                            iM110 = C0090.m360("ۡ۟ۡ");
                        }
                        break;
                    case 1748611:
                        j2 = Long.parseLong(C0069.m278("JPl0WKaPZK3OILUsIHJexJbqS03"));
                        iM110 = C0121.m471("ۥۧۧ");
                        break;
                    case 1749634:
                        this.mContext = context;
                        if ((C0124.f145 | (C0011.f11 * (-9080))) < 0) {
                            str2 = "ۢۢ۠";
                            iM110 = C0103.m402(str2);
                        } else {
                            C0087.f85 = 77;
                            iM110 = C0073.m293("ۣۧۨ");
                        }
                        break;
                    case 1749664:
                        this.mUrl = str;
                        if (C0109.f105 > 0) {
                            iM110 = C0151.m590("۠ۡۢ");
                        } else {
                            str2 = "ۢۢ۠";
                            iM110 = C0103.m402(str2);
                        }
                        break;
                    case 1750788:
                        iM110 = (C0018.f18 - C0062.f62) ^ (-1749608);
                        break;
                    case 1751525:
                        break;
                    case 1752709:
                        System.out.println(j2);
                        if (C0000.m2() < 0) {
                            str2 = "ۤ۠ۡ";
                            iM110 = C0103.m402(str2);
                        } else {
                            iM110 = C0120.m465("ۢۡۡ");
                        }
                        break;
                    case 1755617:
                        iM110 = (C0165.f186 % C0093.f91) + 1750882;
                        break;
                }
                return;
            }
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0008. Please report as an issue. */
        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            String str;
            int i;
            int i2;
            int iM380 = C0096.m380("ۣ۟ۤ");
            Intent intent = null;
            Uri uri = null;
            while (true) {
                switch (iM380) {
                    case 1746816:
                        uri = Uri.parse(this.mUrl);
                        if (C0023.m95() > 0) {
                            str = "ۣۤۧ";
                            iM380 = C0078.m315(str);
                        } else {
                            C0002.f2 = 38;
                            iM380 = C0141.m551("ۣۢ۟");
                        }
                        break;
                    case 1750624:
                        this.mContext.startActivity(intent);
                        str = "ۨ۟ۢ";
                        iM380 = C0078.m315(str);
                        break;
                    case 1750694:
                        intent = new Intent(C0101.m396(f122short, 0, C0127.f148 ^ (-697), 1440), uri);
                        if (C0046.f46 + (C0051.f51 - 3944) < 0) {
                            i = C0144.f165 - C0160.f181;
                            i2 = 1750501;
                            iM380 = i + i2;
                        } else {
                            C0073.m296();
                            str = "ۨ۟ۢ";
                            iM380 = C0078.m315(str);
                        }
                        break;
                    case 1752709:
                        if (C0119.f140 - (C0138.f159 | (-2695)) > 0) {
                            i = C0169.f190 - C0103.f99;
                            i2 = 1746367;
                            iM380 = i + i2;
                        } else {
                            C0039.m157();
                            iM380 = C0064.m258("ۦۣ۟");
                        }
                        break;
                    case 1755339:
                        break;
                }
                return;
            }
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0009. Please report as an issue. */
        /* JADX WARN: Removed duplicated region for block: B:42:0x0079 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:45:0x0080 A[SYNTHETIC] */
        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void updateDrawState(android.text.TextPaint r5) {
            /*
                Method dump skipped, instruction units count: 216
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.Common.MyURLSpan.updateDrawState(android.text.TextPaint):void");
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x000c. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0060 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public Common() {
        /*
            r4 = this;
            r4.<init>()
            java.lang.String r4 = "ۦۦۥ"
            int r0 = android.arch.lifecycle.livedata.C0040.m161(r4)
            r1 = 0
        La:
            java.lang.String r2 = "ۡ۠۟"
            switch(r0) {
                case 1747655: goto L5c;
                case 1747778: goto L4c;
                case 1748640: goto L2c;
                case 1752617: goto L2b;
                case 1752735: goto L1d;
                case 1753637: goto L10;
                default: goto Lf;
            }
        Lf:
            goto La
        L10:
            int r0 = V.C0031.m126()
            if (r0 < 0) goto L5c
            java.lang.String r0 = "ۣ۠ۥ"
            int r0 = l.C0149.m582(r0)
            goto La
        L1d:
            int r0 = android.support.design.C0063.f63
            int r2 = a0.C0036.f36
            int r2 = r2 + 6390
            int r0 = r0 % r2
            if (r0 > 0) goto L29
            java.lang.String r2 = "ۡۢ"
            goto L57
        L29:
            r2 = r4
            goto L57
        L2b:
            return
        L2c:
            java.io.PrintStream r0 = java.lang.System.out
            r0.println(r1)
            int r0 = D0.C0005.f5
            int r3 = com.kusu.loadingbutton.C0132.f153
            int r3 = r3 + 6131
            int r0 = r0 * r3
            if (r0 > 0) goto L42
            com.google.android.material.datepicker.C0125.m485()
            int r0 = android.support.design.canvas.C0055.m223(r2)
            goto La
        L42:
            int r0 = androidx.core.widget.C0111.f107
            int r2 = x1.C0169.f190
            r0 = r0 ^ r2
            r2 = 1752992(0x1abfa0, float:2.456465E-39)
            int r0 = r0 + r2
            goto La
        L4c:
            java.lang.String r0 = "zmyyWO6L0Bc71"
            java.lang.String r0 = android.support.compat.C0049.m199(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1 = r0
        L57:
            int r0 = android.support.v7.viewpager.C0100.m392(r2)
            goto La
        L5c:
            int r0 = com.google.android.material.sidesheet.C0128.f149
            if (r0 < 0) goto L6a
            l.C0149.m583()
            java.lang.String r0 = "ۢۦۣ"
            int r0 = com.google.android.material.appbar.C0121.m471(r0)
            goto La
        L6a:
            int r0 = m0.C0152.f173
            int r2 = android.support.v4.content.C0076.f76
            r0 = r0 | r2
            r2 = -1752158(0xffffffffffe543a2, float:NaN)
            r0 = r0 ^ r2
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.Common.<init>():void");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0012. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01c4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01bc A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean HasSpecialChar(java.lang.String r10) {
        /*
            Method dump skipped, instruction units count: 550
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.Common.HasSpecialChar(java.lang.String):boolean");
    }

    public static int dp2px(int i, Context context) {
        int iM336 = C0085.m336("ۤۧۧ");
        while (iM336 != 1751748) {
            if (iM336 == 1754504) {
                iM336 = (C0093.f91 | (C0086.f84 + 949)) <= 0 ? C0056.m227("ۡۢ۠") : (C0078.f78 % C0103.f99) + 1751724;
            }
        }
        return (int) TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x0102 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01a8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x00fb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01b3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x014d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String getAuthority(android.content.Context r14) {
        /*
            Method dump skipped, instruction units count: 618
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.Common.getAuthority(android.content.Context):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00b9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c1 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String getInstalledBrowsers(android.content.Context r9) {
        /*
            Method dump skipped, instruction units count: 290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.Common.getInstalledBrowsers(android.content.Context):java.lang.String");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0014. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00a9 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int getResourceId(android.content.Context r13, java.lang.String r14) {
        /*
            Method dump skipped, instruction units count: 336
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.Common.getResourceId(android.content.Context, java.lang.String):int");
    }

    private static boolean isAppInstalled(Context context, String str) {
        int i;
        int i2;
        String str2;
        String str3;
        int iM398 = C0102.m398("ۥۤۦ");
        while (true) {
            switch (iM398) {
                case 1748829:
                    i = C0046.f46 ^ C0151.f172;
                    i2 = 1755183;
                    iM398 = i + i2;
                    break;
                case 1749849:
                    if (C0148.f169 >= 0) {
                        C0045.m181();
                        str2 = "۠ۤ";
                    } else {
                        str2 = "ۥۤۦ";
                    }
                    iM398 = C0023.m94(str2);
                    break;
                case 1750688:
                    try {
                        context.getPackageManager().getApplicationInfo(str, 0);
                        str3 = "ۨ۠ۡ";
                        iM398 = C0111.m434(str3);
                    } catch (PackageManager.NameNotFoundException unused) {
                        return false;
                    }
                    break;
                case 1752615:
                    if (C0033.m135() > 0) {
                        str3 = "ۣۤۡ";
                        iM398 = C0111.m434(str3);
                    } else {
                        C0002.f2 = 32;
                        iM398 = C0076.m307("ۡۦۢ");
                    }
                    break;
                case 1754474:
                    if (C0042.f42 < 0) {
                        i = C0135.f156 ^ C0139.f160;
                        i2 = 1751551;
                        iM398 = i + i2;
                    } else {
                        str3 = "ۦۤۨ";
                        iM398 = C0111.m434(str3);
                    }
                    break;
                case 1755369:
                    return true;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0213  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void openUrl(android.content.Context r24, java.lang.String r25) {
        /*
            Method dump skipped, instruction units count: 1124
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.Common.openUrl(android.content.Context, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean openUrlWithChromeOrDefault(android.content.Context r9, java.lang.String r10, java.lang.String r11) {
        /*
            Method dump skipped, instruction units count: 432
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.Common.openUrlWithChromeOrDefault(android.content.Context, java.lang.String, java.lang.String):boolean");
    }

    public static void setTVKey(View view, View view2, View view3) {
        int i;
        int i2;
        int iM371 = C0093.m371("ۣۤۤ");
        while (iM371 != 56511) {
            if (iM371 == 1749573) {
                i = C0077.f77 % C0001.f265;
                i2 = 1750252;
            } else if (iM371 == 1750691) {
                setTVKey(view, view2, view3, false);
                i = C0106.f102 - C0099.f95;
                i2 = 55422;
            }
            iM371 = i ^ i2;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void setTVKey(android.view.View r2, android.view.View r3, android.view.View r4, boolean r5) {
        /*
            java.lang.String r0 = "ۣ۟ۤ"
            int r0 = android.arch.lifecycle.viewmodel.C0043.m173(r0)
        L6:
            switch(r0) {
                case 56570: goto L49;
                case 1746816: goto L2d;
                case 1748644: goto L38;
                case 1750658: goto L1e;
                case 1750786: goto L1d;
                case 1755466: goto La;
                default: goto L9;
            }
        L9:
            goto L6
        La:
            r2.requestFocus()
            int r0 = H0.C0016.m66()
            if (r0 > 0) goto L14
            goto L26
        L14:
            int r0 = G0.C0013.f13
            int r1 = u1.C0164.f185
            int r0 = r0 / r1
            r1 = 1750657(0x1ab681, float:2.453193E-39)
            goto L61
        L1d:
            return
        L1e:
            com.ah7x5m9u.n61wd523.Common$1 r0 = new com.ah7x5m9u.n61wd523.Common$1
            r0.<init>(r3, r4)
            r2.setOnKeyListener(r0)
        L26:
            java.lang.String r0 = "ۣۧۦ"
            int r0 = e.C0138.m540(r0)
            goto L6
        L2d:
            if (r5 == 0) goto L38
            int r0 = android.support.v13.view.C0072.f72
            int r1 = a0.C0036.f36
            int r0 = r0 * r1
            r1 = 1827558(0x1be2e6, float:2.560954E-39)
            goto L61
        L38:
            int r0 = android.support.v7.view.C0099.f95
            if (r0 < 0) goto L42
            android.support.v4.internal.view.C0079.m322()
            java.lang.String r0 = "ۧۢۤ"
            goto L44
        L42:
            java.lang.String r0 = "ۣۣۢ"
        L44:
            int r0 = android.support.v7.content.res.C0093.m371(r0)
            goto L6
        L49:
            int r0 = e.C0137.f158
            int r1 = com.google.android.material.snackbar.C0130.f151
            int r1 = r1 * (-3844)
            int r0 = r0 / r1
            if (r0 == 0) goto L59
            java.lang.String r0 = "۠ۧۥ"
            int r0 = g.C0143.m557(r0)
            goto L6
        L59:
            int r0 = x1.C0168.f189
            int r1 = android.arch.lifecycle.livedata.C0042.f42
            r0 = r0 | r1
            r1 = 1746917(0x1aa7e5, float:2.447952E-39)
        L61:
            int r0 = r0 + r1
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.Common.setTVKey(android.view.View, android.view.View, android.view.View, boolean):void");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0025. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x025e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void setTVKey(android.view.View[] r24) {
        /*
            Method dump skipped, instruction units count: 758
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.Common.setTVKey(android.view.View[]):void");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x001e. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00db A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x00df A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void textHtmlClick(android.content.Context r18, android.widget.TextView r19) {
        /*
            Method dump skipped, instruction units count: 608
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.Common.textHtmlClick(android.content.Context, android.widget.TextView):void");
    }
}
