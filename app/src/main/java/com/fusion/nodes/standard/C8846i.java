package com.fusion.nodes.standard;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8553a;
import com.fusion.functions.C8682a;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kw.InterfaceC18805o;

/* renamed from: com.fusion.nodes.standard.i */
/* loaded from: classes.dex */
public final class C8846i implements Iterable, KMappedMarker {

    /* renamed from: a */
    public final List f27517a;

    /* renamed from: b */
    public final int f27518b;

    /* renamed from: c */
    public final boolean f27519c;

    /* renamed from: d */
    public final int f27520d;

    /* renamed from: com.fusion.nodes.standard.i$a */
    /* loaded from: classes4.dex */
    public static final class a implements Iterator, KMappedMarker {

        /* renamed from: a */
        public final C8846i f27521a;

        /* renamed from: b */
        public int f27522b;

        public a(C8846i data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.f27521a = data;
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C8847j next() {
            if (this.f27522b >= this.f27521a.m33330l()) {
                throw new NoSuchElementException("No items available");
            }
            C8847j c8847jM33332p = this.f27521a.m33332p(this.f27522b);
            this.f27522b++;
            return c8847jM33332p;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f27522b < this.f27521a.m33330l();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* renamed from: com.fusion.nodes.standard.i$b */
    /* loaded from: classes4.dex */
    public static final class b implements InterfaceC8553a {

        /* renamed from: b */
        public final /* synthetic */ List f27524b;

        public b(List list) {
            this.f27524b = list;
        }

        @Override // com.fusion.InterfaceC8553a
        /* renamed from: a */
        public void mo32444a() {
            List listM33329k = C8846i.this.m33329k();
            List list = this.f27524b;
            int i11 = 0;
            for (Object obj : listM33329k) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                C8844g c8844g = (C8844g) obj;
                InterfaceC18805o.a aVar = (InterfaceC18805o.a) list.get(i11);
                if (aVar != null) {
                    c8844g.m33315l(aVar);
                }
                i11 = i12;
            }
        }
    }

    /* renamed from: com.fusion.nodes.standard.i$c */
    /* loaded from: classes4.dex */
    public static final class c implements InterfaceC18805o.a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC18805o.a f27525a;

        /* renamed from: b */
        public final /* synthetic */ int[] f27526b;

        /* renamed from: c */
        public final /* synthetic */ int f27527c;

        public c(InterfaceC18805o.a aVar, int[] iArr, int i11) {
            this.f27525a = aVar;
            this.f27526b = iArr;
            this.f27527c = i11;
        }
    }

