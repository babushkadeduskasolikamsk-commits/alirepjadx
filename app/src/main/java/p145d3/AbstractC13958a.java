package p145d3;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import p145d3.C13959b;

/* renamed from: d3.a */
/* loaded from: classes3.dex */
public abstract class AbstractC13958a extends BaseAdapter implements Filterable, C13959b.a {

    /* renamed from: a */
    public boolean f41408a;

    /* renamed from: b */
    public boolean f41409b;

    /* renamed from: c */
    public Cursor f41410c;

    /* renamed from: d */
    public Context f41411d;

    /* renamed from: e */
    public int f41412e;

    /* renamed from: f */
    public a f41413f;

    /* renamed from: g */
    public DataSetObserver f41414g;

    /* renamed from: h */
    public C13959b f41415h;

    /* renamed from: d3.a$a */
    public class a extends ContentObserver {
        public a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z11) {
            AbstractC13958a.this.m49431h();
        }
    }

    /* renamed from: d3.a$b */
    public class b extends DataSetObserver {
        public b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            AbstractC13958a abstractC13958a = AbstractC13958a.this;
            abstractC13958a.f41408a = true;
            abstractC13958a.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            AbstractC13958a abstractC13958a = AbstractC13958a.this;
            abstractC13958a.f41408a = false;
            abstractC13958a.notifyDataSetInvalidated();
        }
    }

    public AbstractC13958a(Context context, Cursor cursor, boolean z11) {
        m49429e(context, cursor, z11 ? 1 : 2);
    }

    /* renamed from: a */
    public void mo2287a(Cursor cursor) {
        Cursor cursorM49432i = m49432i(cursor);
        if (cursorM49432i != null) {
            cursorM49432i.close();
        }
    }

    @Override // p145d3.C13959b.a
    /* renamed from: c */
    public Cursor mo49428c() {
        return this.f41410c;
    }

    public abstract CharSequence convertToString(Cursor cursor);

    /* renamed from: d */
    public abstract void mo2289d(View view, Context context, Cursor cursor);

    /* renamed from: e */
    public void m49429e(Context context, Cursor cursor, int i11) {
        if ((i11 & 1) == 1) {
            i11 |= 2;
            this.f41409b = true;
        } else {
            this.f41409b = false;
        }
        boolean z11 = cursor != null;
        this.f41410c = cursor;
        this.f41408a = z11;
        this.f41411d = context;
        this.f41412e = z11 ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i11 & 2) == 2) {
            this.f41413f = new a();
            this.f41414g = new b();
        } else {
            this.f41413f = null;
            this.f41414g = null;
        }
        if (z11) {
            a aVar = this.f41413f;
            if (aVar != null) {
                cursor.registerContentObserver(aVar);
            }
            DataSetObserver dataSetObserver = this.f41414g;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    /* renamed from: f */
    public abstract View mo49430f(Context context, Cursor cursor, ViewGroup viewGroup);

    /* renamed from: g */
    public abstract View mo2290g(Context context, Cursor cursor, ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f41408a || (cursor = this.f41410c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i11, View view, ViewGroup viewGroup) {
        if (!this.f41408a) {
            return null;
        }
        this.f41410c.moveToPosition(i11);
        if (view == null) {
            view = mo49430f(this.f41411d, this.f41410c, viewGroup);
        }
        mo2289d(view, this.f41411d, this.f41410c);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f41415h == null) {
            this.f41415h = new C13959b(this);
        }
        return this.f41415h;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i11) {
        Cursor cursor;
        if (!this.f41408a || (cursor = this.f41410c) == null) {
            return null;
        }
        cursor.moveToPosition(i11);
        return this.f41410c;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i11) {
        Cursor cursor;
        if (this.f41408a && (cursor = this.f41410c) != null && cursor.moveToPosition(i11)) {
            return this.f41410c.getLong(this.f41412e);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i11, View view, ViewGroup viewGroup) {
        if (!this.f41408a) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (this.f41410c.moveToPosition(i11)) {
            if (view == null) {
                view = mo2290g(this.f41411d, this.f41410c, viewGroup);
            }
            mo2289d(view, this.f41411d, this.f41410c);
            return view;
        }
        throw new IllegalStateException("couldn't move cursor to position " + i11);
    }

    /* renamed from: h */
    public void m49431h() {
        Cursor cursor;
        if (!this.f41409b || (cursor = this.f41410c) == null || cursor.isClosed()) {
            return;
        }
        this.f41408a = this.f41410c.requery();
    }

    /* renamed from: i */
    public Cursor m49432i(Cursor cursor) {
        Cursor cursor2 = this.f41410c;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            a aVar = this.f41413f;
            if (aVar != null) {
                cursor2.unregisterContentObserver(aVar);
            }
            DataSetObserver dataSetObserver = this.f41414g;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f41410c = cursor;
        if (cursor == null) {
            this.f41412e = -1;
            this.f41408a = false;
            notifyDataSetInvalidated();
            return cursor2;
        }
        a aVar2 = this.f41413f;
        if (aVar2 != null) {
            cursor.registerContentObserver(aVar2);
        }
        DataSetObserver dataSetObserver2 = this.f41414g;
        if (dataSetObserver2 != null) {
            cursor.registerDataSetObserver(dataSetObserver2);
        }
        this.f41412e = cursor.getColumnIndexOrThrow("_id");
        this.f41408a = true;
        notifyDataSetChanged();
        return cursor2;
    }
}
