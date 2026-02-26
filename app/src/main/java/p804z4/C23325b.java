package p804z4;

import anet.channel.AbstractC3018e;
import anet.channel.util.ALog;
import com.taobao.analysis.FlowCenter;
import p208f5.C14425a;
import p208f5.InterfaceC14426b;

/* renamed from: z4.b */
/* loaded from: classes3.dex */
public class C23325b implements InterfaceC14426b {

    /* renamed from: a */
    public boolean f69428a;

    public C23325b() throws ClassNotFoundException {
        try {
            Class.forName("com.taobao.analysis.FlowCenter");
            this.f69428a = true;
        } catch (Exception unused) {
            this.f69428a = false;
            ALog.m14359e("DefaultNetworkAnalysis", "no NWNetworkAnalysisSDK sdk", null, new Object[0]);
        }
    }

    @Override // p208f5.InterfaceC14426b
    /* renamed from: a */
    public void mo50826a(C14425a c14425a) {
        if (this.f69428a) {
            FlowCenter.getInstance().commitFlow(AbstractC3018e.m14179c(), c14425a.f42681a, c14425a.f42682b, c14425a.f42683c, c14425a.f42684d, c14425a.f42685e);
        }
    }
}
