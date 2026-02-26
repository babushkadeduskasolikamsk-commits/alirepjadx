package bg0;

import ag0.C0231o;
import ag0.InterfaceC0230n;
import cg0.AbstractC3686a;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import dg0.C14043h;
import gg0.AbstractC14840c;
import gg0.C14838a;
import gg0.InterfaceC14844g;
import hg0.InterfaceC15123b;
import hh0.AbstractC15131a;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import ru.mail.libverify.p575j0.C21145g;
import ru.mail.libverify.p576k.AbstractC21146a;
import ru.mail.libverify.p582o0.AbstractC21222f;
import ru.mail.libverify.p583q.EnumC21233c;
import ru.mail.libverify.statistics.omicron.retriever.ParseException;
import ru.mail.libverify.storage.InstanceConfig;
import ru.mail.verify.core.utils.C21282a;
import ru.mail.verify.core.utils.ClientException;
import ru.mail.verify.core.utils.ServerException;
import tg0.C21858a;
import vg0.AbstractC22499a;

/* renamed from: bg0.i */
/* loaded from: classes6.dex */
public final class C3388i extends AbstractC21146a {

    /* renamed from: m */
    public final AbstractC14840c f11934m;

    /* renamed from: n */
    public final String f11935n;

    /* renamed from: o */
    public final C21858a f11936o;

    public C3388i(InstanceConfig instanceConfig, AbstractC14840c abstractC14840c, String str, C21858a c21858a) {
        super(instanceConfig);
        this.f11934m = abstractC14840c;
        this.f11935n = str;
        this.f11936o = c21858a;
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: A */
    public final InterfaceC0230n mo738A() {
        return null;
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: C */
    public final C0231o mo740C() {
        throw null;
    }

    @Override // ru.mail.libverify.p576k.AbstractC21146a
    /* renamed from: G */
    public final boolean mo15201G() {
        return false;
    }

    /* renamed from: K */
    public final C14838a m15203K(String str) throws ParseException {
        try {
            this.f11934m.getClass();
            AbstractC15131a.m52853b("Omicron", "onConfigReceivedFromNetwork " + str);
            return (C14838a) AbstractC22499a.m71794a(str, C14838a.class);
        } catch (Throwable th2) {
            throw new ParseException(th2);
        }
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: b */
    public final /* bridge */ /* synthetic */ AbstractC3686a mo743b(String str) {
        return null;
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: k */
    public final AbstractC3686a mo751k(C21282a c21282a) {
        try {
            String strM68390i = c21282a.m68390i();
            int iM68391j = c21282a.m68391j();
            this.f11934m.getClass();
            AbstractC15131a.m52853b("Omicron", "onConfigRequestEnded " + iM68391j);
            if (iM68391j != 200 && iM68391j != 202) {
                throw new ClientException("Code not 200", ClientException.EnumC21280a.DEFAULT);
            }
            AbstractC14840c abstractC14840c = this.f11934m;
            String str = this.f11935n;
            abstractC14840c.getClass();
            AbstractC15131a.m52853b("Omicron", "onResponseSuccess " + str);
            return new C14043h(EnumC21233c.SUCCESS, m15203K(strM68390i));
        } catch (Throwable th2) {
            this.f11934m.getClass();
            AbstractC15131a.m52853b("Omicron", "onConfigRequestFailedWithException " + th2);
            if (th2 instanceof ServerException) {
                int iM68370a = ((ServerException) th2).m68370a();
                if (iM68370a == 304) {
                    AbstractC14840c abstractC14840c2 = this.f11934m;
                    String str2 = this.f11935n;
                    abstractC14840c2.getClass();
                    AbstractC15131a.m52853b("Omicron", "onResponseNotModified " + str2);
                    return new C14043h(EnumC21233c.NOT_MODIFIED, null);
                }
                AbstractC14840c abstractC14840c3 = this.f11934m;
                String str3 = this.f11935n;
                abstractC14840c3.getClass();
                AbstractC15131a.m52853b("Omicron", "onResponseError " + str3 + AVFSCacheConstants.COMMA_SEP + iM68370a);
            } else if (th2 instanceof ParseException) {
                AbstractC14840c abstractC14840c4 = this.f11934m;
                String str4 = this.f11935n;
                abstractC14840c4.getClass();
                AbstractC15131a.m52853b("Omicron", "onResponseParseException " + str4 + AVFSCacheConstants.COMMA_SEP + ((ParseException) th2));
            } else if (th2 instanceof IOException) {
                AbstractC14840c abstractC14840c5 = this.f11934m;
                String str5 = this.f11935n;
                abstractC14840c5.getClass();
                AbstractC15131a.m52853b("Omicron", "onResponseIOException " + str5 + AVFSCacheConstants.COMMA_SEP + ((IOException) th2));
            }
            AbstractC21222f.m68248a("Omicron", th2, "Failed to retrieve Omicron config.", new Object[0]);
            return new C14043h(EnumC21233c.ERROR, null);
        }
    }

    @Override // ru.mail.libverify.p576k.AbstractC21146a, ag0.AbstractC0229m
    /* renamed from: n */
    public final String mo754n() {
        return "omicron/v1/get";
    }

    @Override // ag0.AbstractC0229m
    /* renamed from: x */
    public final String mo763x() {
        return "get";
    }

    @Override // ru.mail.libverify.p576k.AbstractC21146a, ag0.AbstractC0229m
    /* renamed from: y */
    public final C21145g mo764y() {
        C21145g c21145g = new C21145g();
        c21145g.put("mytracker_id", this.f11935n);
        Integer numM69850f = this.f11936o.m69850f();
        if (numM69850f != null) {
            c21145g.put("config_v", String.valueOf(numM69850f.intValue()));
        }
        String strM69845a = this.f11936o.m69845a();
        if (strM69845a != null) {
            c21145g.put("cond_s", strM69845a);
        }
        InterfaceC14844g interfaceC14844gM69846b = this.f11936o.m69846b();
        if (interfaceC14844gM69846b != null) {
            c21145g.put("app_env", interfaceC14844gM69846b.name());
        }
        String strM69849e = this.f11936o.m69849e();
        if (strM69849e != null) {
            c21145g.put("account", strM69849e);
        }
        Map mapM69848d = this.f11936o.m69848d();
        if (mapM69848d != null) {
            if (mapM69848d.isEmpty()) {
                mapM69848d = null;
            }
            if (mapM69848d != null) {
                c21145g.put("segments", CollectionsKt.joinToString$default(mapM69848d.values(), ",", null, null, 0, null, null, 62, null));
            }
        }
        HashMap map = new HashMap();
        Iterator it = this.f11936o.m69847c().iterator();
        while (it.hasNext()) {
            ((InterfaceC15123b) it.next()).mo52849a(map);
            for (Map.Entry entry : map.entrySet()) {
                c21145g.put((String) entry.getKey(), entry.getValue().toString());
            }
            map.clear();
        }
        return c21145g;
    }
}
