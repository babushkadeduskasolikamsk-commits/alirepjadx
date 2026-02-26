package pb0;

import ab0.C0172a;
import fb0.InterfaceC14463a;
import hb0.AbstractC15092a;
import java.io.IOException;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.InterfaceC19218b;
import mtopsdk.mtop.common.MtopCallback$MtopFinishListener;
import mtopsdk.mtop.common.MtopCallback$MtopHeaderListener;
import mtopsdk.mtop.common.MtopHeaderEvent;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.util.AbstractC19228b;
import mtopsdk.mtop.util.C19231e;
import xb0.InterfaceC22958b;
import xb0.InterfaceC22960d;
import yb0.AbstractC23178d;
import yb0.C23177c;

/* renamed from: pb0.a */
/* loaded from: classes6.dex */
public class C20127a implements InterfaceC22960d {

    /* renamed from: a */
    public MtopCallback$MtopFinishListener f59061a;

    /* renamed from: b */
    public MtopCallback$MtopHeaderListener f59062b;

    /* renamed from: c */
    public final C0172a f59063c;

    /* renamed from: d */
    public InterfaceC14463a f59064d;

    /* renamed from: pb0.a$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ boolean f59065a;

        /* renamed from: b */
        public final /* synthetic */ C23177c f59066b;

        /* renamed from: c */
        public final /* synthetic */ Object f59067c;

        public a(boolean z11, C23177c c23177c, Object obj) {
            this.f59065a = z11;
            this.f59066b = c23177c;
            this.f59067c = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (this.f59065a) {
                    C20127a.this.m64520c(this.f59066b, this.f59067c);
                }
                C19231e c19231e = C20127a.this.f59063c.f435g;
                c19231e.f56191H = c19231e.m61695j();
                AbstractC19228b.m61676k(C20127a.this.f59063c.f435g);
                C0172a c0172a = C20127a.this.f59063c;
                C19231e c19231e2 = c0172a.f435g;
                C23177c c23177c = this.f59066b;
                c19231e2.f56207P = c23177c.f68830f;
                c0172a.f442n = c23177c;
                MtopResponse mtopResponse = new MtopResponse(c0172a.f430b.getApiName(), C20127a.this.f59063c.f430b.getVersion(), null, null);
                mtopResponse.setResponseCode(this.f59066b.f68826b);
                mtopResponse.setHeaderFields(this.f59066b.f68828d);
                mtopResponse.setMtopStat(C20127a.this.f59063c.f435g);
                AbstractC23178d abstractC23178d = this.f59066b.f68829e;
                if (abstractC23178d != null) {
                    try {
                        mtopResponse.setBytedata(abstractC23178d.mo72782a());
                    } catch (IOException e11) {
                        TBSdkLog.m61548f("mtopsdk.NetworkCallbackAdapter", C20127a.this.f59063c.f436h, "call getBytes of response.body() error.", e11);
                    }
                }
                C20127a c20127a = C20127a.this;
                C0172a c0172a2 = c20127a.f59063c;
                c0172a2.f431c = mtopResponse;
                c20127a.f59064d.mo50924b(null, c0172a2);
            } catch (Throwable th2) {
                TBSdkLog.m61548f("mtopsdk.NetworkCallbackAdapter", C20127a.this.f59063c.f436h, "onFinish failed.", th2);
            }
        }
    }

    public C20127a(C0172a c0172a) {
        this.f59063c = c0172a;
        if (c0172a != null) {
            Mtop mtop = c0172a.f429a;
            if (mtop != null) {
                this.f59064d = mtop.m61607h().f56974K;
            }
            InterfaceC19218b interfaceC19218b = c0172a.f433e;
            if (interfaceC19218b instanceof MtopCallback$MtopHeaderListener) {
                this.f59062b = (MtopCallback$MtopHeaderListener) interfaceC19218b;
            }
            if (interfaceC19218b instanceof MtopCallback$MtopFinishListener) {
                this.f59061a = (MtopCallback$MtopFinishListener) interfaceC19218b;
            }
        }
    }

    @Override // xb0.InterfaceC22960d
    /* renamed from: a */
    public void mo64518a(InterfaceC22958b interfaceC22958b, C23177c c23177c) {
        m64519b(c23177c, c23177c.f68825a.f68803o, true);
    }

    /* renamed from: b */
    public void m64519b(C23177c c23177c, Object obj, boolean z11) {
        C19231e c19231e = this.f59063c.f435g;
        c19231e.f56189G = c19231e.m61695j();
        this.f59063c.f432d.reqContext = obj;
        a aVar = new a(z11, c23177c, obj);
        C0172a c0172a = this.f59063c;
        AbstractC15092a.m52689d(c0172a.f432d.handler, aVar, c0172a.f436h.hashCode());
    }

    /* renamed from: c */
    public void m64520c(C23177c c23177c, Object obj) {
        try {
            if (this.f59062b != null) {
                MtopHeaderEvent mtopHeaderEvent = new MtopHeaderEvent(c23177c.f68826b, c23177c.f68828d);
                mtopHeaderEvent.seqNo = this.f59063c.f436h;
                this.f59062b.onHeader(mtopHeaderEvent, obj);
            }
        } catch (Throwable th2) {
            TBSdkLog.m61548f("mtopsdk.NetworkCallbackAdapter", this.f59063c.f436h, "onHeader failed.", th2);
        }
    }
}
