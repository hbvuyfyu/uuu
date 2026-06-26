package k;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.camera.com.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3015a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f3016b;

    public h(i iVar) {
        this.f3016b = iVar;
        a();
    }

    public final void a() {
        m mVar = this.f3016b.f3019c;
        o oVar = mVar.f3046v;
        if (oVar != null) {
            mVar.i();
            ArrayList arrayList = mVar.f3034j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((o) arrayList.get(i)) == oVar) {
                    this.f3015a = i;
                    return;
                }
            }
        }
        this.f3015a = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final o getItem(int i) {
        i iVar = this.f3016b;
        m mVar = iVar.f3019c;
        mVar.i();
        ArrayList arrayList = mVar.f3034j;
        iVar.getClass();
        int i2 = this.f3015a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (o) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        i iVar = this.f3016b;
        m mVar = iVar.f3019c;
        mVar.i();
        int size = mVar.f3034j.size();
        iVar.getClass();
        return this.f3015a < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f3016b.f3018b.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((z) view).a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
