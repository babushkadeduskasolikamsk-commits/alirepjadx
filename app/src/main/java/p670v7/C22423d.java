package p670v7;

import android.content.Context;
import android.graphics.Point;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.widget.ImageView;
import androidx.core.util.C1610e;
import com.alibaba.aliexpress.painter.cache.dns.C4093a;
import com.alibaba.aliexpress.painter.util.AbstractC4096a;
import com.alibaba.aliexpress.painter.util.AbstractC4103h;
import com.alibaba.aliexpress.painter.util.ImageRateUtil;
import com.alibaba.aliexpress.painter.util.NetWorkUtil;
import com.aliexpress.service.utils.AbstractC8190i;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.common.Constants;
import com.taobao.orange.OConstant;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.List;
import p150d8.InterfaceC13982a;
import p211f8.C14453b;
import p211f8.InterfaceC14452a;
import p735x7.C22922b;

/* renamed from: v7.d */
/* loaded from: classes4.dex */
public class C22423d implements InterfaceC14452a {

    /* renamed from: a */
    public C22424e f66622a;

    /* renamed from: b */
    public volatile long f66623b = System.currentTimeMillis();

    public C22423d(Context context, C22424e c22424e) {
        if (context == null) {
            throw new NullPointerException("Context can't be null!");
        }
        if (c22424e == null) {
            throw new NullPointerException("Painter can't be null!");
        }
        this.f66622a = c22424e;
    }

    @Override // p211f8.InterfaceC14452a
    /* renamed from: a */
    public void mo50880a(C14453b c14453b, Throwable th2, Object obj) {
        int i11;
        if (th2 == null || !(th2 instanceof UnknownHostException) || this.f66622a.m71590x()) {
            if (th2 != null) {
                m71553j(c14453b, false);
            }
            int i12 = c14453b.f42770j;
            C22421b c22421bM71543b = (i12 <= 0 || i12 / 100 == 2) ? C22421b.m71543b(th2) : C22421b.m71542a(i12);
            C4093a.m17195n().m17208p();
            if (c22421bM71543b != null && (((i11 = c22421bM71543b.f66620a) == 1004 || i11 == 3001) && System.currentTimeMillis() - this.f66623b > 108000)) {
                this.f66623b = System.currentTimeMillis();
                C4093a.m17195n().m17199f();
                C4093a.m17195n().m17208p();
            }
            c14453b.m50882a("analysisErrorCode", String.valueOf(c22421bM71543b.f66620a));
            c14453b.m50882a("isDownloadError", String.valueOf(th2 != null));
            m71552i(c14453b, false, obj);
            InterfaceC13982a interfaceC13982aM71585r = this.f66622a.m71585r();
            if (interfaceC13982aM71585r instanceof C22922b) {
                c14453b.m50882a("retryOnFailure", String.valueOf(((C22922b) interfaceC13982aM71585r).m72644G()));
            } else {
                c14453b.m50882a("retryOnFailure", "false");
            }
        }
    }

    @Override // p211f8.InterfaceC14452a
    /* renamed from: b */
    public void mo50881b(C14453b c14453b, Object obj) {
        m71553j(c14453b, true);
        m71552i(c14453b, true, obj);
    }

    /* renamed from: c */
    public final int m71546c(C14453b c14453b) {
        List listM71550g;
        if (c14453b == null || c14453b.f42765e == null || (listM71550g = m71550g(c14453b)) == null || listM71550g.size() <= 0) {
            return -1;
        }
        String lowerCase = ((String) listM71550g.get(0)).toLowerCase();
        if (!TextUtils.isEmpty(lowerCase)) {
            return -1;
        }
        if (lowerCase.contains("tcp_mem_hit")) {
            return 1;
        }
        if (lowerCase.contains("tcp_hit")) {
            return 2;
        }
        return lowerCase.contains("tcp_miss") ? 3 : 0;
    }

    /* renamed from: d */
    public final int m71547d(C14453b c14453b) {
        List listM71550g;
        if (c14453b == null || c14453b.f42765e == null || (listM71550g = m71550g(c14453b)) == null || listM71550g.size() <= 0) {
            return -1;
        }
        String lowerCase = ((String) listM71550g.get(0)).toLowerCase();
        if (TextUtils.isEmpty(lowerCase)) {
            return -1;
        }
        return lowerCase.contains("akamai") ? 0 : 1;
    }

