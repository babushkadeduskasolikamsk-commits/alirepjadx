package p277hs;

import android.os.Handler;
import android.os.Looper;
import android.taobao.windvane.config.WVConfigManager;
import android.text.TextUtils;
import com.aliexpress.framework.pojo.ABTestConfig;
import com.aliexpress.framework.pojo.DnsList;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;
import cr.AbstractC13831a;
import java.util.ArrayList;
import java.util.List;
import p163dq.C14074a;
import p165ds.C14077a;
import p225fs.InterfaceC14537a;
import p291i7.C15326a;
import p426n7.AbstractC19397a;
import p532qu.AbstractC20523e;
import p532qu.AbstractC20524f;

/* renamed from: hs.c */
/* loaded from: classes.dex */
public class C15199c {

    /* renamed from: f */
    public static final Object f44984f = new Object();

    /* renamed from: g */
    public static C15199c f44985g;

    /* renamed from: a */
    public List f44986a = null;

    /* renamed from: b */
    public int f44987b = 0;

    /* renamed from: c */
    public int f44988c = 3;

    /* renamed from: d */
    public Handler f44989d = new Handler(Looper.getMainLooper());

    /* renamed from: e */
    public InterfaceC14537a f44990e;

    /* renamed from: hs.c$a */
    /* loaded from: classes4.dex */
    public class a implements AbstractC20524f.a {

        /* renamed from: a */
        public final /* synthetic */ String f44991a;

        /* renamed from: hs.c$a$a, reason: collision with other inner class name */
        public class RunnableC23761a implements Runnable {
            public RunnableC23761a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C15199c.m53017o().m53022n();
            }
        }

        /* renamed from: hs.c$a$b */
        public class b implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ String f44994a;

