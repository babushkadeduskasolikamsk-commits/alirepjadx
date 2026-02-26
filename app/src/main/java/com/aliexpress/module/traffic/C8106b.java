package com.aliexpress.module.traffic;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.module.traffic.service.DeepLink;
import com.aliexpress.module.traffic.service.constants.TrafficTrackEventId;
import com.aliexpress.module.traffic.util.AffiliateUtil;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8193l;
import dk.C14059a;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* renamed from: com.aliexpress.module.traffic.b */
/* loaded from: classes.dex */
public class C8106b implements DeepLink.OnGetDeepLinkUrlCallback {

    /* renamed from: d */
    public static Handler f24944d = new Handler(Looper.getMainLooper());

    /* renamed from: e */
    public static AbstractC8193l f24945e = new a();

    /* renamed from: a */
    public boolean f24946a = false;

    /* renamed from: b */
    public WeakReference f24947b;

    /* renamed from: c */
    public boolean f24948c;

    /* renamed from: com.aliexpress.module.traffic.b$a */
    public class a extends AbstractC8193l {
        @Override // com.aliexpress.service.utils.AbstractC8193l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public C8106b mo15328a() {
            return new C8106b();
        }
    }

    /* renamed from: com.aliexpress.module.traffic.b$b */
    /* loaded from: classes4.dex */
    public class b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f24949a;

        public b(String str) {
            this.f24949a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C8106b.this.m30448c(this.f24949a);
        }
    }

    /* renamed from: b */
    public static C8106b m30447b() {
        return (C8106b) f24945e.m30879b();
    }

    /* renamed from: c */
    public final void m30448c(String str) {
        Context context = (Context) this.f24947b.get();
        HashMap map = new HashMap();
        map.put("url", str);
        TrackUtil.onCommitEvent(TrafficTrackEventId.TRAFFIC_APP_LAUNCH_GET_AE_DEFFERED_URL_SUCCESS, map);
        AbstractC8190i.m30867e("Traffic.DeepLinkController", "onGetDeepLinkUrlSuccess url:" + str + " isLoadedDeepLinkUrl:" + this.f24946a, new Object[0]);
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (this.f24946a) {
            HashMap map2 = new HashMap();
            map2.put("url", str);
            TrackUtil.onCommitEvent(TrafficTrackEventId.TRAFFIC_FACEBOOK_DEFFERED_URL_JUMP_SUCCESS_AE_IGNORED, map2);
        } else {
            this.f24946a = true;
            Nav.m30740h(context).m30750D(str);
            HashMap map3 = new HashMap();
            map3.put("url", str);
            TrackUtil.onCommitEvent(TrafficTrackEventId.TRAFFIC_APP_LAUNCH_GET_AE_DEFFERED_URL_SUCCESS_JUMP_SUCCESS, map3);
        }
    }

    /* renamed from: d */
    public void m30449d(Context context) {
        AbstractC8190i.m30867e("Traffic.DeepLinkController", "initialize", new Object[0]);
        AffiliateUtil.m30583c(context, this);
        C8105a.m30444a().initialize(context);
        TrackUtil.onCommitEvent(TrafficTrackEventId.TRAFFIC_APP_LAUNCH_GET_AE_DEFFERED_URL, new HashMap());
        this.f24948c = C14059a.m49704b().m49706a("isFirstLaunchMainActivity", true);
        this.f24947b = new WeakReference(context);
        AbstractC8190i.m30867e("Traffic.DeepLinkController", "initialize firstLaunchMain:" + this.f24948c, new Object[0]);
        if (this.f24948c) {
            C14059a.m49704b().m49712i("isFirstLaunchMainActivity", false);
        }
    }

    @Override // com.aliexpress.module.traffic.service.DeepLink.OnGetDeepLinkUrlCallback
    public void onGetDeepLinkUrlFailed(String str) {
        AbstractC8190i.m30867e("Traffic.DeepLinkController", "onGetDeepLinkUrlFailed errMsg: " + str, new Object[0]);
        HashMap map = new HashMap();
        map.put("errMsg", str);
        TrackUtil.onCommitEvent(TrafficTrackEventId.TRAFFIC_APP_LAUNCH_GET_AE_DEFFERED_URL_FAILED, map);
    }

    @Override // com.aliexpress.module.traffic.service.DeepLink.OnGetDeepLinkUrlCallback
    public void onGetDeepLinkUrlSuccess(String str) {
        AbstractC8190i.m30867e("Traffic.DeepLinkController", "onGetDeepLinkUrlSuccess url: " + str, new Object[0]);
        f24944d.post(new b(str));
    }
}
