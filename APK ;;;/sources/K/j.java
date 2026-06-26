package k;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f3022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3023b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3024c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LayoutInflater f3025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3026f;

    public j(m mVar, LayoutInflater layoutInflater, boolean z2, int i) {
        this.d = z2;
        this.f3025e = layoutInflater;
        this.f3022a = mVar;
        this.f3026f = i;
        a();
    }

    public final void a() {
        m mVar = this.f3022a;
        o oVar = mVar.f3046v;
        if (oVar != null) {
            mVar.i();
            ArrayList arrayList = mVar.f3034j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((o) arrayList.get(i)) == oVar) {
                    this.f3023b = i;
                    return;
                }
            }
        }
        this.f3023b = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final o getItem(int i) {
        ArrayList arrayListL;
        m mVar = this.f3022a;
        if (this.d) {
            mVar.i();
            arrayListL = mVar.f3034j;
        } else {
            arrayListL = mVar.l();
        }
        int i2 = this.f3023b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (o) arrayListL.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayListL;
        m mVar = this.f3022a;
        if (this.d) {
            mVar.i();
            arrayListL = mVar.f3034j;
        } else {
            arrayListL = mVar.l();
        }
        return this.f3023b < 0 ? arrayListL.size() : arrayListL.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        boolean z2 = false;
        if (view == null) {
            view = this.f3025e.inflate(this.f3026f, viewGroup, false);
        }
        int i2 = getItem(i).f3056b;
        int i3 = i - 1;
        int i4 = i3 >= 0 ? getItem(i3).f3056b : i2;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.f3022a.m() && i2 != i4) {
            z2 = true;
        }
        listMenuItemView.setGroupDividerEnabled(z2);
        z zVar = (z) view;
        if (this.f3024c) {
            listMenuItemView.setForceShowIcon(true);
        }
        zVar.a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
