package com.xiaomi.vlive.ui.settings;

import U.t;
import U.v;
import Y.AbstractComponentCallbacksC0222x;
import Y.B;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.internal.view.SupportMenu;
import android.support.v4.view.ViewCompat;
import android.support.v7.widget.helper.ItemTouchHelper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.T;
import androidx.lifecycle.V;
import c0.e;
import com.camera.com.R;
import com.xiaomi.vlive.App;
import com.xiaomi.vlive.ui.settings.SettingsFragment;
import e1.b;
import g.AbstractActivityC0312i;
import h1.c;
import l.AbstractC0437z;
import q1.d;
import q1.i;

/* JADX INFO: loaded from: classes2.dex */
public class SettingsFragment extends AbstractComponentCallbacksC0222x {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public b f2352W;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public TextView f2355Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public App f2356a0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public c f2357c0;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public FrameLayout f2353X = null;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public View f2354Y = null;
    public final Handler b0 = new Handler(Looper.getMainLooper());

    @Override // Y.AbstractComponentCallbacksC0222x
    public final View u(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        this.f2356a0 = (App) G().getApplication();
        V vC = c();
        T tI = i();
        e eVarA = a();
        d.e(tI, "factory");
        v vVar = new v(vC, tI, eVarA);
        q1.b bVarA = i.a(h1.d.class);
        String strS = t.s(bVarA);
        if (strS == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        View viewInflate = layoutInflater.inflate(R.layout.fragment_settings, viewGroup, false);
        int i = R.id.actionRangebgin1;
        EditText editText = (EditText) AbstractC0437z.i(viewInflate, R.id.actionRangebgin1);
        if (editText != null) {
            i = R.id.actionRangebgin2;
            EditText editText2 = (EditText) AbstractC0437z.i(viewInflate, R.id.actionRangebgin2);
            if (editText2 != null) {
                i = R.id.actionRangebgin3;
                EditText editText3 = (EditText) AbstractC0437z.i(viewInflate, R.id.actionRangebgin3);
                if (editText3 != null) {
                    i = R.id.actionRangebgin4;
                    EditText editText4 = (EditText) AbstractC0437z.i(viewInflate, R.id.actionRangebgin4);
                    if (editText4 != null) {
                        i = R.id.actionRangebgin5;
                        EditText editText5 = (EditText) AbstractC0437z.i(viewInflate, R.id.actionRangebgin5);
                        if (editText5 != null) {
                            i = R.id.actionRangebgin6;
                            EditText editText6 = (EditText) AbstractC0437z.i(viewInflate, R.id.actionRangebgin6);
                            if (editText6 != null) {
                                i = R.id.actionRangebgin8;
                                EditText editText7 = (EditText) AbstractC0437z.i(viewInflate, R.id.actionRangebgin8);
                                if (editText7 != null) {
                                    i = R.id.actionRangeend1;
                                    EditText editText8 = (EditText) AbstractC0437z.i(viewInflate, R.id.actionRangeend1);
                                    if (editText8 != null) {
                                        i = R.id.actionRangeend2;
                                        EditText editText9 = (EditText) AbstractC0437z.i(viewInflate, R.id.actionRangeend2);
                                        if (editText9 != null) {
                                            i = R.id.actionRangeend3;
                                            EditText editText10 = (EditText) AbstractC0437z.i(viewInflate, R.id.actionRangeend3);
                                            if (editText10 != null) {
                                                i = R.id.actionRangeend4;
                                                EditText editText11 = (EditText) AbstractC0437z.i(viewInflate, R.id.actionRangeend4);
                                                if (editText11 != null) {
                                                    i = R.id.actionRangeend5;
                                                    EditText editText12 = (EditText) AbstractC0437z.i(viewInflate, R.id.actionRangeend5);
                                                    if (editText12 != null) {
                                                        i = R.id.actionRangeend6;
                                                        EditText editText13 = (EditText) AbstractC0437z.i(viewInflate, R.id.actionRangeend6);
                                                        if (editText13 != null) {
                                                            i = R.id.actionRangeend8;
                                                            EditText editText14 = (EditText) AbstractC0437z.i(viewInflate, R.id.actionRangeend8);
                                                            if (editText14 != null) {
                                                                i = R.id.colorctype_1;
                                                                RadioButton radioButton = (RadioButton) AbstractC0437z.i(viewInflate, R.id.colorctype_1);
                                                                if (radioButton != null) {
                                                                    i = R.id.colorctype_2;
                                                                    RadioButton radioButton2 = (RadioButton) AbstractC0437z.i(viewInflate, R.id.colorctype_2);
                                                                    if (radioButton2 != null) {
                                                                        i = R.id.colorctype_3;
                                                                        RadioButton radioButton3 = (RadioButton) AbstractC0437z.i(viewInflate, R.id.colorctype_3);
                                                                        if (radioButton3 != null) {
                                                                            i = R.id.radioGroup_color_type;
                                                                            RadioGroup radioGroup = (RadioGroup) AbstractC0437z.i(viewInflate, R.id.radioGroup_color_type);
                                                                            if (radioGroup != null) {
                                                                                i = R.id.rootLayout;
                                                                                FrameLayout frameLayout = (FrameLayout) AbstractC0437z.i(viewInflate, R.id.rootLayout);
                                                                                if (frameLayout != null) {
                                                                                    i = R.id.rootLinearLayout;
                                                                                    if (((LinearLayout) AbstractC0437z.i(viewInflate, R.id.rootLinearLayout)) != null) {
                                                                                        i = R.id.savePlayTime;
                                                                                        Button button = (Button) AbstractC0437z.i(viewInflate, R.id.savePlayTime);
                                                                                        if (button != null) {
                                                                                            i = R.id.selectxy;
                                                                                            Button button2 = (Button) AbstractC0437z.i(viewInflate, R.id.selectxy);
                                                                                            if (button2 != null) {
                                                                                                i = R.id.textxy;
                                                                                                TextView textView = (TextView) AbstractC0437z.i(viewInflate, R.id.textxy);
                                                                                                if (textView != null) {
                                                                                                    i = R.id.tips1;
                                                                                                    TextView textView2 = (TextView) AbstractC0437z.i(viewInflate, R.id.tips1);
                                                                                                    if (textView2 != null) {
                                                                                                        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
                                                                                                        this.f2352W = new b(constraintLayout, editText, editText2, editText3, editText4, editText5, editText6, editText7, editText8, editText9, editText10, editText11, editText12, editText13, editText14, radioButton, radioButton2, radioButton3, radioGroup, frameLayout, button, button2, textView, textView2);
                                                                                                        final int i2 = 0;
                                                                                                        button2.setOnClickListener(new View.OnClickListener(this) { // from class: h1.a

                                                                                                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                                                                                                            public final /* synthetic */ SettingsFragment f2794b;

                                                                                                            {
                                                                                                                this.f2794b = this;
                                                                                                            }

                                                                                                            @Override // android.view.View.OnClickListener
                                                                                                            public final void onClick(View view) {
                                                                                                                switch (i2) {
                                                                                                                    case 0:
                                                                                                                        final SettingsFragment settingsFragment = this.f2794b;
                                                                                                                        if (settingsFragment.f2354Y == null) {
                                                                                                                            B b2 = settingsFragment.f1380t;
                                                                                                                            final AbstractActivityC0312i abstractActivityC0312i = b2 == null ? null : b2.f1140e;
                                                                                                                            settingsFragment.f2352W.f2421s.setVisibility(0);
                                                                                                                            View view2 = new View(abstractActivityC0312i);
                                                                                                                            settingsFragment.f2354Y = view2;
                                                                                                                            view2.setBackgroundColor(Color.parseColor("#88000000"));
                                                                                                                            settingsFragment.f2352W.f2421s.addView(settingsFragment.f2354Y, new FrameLayout.LayoutParams(-1, -1));
                                                                                                                            settingsFragment.f2354Y.bringToFront();
                                                                                                                            TextView textView3 = new TextView(abstractActivityC0312i);
                                                                                                                            settingsFragment.f2355Z = textView3;
                                                                                                                            textView3.setTextColor(ViewCompat.MEASURED_STATE_MASK);
                                                                                                                            settingsFragment.f2355Z.setTextSize(12.0f);
                                                                                                                            settingsFragment.f2355Z.setText("选择坐标，3秒后自动确认");
                                                                                                                            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                                                                                                                            layoutParams.gravity = 8388659;
                                                                                                                            layoutParams.setMargins(ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION, 500, 0, 0);
                                                                                                                            settingsFragment.f2352W.f2421s.addView(settingsFragment.f2355Z, layoutParams);
                                                                                                                            settingsFragment.f2355Z.bringToFront();
                                                                                                                            settingsFragment.f2354Y.setOnTouchListener(new View.OnTouchListener() { // from class: h1.b
                                                                                                                                /* JADX WARN: Multi-variable type inference failed */
                                                                                                                                /* JADX WARN: Type inference failed for: r12v9, types: [h1.c, java.lang.Runnable] */
                                                                                                                                @Override // android.view.View.OnTouchListener
                                                                                                                                public final boolean onTouch(View view3, MotionEvent motionEvent) {
                                                                                                                                    AbstractActivityC0312i abstractActivityC0312i2 = abstractActivityC0312i;
                                                                                                                                    final SettingsFragment settingsFragment2 = settingsFragment;
                                                                                                                                    settingsFragment2.getClass();
                                                                                                                                    try {
                                                                                                                                        if (motionEvent.getAction() == 0) {
                                                                                                                                            int x2 = (int) motionEvent.getX();
                                                                                                                                            int y2 = (int) motionEvent.getY();
                                                                                                                                            int[] iArr = new int[2];
                                                                                                                                            view3.getLocationOnScreen(iArr);
                                                                                                                                            final int x3 = iArr[0] + ((int) motionEvent.getX());
                                                                                                                                            final int y3 = iArr[1] + ((int) motionEvent.getY());
                                                                                                                                            settingsFragment2.f2352W.f2423u.setText("当前选择监测屏幕坐标: (" + x3 + ", " + y3 + ")");
                                                                                                                                            settingsFragment2.f2355Z.setText("选择坐标，3秒后自动确认: (" + x3 + ", " + y3 + ")");
                                                                                                                                            FrameLayout frameLayout2 = settingsFragment2.f2353X;
                                                                                                                                            if (frameLayout2 != null) {
                                                                                                                                                settingsFragment2.f2352W.f2421s.removeView(frameLayout2);
                                                                                                                                            }
                                                                                                                                            FrameLayout frameLayout3 = new FrameLayout(abstractActivityC0312i2);
                                                                                                                                            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(40, 40);
                                                                                                                                            layoutParams2.leftMargin = x2 - 20;
                                                                                                                                            layoutParams2.topMargin = y2 - 20;
                                                                                                                                            frameLayout3.setLayoutParams(layoutParams2);
                                                                                                                                            View view4 = new View(abstractActivityC0312i2);
                                                                                                                                            view4.setBackgroundColor(SupportMenu.CATEGORY_MASK);
                                                                                                                                            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, 4);
                                                                                                                                            layoutParams3.gravity = 16;
                                                                                                                                            frameLayout3.addView(view4, layoutParams3);
                                                                                                                                            View view5 = new View(abstractActivityC0312i2);
                                                                                                                                            view5.setBackgroundColor(SupportMenu.CATEGORY_MASK);
                                                                                                                                            FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(4, -1);
                                                                                                                                            layoutParams4.gravity = 1;
                                                                                                                                            frameLayout3.addView(view5, layoutParams4);
                                                                                                                                            settingsFragment2.f2352W.f2421s.addView(frameLayout3);
                                                                                                                                            settingsFragment2.f2353X = frameLayout3;
                                                                                                                                            c cVar = settingsFragment2.f2357c0;
                                                                                                                                            Handler handler = settingsFragment2.b0;
                                                                                                                                            if (cVar != null) {
                                                                                                                                                handler.removeCallbacks(cVar);
                                                                                                                                            }
                                                                                                                                            ?? r12 = new Runnable() { // from class: h1.c
                                                                                                                                                @Override // java.lang.Runnable
                                                                                                                                                public final void run() {
                                                                                                                                                    SettingsFragment settingsFragment3 = settingsFragment2;
                                                                                                                                                    FrameLayout frameLayout4 = settingsFragment3.f2353X;
                                                                                                                                                    if (frameLayout4 != null) {
                                                                                                                                                        settingsFragment3.f2352W.f2421s.removeView(frameLayout4);
                                                                                                                                                        settingsFragment3.f2353X = null;
                                                                                                                                                    }
                                                                                                                                                    View view6 = settingsFragment3.f2354Y;
                                                                                                                                                    if (view6 != null) {
                                                                                                                                                        settingsFragment3.f2352W.f2421s.removeView(view6);
                                                                                                                                                        settingsFragment3.f2354Y = null;
                                                                                                                                                    }
                                                                                                                                                    TextView textView4 = settingsFragment3.f2355Z;
                                                                                                                                                    if (textView4 != null) {
                                                                                                                                                        settingsFragment3.f2352W.f2421s.removeView(textView4);
                                                                                                                                                        settingsFragment3.f2355Z = null;
                                                                                                                                                    }
                                                                                                                                                    settingsFragment3.f2352W.f2421s.setVisibility(8);
                                                                                                                                                    SharedPreferences.Editor editorEdit = settingsFragment3.f2356a0.f2311a.edit();
                                                                                                                                                    int i3 = x3;
                                                                                                                                                    editorEdit.putInt("MonitorTargetX", i3).apply();
                                                                                                                                                    SharedPreferences.Editor editorEdit2 = settingsFragment3.f2356a0.f2311a.edit();
                                                                                                                                                    int i4 = y3;
                                                                                                                                                    editorEdit2.putInt("MonitorTargetY", i4).apply();
                                                                                                                                                    t.f(1, App.f2309k.getApplicationContext(), "设置坐标成功(" + i3 + "," + i4 + ")");
                                                                                                                                                }
                                                                                                                                            };
                                                                                                                                            settingsFragment2.f2357c0 = r12;
                                                                                                                                            handler.postDelayed(r12, 3000L);
                                                                                                                                        }
                                                                                                                                    } catch (Exception unused) {
                                                                                                                                    }
                                                                                                                                    return true;
                                                                                                                                }
                                                                                                                            });
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        break;
                                                                                                                    default:
                                                                                                                        SettingsFragment settingsFragment2 = this.f2794b;
                                                                                                                        settingsFragment2.getClass();
                                                                                                                        try {
                                                                                                                            long j2 = Long.parseLong(settingsFragment2.f2352W.f2406a.getText().toString().trim());
                                                                                                                            long j3 = Long.parseLong(settingsFragment2.f2352W.h.getText().toString().trim());
                                                                                                                            long j4 = Long.parseLong(settingsFragment2.f2352W.f2407b.getText().toString().trim());
                                                                                                                            long j5 = Long.parseLong(settingsFragment2.f2352W.i.getText().toString().trim());
                                                                                                                            long j6 = Long.parseLong(settingsFragment2.f2352W.f2408c.getText().toString().trim());
                                                                                                                            long j7 = Long.parseLong(settingsFragment2.f2352W.f2412j.getText().toString().trim());
                                                                                                                            long j8 = Long.parseLong(settingsFragment2.f2352W.d.getText().toString().trim());
                                                                                                                            long j9 = Long.parseLong(settingsFragment2.f2352W.f2413k.getText().toString().trim());
                                                                                                                            long j10 = Long.parseLong(settingsFragment2.f2352W.f2409e.getText().toString().trim());
                                                                                                                            long j11 = Long.parseLong(settingsFragment2.f2352W.f2414l.getText().toString().trim());
                                                                                                                            long j12 = Long.parseLong(settingsFragment2.f2352W.f2410f.getText().toString().trim());
                                                                                                                            long j13 = Long.parseLong(settingsFragment2.f2352W.f2415m.getText().toString().trim());
                                                                                                                            long j14 = Long.parseLong(settingsFragment2.f2352W.f2411g.getText().toString().trim());
                                                                                                                            long j15 = Long.parseLong(settingsFragment2.f2352W.f2416n.getText().toString().trim());
                                                                                                                            if (j3 < j2 || j5 < j4 || j7 < j6 || j9 < j8 || j11 < j10 || j13 < j12 || j15 < j14) {
                                                                                                                                t.g("保存失败\n结束时间不能大于开始时间");
                                                                                                                            } else {
                                                                                                                                settingsFragment2.f2356a0.f(1, j2);
                                                                                                                                settingsFragment2.f2356a0.e(1, j3);
                                                                                                                                settingsFragment2.f2356a0.f(2, j4);
                                                                                                                                settingsFragment2.f2356a0.e(2, j5);
                                                                                                                                settingsFragment2.f2356a0.f(3, j6);
                                                                                                                                settingsFragment2.f2356a0.e(3, j7);
                                                                                                                                settingsFragment2.f2356a0.f(4, j8);
                                                                                                                                settingsFragment2.f2356a0.e(4, j9);
                                                                                                                                settingsFragment2.f2356a0.f(5, j10);
                                                                                                                                settingsFragment2.f2356a0.e(5, j11);
                                                                                                                                settingsFragment2.f2356a0.f(6, j12);
                                                                                                                                settingsFragment2.f2356a0.e(6, j13);
                                                                                                                                settingsFragment2.f2356a0.f(8, j14);
                                                                                                                                settingsFragment2.f2356a0.e(8, j15);
                                                                                                                                t.g("保存成功");
                                                                                                                            }
                                                                                                                        } catch (NumberFormatException unused) {
                                                                                                                            t.f(1, App.f2309k.getApplicationContext(), "保存失败,输入数据有误");
                                                                                                                            return;
                                                                                                                        }
                                                                                                                        break;
                                                                                                                }
                                                                                                            }
                                                                                                        });
                                                                                                        this.f2352W.f2423u.setText("当前选择监测屏幕坐标: (" + this.f2356a0.f2311a.getInt("MonitorTargetX", 55) + ", " + this.f2356a0.f2311a.getInt("MonitorTargetY", 380) + ")");
                                                                                                        final int i3 = 1;
                                                                                                        this.f2352W.f2422t.setOnClickListener(new View.OnClickListener(this) { // from class: h1.a

                                                                                                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                                                                                                            public final /* synthetic */ SettingsFragment f2794b;

                                                                                                            {
                                                                                                                this.f2794b = this;
                                                                                                            }

                                                                                                            @Override // android.view.View.OnClickListener
                                                                                                            public final void onClick(View view) {
                                                                                                                switch (i3) {
                                                                                                                    case 0:
                                                                                                                        final SettingsFragment settingsFragment = this.f2794b;
                                                                                                                        if (settingsFragment.f2354Y == null) {
                                                                                                                            B b2 = settingsFragment.f1380t;
                                                                                                                            final AbstractActivityC0312i abstractActivityC0312i = b2 == null ? null : b2.f1140e;
                                                                                                                            settingsFragment.f2352W.f2421s.setVisibility(0);
                                                                                                                            View view2 = new View(abstractActivityC0312i);
                                                                                                                            settingsFragment.f2354Y = view2;
                                                                                                                            view2.setBackgroundColor(Color.parseColor("#88000000"));
                                                                                                                            settingsFragment.f2352W.f2421s.addView(settingsFragment.f2354Y, new FrameLayout.LayoutParams(-1, -1));
                                                                                                                            settingsFragment.f2354Y.bringToFront();
                                                                                                                            TextView textView3 = new TextView(abstractActivityC0312i);
                                                                                                                            settingsFragment.f2355Z = textView3;
                                                                                                                            textView3.setTextColor(ViewCompat.MEASURED_STATE_MASK);
                                                                                                                            settingsFragment.f2355Z.setTextSize(12.0f);
                                                                                                                            settingsFragment.f2355Z.setText("选择坐标，3秒后自动确认");
                                                                                                                            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                                                                                                                            layoutParams.gravity = 8388659;
                                                                                                                            layoutParams.setMargins(ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION, 500, 0, 0);
                                                                                                                            settingsFragment.f2352W.f2421s.addView(settingsFragment.f2355Z, layoutParams);
                                                                                                                            settingsFragment.f2355Z.bringToFront();
                                                                                                                            settingsFragment.f2354Y.setOnTouchListener(new View.OnTouchListener() { // from class: h1.b
                                                                                                                                /* JADX WARN: Multi-variable type inference failed */
                                                                                                                                /* JADX WARN: Type inference failed for: r12v9, types: [h1.c, java.lang.Runnable] */
                                                                                                                                @Override // android.view.View.OnTouchListener
                                                                                                                                public final boolean onTouch(View view3, MotionEvent motionEvent) {
                                                                                                                                    AbstractActivityC0312i abstractActivityC0312i2 = abstractActivityC0312i;
                                                                                                                                    final SettingsFragment settingsFragment2 = settingsFragment;
                                                                                                                                    settingsFragment2.getClass();
                                                                                                                                    try {
                                                                                                                                        if (motionEvent.getAction() == 0) {
                                                                                                                                            int x2 = (int) motionEvent.getX();
                                                                                                                                            int y2 = (int) motionEvent.getY();
                                                                                                                                            int[] iArr = new int[2];
                                                                                                                                            view3.getLocationOnScreen(iArr);
                                                                                                                                            final int x3 = iArr[0] + ((int) motionEvent.getX());
                                                                                                                                            final int y3 = iArr[1] + ((int) motionEvent.getY());
                                                                                                                                            settingsFragment2.f2352W.f2423u.setText("当前选择监测屏幕坐标: (" + x3 + ", " + y3 + ")");
                                                                                                                                            settingsFragment2.f2355Z.setText("选择坐标，3秒后自动确认: (" + x3 + ", " + y3 + ")");
                                                                                                                                            FrameLayout frameLayout2 = settingsFragment2.f2353X;
                                                                                                                                            if (frameLayout2 != null) {
                                                                                                                                                settingsFragment2.f2352W.f2421s.removeView(frameLayout2);
                                                                                                                                            }
                                                                                                                                            FrameLayout frameLayout3 = new FrameLayout(abstractActivityC0312i2);
                                                                                                                                            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(40, 40);
                                                                                                                                            layoutParams2.leftMargin = x2 - 20;
                                                                                                                                            layoutParams2.topMargin = y2 - 20;
                                                                                                                                            frameLayout3.setLayoutParams(layoutParams2);
                                                                                                                                            View view4 = new View(abstractActivityC0312i2);
                                                                                                                                            view4.setBackgroundColor(SupportMenu.CATEGORY_MASK);
                                                                                                                                            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, 4);
                                                                                                                                            layoutParams3.gravity = 16;
                                                                                                                                            frameLayout3.addView(view4, layoutParams3);
                                                                                                                                            View view5 = new View(abstractActivityC0312i2);
                                                                                                                                            view5.setBackgroundColor(SupportMenu.CATEGORY_MASK);
                                                                                                                                            FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(4, -1);
                                                                                                                                            layoutParams4.gravity = 1;
                                                                                                                                            frameLayout3.addView(view5, layoutParams4);
                                                                                                                                            settingsFragment2.f2352W.f2421s.addView(frameLayout3);
                                                                                                                                            settingsFragment2.f2353X = frameLayout3;
                                                                                                                                            c cVar = settingsFragment2.f2357c0;
                                                                                                                                            Handler handler = settingsFragment2.b0;
                                                                                                                                            if (cVar != null) {
                                                                                                                                                handler.removeCallbacks(cVar);
                                                                                                                                            }
                                                                                                                                            ?? r12 = new Runnable() { // from class: h1.c
                                                                                                                                                @Override // java.lang.Runnable
                                                                                                                                                public final void run() {
                                                                                                                                                    SettingsFragment settingsFragment3 = settingsFragment2;
                                                                                                                                                    FrameLayout frameLayout4 = settingsFragment3.f2353X;
                                                                                                                                                    if (frameLayout4 != null) {
                                                                                                                                                        settingsFragment3.f2352W.f2421s.removeView(frameLayout4);
                                                                                                                                                        settingsFragment3.f2353X = null;
                                                                                                                                                    }
                                                                                                                                                    View view6 = settingsFragment3.f2354Y;
                                                                                                                                                    if (view6 != null) {
                                                                                                                                                        settingsFragment3.f2352W.f2421s.removeView(view6);
                                                                                                                                                        settingsFragment3.f2354Y = null;
                                                                                                                                                    }
                                                                                                                                                    TextView textView4 = settingsFragment3.f2355Z;
                                                                                                                                                    if (textView4 != null) {
                                                                                                                                                        settingsFragment3.f2352W.f2421s.removeView(textView4);
                                                                                                                                                        settingsFragment3.f2355Z = null;
                                                                                                                                                    }
                                                                                                                                                    settingsFragment3.f2352W.f2421s.setVisibility(8);
                                                                                                                                                    SharedPreferences.Editor editorEdit = settingsFragment3.f2356a0.f2311a.edit();
                                                                                                                                                    int i32 = x3;
                                                                                                                                                    editorEdit.putInt("MonitorTargetX", i32).apply();
                                                                                                                                                    SharedPreferences.Editor editorEdit2 = settingsFragment3.f2356a0.f2311a.edit();
                                                                                                                                                    int i4 = y3;
                                                                                                                                                    editorEdit2.putInt("MonitorTargetY", i4).apply();
                                                                                                                                                    t.f(1, App.f2309k.getApplicationContext(), "设置坐标成功(" + i32 + "," + i4 + ")");
                                                                                                                                                }
                                                                                                                                            };
                                                                                                                                            settingsFragment2.f2357c0 = r12;
                                                                                                                                            handler.postDelayed(r12, 3000L);
                                                                                                                                        }
                                                                                                                                    } catch (Exception unused) {
                                                                                                                                    }
                                                                                                                                    return true;
                                                                                                                                }
                                                                                                                            });
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        break;
                                                                                                                    default:
                                                                                                                        SettingsFragment settingsFragment2 = this.f2794b;
                                                                                                                        settingsFragment2.getClass();
                                                                                                                        try {
                                                                                                                            long j2 = Long.parseLong(settingsFragment2.f2352W.f2406a.getText().toString().trim());
                                                                                                                            long j3 = Long.parseLong(settingsFragment2.f2352W.h.getText().toString().trim());
                                                                                                                            long j4 = Long.parseLong(settingsFragment2.f2352W.f2407b.getText().toString().trim());
                                                                                                                            long j5 = Long.parseLong(settingsFragment2.f2352W.i.getText().toString().trim());
                                                                                                                            long j6 = Long.parseLong(settingsFragment2.f2352W.f2408c.getText().toString().trim());
                                                                                                                            long j7 = Long.parseLong(settingsFragment2.f2352W.f2412j.getText().toString().trim());
                                                                                                                            long j8 = Long.parseLong(settingsFragment2.f2352W.d.getText().toString().trim());
                                                                                                                            long j9 = Long.parseLong(settingsFragment2.f2352W.f2413k.getText().toString().trim());
                                                                                                                            long j10 = Long.parseLong(settingsFragment2.f2352W.f2409e.getText().toString().trim());
                                                                                                                            long j11 = Long.parseLong(settingsFragment2.f2352W.f2414l.getText().toString().trim());
                                                                                                                            long j12 = Long.parseLong(settingsFragment2.f2352W.f2410f.getText().toString().trim());
                                                                                                                            long j13 = Long.parseLong(settingsFragment2.f2352W.f2415m.getText().toString().trim());
                                                                                                                            long j14 = Long.parseLong(settingsFragment2.f2352W.f2411g.getText().toString().trim());
                                                                                                                            long j15 = Long.parseLong(settingsFragment2.f2352W.f2416n.getText().toString().trim());
                                                                                                                            if (j3 < j2 || j5 < j4 || j7 < j6 || j9 < j8 || j11 < j10 || j13 < j12 || j15 < j14) {
                                                                                                                                t.g("保存失败\n结束时间不能大于开始时间");
                                                                                                                            } else {
                                                                                                                                settingsFragment2.f2356a0.f(1, j2);
                                                                                                                                settingsFragment2.f2356a0.e(1, j3);
                                                                                                                                settingsFragment2.f2356a0.f(2, j4);
                                                                                                                                settingsFragment2.f2356a0.e(2, j5);
                                                                                                                                settingsFragment2.f2356a0.f(3, j6);
                                                                                                                                settingsFragment2.f2356a0.e(3, j7);
                                                                                                                                settingsFragment2.f2356a0.f(4, j8);
                                                                                                                                settingsFragment2.f2356a0.e(4, j9);
                                                                                                                                settingsFragment2.f2356a0.f(5, j10);
                                                                                                                                settingsFragment2.f2356a0.e(5, j11);
                                                                                                                                settingsFragment2.f2356a0.f(6, j12);
                                                                                                                                settingsFragment2.f2356a0.e(6, j13);
                                                                                                                                settingsFragment2.f2356a0.f(8, j14);
                                                                                                                                settingsFragment2.f2356a0.e(8, j15);
                                                                                                                                t.g("保存成功");
                                                                                                                            }
                                                                                                                        } catch (NumberFormatException unused) {
                                                                                                                            t.f(1, App.f2309k.getApplicationContext(), "保存失败,输入数据有误");
                                                                                                                            return;
                                                                                                                        }
                                                                                                                        break;
                                                                                                                }
                                                                                                            }
                                                                                                        });
                                                                                                        this.f2352W.f2406a.setText(String.valueOf(this.f2356a0.b(1, 0L)));
                                                                                                        this.f2352W.h.setText(String.valueOf(this.f2356a0.a(1, 1170000L)));
                                                                                                        this.f2352W.f2407b.setText(String.valueOf(this.f2356a0.b(2, 5000000L)));
                                                                                                        this.f2352W.i.setText(String.valueOf(this.f2356a0.a(2, 5900000L)));
                                                                                                        this.f2352W.f2408c.setText(String.valueOf(this.f2356a0.b(3, 2000000L)));
                                                                                                        this.f2352W.f2412j.setText(String.valueOf(this.f2356a0.a(3, 3200000L)));
                                                                                                        this.f2352W.d.setText(String.valueOf(this.f2356a0.b(4, 3200000L)));
                                                                                                        this.f2352W.f2413k.setText(String.valueOf(this.f2356a0.a(4, 4000000L)));
                                                                                                        this.f2352W.f2409e.setText(String.valueOf(this.f2356a0.b(5, 4000000L)));
                                                                                                        this.f2352W.f2414l.setText(String.valueOf(this.f2356a0.a(5, 4000000L)));
                                                                                                        this.f2352W.f2410f.setText(String.valueOf(this.f2356a0.b(6, 4000000L)));
                                                                                                        this.f2352W.f2415m.setText(String.valueOf(this.f2356a0.a(6, 5000000L)));
                                                                                                        this.f2352W.f2411g.setText(String.valueOf(this.f2356a0.b(8, 5600000L)));
                                                                                                        this.f2352W.f2416n.setText(String.valueOf(this.f2356a0.a(8, 6800000L)));
                                                                                                        this.f2352W.f2420r.setOnCheckedChangeListener(new f1.b(2, this));
                                                                                                        return constraintLayout;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // Y.AbstractComponentCallbacksC0222x
    public final void v() {
        this.f1347D = true;
        this.f2352W = null;
    }
}
