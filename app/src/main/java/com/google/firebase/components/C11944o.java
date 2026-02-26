package com.google.firebase.components;

import com.google.firebase.components.C11944o;
import d40.InterfaceC13967a;
import h40.InterfaceC15042c;
import h40.InterfaceC15043d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import k40.InterfaceC17675a;
import k40.InterfaceC17676b;
import p030b2.AbstractC3269r;

/* renamed from: com.google.firebase.components.o */
/* loaded from: classes.dex */
public class C11944o implements InterfaceC11934e, InterfaceC13967a {

    /* renamed from: i */
    public static final InterfaceC17676b f36091i = new InterfaceC17676b() { // from class: com.google.firebase.components.k
        @Override // k40.InterfaceC17676b
        public final Object get() {
            return Collections.EMPTY_SET;
        }
    };

    /* renamed from: a */
    public final Map f36092a;

    /* renamed from: b */
    public final Map f36093b;

    /* renamed from: c */
    public final Map f36094c;

    /* renamed from: d */
    public final List f36095d;

    /* renamed from: e */
    public Set f36096e;

    /* renamed from: f */
    public final C11949t f36097f;

    /* renamed from: g */
    public final AtomicReference f36098g;

    /* renamed from: h */
    public final InterfaceC11939j f36099h;

    /* renamed from: com.google.firebase.components.o$b */
    public static final class b {

        /* renamed from: a */
        public final Executor f36100a;

        /* renamed from: b */
        public final List f36101b = new ArrayList();

        /* renamed from: c */
        public final List f36102c = new ArrayList();

        /* renamed from: d */
        public InterfaceC11939j f36103d = InterfaceC11939j.f36084a;

        public b(Executor executor) {
            this.f36100a = executor;
        }

        /* renamed from: a */
        public static /* synthetic */ ComponentRegistrar m43022a(ComponentRegistrar componentRegistrar) {
            return componentRegistrar;
        }

        /* renamed from: b */
        public b m43023b(C11932c c11932c) {
            this.f36102c.add(c11932c);
            return this;
        }

        /* renamed from: c */
        public b m43024c(final ComponentRegistrar componentRegistrar) {
            this.f36101b.add(new InterfaceC17676b() { // from class: com.google.firebase.components.p
                @Override // k40.InterfaceC17676b
                public final Object get() {
                    return C11944o.b.m43022a(componentRegistrar);
                }
            });
            return this;
        }

        /* renamed from: d */
        public b m43025d(Collection collection) {
            this.f36101b.addAll(collection);
            return this;
        }

        /* renamed from: e */
        public C11944o m43026e() {
            return new C11944o(this.f36100a, this.f36101b, this.f36102c, this.f36103d);
        }

        /* renamed from: f */
        public b m43027f(InterfaceC11939j interfaceC11939j) {
            this.f36103d = interfaceC11939j;
            return this;
        }
    }

    /* renamed from: j */
    public static /* synthetic */ Object m43010j(C11944o c11944o, C11932c c11932c) {
        c11944o.getClass();
        return c11932c.m42978h().mo15696a(new C11931b0(c11932c, c11944o));
    }

    /* renamed from: m */
    public static b m43013m(Executor executor) {
        return new b(executor);
    }

