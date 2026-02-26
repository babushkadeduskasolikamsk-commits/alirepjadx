package com.google.protobuf;

import com.google.protobuf.AbstractC12579v;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.protobuf.c0 */
/* loaded from: classes.dex */
public abstract class AbstractC12535c0 {

    /* renamed from: a */
    public static final AbstractC12535c0 f37560a;

    /* renamed from: b */
    public static final AbstractC12535c0 f37561b;

    /* renamed from: com.google.protobuf.c0$b */
    public static final class b extends AbstractC12535c0 {

        /* renamed from: c */
        public static final Class f37562c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

        public b() {
            super();
        }

        /* renamed from: e */
        public static List m45302e(Object obj, long j11) {
            return (List) AbstractC12554i1.m45494G(obj, j11);
        }

        /* renamed from: f */
        public static List m45303f(Object obj, long j11, int i11) {
            List listM45302e = m45302e(obj, j11);
            if (listM45302e.isEmpty()) {
                List c12529a0 = listM45302e instanceof InterfaceC12532b0 ? new C12529a0(i11) : ((listM45302e instanceof InterfaceC12578u0) && (listM45302e instanceof AbstractC12579v.e)) ? ((AbstractC12579v.e) listM45302e).mo45204a(i11) : new ArrayList(i11);
                AbstractC12554i1.m45510W(obj, j11, c12529a0);
                return c12529a0;
            }
            if (f37562c.isAssignableFrom(listM45302e.getClass())) {
                ArrayList arrayList = new ArrayList(listM45302e.size() + i11);
                arrayList.addAll(listM45302e);
                AbstractC12554i1.m45510W(obj, j11, arrayList);
                return arrayList;
            }
            if (listM45302e instanceof C12551h1) {
                C12529a0 c12529a02 = new C12529a0(listM45302e.size() + i11);
                c12529a02.addAll((C12551h1) listM45302e);
                AbstractC12554i1.m45510W(obj, j11, c12529a02);
                return c12529a02;
            }
            if ((listM45302e instanceof InterfaceC12578u0) && (listM45302e instanceof AbstractC12579v.e)) {
                AbstractC12579v.e eVar = (AbstractC12579v.e) listM45302e;
                if (!eVar.mo45207j()) {
                    AbstractC12579v.e eVarMo45204a = eVar.mo45204a(listM45302e.size() + i11);
                    AbstractC12554i1.m45510W(obj, j11, eVarMo45204a);
                    return eVarMo45204a;
                }
            }
            return listM45302e;
        }

        @Override // com.google.protobuf.AbstractC12535c0
        /* renamed from: c */
        public void mo45300c(Object obj, long j11) {
            Object objUnmodifiableList;
            List list = (List) AbstractC12554i1.m45494G(obj, j11);
            if (list instanceof InterfaceC12532b0) {
                objUnmodifiableList = ((InterfaceC12532b0) list).getUnmodifiableView();
            } else {
                if (f37562c.isAssignableFrom(list.getClass())) {
                    return;
                }
                if ((list instanceof InterfaceC12578u0) && (list instanceof AbstractC12579v.e)) {
                    AbstractC12579v.e eVar = (AbstractC12579v.e) list;
                    if (eVar.mo45207j()) {
                        eVar.mo45297h();
                        return;
                    }
                    return;
                }
                objUnmodifiableList = Collections.unmodifiableList(list);
            }
            AbstractC12554i1.m45510W(obj, j11, objUnmodifiableList);
        }

        @Override // com.google.protobuf.AbstractC12535c0
        /* renamed from: d */
        public void mo45301d(Object obj, Object obj2, long j11) {
            List listM45302e = m45302e(obj2, j11);
            List listM45303f = m45303f(obj, j11, listM45302e.size());
            int size = listM45303f.size();
            int size2 = listM45302e.size();
            if (size > 0 && size2 > 0) {
                listM45303f.addAll(listM45302e);
            }
            if (size > 0) {
                listM45302e = listM45303f;
            }
            AbstractC12554i1.m45510W(obj, j11, listM45302e);
        }
    }

    /* renamed from: com.google.protobuf.c0$c */
    public static final class c extends AbstractC12535c0 {
        public c() {
            super();
        }

        /* renamed from: e */
        public static AbstractC12579v.e m45304e(Object obj, long j11) {
            return (AbstractC12579v.e) AbstractC12554i1.m45494G(obj, j11);
        }

        @Override // com.google.protobuf.AbstractC12535c0
        /* renamed from: c */
        public void mo45300c(Object obj, long j11) {
            m45304e(obj, j11).mo45297h();
        }

        @Override // com.google.protobuf.AbstractC12535c0
        /* renamed from: d */
        public void mo45301d(Object obj, Object obj2, long j11) {
            AbstractC12579v.e eVarM45304e = m45304e(obj, j11);
            AbstractC12579v.e eVarM45304e2 = m45304e(obj2, j11);
            int size = eVarM45304e.size();
            int size2 = eVarM45304e2.size();
            if (size > 0 && size2 > 0) {
                if (!eVarM45304e.mo45207j()) {
                    eVarM45304e = eVarM45304e.mo45204a(size2 + size);
                }
                eVarM45304e.addAll(eVarM45304e2);
            }
            if (size > 0) {
                eVarM45304e2 = eVarM45304e;
            }
            AbstractC12554i1.m45510W(obj, j11, eVarM45304e2);
        }
    }

    static {
        f37560a = new b();
        f37561b = new c();
    }

    /* renamed from: a */
    public static AbstractC12535c0 m45298a() {
        return f37560a;
    }

    /* renamed from: b */
    public static AbstractC12535c0 m45299b() {
        return f37561b;
    }

    /* renamed from: c */
    public abstract void mo45300c(Object obj, long j11);

    /* renamed from: d */
    public abstract void mo45301d(Object obj, Object obj2, long j11);

    public AbstractC12535c0() {
    }
}
