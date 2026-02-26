package p641u9;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import java.util.List;

/* renamed from: u9.a */
/* loaded from: classes4.dex */
public abstract class AbstractC22057a extends BaseAdapter {

    /* renamed from: a */
    public List f65542a = new ArrayList();

    /* renamed from: b */
    public LayoutInflater f65543b;

    /* renamed from: c */
    public Context f65544c;

    public AbstractC22057a(Context context) {
        this.f65544c = context;
        try {
            this.f65543b = (LayoutInflater) context.getSystemService("layout_inflater");
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m70314a(Object obj) {
        m70315b(obj, true);
    }

    /* renamed from: b */
    public void m70315b(Object obj, boolean z11) {
        this.f65542a.add(obj);
        if (z11) {
            notifyDataSetChanged();
        }
    }

    /* renamed from: c */
    public void m70316c(boolean z11) {
        this.f65542a.clear();
        if (z11) {
            notifyDataSetChanged();
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f65542a.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i11) {
        if (i11 < this.f65542a.size()) {
            return this.f65542a.get(i11);
        }
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i11) {
        return i11;
    }
}
