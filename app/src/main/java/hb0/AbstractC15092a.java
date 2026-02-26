package hb0;

import ab0.C0172a;
import android.os.Handler;
import cb0.C3643c;
import com.aliexpress.aer.core.network.shared.util.NetworkRequestError;
import com.taobao.tao.remotebusiness.MtopBusiness;
import eb0.C14217g;
import fb0.InterfaceC14463a;
import mtopsdk.mtop.common.MtopCallback$MtopFinishListener;
import mtopsdk.mtop.common.MtopFinishEvent;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.util.AbstractC19228b;
import mtopsdk.mtop.util.AbstractC19230d;
import mtopsdk.mtop.util.C19231e;
import ya0.AbstractC23169a;
import ya0.AbstractC23171c;

/* renamed from: hb0.a */
/* loaded from: classes3.dex */
public abstract class AbstractC15092a {

    /* renamed from: a */
    public static final C3643c f44657a = new C3643c();

    /* renamed from: b */
    public static final C14217g f44658b = new C14217g();

    /* renamed from: hb0.a$a */
    public static class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ C0172a f44659a;

        /* renamed from: b */
        public final /* synthetic */ MtopResponse f44660b;

        /* renamed from: c */
        public final /* synthetic */ MtopFinishEvent f44661c;

        public a(C0172a c0172a, MtopResponse mtopResponse, MtopFinishEvent mtopFinishEvent) {
            this.f44659a = c0172a;
            this.f44660b = mtopResponse;
            this.f44661c = mtopFinishEvent;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f44659a.f435g.f56225Z = AbstractC23169a.m73452b(this.f44660b.getHeaderFields(), "x-s-traceid");
                this.f44659a.f435g.f56232c0 = AbstractC23169a.m73452b(this.f44660b.getHeaderFields(), NetworkRequestError.EAGLEEYE_TRACE_ID);
                this.f44659a.f435g.f56256t = this.f44660b.getResponseCode();
                this.f44659a.f435g.f56258u = this.f44660b.getRetCode();
                this.f44659a.f435g.f56264x = this.f44660b.getMappingCode();
                if (this.f44660b.isApiSuccess()) {
                    C19231e c19231e = this.f44659a.f435g;
                    if (3 == c19231e.f56248p) {
                        c19231e.f56256t = 304;
                    }
                }
                C0172a c0172a = this.f44659a;
                boolean z11 = c0172a.f443o instanceof MtopBusiness;
                if (!z11) {
                    AbstractC19228b.m61675j(c0172a.f435g);
                }
                C0172a c0172a2 = this.f44659a;
                ((MtopCallback$MtopFinishListener) c0172a2.f433e).onFinished(this.f44661c, c0172a2.f432d.reqContext);
                this.f44659a.f435g.m61703s();
                if (z11) {
                    return;
                }
                AbstractC19228b.m61674i(this.f44659a.f435g);
                this.f44659a.f435g.m61691d();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m52686a(InterfaceC14463a interfaceC14463a, C0172a c0172a) {
        if (interfaceC14463a == null) {
            MtopResponse mtopResponse = new MtopResponse("ANDROID_SYS_MTOPSDK_INIT_ERROR", "MTOPSDK初始化失败");
            MtopRequest mtopRequest = c0172a.f430b;
            if (mtopRequest != null) {
                mtopResponse.setApi(mtopRequest.getApiName());
                mtopResponse.setV(c0172a.f430b.getVersion());
            }
            c0172a.f431c = mtopResponse;
            m52687b(c0172a);
        }
    }

    /* renamed from: b */
    public static void m52687b(C0172a c0172a) {
        MtopResponse mtopResponse = c0172a.f431c;
        if (mtopResponse == null || !(c0172a.f433e instanceof MtopCallback$MtopFinishListener)) {
            return;
        }
        mtopResponse.setMtopStat(c0172a.f435g);
        MtopFinishEvent mtopFinishEvent = new MtopFinishEvent(mtopResponse);
        mtopFinishEvent.seqNo = c0172a.f436h;
        AbstractC19228b.m61673h(c0172a.f435g);
        f44658b.mo15106a(c0172a);
        f44657a.mo15106a(c0172a);
        m52689d(c0172a.f432d.handler, new a(c0172a, mtopResponse, mtopFinishEvent), c0172a.f436h.hashCode());
    }

    /* renamed from: c */
    public static void m52688c(MtopResponse mtopResponse) {
        if (mtopResponse == null) {
            return;
        }
        String strM73452b = AbstractC23169a.m73452b(mtopResponse.getHeaderFields(), "x-retcode");
        mtopResponse.mappingCodeSuffix = AbstractC23169a.m73452b(mtopResponse.getHeaderFields(), "x-mapping-code");
        if (AbstractC23171c.m73458e(strM73452b)) {
            mtopResponse.setRetCode(strM73452b);
        } else {
            mtopResponse.parseJsonByte();
        }
    }

    /* renamed from: d */
    public static void m52689d(Handler handler, Runnable runnable, int i11) {
        if (handler != null) {
            handler.post(runnable);
        } else {
            AbstractC19230d.m61687f(i11, runnable);
        }
    }
}