            public b(String str) {
                this.f44994a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                C15198b.m53000d().mo53001a(this.f44994a);
            }
        }

        public a(String str) {
            this.f44991a = str;
        }

        @Override // p532qu.AbstractC20524f.a
        /* renamed from: a */
        public Object mo552a(AbstractC20524f.b bVar) {
            AbstractC8190i.m30868f("OpCmdProcessor", "handleOpCommand:" + this.f44991a, new Object[0]);
            if ("dnsForceRefreash".equals(this.f44991a)) {
                C15199c c15199c = C15199c.this;
                int i11 = c15199c.f44987b + 1;
                c15199c.f44987b = i11;
                if (i11 < C15199c.this.f44988c) {
                    return null;
                }
                C15199c.this.f44987b = 0;
                C15199c.this.f44988c = 5;
                if (C15199c.this.f44989d != null) {
                    C15199c.this.f44989d.post(new RunnableC23761a());
                }
                return null;
            }
            String[] strArrSplit = this.f44991a.split(FixedSizeBlockingDeque.SEPERATOR_1);
            if (strArrSplit != null && strArrSplit.length >= 1) {
                for (String str : strArrSplit) {
                    String[] strArrSplit2 = str.split("#");
                    if (strArrSplit2 != null && strArrSplit2.length >= 2) {
                        String str2 = strArrSplit2[0];
                        if (C15198b.m53000d().m53002c(str2)) {
                            if (C15199c.this.f44986a == null) {
                                synchronized (C15199c.f44984f) {
                                    try {
                                        if (C15199c.this.f44986a == null) {
                                            String str3 = C14074a.m49734c().get("op_idList");
                                            if (TextUtils.isEmpty(str3)) {
                                                str3 = "{}";
                                            }
                                            AbstractC8190i.m30863a("OpCmdProcessor", "get id string：" + str3, new Object[0]);
                                            try {
                                                C15199c.this.f44986a = (List) AbstractC19397a.m62158b(str3, List.class);
                                                AbstractC8190i.m30863a("OpCmdProcessor", "ids：" + C15199c.this.f44986a, new Object[0]);
                                            } catch (Exception e11) {
                                                AbstractC8190i.m30866d("", e11, new Object[0]);
                                            }
                                            if (C15199c.this.f44986a == null) {
                                                C15199c.this.f44986a = new ArrayList();
                                            }
                                        }
                                    } finally {
                                    }
                                }
                            }
                            if (C15199c.this.f44986a.contains(str)) {
                                continue;
                            } else {
                                synchronized (C15199c.f44984f) {
                                    try {
                                        if (!C15199c.this.f44986a.contains(str)) {
                                            C15199c.this.f44986a.add(str);
                                        }
                                    } finally {
                                    }
                                }
                                AbstractC8190i.m30868f("OpCmdProcessor", "op value:" + str, new Object[0]);
                                try {
                                    if (C15199c.this.f44986a.size() < 50) {
                                        C14074a.m49734c().put("op_idList", AbstractC19397a.m62159c(C15199c.this.f44986a));
                                    } else {
                                        C14074a.m49734c().put("op_idList", "");
                                    }
                                } catch (Exception e12) {
                                    AbstractC8190i.m30866d("", e12, new Object[0]);
                                }
                                C15199c.this.f44989d.post(new b(str2));
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            return null;
        }
    }

    /* renamed from: hs.c$b */
    /* loaded from: classes4.dex */
    public class b implements AbstractC20524f.a {
        public b() {
        }

        @Override // p532qu.AbstractC20524f.a
        /* renamed from: a */
        public Object mo552a(AbstractC20524f.b bVar) {
            C15326a.m53311d(AbstractC8160a.m30717b()).m53313a();
            return null;
        }
    }

    /* renamed from: hs.c$c */
    /* loaded from: classes4.dex */
    public class c implements AbstractC20524f.a {
        public c() {
        }

        @Override // p532qu.AbstractC20524f.a
        /* renamed from: a */
        public Object mo552a(AbstractC20524f.b bVar) {
            try {
                WVConfigManager.m939m().m949r(WVConfigManager.WVConfigUpdateFromType.WVConfigUpdateFromTypeCustom);
                return null;
            } catch (Exception e11) {
                AbstractC8190i.m30866d("do preload by op error", e11, new Object[0]);
                return null;
            }
        }
    }

    /* renamed from: o */
    public static C15199c m53017o() {
        if (f44985g == null) {
            synchronized (C15199c.class) {
                try {
                    if (f44985g == null) {
                        f44985g = new C15199c();
                    }
                } finally {
                }
            }
        }
        return f44985g;
    }

    /* renamed from: j */
    public void m53018j() {
        AbstractC20523e.m65574b().m65568c(new b());
    }

    /* renamed from: k */
    public void m53019k() {
        C14074a.m49734c().put("ADDRESS", "COUNTRY", "", 2);
    }

    /* renamed from: l */
    public void m53020l() {
        AbstractC20523e.m65574b().m65568c(new c());
    }

    /* renamed from: m */
    public void m53021m() {
        C14077a.m49742c().m49743b(new e());
    }

    /* renamed from: n */
    public void m53022n() {
        C14077a.m49742c().m49744d(new d());
    }

    /* renamed from: p */
    public void m53023p(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        AbstractC20523e.m65574b().m65568c(new a(str));
    }

    /* renamed from: q */
    public void m53024q(InterfaceC14537a interfaceC14537a) {
        this.f44990e = interfaceC14537a;
    }

    /* renamed from: hs.c$d */
    public class d implements C14077a.d {
        public d() {
        }

        @Override // p165ds.C14077a.d
        /* renamed from: a */
        public void mo49748a(DnsList dnsList) {
            List<DnsList.Dns> list;
            if (dnsList == null || (list = dnsList.ruleList) == null) {
                return;
            }
            AbstractC13831a.m49053a(list);
        }

        @Override // p165ds.C14077a.d
        /* renamed from: b */
        public void mo49749b(int i11, String str) {
        }
    }

    /* renamed from: hs.c$e */
    public class e implements C14077a.c {
        public e() {
        }

        @Override // p165ds.C14077a.c
        /* renamed from: b */
        public void mo49747b(ABTestConfig aBTestConfig) {
            InterfaceC14537a interfaceC14537a = C15199c.this.f44990e;
            if (interfaceC14537a == null || aBTestConfig == null) {
                return;
            }
            interfaceC14537a.mo49062a(aBTestConfig);
        }

        @Override // p165ds.C14077a.c
        /* renamed from: a */
        public void mo49746a(int i11, String str) {
        }
    }
}
