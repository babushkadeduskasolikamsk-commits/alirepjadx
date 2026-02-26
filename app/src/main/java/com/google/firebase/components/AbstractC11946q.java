package com.google.firebase.components;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: com.google.firebase.components.q */
/* loaded from: classes.dex */
public abstract class AbstractC11946q {

    /* renamed from: com.google.firebase.components.q$b */
    public static class b {

        /* renamed from: a */
        public final C11932c f36105a;

        /* renamed from: b */
        public final Set f36106b = new HashSet();

        /* renamed from: c */
        public final Set f36107c = new HashSet();

        public b(C11932c c11932c) {
            this.f36105a = c11932c;
        }

        /* renamed from: a */
        public void m43031a(b bVar) {
            this.f36106b.add(bVar);
        }

        /* renamed from: b */
        public void m43032b(b bVar) {
            this.f36107c.add(bVar);
        }

        /* renamed from: c */
        public C11932c m43033c() {
            return this.f36105a;
        }

        /* renamed from: d */
        public Set m43034d() {
            return this.f36106b;
        }

        /* renamed from: e */
        public boolean m43035e() {
            return this.f36106b.isEmpty();
        }

        /* renamed from: f */
        public boolean m43036f() {
            return this.f36107c.isEmpty();
        }

        /* renamed from: g */
        public void m43037g(b bVar) {
            this.f36107c.remove(bVar);
        }
    }

    /* renamed from: com.google.firebase.components.q$c */
    public static class c {

        /* renamed from: a */
        public final Qualified f36108a;

        /* renamed from: b */
        public final boolean f36109b;

        public boolean equals(Object obj) {
            if (obj instanceof c) {
                c cVar = (c) obj;
                if (cVar.f36108a.equals(this.f36108a) && cVar.f36109b == this.f36109b) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((this.f36108a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f36109b).hashCode();
        }

        public c(Qualified qualified, boolean z11) {
            this.f36108a = qualified;
            this.f36109b = z11;
        }
    }

    /* renamed from: a */
    public static void m43028a(List list) {
        Set<b> setM43030c = m43030c(list);
        Set setM43029b = m43029b(setM43030c);
        int i11 = 0;
        while (!setM43029b.isEmpty()) {
            b bVar = (b) setM43029b.iterator().next();
            setM43029b.remove(bVar);
            i11++;
            for (b bVar2 : bVar.m43034d()) {
                bVar2.m43037g(bVar);
                if (bVar2.m43036f()) {
                    setM43029b.add(bVar2);
                }
            }
        }
        if (i11 == list.size()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (b bVar3 : setM43030c) {
            if (!bVar3.m43036f() && !bVar3.m43035e()) {
                arrayList.add(bVar3.m43033c());
            }
        }
        throw new DependencyCycleException(arrayList);
    }

    /* renamed from: b */
    public static Set m43029b(Set set) {
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar.m43036f()) {
                hashSet.add(bVar);
            }
        }
        return hashSet;
    }

    /* renamed from: c */
    public static Set m43030c(List list) {
        Set<b> set;
        HashMap map = new HashMap(list.size());
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                Iterator it2 = map.values().iterator();
                while (it2.hasNext()) {
                    for (b bVar : (Set) it2.next()) {
                        for (C11947r c11947r : bVar.m43033c().m42977g()) {
                            if (c11947r.m43051e() && (set = (Set) map.get(new c(c11947r.m43049c(), c11947r.m43053g()))) != null) {
                                for (b bVar2 : set) {
                                    bVar.m43031a(bVar2);
                                    bVar2.m43032b(bVar);
                                }
                            }
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                Iterator it3 = map.values().iterator();
                while (it3.hasNext()) {
                    hashSet.addAll((Set) it3.next());
                }
                return hashSet;
            }
            C11932c c11932c = (C11932c) it.next();
            b bVar3 = new b(c11932c);
            for (Qualified qualified : c11932c.m42980j()) {
                c cVar = new c(qualified, !c11932c.m42984p());
                if (!map.containsKey(cVar)) {
                    map.put(cVar, new HashSet());
                }
                Set set2 = (Set) map.get(cVar);
                if (!set2.isEmpty() && !cVar.f36109b) {
                    throw new IllegalArgumentException(String.format("Multiple components provide %s.", qualified));
                }
                set2.add(bVar3);
            }
        }
    }
}
