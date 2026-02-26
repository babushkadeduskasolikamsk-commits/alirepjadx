package p165ds;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.aliexpress.gundam.init.GdmNetConfig;
import com.alibaba.fastjson.JSON;
import com.aliexpress.framework.pojo.ABTestConfig;
import com.aliexpress.framework.pojo.DnsList;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.taobao.orange.OrangeConfig;
import gs.C14952a;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.List;
import p163dq.C14074a;
import p164dr.C14075a;
import p426n7.AbstractC19397a;
import p532qu.AbstractC20523e;
import p532qu.AbstractC20524f;

/* renamed from: ds.a */
/* loaded from: classes.dex */
public class C14077a {

    /* renamed from: a */
    public static volatile C14077a f41609a;

    /* renamed from: ds.a$a */
    public class a implements AbstractC20524f.a {

        /* renamed from: a */
        public final /* synthetic */ c f41610a;

        public a(c cVar) {
            this.f41610a = cVar;
        }

        @Override // p532qu.AbstractC20524f.a
        /* renamed from: a */
        public Object mo552a(AbstractC20524f.b bVar) {
            try {
                String customConfig = OrangeConfig.getInstance().getCustomConfig("clientSetting.abTestAndroid", "");
                if (TextUtils.isEmpty(customConfig)) {
                    customConfig = C14077a.this.m49745e(AbstractC8160a.m30717b(), "ae-clientSetting-abtest.json");
                }
                ABTestConfig aBTestConfig = (ABTestConfig) JSON.parseObject(customConfig, ABTestConfig.class);
                if (aBTestConfig == null) {
                    c cVar = this.f41610a;
                    if (cVar == null) {
                        return null;
                    }
                    cVar.mo49746a(1099, "");
                    return null;
                }
                C14075a.m49735b().m49739e(aBTestConfig);
                c cVar2 = this.f41610a;
                if (cVar2 == null) {
                    return null;
                }
                cVar2.mo49747b(aBTestConfig);
                return null;
            } catch (Exception unused) {
                c cVar3 = this.f41610a;
                if (cVar3 == null) {
                    return null;
                }
                cVar3.mo49746a(1099, "");
                return null;
            }
        }
    }

    /* renamed from: ds.a$b */
    public class b implements AbstractC20524f.a {

        /* renamed from: a */
        public final /* synthetic */ d f41612a;

        public b(d dVar) {
            this.f41612a = dVar;
        }

        @Override // p532qu.AbstractC20524f.a
        /* renamed from: a */
        public Object mo552a(AbstractC20524f.b bVar) {
            List<DnsList.Dns> list;
            try {
                if (!GdmNetConfig.m16987v().m16995H()) {
                    C14074a.m49734c().remove("DnsDispatcher_server_dns");
                    return null;
                }
                DnsList dnsListRequest = new C14952a().request();
                try {
                    if (dnsListRequest == null || (list = dnsListRequest.ruleList) == null || list.size() == 0) {
                        d dVar = this.f41612a;
                        if (dVar == null) {
                            return null;
                        }
                        dVar.mo49749b(1099, "");
                    } else {
                        String strM62159c = AbstractC19397a.m62159c(dnsListRequest);
                        if (strM62159c != null) {
                            AbstractC8190i.m30867e("AeConfigApi", "cache dnslookup:" + strM62159c, new Object[0]);
                            C14074a.m49734c().put("DnsDispatcher_server_dns", strM62159c);
                        }
                        d dVar2 = this.f41612a;
                        if (dVar2 == null) {
                            return null;
                        }
                        dVar2.mo49748a(dnsListRequest);
                    }
                    return null;
                } catch (Exception unused) {
                    return null;
                }
            } catch (Exception e11) {
                AbstractC8190i.m30866d("AeConfigApi", e11, new Object[0]);
                d dVar3 = this.f41612a;
                if (dVar3 == null) {
                    return null;
                }
                dVar3.mo49749b(1099, "");
                return null;
            }
        }
    }

    /* renamed from: ds.a$c */
    /* loaded from: classes4.dex */
    public interface c {
        /* renamed from: a */
        void mo49746a(int i11, String str);

        /* renamed from: b */
        void mo49747b(ABTestConfig aBTestConfig);
    }

    /* renamed from: ds.a$d */
    /* loaded from: classes4.dex */
    public interface d {
        /* renamed from: a */
        void mo49748a(DnsList dnsList);

        /* renamed from: b */
        void mo49749b(int i11, String str);
    }

    /* renamed from: c */
    public static C14077a m49742c() {
        if (f41609a == null) {
            synchronized (C14077a.class) {
                try {
                    if (f41609a == null) {
                        f41609a = new C14077a();
                    }
                } finally {
                }
            }
        }
        return f41609a;
    }

    /* renamed from: b */
    public void m49743b(c cVar) {
        AbstractC20523e.m65574b().m65568c(new a(cVar));
    }

    /* renamed from: d */
    public void m49744d(d dVar) {
        AbstractC20523e.m65574b().m65568c(new b(dVar));
    }

    /* renamed from: e */
    public final String m49745e(Context context, String str) throws IOException {
        InputStream inputStreamOpen = null;
        try {
            try {
                inputStreamOpen = context.getAssets().open(str);
                byte[] bArr = new byte[inputStreamOpen.available()];
                inputStreamOpen.read(bArr);
                String str2 = new String(bArr, Charset.defaultCharset());
                inputStreamOpen.close();
                return str2;
            } catch (IOException e11) {
                throw new IllegalStateException("Unable to find file " + str, e11);
            }
        } catch (Throwable th2) {
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
            throw th2;
        }
    }
}
