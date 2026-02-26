package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* loaded from: classes.dex */
public abstract class ViewGroupKt {

    /* renamed from: androidx.core.view.ViewGroupKt$a */
    public static final class C1646a implements Sequence {

        /* renamed from: a */
        public final /* synthetic */ ViewGroup f6317a;

        public C1646a(ViewGroup viewGroup) {
            this.f6317a = viewGroup;
        }

        @Override // kotlin.sequences.Sequence
        public Iterator iterator() {
            return ViewGroupKt.m7413c(this.f6317a);
        }
    }

    /* renamed from: androidx.core.view.ViewGroupKt$b */
    public static final class C1647b implements Iterator, KMutableIterator {

        /* renamed from: a */
        public int f6318a;

        /* renamed from: b */
        public final /* synthetic */ ViewGroup f6319b;

        public C1647b(ViewGroup viewGroup) {
            this.f6319b = viewGroup;
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public View next() {
            ViewGroup viewGroup = this.f6319b;
            int i11 = this.f6318a;
            this.f6318a = i11 + 1;
            View childAt = viewGroup.getChildAt(i11);
            if (childAt != null) {
                return childAt;
            }
            throw new IndexOutOfBoundsException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6318a < this.f6319b.getChildCount();
        }

        @Override // java.util.Iterator
        public void remove() {
            ViewGroup viewGroup = this.f6319b;
            int i11 = this.f6318a - 1;
            this.f6318a = i11;
            viewGroup.removeViewAt(i11);
        }
    }

    /* renamed from: a */
    public static final Sequence m7411a(ViewGroup viewGroup) {
        return new C1646a(viewGroup);
    }

    /* renamed from: b */
    public static final Sequence m7412b(ViewGroup viewGroup) {
        return SequencesKt.sequence(new ViewGroupKt$descendants$1(viewGroup, null));
    }

    /* renamed from: c */
    public static final Iterator m7413c(ViewGroup viewGroup) {
        return new C1647b(viewGroup);
    }
}
