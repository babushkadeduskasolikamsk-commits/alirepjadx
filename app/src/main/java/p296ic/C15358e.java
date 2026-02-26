package p296ic;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: ic.e */
/* loaded from: classes4.dex */
public class C15358e {

    /* renamed from: a */
    public Set f45425a = m53407b();

    /* renamed from: b */
    public Map f45426b = m53406a();

    /* renamed from: a */
    public final Map m53406a() {
        HashMap map = new HashMap();
        C15356c c15356c = new C15356c();
        map.put(c15356c.mo53405a(), c15356c);
        C15365l c15365l = new C15365l();
        map.put(c15365l.mo53405a(), c15365l);
        C15361h c15361h = new C15361h();
        map.put(c15361h.m53409a(), c15361h);
        C15362i c15362i = new C15362i();
        map.put(c15362i.m53410a(), c15362i);
        C15363j c15363j = new C15363j();
        map.put(c15363j.m53411a(), c15363j);
        C15364k c15364k = new C15364k();
        map.put(c15364k.m53412a(), c15364k);
        C15355b c15355b = new C15355b();
        map.put(c15355b.m53404a(), c15355b);
        C15366m c15366m = new C15366m();
        map.put(c15366m.m53413a(), c15366m);
        return map;
    }

    /* renamed from: b */
    public final Set m53407b() {
        HashSet hashSet = new HashSet();
        hashSet.add("mtop.platform");
        hashSet.add("mtop.appVersion");
        hashSet.add("device.channel");
        hashSet.add("service.crowd");
        return hashSet;
    }
}
