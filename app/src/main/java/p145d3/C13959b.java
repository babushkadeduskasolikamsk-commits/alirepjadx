package p145d3;

import android.database.Cursor;
import android.widget.Filter;

/* renamed from: d3.b */
/* loaded from: classes3.dex */
public class C13959b extends Filter {

    /* renamed from: a */
    public a f41418a;

    /* renamed from: d3.b$a */
    public interface a {
        /* renamed from: a */
        void mo2287a(Cursor cursor);

        /* renamed from: b */
        Cursor mo2288b(CharSequence charSequence);

        /* renamed from: c */
        Cursor mo49428c();

        CharSequence convertToString(Cursor cursor);
    }

    public C13959b(a aVar) {
        this.f41418a = aVar;
    }

    @Override // android.widget.Filter
    public CharSequence convertResultToString(Object obj) {
        return this.f41418a.convertToString((Cursor) obj);
    }

    @Override // android.widget.Filter
    public Filter.FilterResults performFiltering(CharSequence charSequence) {
        Cursor cursorMo2288b = this.f41418a.mo2288b(charSequence);
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (cursorMo2288b != null) {
            filterResults.count = cursorMo2288b.getCount();
            filterResults.values = cursorMo2288b;
            return filterResults;
        }
        filterResults.count = 0;
        filterResults.values = null;
        return filterResults;
    }

    @Override // android.widget.Filter
    public void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        Cursor cursorMo49428c = this.f41418a.mo49428c();
        Object obj = filterResults.values;
        if (obj == null || obj == cursorMo49428c) {
            return;
        }
        this.f41418a.mo2287a((Cursor) obj);
    }
}
