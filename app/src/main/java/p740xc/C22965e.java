package p740xc;

import android.text.TextUtils;
import com.alibaba.motu.tbrest.SendService;
import com.p129ut.mini.UTAnalytics;
import com.p129ut.mini.UTPageHitHelper;
import com.p129ut.mini.module.plugin.UTPlugin;
import java.util.HashMap;
import java.util.Map;
import mc.C19089b;
import p551rc.AbstractC20725a;
import p551rc.AbstractC20728d;
import p551rc.AbstractC20734j;
import p551rc.AbstractC20737m;

/* renamed from: xc.e */
/* loaded from: classes4.dex */
public class C22965e extends UTPlugin implements UTPageHitHelper.PageChangeListener {

    /* renamed from: a */
    public String f68155a;

    /* renamed from: a */
    public static void m72805a() {
        try {
            C22965e c22965e = new C22965e();
            UTAnalytics.getInstance().registerPlugin(c22965e);
            UTPageHitHelper.addPageChangerListener(c22965e);
        } catch (Throwable th2) {
            AbstractC20728d.m66351i("TrackUTPlugin", "UT插件注册失败", th2);
        }
    }

    @Override // com.p129ut.mini.module.plugin.UTPlugin
    public int[] getAttentionEventIds() {
        return C19089b.m61191i().m61203m().mo72788a();
    }

    @Override // com.p129ut.mini.module.plugin.UTPlugin
    public Map onEventDispatch(String str, int i11, String str2, String str3, String str4, Map map) {
        if (!C19089b.m61191i().m61192a().mo57152k()) {
            return null;
        }
        long jNanoTime = System.nanoTime();
        HashMap map2 = new HashMap();
        try {
            C22961a c22961aMo72789b = C19089b.m61191i().m61203m().mo72789b(str, i11, str2, str3, str4, map, this.f68155a);
            if (c22961aMo72789b != null) {
                String strMo72794g = C19089b.m61191i().m61203m().mo72794g(c22961aMo72789b, i11, map);
                map2.put("utparam-cnt", strMo72794g);
                if (i11 != 2101 && i11 != 2201 && i11 == 2001) {
                    UTAnalytics.getInstance().getDefaultTracker().updateNextPageUtparam(strMo72794g);
                    try {
                        SendService.getInstance().aliabPage = str;
                        SendService.getInstance().aliabTest = strMo72794g;
                    } catch (Throwable unused) {
                    }
                }
                AbstractC20728d.m66348f("TrackUTPlugin", "track, pageName=" + AbstractC20734j.m66398g(str) + ", eventId=" + i11 + ", currentPageObjectKey=" + this.f68155a + ", uttrack=" + map2.toString());
            }
            AbstractC20725a.m66330e(c22961aMo72789b != null, System.nanoTime() - jNanoTime);
        } catch (Throwable th2) {
            AbstractC20728d.m66351i("TrackUTPlugin", th2.getMessage(), th2);
        }
        return map2;
    }

    @Override // com.ut.mini.UTPageHitHelper.PageChangeListener
    public void onPageAppear(Object obj) {
        this.f68155a = AbstractC20737m.m66410b(obj);
    }

    @Override // com.ut.mini.UTPageHitHelper.PageChangeListener
    public void onPageDisAppear(Object obj) {
        if (TextUtils.isEmpty(this.f68155a) || !TextUtils.equals(AbstractC20737m.m66410b(obj), this.f68155a)) {
            return;
        }
        this.f68155a = null;
    }
}
