package p277hs;

import android.text.TextUtils;
import com.alibaba.aliexpress.gundam.ocean.InterfaceC4062d;
import com.alibaba.aliexpress.gundam.ocean.netscene.AbstractC4078f;
import com.alibaba.fastjson.JSON;
import com.aliexpress.module.navigation.service.INavigationService;
import com.aliexpress.service.utils.AbstractC8185d;
import com.aliexpress.service.utils.AbstractC8190i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import nr.C19505a;
import nr.InterfaceC19506b;
import p163dq.C14074a;
import p426n7.AbstractC19397a;
import p532qu.AbstractC20523e;
import p532qu.AbstractC20524f;
import p548r9.AbstractC20694c;
import p654up.InterfaceC22272a;

/* renamed from: hs.b */
/* loaded from: classes.dex */
public class C15198b implements InterfaceC22272a {

    /* renamed from: b */
    public static C15198b f44970b;

    /* renamed from: a */
    public Map f44971a = new HashMap();

    /* renamed from: hs.b$a */
    public class a implements InterfaceC4062d {
        public a() {
        }

        @Override // com.alibaba.aliexpress.gundam.ocean.InterfaceC4062d
        public void onEvent(String str) {
            AbstractC8190i.m30868f("Network.OpCmdManager", "onEvent:" + str, new Object[0]);
            C15199c.m53017o().m53023p(str);
        }
    }

    /* renamed from: hs.b$b */
    public class b implements InterfaceC15197a {
        public b() {
        }

        @Override // p277hs.InterfaceC15197a
        /* renamed from: a */
        public void mo52998a(String str) {
            C15199c.m53017o().m53022n();
        }
    }

    /* renamed from: hs.b$d */
    public class d implements InterfaceC15197a {
        public d() {
        }

        @Override // p277hs.InterfaceC15197a
        /* renamed from: a */
        public void mo52998a(String str) {
            C15199c.m53017o().m53020l();
        }
    }

    /* renamed from: hs.b$e */
    public class e implements InterfaceC15197a {
        public e() {
        }

        @Override // p277hs.InterfaceC15197a
        /* renamed from: a */
        public void mo52998a(String str) {
            C15199c.m53017o().m53019k();
        }
    }

    /* renamed from: hs.b$f */
    public class f implements InterfaceC15197a {
        public f() {
        }

        @Override // p277hs.InterfaceC15197a
        /* renamed from: a */
        public void mo52998a(String str) {
            C15199c.m53017o().m53018j();
        }
    }

    /* renamed from: hs.b$g */
    public class g implements InterfaceC15197a {
        public g() {
        }

        @Override // p277hs.InterfaceC15197a
        /* renamed from: a */
        public void mo52998a(String str) {
            C15199c.m53017o().m53021m();
        }
    }

    /* renamed from: hs.b$h */
    public class h implements AbstractC20524f.a {

        /* renamed from: hs.b$h$a */
        /* loaded from: classes4.dex */
        public class a implements InterfaceC19506b {
            public a() {
            }

            @Override // nr.InterfaceC19506b
            public void onConfigUpdate(String str, Map map) {
                if (map != null) {
                    AbstractC8190i.m30867e("Network.OpCmdManager", "OpCmd onConfigUpdate:" + map, new Object[0]);
                }
                C15198b.this.m53003e(map, true);
            }
        }

        public h() {
        }

        @Override // p532qu.AbstractC20524f.a
        /* renamed from: a */
        public Object mo552a(AbstractC20524f.b bVar) {
            Map mapM62524b = C19505a.m62524b("OpCmd", new a());
            if (mapM62524b != null) {
                AbstractC8190i.m30867e("Network.OpCmdManager", "OpCmd getConfigValue:" + mapM62524b, new Object[0]);
            }
            C15198b.this.m53003e(mapM62524b, false);
            return null;
        }
    }

    /* renamed from: hs.b$i */
    public class i implements AbstractC20524f.a {

        /* renamed from: a */
        public final /* synthetic */ Map f44981a;

        /* renamed from: b */
        public final /* synthetic */ boolean f44982b;

        public i(Map map, boolean z11) {
            this.f44981a = map;
            this.f44982b = z11;
        }

