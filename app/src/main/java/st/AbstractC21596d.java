package st;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.module.share.service.pojo.message.ImageContent;
import com.aliexpress.module.share.service.pojo.message.LinkContent;
import com.aliexpress.module.share.service.pojo.message.ShareMessage;
import com.aliexpress.module.share.service.unit.IShareUnit;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8182a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import okhttp3.C19767v;
import okhttp3.C19769x;
import okhttp3.C19770y;
import p374ku.C18780e;
import p546r7.AbstractC20679a;
import p754xq.C23031e;

/* renamed from: st.d */
/* loaded from: classes4.dex */
public abstract class AbstractC21596d {

    /* renamed from: a */
    public static C19769x f63957a;

    /* renamed from: st.d$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ C19770y f63958a;

        public a(C19770y c19770y) {
            this.f63958a = c19770y;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                FirebasePerfOkHttpClient.execute(AbstractC21596d.m69270b().mo62955a(this.f63958a));
            } catch (Exception e11) {
                AbstractC8190i.m30866d("sendShareResultInDebug", e11, new Object[0]);
            }
        }
    }

    /* renamed from: b */
    public static C19769x m69270b() {
        if (f63957a == null) {
            C19769x.a aVarM63573C = new C19769x().m63573C();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            f63957a = aVarM63573C.m63633g(8000L, timeUnit).m63622T(8000L, timeUnit).m63626X(8000L, timeUnit).m63630d();
        }
        return f63957a;
    }

    /* renamed from: d */
    public static void m69272d(Context context, IShareUnit iShareUnit, ShareMessage shareMessage, String str) {
        String str2 = "";
        if (C18780e.m60429b().m60430a().mo30726d()) {
            C19767v.m63548g("application/json; charset=utf-8");
            new HashMap();
            try {
                str2 = C7039f.f22165a.m26850i().memberSeq + "";
            } catch (Exception unused) {
            }
            String str3 = "https://ugc.alibaba-inc.com/proxy/postShareMsg.htm?platform=android&";
            if (!TextUtils.isEmpty(str2)) {
                str3 = str3 + "userid=" + str2 + "&";
            }
            String str4 = (str3 + "device=" + AbstractC20679a.m66169c(AbstractC8160a.m30717b()) + "&") + "version=" + AbstractC8182a.m30839r(context) + "&";
            if (iShareUnit != null && iShareUnit.getUnitInfo() != null) {
                str4 = str4 + "shareTo=" + iShareUnit.getUnitInfo().getPkgId() + "&";
            }
            String str5 = str4 + "shareContent=" + Uri.encode(shareMessage.getContent()) + "&";
            try {
                if (shareMessage.getMediaContent() instanceof ImageContent) {
                    str5 = str5 + "sharePic=" + Uri.encode(((ImageContent) shareMessage.getMediaContent()).getUrlPathList().toString()) + "&";
                } else if (shareMessage.getMediaContent() instanceof LinkContent) {
                    str5 = str5 + "sharePic=" + Uri.encode(((LinkContent) shareMessage.getMediaContent()).getLinkUrl()) + "&";
                }
            } catch (Exception unused2) {
            }
            new Thread(new a(new C19770y.a().m63678l(str5 + "shareRes=" + Uri.encode(str)).m63668b())).start();
        }
    }

    /* renamed from: c */
    public static void m69271c(C23031e c23031e, AbstractC21599g abstractC21599g, int i11) {
    }
}
