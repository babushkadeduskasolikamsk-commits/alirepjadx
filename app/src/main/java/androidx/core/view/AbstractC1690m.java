package androidx.core.view;

import android.view.Menu;
import android.view.MenuItem;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.sequences.Sequence;

/* renamed from: androidx.core.view.m */
/* loaded from: classes3.dex */
public abstract class AbstractC1690m {

    /* renamed from: androidx.core.view.m$a */
    public static final class a implements Sequence {

        /* renamed from: a */
        public final /* synthetic */ Menu f6417a;

        public a(Menu menu) {
            this.f6417a = menu;
        }

        @Override // kotlin.sequences.Sequence
        public Iterator iterator() {
            return AbstractC1690m.m7658b(this.f6417a);
        }
    }

    /* renamed from: androidx.core.view.m$b */
    public static final class b implements Iterator, KMutableIterator {

        /* renamed from: a */
        public int f6418a;

        /* renamed from: b */
        public final /* synthetic */ Menu f6419b;

        public b(Menu menu) {
            this.f6419b = menu;
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MenuItem next() {
            Menu menu = this.f6419b;
            int i11 = this.f6418a;
            this.f6418a = i11 + 1;
            MenuItem item = menu.getItem(i11);
            if (item != null) {
                return item;
            }
            throw new IndexOutOfBoundsException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6418a < this.f6419b.size();
        }

        @Override // java.util.Iterator
        public void remove() {
            Unit unit;
            Menu menu = this.f6419b;
            int i11 = this.f6418a - 1;
            this.f6418a = i11;
            MenuItem item = menu.getItem(i11);
            if (item != null) {
                menu.removeItem(item.getItemId());
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                throw new IndexOutOfBoundsException();
            }
        }
    }

    /* renamed from: a */
    public static final Sequence m7657a(Menu menu) {
        return new a(menu);
    }

    /* renamed from: b */
    public static final Iterator m7658b(Menu menu) {
        return new b(menu);
    }
}
