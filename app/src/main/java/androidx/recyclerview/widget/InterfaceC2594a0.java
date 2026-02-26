package androidx.recyclerview.widget;

import android.util.SparseArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.recyclerview.widget.a0 */
/* loaded from: classes3.dex */
public interface InterfaceC2594a0 {

    /* renamed from: androidx.recyclerview.widget.a0$a */
    public static class a implements InterfaceC2594a0 {

        /* renamed from: a */
        public SparseArray f9322a = new SparseArray();

        /* renamed from: b */
        public int f9323b = 0;

        /* renamed from: androidx.recyclerview.widget.a0$a$a, reason: collision with other inner class name */
        public class C23507a implements c {

            /* renamed from: a */
            public SparseIntArray f9324a = new SparseIntArray(1);

            /* renamed from: b */
            public SparseIntArray f9325b = new SparseIntArray(1);

            /* renamed from: c */
            public final C2610q f9326c;

            public C23507a(C2610q c2610q) {
                this.f9326c = c2610q;
            }

            @Override // androidx.recyclerview.widget.InterfaceC2594a0.c
            /* renamed from: a */
            public int mo12267a(int i11) {
                int iIndexOfKey = this.f9325b.indexOfKey(i11);
                if (iIndexOfKey >= 0) {
                    return this.f9325b.valueAt(iIndexOfKey);
                }
                throw new IllegalStateException("requested global type " + i11 + " does not belong to the adapter:" + this.f9326c.f9529c);
            }

            @Override // androidx.recyclerview.widget.InterfaceC2594a0.c
            /* renamed from: b */
            public int mo12268b(int i11) {
                int iIndexOfKey = this.f9324a.indexOfKey(i11);
                if (iIndexOfKey > -1) {
                    return this.f9324a.valueAt(iIndexOfKey);
                }
                int iM12266c = a.this.m12266c(this.f9326c);
                this.f9324a.put(i11, iM12266c);
                this.f9325b.put(iM12266c, i11);
                return iM12266c;
            }
        }

        @Override // androidx.recyclerview.widget.InterfaceC2594a0
        /* renamed from: a */
        public C2610q mo12264a(int i11) {
            C2610q c2610q = (C2610q) this.f9322a.get(i11);
            if (c2610q != null) {
                return c2610q;
            }
            throw new IllegalArgumentException("Cannot find the wrapper for global view type " + i11);
        }

        @Override // androidx.recyclerview.widget.InterfaceC2594a0
        /* renamed from: b */
        public c mo12265b(C2610q c2610q) {
            return new C23507a(c2610q);
        }

        /* renamed from: c */
        public int m12266c(C2610q c2610q) {
            int i11 = this.f9323b;
            this.f9323b = i11 + 1;
            this.f9322a.put(i11, c2610q);
            return i11;
        }
    }

    /* renamed from: androidx.recyclerview.widget.a0$b */
    public static class b implements InterfaceC2594a0 {

        /* renamed from: a */
        public SparseArray f9328a = new SparseArray();

        /* renamed from: androidx.recyclerview.widget.a0$b$a */
        public class a implements c {

            /* renamed from: a */
            public final C2610q f9329a;

            public a(C2610q c2610q) {
                this.f9329a = c2610q;
            }

            @Override // androidx.recyclerview.widget.InterfaceC2594a0.c
            /* renamed from: a */
            public int mo12267a(int i11) {
                return i11;
            }

            @Override // androidx.recyclerview.widget.InterfaceC2594a0.c
            /* renamed from: b */
            public int mo12268b(int i11) {
                List arrayList = (List) b.this.f9328a.get(i11);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    b.this.f9328a.put(i11, arrayList);
                }
                if (!arrayList.contains(this.f9329a)) {
                    arrayList.add(this.f9329a);
                }
                return i11;
            }
        }

        @Override // androidx.recyclerview.widget.InterfaceC2594a0
        /* renamed from: a */
        public C2610q mo12264a(int i11) {
            List list = (List) this.f9328a.get(i11);
            if (list != null && !list.isEmpty()) {
                return (C2610q) list.get(0);
            }
            throw new IllegalArgumentException("Cannot find the wrapper for global view type " + i11);
        }

        @Override // androidx.recyclerview.widget.InterfaceC2594a0
        /* renamed from: b */
        public c mo12265b(C2610q c2610q) {
            return new a(c2610q);
        }
    }

    /* renamed from: androidx.recyclerview.widget.a0$c */
    public interface c {
        /* renamed from: a */
        int mo12267a(int i11);

        /* renamed from: b */
        int mo12268b(int i11);
    }

    /* renamed from: a */
    C2610q mo12264a(int i11);

    /* renamed from: b */
    c mo12265b(C2610q c2610q);
}
