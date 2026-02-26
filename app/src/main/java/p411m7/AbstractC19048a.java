package p411m7;

import android.content.Context;
import anet.channel.AbstractC3021h;
import anet.channel.SessionCenter;
import anet.channel.strategy.AbstractC3052h;
import anet.channel.util.ALog;
import com.alibaba.aliexpress.gundam.init.GdmNetConfig;
import com.alibaba.aliexpress.gundam.ocean.GdmDnsDispatcher;
import com.aliexpress.service.utils.AbstractC8190i;
import p485p5.AbstractC20059c;

/* renamed from: m7.a */
/* loaded from: classes.dex */
public abstract class AbstractC19048a {

    /* renamed from: a */
    public static String f55502a = "AmdcStrategyConfig";

    /* renamed from: b */
    public static GdmDnsDispatcher.InterfaceC4058a f55503b = new a();

    /* renamed from: m7.a$a */
    public class a implements GdmDnsDispatcher.InterfaceC4058a {
        @Override // com.alibaba.aliexpress.gundam.ocean.GdmDnsDispatcher.InterfaceC4058a
        /* renamed from: a */
        public void mo17046a() {
            AbstractC8190i.m30863a(AbstractC19048a.f55502a, " accs ip onConfigChanged", new Object[0]);
            AbstractC19048a.m61072b();
        }
    }

    /* renamed from: b */
    public static void m61072b() {
        AbstractC3021h abstractC3021h = SessionCenter.getInstance().get("https://api.aliexpress.com", 2000L);
        if (abstractC3021h != null) {
            abstractC3021h.close(true);
        }
    }

    /* renamed from: c */
    public static void m61073c(Context context) {
        if (GdmNetConfig.m16987v().m16993F()) {
            ALog.m14363i(true);
            ALog.setUseTlog(false);
        }
        AbstractC20059c.m64367d(new String[]{"amdc.aliexpress.com", "pre-amdc.aliexpress.com", "daily-amdc.aliexpress.com"});
        AbstractC3052h.m14339a().initialize(context);
        GdmDnsDispatcher.m17037d().m17045i(f55503b);
    }
}