    /* renamed from: e */
    public final String m71548e(Point point) {
        if (point == null) {
            return "none";
        }
        return point.x + "x" + point.y;
    }

    /* renamed from: f */
    public final String m71549f(C14453b c14453b) {
        List listM71550g;
        if (c14453b == null || c14453b.f42765e == null || (listM71550g = m71550g(c14453b)) == null || listM71550g.size() <= 0) {
            return "unKnow";
        }
        String lowerCase = ((String) listM71550g.get(0)).toLowerCase();
        if (TextUtils.isEmpty(lowerCase)) {
            return "unKnow";
        }
        String[] strArrSplit = lowerCase.split(" ");
        return lowerCase.contains("akamai") ? (strArrSplit == null || strArrSplit.length <= 1) ? "unKnow" : strArrSplit[0] : (strArrSplit == null || strArrSplit.length <= 2) ? "unKnow" : strArrSplit[1];
    }

    /* renamed from: g */
    public final List m71550g(C14453b c14453b) {
        List list = (List) c14453b.f42765e.get("x-cache");
        return list == null ? (List) c14453b.f42765e.get("X-Cache") : list;
    }

    /* renamed from: h */
    public final void m71551h(C14453b c14453b, boolean z11, Object obj) {
        if (!z11 || obj == null || c14453b == null) {
            return;
        }
        new HashMap().put("cnt", String.valueOf(1));
        HashMap map = new HashMap();
        map.put(Constants.KEY_HOST, Uri.parse(c14453b.f42768h).getHost());
        String str = c14453b.f42773m;
        if (str == null) {
            str = AccsClientConfig.DEFAULT_CONFIGTAG;
        }
        map.put("tag", str);
        map.put("webp", String.valueOf(c14453b.f42768h.endsWith(".webp")));
        map.put("hit", String.valueOf(c14453b.f42776p));
        map.put("preloadEnable", String.valueOf(C22424e.m71564s().m71565A()));
        if (obj instanceof ImageView) {
            map.put("target", "ImageView");
        } else {
            map.put("target", "others");
        }
        if (c14453b.m50883b() != null) {
            for (C1610e c1610e : c14453b.m50883b()) {
                if (c1610e != null) {
                    map.put((String) c1610e.f6275a, (String) c1610e.f6276b);
                }
            }
        }
    }

    /* renamed from: i */
    public final void m71552i(C14453b c14453b, boolean z11, Object obj) {
        if (!TextUtils.isEmpty(c14453b.f42774n)) {
            c14453b.f42773m = c14453b.f42774n;
        }
        m71554k(c14453b, z11);
        m71551h(c14453b, z11, obj);
    }

    /* renamed from: j */
    public final void m71553j(C14453b c14453b, boolean z11) {
        if (c14453b != null) {
            try {
                if (c14453b.f42761a <= 0 || !ImageRateUtil.m17274a(ImageRateUtil.Rate.IMAGE_RECODE)) {
                    return;
                }
                long j11 = c14453b.f42771k;
                long j12 = c14453b.f42763c;
                long j13 = c14453b.f42761a;
                long j14 = j12 - j13;
                long j15 = c14453b.f42762b - j13;
                HashMap map = new HashMap();
                map.put("url", c14453b.f42768h);
                map.put("time", j14 > 0 ? String.valueOf(j14) : "0");
                map.put("ttfb", j15 > 0 ? String.valueOf(j15) : "0");
                map.put("size", j11 + "");
                map.put("downloaded", Boolean.toString(z11));
                map.put("protocol", TextUtils.isEmpty(c14453b.f42767g) ? OConstant.HTTP : c14453b.f42767g);
                map.put(OConstant.SYSKEY_DOWNGRADE, "false");
                map.put("skip", String.valueOf(c14453b.f42775o));
                if (!TextUtils.isEmpty(c14453b.f42773m)) {
                    map.put("tag", c14453b.f42773m);
                }
                if (!TextUtils.isEmpty(c14453b.f42772l)) {
                    map.put("area", c14453b.f42772l);
                }
                int iM71546c = m71546c(c14453b);
                int iM71547d = m71547d(c14453b);
                if (iM71546c > 0) {
                    map.put("type", String.valueOf(iM71546c));
                }
                if (iM71547d >= 0) {
                    map.put("cdn", String.valueOf(iM71547d));
                }
                if (c14453b.m50883b() != null) {
                    for (C1610e c1610e : c14453b.m50883b()) {
                        if (c1610e != null && !TextUtils.isEmpty((CharSequence) c1610e.f6275a) && !TextUtils.isEmpty((CharSequence) c1610e.f6276b)) {
                            map.put((String) c1610e.f6275a, (String) c1610e.f6276b);
                        }
                    }
                }
                map.put("content_type", c14453b.f42777q);
                map.put("view_size", m71548e(c14453b.f42779s));
                map.put("view_scale_type", c14453b.f42778r);
                map.put("image_size", m71548e(c14453b.f42780t));
                map.put("network", NetWorkUtil.m17276b());
                if (AbstractC4096a.m17282b()) {
                    AbstractC8190i.m30863a("Painter.OnTrackImageInfoImpl", map.toString(), new Object[0]);
                }
                if (z11) {
                    Log.isLoggable("Painter", 3);
                }
            } catch (Exception e11) {
                AbstractC4103h.m17325c("Painter.OnTrackImageInfoImpl", e11, new Object[0]);
            }
        }
    }

