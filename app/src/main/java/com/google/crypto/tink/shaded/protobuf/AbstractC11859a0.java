package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.AbstractC11909w;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.crypto.tink.shaded.protobuf.a0 */
/* loaded from: classes.dex */
public abstract class AbstractC11859a0 {

    /* renamed from: a */
    public static final AbstractC11859a0 f35858a;

    /* renamed from: b */
    public static final AbstractC11859a0 f35859b;

    /* renamed from: com.google.crypto.tink.shaded.protobuf.a0$b */
    public static final class b extends AbstractC11859a0 {

        /* renamed from: c */
        public static final Class f35860c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

        public b() {
            super();
        }

        /* renamed from: f */
        public static List m42326f(Object obj, long j11) {
            return (List) AbstractC11878g1.m42478G(obj, j11);
        }

        /* renamed from: g */
        public static List m42327g(Object obj, long j11, int i11) {
            List listM42326f = m42326f(obj, j11);
            if (listM42326f.isEmpty()) {
                List c11913y = listM42326f instanceof InterfaceC11915z ? new C11913y(i11) : ((listM42326f instanceof InterfaceC11902s0) && (listM42326f instanceof AbstractC11909w.d)) ? ((AbstractC11909w.d) listM42326f).mo42827a(i11) : new ArrayList(i11);
                AbstractC11878g1.m42494W(obj, j11, c11913y);
                return c11913y;
            }
            if (f35860c.isAssignableFrom(listM42326f.getClass())) {
                ArrayList arrayList = new ArrayList(listM42326f.size() + i11);
                arrayList.addAll(listM42326f);
                AbstractC11878g1.m42494W(obj, j11, arrayList);
                return arrayList;
            }
            if (listM42326f instanceof C11875f1) {
                C11913y c11913y2 = new C11913y(listM42326f.size() + i11);
                c11913y2.addAll((C11875f1) listM42326f);
                AbstractC11878g1.m42494W(obj, j11, c11913y2);
                return c11913y2;
            }
            if ((listM42326f instanceof InterfaceC11902s0) && (listM42326f instanceof AbstractC11909w.d)) {
                AbstractC11909w.d dVar = (AbstractC11909w.d) listM42326f;
                if (!dVar.mo42337j()) {
                    AbstractC11909w.d dVarMo42827a = dVar.mo42827a(listM42326f.size() + i11);
                    AbstractC11878g1.m42494W(obj, j11, dVarMo42827a);
                    return dVarMo42827a;
                }
            }
            return listM42326f;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11859a0
        /* renamed from: c */
        public void mo42323c(Object obj, long j11) {
            Object objUnmodifiableList;
            List list = (List) AbstractC11878g1.m42478G(obj, j11);
            if (list instanceof InterfaceC11915z) {
                objUnmodifiableList = ((InterfaceC11915z) list).getUnmodifiableView();
            } else {
                if (f35860c.isAssignableFrom(list.getClass())) {
                    return;
                }
                if ((list instanceof InterfaceC11902s0) && (list instanceof AbstractC11909w.d)) {
                    AbstractC11909w.d dVar = (AbstractC11909w.d) list;
                    if (dVar.mo42337j()) {
                        dVar.mo42336h();
                        return;
                    }
                    return;
                }
                objUnmodifiableList = Collections.unmodifiableList(list);
            }
            AbstractC11878g1.m42494W(obj, j11, objUnmodifiableList);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11859a0
        /* renamed from: d */
        public void mo42324d(Object obj, Object obj2, long j11) {
            List listM42326f = m42326f(obj2, j11);
            List listM42327g = m42327g(obj, j11, listM42326f.size());
            int size = listM42327g.size();
            int size2 = listM42326f.size();
            if (size > 0 && size2 > 0) {
                listM42327g.addAll(listM42326f);
            }
            if (size > 0) {
                listM42326f = listM42327g;
            }
            AbstractC11878g1.m42494W(obj, j11, listM42326f);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11859a0
        /* renamed from: e */
        public List mo42325e(Object obj, long j11) {
            return m42327g(obj, j11, 10);
        }
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.a0$c */
    public static final class c extends AbstractC11859a0 {
        public c() {
            super();
        }

        /* renamed from: f */
        public static AbstractC11909w.d m42328f(Object obj, long j11) {
            return (AbstractC11909w.d) AbstractC11878g1.m42478G(obj, j11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11859a0
        /* renamed from: c */
        public void mo42323c(Object obj, long j11) {
            m42328f(obj, j11).mo42336h();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11859a0
        /* renamed from: d */
        public void mo42324d(Object obj, Object obj2, long j11) {
            AbstractC11909w.d dVarM42328f = m42328f(obj, j11);
            AbstractC11909w.d dVarM42328f2 = m42328f(obj2, j11);
            int size = dVarM42328f.size();
            int size2 = dVarM42328f2.size();
            if (size > 0 && size2 > 0) {
                if (!dVarM42328f.mo42337j()) {
                    dVarM42328f = dVarM42328f.mo42827a(size2 + size);
                }
                dVarM42328f.addAll(dVarM42328f2);
            }
            if (size > 0) {
                dVarM42328f2 = dVarM42328f;
            }
            AbstractC11878g1.m42494W(obj, j11, dVarM42328f2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC11859a0
        /* renamed from: e */
        public List mo42325e(Object obj, long j11) {
            AbstractC11909w.d dVarM42328f = m42328f(obj, j11);
            if (dVarM42328f.mo42337j()) {
                return dVarM42328f;
            }
            int size = dVarM42328f.size();
            AbstractC11909w.d dVarMo42827a = dVarM42328f.mo42827a(size == 0 ? 10 : size * 2);
            AbstractC11878g1.m42494W(obj, j11, dVarMo42827a);
            return dVarMo42827a;
        }
    }

    static {
        f35858a = new b();
        f35859b = new c();
    }

    /* renamed from: a */
    public static AbstractC11859a0 m42321a() {
        return f35858a;
    }

    /* renamed from: b */
    public static AbstractC11859a0 m42322b() {
        return f35859b;
    }

    /* renamed from: c */
    public abstract void mo42323c(Object obj, long j11);

    /* renamed from: d */
    public abstract void mo42324d(Object obj, Object obj2, long j11);

    /* renamed from: e */
    public abstract List mo42325e(Object obj, long j11);

    public AbstractC11859a0() {
    }
}
