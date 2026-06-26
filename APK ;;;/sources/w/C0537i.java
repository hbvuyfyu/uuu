package w;

import android.view.ViewGroup;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: renamed from: w.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0537i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f4233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f4234c;
    public final C0538j d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m f4235e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public HashMap f4236f;

    public C0537i() {
        l lVar = new l();
        lVar.f4307a = 0;
        lVar.f4308b = 0;
        lVar.f4309c = 1.0f;
        lVar.d = Float.NaN;
        this.f4233b = lVar;
        k kVar = new k();
        kVar.f4301a = -1;
        kVar.f4302b = 0;
        kVar.f4303c = -1;
        kVar.d = Float.NaN;
        kVar.f4304e = Float.NaN;
        kVar.f4305f = Float.NaN;
        kVar.f4306g = -1;
        kVar.h = null;
        kVar.i = -1;
        this.f4234c = kVar;
        C0538j c0538j = new C0538j();
        c0538j.f4263a = false;
        c0538j.d = -1;
        c0538j.f4269e = -1;
        c0538j.f4271f = -1.0f;
        c0538j.f4273g = true;
        c0538j.h = -1;
        c0538j.i = -1;
        c0538j.f4277j = -1;
        c0538j.f4279k = -1;
        c0538j.f4281l = -1;
        c0538j.f4283m = -1;
        c0538j.f4285n = -1;
        c0538j.f4287o = -1;
        c0538j.f4289p = -1;
        c0538j.f4290q = -1;
        c0538j.f4291r = -1;
        c0538j.f4292s = -1;
        c0538j.f4293t = -1;
        c0538j.f4294u = -1;
        c0538j.f4295v = -1;
        c0538j.f4296w = 0.5f;
        c0538j.f4297x = 0.5f;
        c0538j.f4298y = null;
        c0538j.f4299z = -1;
        c0538j.f4238A = 0;
        c0538j.f4239B = 0.0f;
        c0538j.f4240C = -1;
        c0538j.f4241D = -1;
        c0538j.f4242E = -1;
        c0538j.f4243F = 0;
        c0538j.G = 0;
        c0538j.f4244H = 0;
        c0538j.f4245I = 0;
        c0538j.f4246J = 0;
        c0538j.f4247K = 0;
        c0538j.f4248L = 0;
        c0538j.f4249M = Integer.MIN_VALUE;
        c0538j.f4250N = Integer.MIN_VALUE;
        c0538j.f4251O = Integer.MIN_VALUE;
        c0538j.f4252P = Integer.MIN_VALUE;
        c0538j.f4253Q = Integer.MIN_VALUE;
        c0538j.f4254R = Integer.MIN_VALUE;
        c0538j.f4255S = Integer.MIN_VALUE;
        c0538j.f4256T = -1.0f;
        c0538j.f4257U = -1.0f;
        c0538j.f4258V = 0;
        c0538j.f4259W = 0;
        c0538j.f4260X = 0;
        c0538j.f4261Y = 0;
        c0538j.f4262Z = 0;
        c0538j.f4264a0 = 0;
        c0538j.b0 = 0;
        c0538j.f4267c0 = 0;
        c0538j.f4268d0 = 1.0f;
        c0538j.f4270e0 = 1.0f;
        c0538j.f4272f0 = -1;
        c0538j.f4274g0 = 0;
        c0538j.f4275h0 = -1;
        c0538j.f4282l0 = false;
        c0538j.f4284m0 = false;
        c0538j.f4286n0 = true;
        c0538j.f4288o0 = 0;
        this.d = c0538j;
        m mVar = new m();
        mVar.f4311a = 0.0f;
        mVar.f4312b = 0.0f;
        mVar.f4313c = 0.0f;
        mVar.d = 1.0f;
        mVar.f4314e = 1.0f;
        mVar.f4315f = Float.NaN;
        mVar.f4316g = Float.NaN;
        mVar.h = -1;
        mVar.i = 0.0f;
        mVar.f4317j = 0.0f;
        mVar.f4318k = 0.0f;
        mVar.f4319l = false;
        mVar.f4320m = 0.0f;
        this.f4235e = mVar;
        this.f4236f = new HashMap();
    }

    public final void a(C0533e c0533e) {
        C0538j c0538j = this.d;
        c0533e.f4181e = c0538j.h;
        c0533e.f4183f = c0538j.i;
        c0533e.f4185g = c0538j.f4277j;
        c0533e.h = c0538j.f4279k;
        c0533e.i = c0538j.f4281l;
        c0533e.f4189j = c0538j.f4283m;
        c0533e.f4191k = c0538j.f4285n;
        c0533e.f4193l = c0538j.f4287o;
        c0533e.f4195m = c0538j.f4289p;
        c0533e.f4197n = c0538j.f4290q;
        c0533e.f4199o = c0538j.f4291r;
        c0533e.f4205s = c0538j.f4292s;
        c0533e.f4206t = c0538j.f4293t;
        c0533e.f4207u = c0538j.f4294u;
        c0533e.f4208v = c0538j.f4295v;
        ((ViewGroup.MarginLayoutParams) c0533e).leftMargin = c0538j.f4243F;
        ((ViewGroup.MarginLayoutParams) c0533e).rightMargin = c0538j.G;
        ((ViewGroup.MarginLayoutParams) c0533e).topMargin = c0538j.f4244H;
        ((ViewGroup.MarginLayoutParams) c0533e).bottomMargin = c0538j.f4245I;
        c0533e.f4150A = c0538j.f4254R;
        c0533e.f4151B = c0538j.f4253Q;
        c0533e.f4210x = c0538j.f4250N;
        c0533e.f4212z = c0538j.f4252P;
        c0533e.f4154E = c0538j.f4296w;
        c0533e.f4155F = c0538j.f4297x;
        c0533e.f4201p = c0538j.f4299z;
        c0533e.f4203q = c0538j.f4238A;
        c0533e.f4204r = c0538j.f4239B;
        c0533e.G = c0538j.f4298y;
        c0533e.f4168T = c0538j.f4240C;
        c0533e.f4169U = c0538j.f4241D;
        c0533e.f4157I = c0538j.f4256T;
        c0533e.f4156H = c0538j.f4257U;
        c0533e.f4159K = c0538j.f4259W;
        c0533e.f4158J = c0538j.f4258V;
        c0533e.f4171W = c0538j.f4282l0;
        c0533e.f4172X = c0538j.f4284m0;
        c0533e.f4160L = c0538j.f4260X;
        c0533e.f4161M = c0538j.f4261Y;
        c0533e.f4164P = c0538j.f4262Z;
        c0533e.f4165Q = c0538j.f4264a0;
        c0533e.f4162N = c0538j.b0;
        c0533e.f4163O = c0538j.f4267c0;
        c0533e.f4166R = c0538j.f4268d0;
        c0533e.f4167S = c0538j.f4270e0;
        c0533e.f4170V = c0538j.f4242E;
        c0533e.f4178c = c0538j.f4271f;
        c0533e.f4175a = c0538j.d;
        c0533e.f4177b = c0538j.f4269e;
        ((ViewGroup.MarginLayoutParams) c0533e).width = c0538j.f4265b;
        ((ViewGroup.MarginLayoutParams) c0533e).height = c0538j.f4266c;
        String str = c0538j.f4280k0;
        if (str != null) {
            c0533e.f4173Y = str;
        }
        c0533e.f4174Z = c0538j.f4288o0;
        c0533e.setMarginStart(c0538j.f4247K);
        c0533e.setMarginEnd(c0538j.f4246J);
        c0533e.a();
    }

    public final Object clone() {
        C0537i c0537i = new C0537i();
        C0538j c0538j = c0537i.d;
        c0538j.getClass();
        C0538j c0538j2 = this.d;
        c0538j.f4263a = c0538j2.f4263a;
        c0538j.f4265b = c0538j2.f4265b;
        c0538j.f4266c = c0538j2.f4266c;
        c0538j.d = c0538j2.d;
        c0538j.f4269e = c0538j2.f4269e;
        c0538j.f4271f = c0538j2.f4271f;
        c0538j.f4273g = c0538j2.f4273g;
        c0538j.h = c0538j2.h;
        c0538j.i = c0538j2.i;
        c0538j.f4277j = c0538j2.f4277j;
        c0538j.f4279k = c0538j2.f4279k;
        c0538j.f4281l = c0538j2.f4281l;
        c0538j.f4283m = c0538j2.f4283m;
        c0538j.f4285n = c0538j2.f4285n;
        c0538j.f4287o = c0538j2.f4287o;
        c0538j.f4289p = c0538j2.f4289p;
        c0538j.f4290q = c0538j2.f4290q;
        c0538j.f4291r = c0538j2.f4291r;
        c0538j.f4292s = c0538j2.f4292s;
        c0538j.f4293t = c0538j2.f4293t;
        c0538j.f4294u = c0538j2.f4294u;
        c0538j.f4295v = c0538j2.f4295v;
        c0538j.f4296w = c0538j2.f4296w;
        c0538j.f4297x = c0538j2.f4297x;
        c0538j.f4298y = c0538j2.f4298y;
        c0538j.f4299z = c0538j2.f4299z;
        c0538j.f4238A = c0538j2.f4238A;
        c0538j.f4239B = c0538j2.f4239B;
        c0538j.f4240C = c0538j2.f4240C;
        c0538j.f4241D = c0538j2.f4241D;
        c0538j.f4242E = c0538j2.f4242E;
        c0538j.f4243F = c0538j2.f4243F;
        c0538j.G = c0538j2.G;
        c0538j.f4244H = c0538j2.f4244H;
        c0538j.f4245I = c0538j2.f4245I;
        c0538j.f4246J = c0538j2.f4246J;
        c0538j.f4247K = c0538j2.f4247K;
        c0538j.f4248L = c0538j2.f4248L;
        c0538j.f4249M = c0538j2.f4249M;
        c0538j.f4250N = c0538j2.f4250N;
        c0538j.f4251O = c0538j2.f4251O;
        c0538j.f4252P = c0538j2.f4252P;
        c0538j.f4253Q = c0538j2.f4253Q;
        c0538j.f4254R = c0538j2.f4254R;
        c0538j.f4255S = c0538j2.f4255S;
        c0538j.f4256T = c0538j2.f4256T;
        c0538j.f4257U = c0538j2.f4257U;
        c0538j.f4258V = c0538j2.f4258V;
        c0538j.f4259W = c0538j2.f4259W;
        c0538j.f4260X = c0538j2.f4260X;
        c0538j.f4261Y = c0538j2.f4261Y;
        c0538j.f4262Z = c0538j2.f4262Z;
        c0538j.f4264a0 = c0538j2.f4264a0;
        c0538j.b0 = c0538j2.b0;
        c0538j.f4267c0 = c0538j2.f4267c0;
        c0538j.f4268d0 = c0538j2.f4268d0;
        c0538j.f4270e0 = c0538j2.f4270e0;
        c0538j.f4272f0 = c0538j2.f4272f0;
        c0538j.f4274g0 = c0538j2.f4274g0;
        c0538j.f4275h0 = c0538j2.f4275h0;
        c0538j.f4280k0 = c0538j2.f4280k0;
        int[] iArr = c0538j2.f4276i0;
        if (iArr == null || c0538j2.f4278j0 != null) {
            c0538j.f4276i0 = null;
        } else {
            c0538j.f4276i0 = Arrays.copyOf(iArr, iArr.length);
        }
        c0538j.f4278j0 = c0538j2.f4278j0;
        c0538j.f4282l0 = c0538j2.f4282l0;
        c0538j.f4284m0 = c0538j2.f4284m0;
        c0538j.f4286n0 = c0538j2.f4286n0;
        c0538j.f4288o0 = c0538j2.f4288o0;
        k kVar = c0537i.f4234c;
        kVar.getClass();
        k kVar2 = this.f4234c;
        kVar2.getClass();
        kVar.f4301a = kVar2.f4301a;
        kVar.f4303c = kVar2.f4303c;
        kVar.f4304e = kVar2.f4304e;
        kVar.d = kVar2.d;
        l lVar = c0537i.f4233b;
        l lVar2 = this.f4233b;
        lVar.f4307a = lVar2.f4307a;
        lVar.f4309c = lVar2.f4309c;
        lVar.d = lVar2.d;
        lVar.f4308b = lVar2.f4308b;
        m mVar = c0537i.f4235e;
        mVar.getClass();
        m mVar2 = this.f4235e;
        mVar2.getClass();
        mVar.f4311a = mVar2.f4311a;
        mVar.f4312b = mVar2.f4312b;
        mVar.f4313c = mVar2.f4313c;
        mVar.d = mVar2.d;
        mVar.f4314e = mVar2.f4314e;
        mVar.f4315f = mVar2.f4315f;
        mVar.f4316g = mVar2.f4316g;
        mVar.h = mVar2.h;
        mVar.i = mVar2.i;
        mVar.f4317j = mVar2.f4317j;
        mVar.f4318k = mVar2.f4318k;
        mVar.f4319l = mVar2.f4319l;
        mVar.f4320m = mVar2.f4320m;
        c0537i.f4232a = this.f4232a;
        return c0537i;
    }
}