    /* renamed from: k */
    public final void m71554k(C14453b c14453b, boolean z11) {
        if (c14453b != null) {
            try {
                long j11 = c14453b.f42761a;
                if (j11 > 0) {
                    long j12 = c14453b.f42771k;
                    long j13 = c14453b.f42763c;
                    long j14 = j13 - j11;
                    long j15 = c14453b.f42762b - j11;
                    long j16 = c14453b.f42764d - j13;
                    HashMap map = new HashMap();
                    map.put("time", j14 > 0 ? String.valueOf(j14) : "0");
                    map.put("ttfb", j15 > 0 ? String.valueOf(j15) : "0");
                    map.put("decodeTime", j16 > 0 ? String.valueOf(j16) : "0");
                    map.put("size", j12 > 0 ? String.valueOf(j12) : "0");
                    HashMap map2 = new HashMap();
                    map2.put(Constants.KEY_HOST, Uri.parse(c14453b.f42768h).getHost());
                    map2.put("downloaded", Boolean.toString(z11));
                    map2.put("protocol", TextUtils.isEmpty(c14453b.f42767g) ? OConstant.HTTP : c14453b.f42767g);
                    map2.put("tag", c14453b.f42773m);
                    map2.put("webp", String.valueOf(c14453b.f42768h.endsWith(".webp")));
                    map2.put("skip", String.valueOf(c14453b.f42775o));
                    map2.put("url", c14453b.f42768h);
                    if (c14453b.m50883b() != null) {
                        for (C1610e c1610e : c14453b.m50883b()) {
                            if (c1610e != null && !TextUtils.isEmpty((CharSequence) c1610e.f6275a) && !TextUtils.isEmpty((CharSequence) c1610e.f6276b)) {
                                if ("lookUpfrom".equals(c1610e.f6275a)) {
                                    map2.put("from", (String) c1610e.f6276b);
                                } else {
                                    map2.put((String) c1610e.f6275a, (String) c1610e.f6276b);
                                }
                            }
                        }
                    }
                    if (!map2.containsKey("from")) {
                        map2.put("from", "lookup");
                    }
                    if (z11) {
                        int iM71547d = m71547d(c14453b);
                        if (iM71547d == 0) {
                            map2.put("cdn_type", "akamai");
                        } else if (iM71547d == 1) {
                            map2.put("cdn_type", "alicdn");
                        } else {
                            map2.put("cdn_type", "unKnow");
                        }
                        map2.put("x-cache", m71549f(c14453b));
                    } else {
                        map2.put("cdn_type", "unKnow");
                        map2.put("x-cache", "unKnow");
                    }
                    if (!map2.containsKey("analysisErrorCode")) {
                        if (z11) {
                            map2.put("analysisErrorCode", "0");
                        } else {
                            map2.put("analysisErrorCode", String.valueOf(1));
                        }
                    }
                    if (!map2.containsKey("isDownloadError")) {
                        map2.put("isDownloadError", "-");
                    }
                    if (map2.containsKey("retryOnFailure")) {
                        return;
                    }
                    map2.put("retryOnFailure", "-");
                }
            } catch (Exception e11) {
                AbstractC4103h.m17325c("Painter.OnTrackImageInfoImpl", e11, new Object[0]);
            }
        }
    }
}
