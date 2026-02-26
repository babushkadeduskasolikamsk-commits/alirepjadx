package p315j$.util.stream;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.List;
import p315j$.util.Objects;
import p315j$.util.function.C17086g;

/* renamed from: j$.util.stream.F2 */
/* loaded from: classes2.dex */
public final class C17128F2 extends AbstractC17348x2 {

    /* renamed from: d */
    public ArrayList f49939d;

    @Override // p315j$.util.stream.AbstractC17258f2, p315j$.util.stream.InterfaceC17278j2
    /* renamed from: c */
    public final void mo56346c(long j11) {
        if (j11 >= 2147483639) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.f49939d = j11 >= 0 ? new ArrayList((int) j11) : new ArrayList();
    }

    @Override // p315j$.util.stream.AbstractC17258f2, p315j$.util.stream.InterfaceC17278j2
    public final void end() {
        List list = this.f49939d;
        Comparator comparator = this.f50291b;
        if (list instanceof p315j$.util.List) {
            ((p315j$.util.List) list).sort(comparator);
        } else {
            List.CC.$default$sort(list, comparator);
        }
        long size = this.f49939d.size();
        InterfaceC17278j2 interfaceC17278j2 = this.f50162a;
        interfaceC17278j2.mo56346c(size);
        if (this.f50292c) {
            ArrayList arrayList = this.f49939d;
            int size2 = arrayList.size();
            int i11 = 0;
            while (i11 < size2) {
                Object obj = arrayList.get(i11);
                i11++;
                if (interfaceC17278j2.mo56350e()) {
                    break;
                } else {
                    interfaceC17278j2.m56376n((InterfaceC17278j2) obj);
                }
            }
        } else {
            ArrayList arrayList2 = this.f49939d;
            Objects.requireNonNull(interfaceC17278j2);
            AbstractC16906a.m55930M(arrayList2, new C17086g(interfaceC17278j2, 6));
        }
        interfaceC17278j2.end();
        this.f49939d = null;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void m56376n(Object obj) {
        this.f49939d.add(obj);
    }
}
