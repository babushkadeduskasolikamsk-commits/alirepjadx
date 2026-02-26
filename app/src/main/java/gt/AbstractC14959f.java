package gt;

import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.module.share.mixer.MixerShareDomain;
import com.aliexpress.module.share.service.IShareIconCallback;
import com.aliexpress.module.share.service.pojo.ShareChannelListResult;
import com.aliexpress.module.share.service.pojo.ShareIconResult;
import com.aliexpress.service.task.task.BusinessResult;
import dk.C14059a;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import p342jt.C17541e;
import p473ou.InterfaceC19972b;

/* renamed from: gt.f */
/* loaded from: classes4.dex */
public abstract class AbstractC14959f {

    /* renamed from: gt.f$a */
    public class a implements InterfaceC19972b {

        /* renamed from: a */
        public final /* synthetic */ IShareIconCallback f44193a;

        /* renamed from: b */
        public final /* synthetic */ long f44194b;

        public a(IShareIconCallback iShareIconCallback, long j11) {
            this.f44193a = iShareIconCallback;
            this.f44194b = j11;
        }

        @Override // p473ou.InterfaceC19972b
        /* renamed from: Z */
        public void mo29843Z(BusinessResult businessResult) {
            if (businessResult == null || !businessResult.isSuccessful() || !(businessResult.getData() instanceof ShareIconResult)) {
                HashMap map = new HashMap();
                map.put("requestTime", "error");
                TrackUtil.commitExposureEvent("custom_share_icon_show", map);
                return;
            }
            ShareIconResult shareIconResult = (ShareIconResult) businessResult.getData();
            this.f44193a.onGetShareIcon(shareIconResult.iconType);
            long jCurrentTimeMillis = System.currentTimeMillis();
            HashMap map2 = new HashMap();
            map2.put("requestTime", (jCurrentTimeMillis - this.f44194b) + "");
            if (shareIconResult.iconType == 1) {
                TrackUtil.commitExposureEvent("custom_share_icon_show", map2);
            }
        }
    }

    /* renamed from: a */
    public static /* synthetic */ Unit m52339a(ShareChannelListResult shareChannelListResult) {
        m52342d(shareChannelListResult);
        return Unit.INSTANCE;
    }

    /* renamed from: b */
    public static void m52340b() {
        MixerShareDomain.m30313g().m30319m(new Function1() { // from class: gt.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AbstractC14959f.m52339a((ShareChannelListResult) obj);
            }
        });
    }

    /* renamed from: c */
    public static void m52341c(IShareIconCallback iShareIconCallback, String str, String str2, String str3) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C14956c c14956c = new C14956c();
        c14956c.m52336g(str);
        c14956c.m52338i(str2);
        c14956c.m52337h(str3);
        c14956c.asyncRequest(new a(iShareIconCallback, jCurrentTimeMillis));
    }

    /* renamed from: d */
    public static void m52342d(ShareChannelListResult shareChannelListResult) {
        if (shareChannelListResult.result.isEmpty()) {
            return;
        }
        C17541e.m57287c(shareChannelListResult);
        C14059a.m49704b().m49712i("isLoadCountryShareChannel", true);
    }
}
