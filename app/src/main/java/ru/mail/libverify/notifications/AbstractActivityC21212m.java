package ru.mail.libverify.notifications;

import android.database.DataSetObserver;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ListAdapter;
import android.widget.ListView;
import gf0.AbstractC14830d;
import gf0.AbstractC14833g;
import ru.mail.libverify.p574i.AbstractActivityC21143a;
import zf0.AbstractC23402a;

/* renamed from: ru.mail.libverify.notifications.m */
/* loaded from: classes6.dex */
public abstract class AbstractActivityC21212m extends AbstractActivityC21143a {

    /* renamed from: C */
    public AbstractC23402a f63003C;

    /* renamed from: D */
    public ListView f63004D;

    /* renamed from: E */
    public int f63005E = 0;

    /* renamed from: F */
    public final DataSetObserver f63006F = new a();

    /* renamed from: ru.mail.libverify.notifications.m$a */
    public class a extends DataSetObserver {
        public a() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            AbstractC23402a abstractC23402a;
            super.onChanged();
            AbstractActivityC21212m.this.invalidateOptionsMenu();
            AbstractActivityC21212m abstractActivityC21212m = AbstractActivityC21212m.this;
            if (abstractActivityC21212m.f63004D == null || (abstractC23402a = abstractActivityC21212m.f63003C) == null) {
                return;
            }
            if (abstractActivityC21212m.f63005E != 0) {
                int count = abstractC23402a.getCount();
                AbstractActivityC21212m abstractActivityC21212m2 = AbstractActivityC21212m.this;
                int i11 = abstractActivityC21212m2.f63005E;
                if (count >= i11) {
                    abstractActivityC21212m2.f63004D.setSelection(i11);
                    AbstractActivityC21212m.this.f63005E = 0;
                    return;
                }
            }
            AbstractActivityC21212m abstractActivityC21212m3 = AbstractActivityC21212m.this;
            if (abstractActivityC21212m3.f63005E == 0 && abstractActivityC21212m3.f63003C.isEmpty()) {
                AbstractActivityC21212m abstractActivityC21212m4 = AbstractActivityC21212m.this;
                abstractActivityC21212m4.f63005E = abstractActivityC21212m4.f63004D.getFirstVisiblePosition();
            }
        }
    }

    /* renamed from: l2 */
    public final void m68218l2(ListView listView, AbstractC23402a abstractC23402a) {
        this.f63003C = abstractC23402a;
        this.f63004D = listView;
        abstractC23402a.mo74072b(this.f63005E);
        this.f63004D.setAdapter((ListAdapter) abstractC23402a);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.f63005E = bundle.getInt("list_position");
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(AbstractC14833g.f43835a, menu);
        MenuItem menuItemFindItem = menu.findItem(AbstractC14830d.f43814b);
        AbstractC23402a abstractC23402a = this.f63003C;
        if (abstractC23402a == null || abstractC23402a.getCount() == 0) {
            menuItemFindItem.setEnabled(false);
            menuItemFindItem.setVisible(false);
        } else {
            menuItemFindItem.setEnabled(true);
            menuItemFindItem.setVisible(true);
        }
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ListView listView = this.f63004D;
        if (listView != null) {
            listView.setAdapter((ListAdapter) null);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        AbstractC23402a abstractC23402a = this.f63003C;
        if (abstractC23402a != null) {
            abstractC23402a.unregisterDataSetObserver(this.f63006F);
            this.f63003C.mo74073c();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        AbstractC23402a abstractC23402a = this.f63003C;
        if (abstractC23402a != null) {
            abstractC23402a.registerDataSetObserver(this.f63006F);
            this.f63003C.mo74071a();
        }
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ListView listView = this.f63004D;
        if (listView != null) {
            int firstVisiblePosition = listView.getFirstVisiblePosition();
            this.f63005E = firstVisiblePosition;
            bundle.putInt("list_position", firstVisiblePosition);
        }
    }
}
