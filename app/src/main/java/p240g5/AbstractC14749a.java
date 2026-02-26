package p240g5;

import anet.channel.statist.RequestStatistic;
import anet.channel.util.ALog;

/* renamed from: g5.a */
/* loaded from: classes3.dex */
public abstract class AbstractC14749a {

    /* renamed from: a */
    public static volatile InterfaceC14750b f43632a = new a(null);

    /* renamed from: g5.a$a */
    public static class a implements InterfaceC14750b {

        /* renamed from: a */
        public InterfaceC14750b f43633a;

        public a(InterfaceC14750b interfaceC14750b) {
            this.f43633a = interfaceC14750b;
        }

        @Override // p240g5.InterfaceC14750b
        /* renamed from: a */
        public C14751c mo51906a() {
            InterfaceC14750b interfaceC14750b = this.f43633a;
            if (interfaceC14750b != null) {
                try {
                    return interfaceC14750b.mo51906a();
                } catch (Throwable th2) {
                    ALog.m14358d("anet.AnalysisFactory", "getSceneInfo fail", null, th2, new Object[0]);
                }
            }
            return null;
        }

        @Override // p240g5.InterfaceC14750b
        /* renamed from: b */
        public void mo51907b(String str, RequestStatistic requestStatistic) {
            InterfaceC14750b interfaceC14750b = this.f43633a;
            if (interfaceC14750b != null) {
                try {
                    interfaceC14750b.mo51907b(str, requestStatistic);
                } catch (Throwable th2) {
                    ALog.m14358d("anet.AnalysisFactory", "fulltrace commit fail.", null, th2, new Object[0]);
                }
            }
        }

        @Override // p240g5.InterfaceC14750b
        /* renamed from: c */
        public String mo51908c() {
            InterfaceC14750b interfaceC14750b = this.f43633a;
            if (interfaceC14750b != null) {
                try {
                    return interfaceC14750b.mo51908c();
                } catch (Throwable th2) {
                    ALog.m14358d("anet.AnalysisFactory", "createRequest fail.", null, th2, new Object[0]);
                }
            }
            return null;
        }
    }

    /* renamed from: a */
    public static InterfaceC14750b m51904a() {
        return f43632a;
    }

    /* renamed from: b */
    public static void m51905b(InterfaceC14750b interfaceC14750b) {
        f43632a = new a(interfaceC14750b);
    }
}