    /* renamed from: q */
    public static List m43014q(Iterable iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    @Override // com.google.firebase.components.InterfaceC11934e
    /* renamed from: a */
    public /* synthetic */ Object mo42959a(Class cls) {
        return AbstractC11933d.m42997b(this, cls);
    }

    @Override // com.google.firebase.components.InterfaceC11934e
    /* renamed from: b */
    public synchronized InterfaceC17676b mo42960b(Qualified qualified) {
        AbstractC11929a0.m42957c(qualified, "Null interface requested.");
        return (InterfaceC17676b) this.f36093b.get(qualified);
    }

    @Override // com.google.firebase.components.InterfaceC11934e
    /* renamed from: c */
    public /* synthetic */ Set mo42961c(Qualified qualified) {
        return AbstractC11933d.m43000e(this, qualified);
    }

    @Override // com.google.firebase.components.InterfaceC11934e
    /* renamed from: d */
    public synchronized InterfaceC17676b mo42962d(Qualified qualified) {
        C11951v c11951v = (C11951v) this.f36094c.get(qualified);
        if (c11951v != null) {
            return c11951v;
        }
        return f36091i;
    }

    @Override // com.google.firebase.components.InterfaceC11934e
    /* renamed from: e */
    public /* synthetic */ Object mo42963e(Qualified qualified) {
        return AbstractC11933d.m42996a(this, qualified);
    }

    @Override // com.google.firebase.components.InterfaceC11934e
    /* renamed from: f */
    public /* synthetic */ Set mo42964f(Class cls) {
        return AbstractC11933d.m43001f(this, cls);
    }

    @Override // com.google.firebase.components.InterfaceC11934e
    /* renamed from: g */
    public /* synthetic */ InterfaceC17676b mo42965g(Class cls) {
        return AbstractC11933d.m42999d(this, cls);
    }

    @Override // com.google.firebase.components.InterfaceC11934e
    /* renamed from: h */
    public InterfaceC17675a mo42966h(Qualified qualified) {
        InterfaceC17676b interfaceC17676bMo42960b = mo42960b(qualified);
        return interfaceC17676bMo42960b == null ? C11955z.m43069e() : interfaceC17676bMo42960b instanceof C11955z ? (C11955z) interfaceC17676bMo42960b : C11955z.m43070f(interfaceC17676bMo42960b);
    }

    @Override // com.google.firebase.components.InterfaceC11934e
    /* renamed from: i */
    public /* synthetic */ InterfaceC17675a mo42967i(Class cls) {
        return AbstractC11933d.m42998c(this, cls);
    }

    /* renamed from: n */
    public final void m43015n(List list) {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator it = this.f36095d.iterator();
            while (it.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((InterfaceC17676b) it.next()).get();
                    if (componentRegistrar != null) {
                        list.addAll(this.f36099h.mo43009a(componentRegistrar));
                        it.remove();
                    }
                } catch (InvalidRegistrarException unused) {
                    it.remove();
                }
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Object[] array = ((C11932c) it2.next()).m42980j().toArray();
                int length = array.length;
                int i11 = 0;
                while (true) {
                    if (i11 < length) {
                        Object obj = array[i11];
                        if (obj.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                            if (this.f36096e.contains(obj.toString())) {
                                it2.remove();
                                break;
                            }
                            this.f36096e.add(obj.toString());
                        }
                        i11++;
                    }
                }
            }
            if (this.f36092a.isEmpty()) {
                AbstractC11946q.m43028a(list);
            } else {
                ArrayList arrayList2 = new ArrayList(this.f36092a.keySet());
                arrayList2.addAll(list);
                AbstractC11946q.m43028a(arrayList2);
            }
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                final C11932c c11932c = (C11932c) it3.next();
                this.f36092a.put(c11932c, new C11950u(new InterfaceC17676b() { // from class: com.google.firebase.components.l
                    @Override // k40.InterfaceC17676b
                    public final Object get() {
                        return C11944o.m43010j(this.f36085a, c11932c);
                    }
                }));
            }
            arrayList.addAll(m43020t(list));
            arrayList.addAll(m43021u());
            m43019s();
        }
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            ((Runnable) it4.next()).run();
        }
        m43018r();
    }

    /* renamed from: o */
    public final void m43016o(Map map, boolean z11) {
        for (Map.Entry entry : map.entrySet()) {
            C11932c c11932c = (C11932c) entry.getKey();
            InterfaceC17676b interfaceC17676b = (InterfaceC17676b) entry.getValue();
            if (c11932c.m42982n() || (c11932c.m42983o() && z11)) {
                interfaceC17676b.get();
            }
        }
        this.f36097f.m43058e();
    }

    /* renamed from: p */
    public void m43017p(boolean z11) {
        HashMap map;
        if (AbstractC3269r.m14909a(this.f36098g, null, Boolean.valueOf(z11))) {
            synchronized (this) {
                map = new HashMap(this.f36092a);
            }
            m43016o(map, z11);
        }
    }

    /* renamed from: r */
    public final void m43018r() {
        Boolean bool = (Boolean) this.f36098g.get();
        if (bool != null) {
            m43016o(this.f36092a, bool.booleanValue());
        }
    }

    /* renamed from: s */
    public final void m43019s() {
        for (C11932c c11932c : this.f36092a.keySet()) {
            for (C11947r c11947r : c11932c.m42977g()) {
                if (c11947r.m43053g() && !this.f36094c.containsKey(c11947r.m43049c())) {
                    this.f36094c.put(c11947r.m43049c(), C11951v.m43061b(Collections.EMPTY_SET));
                } else if (this.f36093b.containsKey(c11947r.m43049c())) {
                    continue;
                } else {
                    if (c11947r.m43052f()) {
                        throw new MissingDependencyException(String.format("Unsatisfied dependency for component %s: %s", c11932c, c11947r.m43049c()));
                    }
                    if (!c11947r.m43053g()) {
                        this.f36093b.put(c11947r.m43049c(), C11955z.m43069e());
                    }
                }
            }
        }
    }

    /* renamed from: t */
    public final List m43020t(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C11932c c11932c = (C11932c) it.next();
            if (c11932c.m42984p()) {
                final InterfaceC17676b interfaceC17676b = (InterfaceC17676b) this.f36092a.get(c11932c);
                for (Qualified qualified : c11932c.m42980j()) {
                    if (this.f36093b.containsKey(qualified)) {
                        final C11955z c11955z = (C11955z) ((InterfaceC17676b) this.f36093b.get(qualified));
                        arrayList.add(new Runnable() { // from class: com.google.firebase.components.m
                            @Override // java.lang.Runnable
                            public final void run() {
                                c11955z.m43072g(interfaceC17676b);
                            }
                        });
                    } else {
                        this.f36093b.put(qualified, interfaceC17676b);
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: u */
    public final List m43021u() {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f36092a.entrySet()) {
            C11932c c11932c = (C11932c) entry.getKey();
            if (!c11932c.m42984p()) {
                InterfaceC17676b interfaceC17676b = (InterfaceC17676b) entry.getValue();
                for (Qualified qualified : c11932c.m42980j()) {
                    if (!map.containsKey(qualified)) {
                        map.put(qualified, new HashSet());
                    }
                    ((Set) map.get(qualified)).add(interfaceC17676b);
                }
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            if (this.f36094c.containsKey(entry2.getKey())) {
                final C11951v c11951v = (C11951v) this.f36094c.get(entry2.getKey());
                for (final InterfaceC17676b interfaceC17676b2 : (Set) entry2.getValue()) {
                    arrayList.add(new Runnable() { // from class: com.google.firebase.components.n
                        @Override // java.lang.Runnable
                        public final void run() {
                            c11951v.m43062a(interfaceC17676b2);
                        }
                    });
                }
            } else {
                this.f36094c.put((Qualified) entry2.getKey(), C11951v.m43061b((Collection) entry2.getValue()));
            }
        }
        return arrayList;
    }

    public C11944o(Executor executor, Iterable iterable, Collection collection, InterfaceC11939j interfaceC11939j) {
        this.f36092a = new HashMap();
        this.f36093b = new HashMap();
        this.f36094c = new HashMap();
        this.f36096e = new HashSet();
        this.f36098g = new AtomicReference();
        C11949t c11949t = new C11949t(executor);
        this.f36097f = c11949t;
        this.f36099h = interfaceC11939j;
        ArrayList arrayList = new ArrayList();
        arrayList.add(C11932c.m42976q(c11949t, C11949t.class, InterfaceC15043d.class, InterfaceC15042c.class));
        arrayList.add(C11932c.m42976q(this, InterfaceC13967a.class, new Class[0]));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            C11932c c11932c = (C11932c) it.next();
            if (c11932c != null) {
                arrayList.add(c11932c);
            }
        }
        this.f36095d = m43014q(iterable);
        m43015n(arrayList);
    }
}
