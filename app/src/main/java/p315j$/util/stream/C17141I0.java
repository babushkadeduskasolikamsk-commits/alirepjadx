package p315j$.util.stream;

import java.util.Collection;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.Collection;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.I0 */
/* loaded from: classes2.dex */
public final class C17141I0 implements InterfaceC17121E0 {

    /* renamed from: a */
    public final Collection f49963a;

    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: i */
    public final /* synthetic */ InterfaceC17121E0 mo56368i(long j11, long j12, IntFunction intFunction) {
        return AbstractC17327t1.m56511V(this, j11, j12, intFunction);
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: o */
    public final /* synthetic */ int mo56371o() {
        return 0;
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: a */
    public final InterfaceC17121E0 mo56360a(int i11) {
        throw new IndexOutOfBoundsException();
    }

    public C17141I0(Collection collection) {
        this.f49963a = collection;
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    public final Spliterator spliterator() {
        Collection collection = this.f49963a;
        return (collection instanceof p315j$.util.Collection ? ((p315j$.util.Collection) collection).stream() : Collection.CC.$default$stream(collection)).spliterator();
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: k */
    public final void mo56369k(Object[] objArr, int i11) {
        Iterator it = this.f49963a.iterator();
        while (it.hasNext()) {
            objArr[i11] = it.next();
            i11++;
        }
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    /* renamed from: m */
    public final Object[] mo56370m(IntFunction intFunction) {
        java.util.Collection collection = this.f49963a;
        return collection.toArray((Object[]) intFunction.apply(collection.size()));
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    public final long count() {
        return this.f49963a.size();
    }

    @Override // p315j$.util.stream.InterfaceC17121E0
    public final void forEach(Consumer consumer) {
        AbstractC16906a.m55930M(this.f49963a, consumer);
    }

    public final String toString() {
        return String.format("CollectionNode[%d][%s]", Integer.valueOf(this.f49963a.size()), this.f49963a);
    }
}