    public C8846i(List parts, int i11) {
        Intrinsics.checkNotNullParameter(parts, "parts");
        this.f27517a = parts;
        this.f27518b = i11;
        List list = parts;
        int iM33311h = 0;
        boolean z11 = true;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (!((C8844g) it.next()).m33305b()) {
                    z11 = false;
                    break;
                }
            }
        }
        this.f27519c = z11;
        Iterator it2 = this.f27517a.iterator();
        while (it2.hasNext()) {
            iM33311h += ((C8844g) it2.next()).m33311h();
        }
        this.f27520d = iM33311h;
    }

    /* renamed from: b */
    public final InterfaceC8553a m33325b(InterfaceC18805o.a observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (!this.f27519c) {
            return null;
        }
        int[] iArrM33326d = m33326d();
        List list = this.f27517a;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i11 = 0;
        for (Object obj : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            c cVar = new c(observer, iArrM33326d, i11);
            List listM33318b = ((C8844g) obj).f27508f.m33318b();
            InterfaceC18805o interfaceC18805o = listM33318b instanceof InterfaceC18805o ? (InterfaceC18805o) listM33318b : null;
            if (interfaceC18805o == null) {
                cVar = null;
            } else {
                interfaceC18805o.mo60504f(cVar);
            }
            arrayList.add(cVar);
            i11 = i12;
        }
        return new b(arrayList);
    }

    /* renamed from: d */
    public final int[] m33326d() {
        int[] iArr = new int[this.f27517a.size()];
        int lastIndex = CollectionsKt.getLastIndex(this.f27517a);
        if (lastIndex >= 0) {
            int i11 = 0;
            int iM33311h = 0;
            while (true) {
                C8844g c8844g = (C8844g) this.f27517a.get(i11);
                iArr[i11] = iM33311h;
                iM33311h += c8844g.m33311h();
                if (i11 == lastIndex) {
                    break;
                }
                i11++;
            }
        }
        return iArr;
    }

    /* renamed from: f */
    public final ViewNodeFactory m33327f(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("Index " + i11 + " can't be negative.");
        }
        int iM33311h = i11;
        for (C8844g c8844g : m33329k()) {
            if (iM33311h < c8844g.m33311h()) {
                return c8844g.m33307d(iM33311h);
            }
            iM33311h -= c8844g.m33311h();
        }
        throw new IllegalArgumentException("Index " + i11 + " is invalid. Parts: " + CollectionsKt.joinToString$default(m33329k(), null, null, null, 0, null, LazyListData$partOf$1.INSTANCE, 31, null));
    }

    /* renamed from: i */
    public final List m33328i(List listAdditions, FusionContext fusionContext) {
        Intrinsics.checkNotNullParameter(listAdditions, "listAdditions");
        Intrinsics.checkNotNullParameter(fusionContext, "fusionContext");
        List<C8845h> list = listAdditions;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i11 = 0;
        int iM32878a = 0;
        int i12 = -1;
        for (C8845h c8845h : list) {
            if (i12 == c8845h.m33324b()) {
                iM32878a += c8845h.m33323a().m32878a();
            } else {
                i11 += iM32878a;
                int iM33324b = c8845h.m33324b();
                i12 = iM33324b;
                iM32878a = c8845h.m33323a().m32878a();
            }
            arrayList.add(new C8682a(m33333q(c8845h.m33324b(), fusionContext) + i11 + c8845h.m33323a().m32879b(), c8845h.m33323a().m32878a()));
        }
        return arrayList;
    }

    public final boolean isEmpty() {
        return this.f27520d == 0;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new a(this);
    }

    /* renamed from: k */
    public final List m33329k() {
        return this.f27517a;
    }

    /* renamed from: l */
    public final int m33330l() {
        return this.f27520d;
    }

    /* renamed from: o */
    public final boolean m33331o(C8846i other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (this.f27518b != other.f27518b || this.f27517a.size() != other.f27517a.size()) {
            return false;
        }
        int lastIndex = CollectionsKt.getLastIndex(this.f27517a);
        if (lastIndex < 0) {
            return true;
        }
        for (int i11 = 0; ((C8844g) this.f27517a.get(i11)).m33312i((C8844g) other.f27517a.get(i11)); i11++) {
            if (i11 == lastIndex) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: p */
    public final C8847j m33332p(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("Index " + i11 + " can't be negative.");
        }
        int iM33311h = i11;
        for (C8844g c8844g : m33329k()) {
            if (iM33311h < c8844g.m33311h()) {
                return c8844g.m33314k(iM33311h);
            }
            iM33311h -= c8844g.m33311h();
        }
        throw new IllegalArgumentException("Index " + i11 + " is invalid. Parts: " + CollectionsKt.joinToString$default(m33329k(), null, null, null, 0, null, LazyListData$partOf$1.INSTANCE, 31, null));
    }

    /* renamed from: q */
    public final int m33333q(int i11, FusionContext fusionContext) {
        Intrinsics.checkNotNullParameter(fusionContext, "fusionContext");
        int iM33311h = 0;
        for (C8844g c8844g : this.f27517a) {
            if (c8844g.m33310g() == i11 && c8844g.m33308e() == fusionContext) {
                break;
            }
            iM33311h += c8844g.m33311h();
        }
        return iM33311h;
    }

    public /* synthetic */ C8846i(List list, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i12 & 2) != 0 ? -1 : i11);
    }
}
