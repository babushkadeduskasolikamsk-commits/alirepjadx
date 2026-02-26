package p808z8;

import com.taobao.orange.OrangeConfig;
import com.taobao.orange.OrangeConfigListenerV1;
import java.util.Map;
import p244g9.C14789g;
import p326j9.AbstractC17461k;
import p326j9.C17475y;
import p773y8.C23156d;

/* renamed from: z8.m */
/* loaded from: classes4.dex */
public class C23362m extends AbstractC23354e {

    /* renamed from: h */
    public static final String[] f69553h = {"ut_sample", "ut_stream", "ut_bussiness", "utap_system", "ap_alarm", "ap_counter", "ap_stat", "ut_realtime"};

    /* renamed from: i */
    public static final C14789g f69554i = new C14789g();

    /* renamed from: z8.m$a */
    public class a implements OrangeConfigListenerV1 {
        public a() {
        }

        @Override // com.taobao.orange.OrangeConfigListenerV1
        public void onConfigUpdate(String str, boolean z11) {
            AbstractC17461k.m57049f(null, "aGroupname", str, "aIsCached", Boolean.valueOf(z11));
            Map<String, String> configs = OrangeConfig.getInstance().getConfigs(str);
            if (configs != null) {
                C23362m.super.m73925o(str, configs);
                AbstractC23354e.m73911m("2");
            }
        }
    }

    /* renamed from: z8.m$b */
    public final class b implements Runnable {

        /* renamed from: a */
        public final int[] f69556a = {1, 1, 2, 2, 4, 4, 8, 8};

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            String[] strArr = C23362m.f69553h;
            C23362m.super.m73922k();
            C23362m.super.m73920i();
            AbstractC23354e.m73911m("0");
            int i11 = 0;
            int i12 = 0;
            do {
                for (int i13 = 0; i13 < strArr.length; i13++) {
                    if (strArr[i13] != null && OrangeConfig.getInstance().getConfigs(C23362m.f69553h[i13]) != null) {
                        strArr[i13] = null;
                        i11++;
                    }
                }
                if (i11 == strArr.length) {
                    break;
                }
                try {
                    Thread.sleep(this.f69556a[i12] * 1000);
                } catch (InterruptedException e11) {
                    e11.printStackTrace();
                }
                i12++;
            } while (i12 <= this.f69556a.length);
            for (String str : strArr) {
                if (str != null) {
                    C23362m.super.m73919h(str);
                }
            }
        }
    }

    @Override // p808z8.AbstractC23354e
    /* renamed from: l */
    public void mo73923l() {
        try {
            OrangeConfig.getInstance().init(C23156d.m73331o().m73373k());
            C17475y.m57107c().m57110f(new b());
            OrangeConfig.getInstance().registerListener(f69553h, new a());
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
