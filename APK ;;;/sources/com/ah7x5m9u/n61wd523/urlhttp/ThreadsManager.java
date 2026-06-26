package com.ah7x5m9u.n61wd523.urlhttp;

import F.C0010;
import H.C0014;
import M0.C0019;
import O0.C0023;
import U0.C0029;
import W0.C0032;
import android.arch.lifecycle.livedata.C0042;
import android.arch.lifecycle.viewmodel.C0043;
import android.support.annotation.C0046;
import android.support.coreutils.C0050;
import android.support.design.card.C0056;
import android.support.v4.util.C0087;
import android.support.v7.cardview.C0091;
import android.support.v7.viewpager.C0100;
import android.support.v7.widget.util.C0101;
import android.view.C0103;
import androidx.appcompat.app.C0105;
import androidx.constraintlayout.helper.widget.C0107;
import androidx.core.widget.C0111;
import com.google.android.material.button.C0124;
import com.kusu.loadingbutton.C0132;
import com.nmmedit.protect.C0133;
import com.xiaomi.vlive.C0136;
import h1.C0144;
import i0.C0145;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import n0.C0153;
import u1.C0164;
import w1.C0166;

/* JADX INFO: loaded from: classes.dex */
public class ThreadsManager {
    private static ExecutorService mExecutorService;
    private static Map<Integer, Future> mTaskMap = new HashMap();

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x000d. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:42:0x004c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0045 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ThreadsManager() {
        /*
            r5 = this;
            r5.<init>()
            java.lang.String r5 = "ۦۨ۠"
            int r0 = com.google.android.material.appbar.C0121.m471(r5)
            r1 = 0
        Lb:
            java.lang.String r3 = "ۤۢۧ"
            switch(r0) {
                case 56483: goto L84;
                case 1751593: goto L63;
                case 1753514: goto L56;
                case 1753670: goto L41;
                case 1753694: goto L2b;
                case 1755469: goto L11;
                default: goto L10;
            }
        L10:
            goto Lb
        L11:
            java.io.PrintStream r0 = java.lang.System.out
            r0.println(r1)
            int r0 = f.C0141.m549()
            if (r0 > 0) goto L21
            int r0 = android.arch.lifecycle.livedata.C0041.m167(r3)
            goto Lb
        L21:
            int r0 = e.C0137.f158
            int r3 = android.support.v7.widget.util.C0102.f98
            int r0 = r0 * r3
            r3 = 56829(0xddfd, float:7.9634E-41)
            r0 = r0 ^ r3
            goto Lb
        L2b:
            int r0 = android.support.v4.content.C0074.m301()
            if (r0 < 0) goto L41
            int r0 = e.C0137.f158
            int r4 = P0.C0024.f24
            r4 = r4 | (-7009(0xffffffffffffe49f, float:NaN))
            int r0 = r0 - r4
            if (r0 > 0) goto L5e
            java.lang.String r0 = "ۦۢۦ"
            int r0 = M0.C0019.m78(r0)
            goto Lb
        L41:
            int r0 = androidx.coordinatorlayout.widget.C0108.f104
            if (r0 < 0) goto L4c
            r0 = 87
            android.support.v4.internal.view.C0079.f79 = r0
            java.lang.String r0 = "ۨ۠"
            goto L7f
        L4c:
            int r0 = androidx.core.graphics.drawable.C0109.f105
            int r3 = n0.C0153.f174
            int r0 = r0 / r3
            r3 = 56494(0xdcae, float:7.9165E-41)
            int r0 = r0 + r3
            goto Lb
        L56:
            int r0 = com.google.android.material.datepicker.C0125.f146
            if (r0 < 0) goto L5d
            java.lang.String r3 = "ۦۤۧ"
            goto L5e
        L5d:
            r3 = r5
        L5e:
            int r0 = com.nmmedit.protect.C0133.m517(r3)
            goto Lb
        L63:
            java.lang.String r0 = "KDDJra0FiKiOvVZv"
            java.lang.String r0 = h1.C0144.m562(r0)
            double r1 = java.lang.Double.parseDouble(r0)
            int r0 = x0.C0167.f188
            int r3 = P0.C0024.f24
            int r3 = r3 + 2915
            r0 = r0 ^ r3
            if (r0 > 0) goto L7d
            java.lang.String r0 = "ۥۨ"
            int r0 = android.view.C0103.m402(r0)
            goto Lb
        L7d:
            java.lang.String r0 = "ۣۨۨ"
        L7f:
            int r0 = e.C0138.m540(r0)
            goto Lb
        L84:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.urlhttp.ThreadsManager.<init>():void");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0011. Please report as an issue. */
    public static void clear() {
        int i;
        int i2;
        int iM184 = C0046.m184("۠ۧ۠");
        Collection<Future> collectionValues = null;
        Iterator<Future> it = null;
        Float fValueOf = null;
        while (true) {
            String str = "ۥ۠ۢ";
            String str2 = "ۢۧۧ";
            String str3 = "ۣۨۥ";
            switch (iM184) {
                case 56356:
                case 1751493:
                    if (C0164.f185 - (C0087.f85 - 2044) <= 0) {
                        C0019.m79();
                        str2 = "ۢۦۣ";
                    } else {
                        str2 = "ۣۨۥ";
                    }
                    iM184 = C0100.m392(str2);
                    break;
                case 1746812:
                    break;
                case 1747686:
                    fValueOf = Float.valueOf(C0136.m529("NNKZmjSKmLaRmm2Ej"));
                    if ((C0091.f89 | C0144.f165 | (-9542)) < 0) {
                        i = C0107.f103 / C0087.f85;
                        i2 = 1754502;
                        iM184 = i + i2;
                    } else {
                        C0101.f97 = 81;
                        str = "ۥۧ۠";
                        iM184 = C0091.m363(str);
                    }
                    break;
                case 1747897:
                    collectionValues = mTaskMap.values();
                    str = "ۥۧ۠";
                    iM184 = C0091.m363(str);
                    break;
                case 1749604:
                    iM184 = (C0029.f29 ^ (C0029.f29 % (-4083))) != 0 ? C0014.m57("ۣ۟۠") : (C0100.f96 * C0153.f174) ^ (-22562);
                    break;
                case 1749826:
                    it = collectionValues.iterator();
                    iM184 = C0119.m461(str3);
                    break;
                case 1751530:
                    iM184 = C0050.m201("ۣ۟۠");
                    break;
                case 1751685:
                    if (C0132.m515() > 0) {
                        i = C0145.f166 % C0105.f101;
                        i2 = 1748125;
                        iM184 = i + i2;
                    } else {
                        C0145.m566();
                        str3 = "ۨ۠ۥ";
                        iM184 = C0119.m461(str3);
                    }
                    break;
                case 1752487:
                    stop(Integer.valueOf(it.next().hashCode()));
                    if (C0133.m520() > 0) {
                        str2 = "ۢ۠ۢ";
                        iM184 = C0100.m392(str2);
                    } else {
                        C0042.m170();
                        iM184 = C0111.m434("ۢۧۧ");
                    }
                    break;
                case 1752554:
                    if (C0103.m401() > 0) {
                        iM184 = C0050.m201("ۣ۟۠");
                    } else if (C0166.f187 / (C0043.f43 ^ (-5954)) == 0) {
                        i = C0032.f32 / C0124.f145;
                        i2 = 1747683;
                        iM184 = i + i2;
                    } else {
                        C0056.f56 = 1;
                        iM184 = C0023.m94("ۥ۠ۢ");
                    }
                    break;
                case 1752702:
                    if (collectionValues.size() <= 0) {
                        str3 = "ۥۢۧ";
                        iM184 = C0119.m461(str3);
                    } else {
                        iM184 = C0100.m392(str2);
                    }
                    break;
                case 1753640:
                    str3 = "ۥۢۧ";
                    iM184 = C0119.m461(str3);
                    break;
                case 1754506:
                    System.out.println(fValueOf);
                    iM184 = C0010.m41("ۣ۟۠");
                    break;
                case 1755466:
                    if (!it.hasNext()) {
                        str3 = "ۥۢۧ";
                        iM184 = C0119.m461(str3);
                    } else {
                        iM184 = C0091.m363(str);
                    }
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x0008. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0027 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void init() {
        /*
            java.lang.String r0 = "ۨ۠ۧ"
            int r0 = com.google.android.material.sidesheet.C0129.m504(r0)
        L6:
            java.lang.String r1 = "ۧۦۤ"
            switch(r0) {
                case 1747843: goto L5f;
                case 1751501: goto L48;
                case 1751777: goto L2d;
                case 1754473: goto L1e;
                case 1754597: goto L1d;
                case 1755375: goto Lc;
                default: goto Lb;
            }
        Lb:
            goto L6
        Lc:
            java.util.concurrent.ExecutorService r0 = com.ah7x5m9u.n61wd523.urlhttp.ThreadsManager.mExecutorService
            if (r0 != 0) goto L1e
            int r0 = android.support.loader.C0068.f68
            int r1 = com.google.android.material.sidesheet.C0129.f150
            int r1 = r1 / (-8132)
            int r0 = r0 * r1
            if (r0 == 0) goto L1a
            goto L41
        L1a:
            java.lang.String r0 = "ۤۨۥ"
            goto L43
        L1d:
            return
        L1e:
            int r0 = android.arch.lifecycle.livedata.C0040.f40
            int r2 = android.support.v4.hardware.display.C0078.f78
            r2 = r2 ^ 6087(0x17c7, float:8.53E-42)
            int r0 = r0 * r2
            if (r0 < 0) goto L6a
            q0.C0157.m613()
            java.lang.String r1 = "ۣۣۡ"
            goto L5a
        L2d:
            java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.newCachedThreadPool()
            com.ah7x5m9u.n61wd523.urlhttp.ThreadsManager.mExecutorService = r0
            int r0 = android.support.v13.view.C0072.m290()
            if (r0 > 0) goto L41
            android.support.v7.cardview.C0092.m367()
            int r0 = u1.C0164.m643(r1)
            goto L6
        L41:
            java.lang.String r0 = "ۤ۟ۨ"
        L43:
            int r0 = android.support.v7.viewpager.C0100.m392(r0)
            goto L6
        L48:
            clear()
            int r0 = android.support.documentfile.C0065.f65
            if (r0 > 0) goto L5a
            r0 = 91
            android.support.v4.view.accessibility.C0088.f86 = r0
            java.lang.String r0 = "۠ۥۨ"
            int r0 = J0.C0017.m68(r0)
            goto L6
        L5a:
            int r0 = androidx.appcompat.app.C0105.m412(r1)
            goto L6
        L5f:
            int r0 = com.nmmedit.protect.C0133.f154
            int r1 = android.support.v4.graphics.drawable.C0077.f77
            int r1 = r1 / 2155
            int r0 = r0 - r1
            if (r0 > 0) goto L6f
            java.lang.String r1 = "ۦ۠ۤ"
        L6a:
            int r0 = android.support.localbroadcastmanager.C0069.m276(r1)
            goto L6
        L6f:
            int r0 = t1.C0163.f184
            int r1 = q0.C0156.f177
            r0 = r0 ^ r1
            r1 = 1755213(0x1ac84d, float:2.459577E-39)
            int r0 = r0 + r1
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.urlhttp.ThreadsManager.init():void");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x000c. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a7 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Integer post(java.lang.Runnable r5) {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.urlhttp.ThreadsManager.post(java.lang.Runnable):java.lang.Integer");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x000e. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:102:0x008b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x014a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x013f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void stop(java.lang.Integer r7) {
        /*
            Method dump skipped, instruction units count: 400
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ah7x5m9u.n61wd523.urlhttp.ThreadsManager.stop(java.lang.Integer):void");
    }
}