        @Override // p532qu.AbstractC20524f.a
        /* renamed from: a */
        public Object mo552a(AbstractC20524f.b bVar) {
            Map map;
            String str = C14074a.m49734c().get("OpCmd");
            if (str != null) {
                try {
                    map = (Map) JSON.parseObject(str, Map.class);
                } catch (Exception e11) {
                    AbstractC8190i.m30865c("Network.OpCmdManager", e11.toString(), new Object[0]);
                }
            } else {
                map = null;
            }
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : this.f44981a.entrySet()) {
                String str2 = (String) entry.getKey();
                String str3 = (String) entry.getValue();
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                    if (map == null || !map.containsKey(str2)) {
                        arrayList.add(str2);
                    } else {
                        String str4 = (String) map.get(str2);
                        if (str4 != null && !str4.equals(str3)) {
                            arrayList.add(str2);
                        }
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str5 = (String) it.next();
                if (AbstractC8185d.m30852a((String) this.f44981a.get(str5))) {
                    AbstractC8190i.m30867e("Network.OpCmdManager", "orange Opcmd is false:" + str5, new Object[0]);
                } else {
                    AbstractC8190i.m30867e("Network.OpCmdManager", "orange do Opcmd:" + str5, new Object[0]);
                    C15198b.this.mo53001a(str5);
                }
            }
            if (this.f44982b && !arrayList.isEmpty()) {
                try {
                    String strM62159c = AbstractC19397a.m62159c(this.f44981a);
                    AbstractC8190i.m30867e("Network.OpCmdManager", "put orange Opcmd to cache service", new Object[0]);
                    C14074a.m49734c().put("OpCmd", strM62159c);
                } catch (Exception e12) {
                    AbstractC8190i.m30865c("Network.OpCmdManager", e12.toString(), new Object[0]);
                }
            }
            return null;
        }
    }

    /* renamed from: d */
    public static C15198b m53000d() {
        if (f44970b == null) {
            synchronized (C15198b.class) {
                try {
                    if (f44970b == null) {
                        f44970b = new C15198b();
                    }
                } finally {
                }
            }
        }
        return f44970b;
    }

    @Override // p654up.InterfaceC22272a
    /* renamed from: a */
    public void mo53001a(String str) {
        InterfaceC15197a interfaceC15197a = (InterfaceC15197a) this.f44971a.get(str);
        if (interfaceC15197a == null) {
            AbstractC8190i.m30865c("Network.OpCmdManager", "ignore event null", new Object[0]);
            return;
        }
        AbstractC8190i.m30868f("Network.OpCmdManager", "do onOpCmdEvent:" + str, new Object[0]);
        interfaceC15197a.mo52998a(str);
    }

    /* renamed from: c */
    public boolean m53002c(String str) {
        return this.f44971a.containsKey(str);
    }

    /* renamed from: e */
    public final void m53003e(Map map, boolean z11) {
        if (map == null) {
            return;
        }
        AbstractC20523e.m65574b().m65568c(new i(map, z11));
    }

    /* renamed from: f */
    public void m53004f() {
        m53006h();
    }

    /* renamed from: g */
    public final void m53005g() {
        AbstractC20523e.m65574b().m65568c(new h());
    }

    /* renamed from: h */
    public final void m53006h() {
        AbstractC4078f.m17138b(new a());
        m53007i("dnsRefresh", new b());
        m53007i("sb", new c());
        m53007i("preload", new d());
        m53007i("country_refresh", new e());
        m53007i("clearnscache", new f());
        m53007i("abtest", new g());
        m53005g();
        INavigationService iNavigationService = (INavigationService) AbstractC20694c.getServiceInstance(INavigationService.class);
        if (iNavigationService != null) {
            iNavigationService.getConvertUrlConfig();
        }
    }

    /* renamed from: i */
    public void m53007i(String str, InterfaceC15197a interfaceC15197a) {
        this.f44971a.put(str, interfaceC15197a);
    }

    /* renamed from: hs.b$c */
    public class c implements InterfaceC15197a {
        public c() {
        }

        @Override // p277hs.InterfaceC15197a
        /* renamed from: a */
        public void mo52998a(String str) {
        }
    }
}
