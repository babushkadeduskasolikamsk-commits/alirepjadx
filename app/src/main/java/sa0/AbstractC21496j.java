package sa0;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: sa0.j */
/* loaded from: classes3.dex */
public abstract class AbstractC21496j {

    /* renamed from: sa0.j$a */
    public static final class a implements Iterator, KMappedMarker {

        /* renamed from: a */
        public int f63749a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC21492f f63750b;

        public a(InterfaceC21492f interfaceC21492f) {
            this.f63750b = interfaceC21492f;
            this.f63749a = interfaceC21492f.mo68982d();
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC21492f next() {
            InterfaceC21492f interfaceC21492f = this.f63750b;
            int iMo68982d = interfaceC21492f.mo68982d();
            int i11 = this.f63749a;
            this.f63749a = i11 - 1;
            return interfaceC21492f.mo68985g(iMo68982d - i11);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f63749a > 0;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* renamed from: sa0.j$b */
    /* loaded from: classes6.dex */
    public static final class b implements Iterator, KMappedMarker {

        /* renamed from: a */
        public int f63751a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC21492f f63752b;

        public b(InterfaceC21492f interfaceC21492f) {
            this.f63752b = interfaceC21492f;
            this.f63751a = interfaceC21492f.mo68982d();
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String next() {
            InterfaceC21492f interfaceC21492f = this.f63752b;
            int iMo68982d = interfaceC21492f.mo68982d();
            int i11 = this.f63751a;
            this.f63751a = i11 - 1;
            return interfaceC21492f.mo68983e(iMo68982d - i11);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f63751a > 0;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* renamed from: sa0.j$c */
    public static final class c implements Iterable, KMappedMarker {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC21492f f63753a;

        public c(InterfaceC21492f interfaceC21492f) {
            this.f63753a = interfaceC21492f;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return new a(this.f63753a);
        }
    }

    /* renamed from: sa0.j$d */
    /* loaded from: classes6.dex */
    public static final class d implements Iterable, KMappedMarker {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC21492f f63754a;

        public d(InterfaceC21492f interfaceC21492f) {
            this.f63754a = interfaceC21492f;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return new b(this.f63754a);
        }
    }

    /* renamed from: a */
    public static final Iterable m68997a(InterfaceC21492f interfaceC21492f) {
        Intrinsics.checkNotNullParameter(interfaceC21492f, "<this>");
        return new c(interfaceC21492f);
    }

    /* renamed from: b */
    public static final Iterable m68998b(InterfaceC21492f interfaceC21492f) {
        Intrinsics.checkNotNullParameter(interfaceC21492f, "<this>");
        return new d(interfaceC21492f);
    }
}
