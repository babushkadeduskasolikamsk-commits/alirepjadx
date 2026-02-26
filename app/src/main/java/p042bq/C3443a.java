package p042bq;

import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpress.gundam.ocean.netscene.AbstractC4078f;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanParam2Result;
import com.aliexpress.service.utils.AbstractC8193l;
import java.util.HashMap;
import java.util.Map;
import p180e7.AbstractC14176c;
import p180e7.C14174a;
import p180e7.C14175b;
import p385l7.AbstractC18882a;
import p426n7.AbstractC19397a;
import p473ou.AbstractC19974d;

/* renamed from: bq.a */
/* loaded from: classes4.dex */
public class C3443a extends C14174a {

    /* renamed from: c */
    public static AbstractC8193l f12043c = new a();

    /* renamed from: a */
    public long f12044a;

    /* renamed from: b */
    public HashMap f12045b = new HashMap();

    /* renamed from: bq.a$a */
    public class a extends AbstractC8193l {
        @Override // com.aliexpress.service.utils.AbstractC8193l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public C3443a mo15328a() {
            return new C3443a();
        }
    }

    /* renamed from: f */
    public static C3443a m15325f() {
        return (C3443a) f12043c.m30879b();
    }

    @Override // p180e7.C14174a, p473ou.InterfaceC19975e
    /* renamed from: a */
    public void mo15326a(AbstractC19974d abstractC19974d) {
        if (abstractC19974d.m64229i() == 809) {
            m15327g((AbstractC14176c) abstractC19974d);
        }
        super.mo15326a(abstractC19974d);
    }

    /* renamed from: g */
    public final void m15327g(AbstractC14176c abstractC14176c) {
        Map<String, String> requestParams;
        String str;
        C14175b c14175b = (C14175b) abstractC14176c.m64228h();
        if (c14175b != null && c14175b.m50135c() != null) {
            if (c14175b.m50136d() != null) {
                this.f12044a = AbstractC18882a.m60710b();
            }
            Object objM50135c = c14175b.m50135c();
            if ((objM50135c instanceof String) && (requestParams = abstractC14176c.m64218v().getRequestParams()) != null && (str = requestParams.get("action")) != null) {
                Class cls = (Class) this.f12045b.get(str);
                try {
                    GdmOceanParam2Result gdmOceanParam2Result = (GdmOceanParam2Result) AbstractC19397a.m62158b((String) objM50135c, GdmOceanParam2Result.class);
                    AbstractC4078f.m17137a(gdmOceanParam2Result, null);
                    if (gdmOceanParam2Result.body != null) {
                        c14175b.m50139g(gdmOceanParam2Result.getBody(cls));
                    }
                } catch (Exception e11) {
                    c14175b.m50137e(new GdmBaseException(e11.getMessage()));
                }
            }
        }
        m50132e(abstractC14176c);
    }
}
