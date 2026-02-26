package zd0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;

/* renamed from: zd0.b */
/* loaded from: classes3.dex */
public final class C23396b {

    /* renamed from: b */
    public static final a f69719b = new a(null);

    /* renamed from: c */
    public static final Map f69720c = new LinkedHashMap();

    /* renamed from: d */
    public static final Map f69721d = new LinkedHashMap();

    /* renamed from: a */
    public final String f69722a;

    /* renamed from: zd0.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: zd0.b$b */
    public static final class b {

        /* renamed from: a */
        public final String f69723a;

        /* renamed from: b */
        public final Object f69724b;

        /* renamed from: c */
        public final Set f69725c;

        public b(String key, Object params) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(params, "params");
            this.f69723a = key;
            this.f69724b = params;
            this.f69725c = new LinkedHashSet();
        }

        /* renamed from: a */
        public final String m74054a() {
            return this.f69723a;
        }

        /* renamed from: b */
        public final Object m74055b() {
            return this.f69724b;
        }

        /* renamed from: c */
        public final void m74056c(InterfaceC23395a handler) {
            Intrinsics.checkNotNullParameter(handler, "handler");
            if (this.f69725c.contains(handler.getId())) {
                return;
            }
            handler.onEvent(this.f69724b);
            this.f69725c.add(handler.getId());
        }
    }

    /* renamed from: zd0.b$c */
    public static final class c implements InterfaceC23395a {

        /* renamed from: a */
        public final InterfaceC23395a f69726a;

        /* renamed from: b */
        public boolean f69727b;

        public c(InterfaceC23395a handler) {
            Intrinsics.checkNotNullParameter(handler, "handler");
            this.f69726a = handler;
        }

        @Override // zd0.InterfaceC23395a
        /* renamed from: a */
        public KClass mo698a() {
            return this.f69726a.mo698a();
        }

        @Override // zd0.InterfaceC23395a
        /* renamed from: b */
        public String mo699b() {
            return this.f69726a.mo699b();
        }

        /* renamed from: c */
        public final boolean m74057c() {
            return this.f69727b;
        }

        @Override // zd0.InterfaceC23395a
        public String getId() {
            return this.f69726a.getId();
        }

        @Override // zd0.InterfaceC23395a
        public String getKey() {
            return this.f69726a.getKey();
        }

        @Override // zd0.InterfaceC23395a
        public void onEvent(@NotNull Object params) {
            Intrinsics.checkNotNullParameter(params, "params");
            if (this.f69727b) {
                return;
            }
            this.f69726a.onEvent(params);
            this.f69727b = true;
        }
    }

    public C23396b(String mixerId) {
        Intrinsics.checkNotNullParameter(mixerId, "mixerId");
        this.f69722a = mixerId;
    }

    /* renamed from: d */
    public static /* synthetic */ Object m74044d(C23396b c23396b, String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        return c23396b.m74049c(str, str2);
    }

    /* renamed from: g */
    public static /* synthetic */ void m74045g(C23396b c23396b, String str, Object obj, String str2, int i11, Object obj2) {
        if ((i11 & 4) != 0) {
            str2 = null;
        }
        c23396b.m74051f(str, obj, str2);
    }

    /* renamed from: i */
    public static /* synthetic */ void m74046i(C23396b c23396b, InterfaceC23395a interfaceC23395a, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        if ((i11 & 4) != 0) {
            z12 = false;
        }
        c23396b.m74052h(interfaceC23395a, z11, z12);
    }

    /* renamed from: a */
    public final void m74047a() {
        f69720c.put(this.f69722a, new LinkedHashMap());
    }

    /* renamed from: b */
    public final String m74048b() {
        return this.f69722a;
    }

    /* renamed from: c */
    public final Object m74049c(String key, String str) {
        b bVar;
        Intrinsics.checkNotNullParameter(key, "key");
        if (str == null || str.length() <= 0) {
            str = this.f69722a;
        }
        Map map = (Map) f69720c.get(str);
        Object objM74055b = (map == null || (bVar = (b) map.get(key)) == null) ? null : bVar.m74055b();
        if (objM74055b == null) {
            return null;
        }
        return objM74055b;
    }

    /* renamed from: e */
    public final InterfaceC23395a m74050e(InterfaceC23395a interfaceC23395a) {
        return new c(interfaceC23395a);
    }

    /* renamed from: f */
    public final void m74051f(String key, Object params, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(params, "params");
        b bVar = new b(key, params);
        if (str == null || str.length() <= 0) {
            str = this.f69722a;
        }
        Map map = f69720c;
        Object linkedHashMap = map.get(str);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
            map.put(str, linkedHashMap);
        }
        ((Map) linkedHashMap).put(bVar.m74054a(), bVar);
        Map map2 = (Map) f69721d.get(str);
        Map map3 = map2 != null ? (Map) map2.get(key) : null;
        if (map3 != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = map3.entrySet().iterator();
            while (it.hasNext()) {
                InterfaceC23395a interfaceC23395a = (InterfaceC23395a) ((Map.Entry) it.next()).getValue();
                if (interfaceC23395a.mo698a().isInstance(bVar.m74055b())) {
                    Intrinsics.checkNotNull(interfaceC23395a, "null cannot be cast to non-null type ru.aliexpress.mixer.events.Handler<TParams of ru.aliexpress.mixer.events.MixerEventsController.sendEvent$lambda$1>");
                } else {
                    interfaceC23395a = null;
                }
                if (interfaceC23395a != null) {
                    arrayList.add(interfaceC23395a);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                bVar.m74056c((InterfaceC23395a) it2.next());
            }
        }
        if (map3 != null) {
            ArrayList arrayList2 = new ArrayList(map3.size());
            Iterator it3 = map3.entrySet().iterator();
            while (it3.hasNext()) {
                arrayList2.add((InterfaceC23395a) ((Map.Entry) it3.next()).getValue());
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : arrayList2) {
                if (obj instanceof c) {
                    arrayList3.add(obj);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : arrayList3) {
                if (((c) obj2).m74057c()) {
                    arrayList4.add(obj2);
                }
            }
            Iterator it4 = arrayList4.iterator();
            while (it4.hasNext()) {
                m74053j((c) it4.next());
            }
        }
    }

    /* renamed from: h */
    public final void m74052h(InterfaceC23395a handler, boolean z11, boolean z12) {
        String strMo699b;
        b bVar;
        Intrinsics.checkNotNullParameter(handler, "handler");
        String strMo699b2 = handler.mo699b();
        if ((strMo699b2 != null && strMo699b2.length() == 0) || (strMo699b = handler.mo699b()) == null) {
            strMo699b = this.f69722a;
        }
        Map map = f69721d;
        Object linkedHashMap = map.get(strMo699b);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
            map.put(strMo699b, linkedHashMap);
        }
        Map map2 = (Map) linkedHashMap;
        String key = handler.getKey();
        Object linkedHashMap2 = map2.get(key);
        if (linkedHashMap2 == null) {
            linkedHashMap2 = new LinkedHashMap();
            map2.put(key, linkedHashMap2);
        }
        ((Map) linkedHashMap2).put(handler.getId(), z12 ? m74050e(handler) : handler);
        Map map3 = (Map) f69720c.get(strMo699b);
        if (!z11 || map3 == null || (bVar = (b) map3.get(handler.getKey())) == null) {
            return;
        }
        if (!handler.mo698a().isInstance(bVar.m74055b())) {
            bVar = null;
        }
        if (bVar != null) {
            bVar.m74056c(handler);
        }
    }

    /* renamed from: j */
    public final void m74053j(InterfaceC23395a handler) {
        Map map;
        Map map2;
        Map map3;
        Intrinsics.checkNotNullParameter(handler, "handler");
        String strMo699b = handler.mo699b();
        String strMo699b2 = (strMo699b == null || strMo699b.length() <= 0) ? this.f69722a : handler.mo699b();
        Map map4 = f69721d;
        Map map5 = (Map) map4.get(strMo699b2);
        if (map5 != null && (map3 = (Map) map5.get(handler.getKey())) != null) {
        }
        Map map6 = (Map) map4.get(strMo699b2);
        if (map6 != null && (map = (Map) map6.get(handler.getKey())) != null && map.isEmpty() && (map2 = (Map) map4.get(strMo699b2)) != null) {
        }
        Map map7 = (Map) map4.get(strMo699b2);
        if (map7 == null || !map7.isEmpty()) {
            return;
        }
        TypeIntrinsics.asMutableMap(map4).remove(strMo699b2);
    }
}
