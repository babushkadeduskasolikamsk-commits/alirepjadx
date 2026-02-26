package com.google.android.gms.internal.auth;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.gms.internal.auth.c2 */
/* loaded from: classes5.dex */
public final class C8988c2 extends AbstractC9012g2 {

    /* renamed from: c */
    public static final Class f28621c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    public /* synthetic */ C8988c2(AbstractC8982b2 abstractC8982b2) {
        super(null);
    }

    @Override // com.google.android.gms.internal.auth.AbstractC9012g2
    /* renamed from: a */
    public final void mo34398a(Object obj, long j11) {
        Object objUnmodifiableList;
        List list = (List) AbstractC9068q3.m34499f(obj, j11);
        if (list instanceof InterfaceC8976a2) {
            objUnmodifiableList = ((InterfaceC8976a2) list).mo34366e();
        } else {
            if (f28621c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof InterfaceC9102x2) && (list instanceof InterfaceC9096w1)) {
                InterfaceC9096w1 interfaceC9096w1 = (InterfaceC9096w1) list;
                if (interfaceC9096w1.mo34588c()) {
                    interfaceC9096w1.zzb();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        AbstractC9068q3.m34509p(obj, j11, objUnmodifiableList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.auth.AbstractC9012g2
    /* renamed from: b */
    public final void mo34399b(Object obj, Object obj2, long j11) {
        C9111z1 c9111z1;
        List list = (List) AbstractC9068q3.m34499f(obj2, j11);
        int size = list.size();
        List listMo34589n = (List) AbstractC9068q3.m34499f(obj, j11);
        if (listMo34589n.isEmpty()) {
            listMo34589n = listMo34589n instanceof InterfaceC8976a2 ? new C9111z1(size) : ((listMo34589n instanceof InterfaceC9102x2) && (listMo34589n instanceof InterfaceC9096w1)) ? ((InterfaceC9096w1) listMo34589n).mo34589n(size) : new ArrayList(size);
            AbstractC9068q3.m34509p(obj, j11, listMo34589n);
        } else {
            if (f28621c.isAssignableFrom(listMo34589n.getClass())) {
                ArrayList arrayList = new ArrayList(listMo34589n.size() + size);
                arrayList.addAll(listMo34589n);
                AbstractC9068q3.m34509p(obj, j11, arrayList);
                c9111z1 = arrayList;
            } else if (listMo34589n instanceof C9043l3) {
                C9111z1 c9111z12 = new C9111z1(listMo34589n.size() + size);
                c9111z12.addAll(c9111z12.size(), (C9043l3) listMo34589n);
                AbstractC9068q3.m34509p(obj, j11, c9111z12);
                c9111z1 = c9111z12;
            } else if ((listMo34589n instanceof InterfaceC9102x2) && (listMo34589n instanceof InterfaceC9096w1)) {
                InterfaceC9096w1 interfaceC9096w1 = (InterfaceC9096w1) listMo34589n;
                if (!interfaceC9096w1.mo34588c()) {
                    listMo34589n = interfaceC9096w1.mo34589n(listMo34589n.size() + size);
                    AbstractC9068q3.m34509p(obj, j11, listMo34589n);
                }
            }
            listMo34589n = c9111z1;
        }
        int size2 = listMo34589n.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            listMo34589n.addAll(list);
        }
        if (size2 > 0) {
            list = listMo34589n;
        }
        AbstractC9068q3.m34509p(obj, j11, list);
    }
}
