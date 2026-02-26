package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.billinginterface.internal.config.BillingConfig;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.networktasks.internal.RetryPolicyConfig;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.ul */
/* loaded from: classes6.dex */
public final class C16639ul {

    /* renamed from: A */
    public final C15827Nl f48712A;

    /* renamed from: B */
    public final Map f48713B;

    /* renamed from: C */
    public final C16727y9 f48714C;

    /* renamed from: a */
    public final String f48715a;

    /* renamed from: b */
    public final List f48716b;

    /* renamed from: c */
    public final String f48717c;

    /* renamed from: d */
    public final String f48718d;

    /* renamed from: e */
    public final String f48719e;

    /* renamed from: f */
    public final List f48720f;

    /* renamed from: g */
    public final List f48721g;

    /* renamed from: h */
    public final List f48722h;

    /* renamed from: i */
    public final Map f48723i;

    /* renamed from: j */
    public final String f48724j;

    /* renamed from: k */
    public final String f48725k;

    /* renamed from: l */
    public final String f48726l;

    /* renamed from: m */
    public final C15539C4 f48727m;

    /* renamed from: n */
    public final long f48728n;

    /* renamed from: o */
    public final boolean f48729o;

    /* renamed from: p */
    public final boolean f48730p;

    /* renamed from: q */
    public final String f48731q;

    /* renamed from: r */
    public final C15922Rl f48732r;

    /* renamed from: s */
    public final C15938Sd f48733s;

    /* renamed from: t */
    public final RetryPolicyConfig f48734t;

    /* renamed from: u */
    public final long f48735u;

    /* renamed from: v */
    public final long f48736v;

    /* renamed from: w */
    public final boolean f48737w;

    /* renamed from: x */
    public final BillingConfig f48738x;

    /* renamed from: y */
    public final C15563D3 f48739y;

    /* renamed from: z */
    public final C16595t2 f48740z;

    public C16639ul(C16614tl c16614tl) {
        this.f48715a = c16614tl.f48627a;
        List list = c16614tl.f48628b;
        this.f48716b = list == null ? null : CollectionUtils.unmodifiableListCopy(list);
        this.f48717c = c16614tl.f48629c;
        this.f48718d = c16614tl.f48630d;
        this.f48719e = c16614tl.f48631e;
        List list2 = c16614tl.f48632f;
        this.f48720f = list2 == null ? null : CollectionUtils.unmodifiableListCopy(list2);
        List list3 = c16614tl.f48633g;
        this.f48721g = list3 == null ? null : CollectionUtils.unmodifiableListCopy(list3);
        List list4 = c16614tl.f48634h;
        this.f48722h = list4 == null ? null : CollectionUtils.unmodifiableListCopy(list4);
        Map map = c16614tl.f48635i;
        this.f48723i = map != null ? CollectionUtils.unmodifiableMapCopy(map) : null;
        this.f48724j = c16614tl.f48636j;
        this.f48725k = c16614tl.f48637k;
        this.f48727m = c16614tl.f48639m;
        this.f48733s = c16614tl.f48640n;
        this.f48728n = c16614tl.f48641o;
        this.f48729o = c16614tl.f48642p;
        this.f48726l = c16614tl.f48638l;
        this.f48730p = c16614tl.f48643q;
        this.f48731q = c16614tl.f48644r;
        this.f48732r = c16614tl.f48645s;
        this.f48735u = c16614tl.f48646t;
        this.f48736v = c16614tl.f48647u;
        this.f48737w = c16614tl.f48648v;
        RetryPolicyConfig retryPolicyConfig = c16614tl.f48649w;
        if (retryPolicyConfig == null) {
            C15706Il c15706Il = new C15706Il();
            this.f48734t = new RetryPolicyConfig(c15706Il.f46294w, c15706Il.f46295x);
        } else {
            this.f48734t = retryPolicyConfig;
        }
        this.f48738x = c16614tl.f48650x;
        this.f48739y = c16614tl.f48651y;
        this.f48740z = c16614tl.f48652z;
        this.f48712A = c16614tl.f48624A == null ? new C15827Nl(AbstractC15642G7.f46144a.f46161a) : c16614tl.f48624A;
        this.f48713B = c16614tl.f48625B == null ? Collections.EMPTY_MAP : c16614tl.f48625B;
        this.f48714C = c16614tl.f48626C;
    }

    public final String toString() {
        return "StartupStateModel{uuid='" + this.f48715a + "', reportUrls=" + this.f48716b + ", getAdUrl='" + this.f48717c + "', reportAdUrl='" + this.f48718d + "', certificateUrl='" + this.f48719e + "', hostUrlsFromStartup=" + this.f48720f + ", hostUrlsFromClient=" + this.f48721g + ", diagnosticUrls=" + this.f48722h + ", customSdkHosts=" + this.f48723i + ", encodedClidsFromResponse='" + this.f48724j + "', lastClientClidsForStartupRequest='" + this.f48725k + "', lastChosenForRequestClids='" + this.f48726l + "', collectingFlags=" + this.f48727m + ", obtainTime=" + this.f48728n + ", hadFirstStartup=" + this.f48729o + ", startupDidNotOverrideClids=" + this.f48730p + ", countryInit='" + this.f48731q + "', statSending=" + this.f48732r + ", permissionsCollectingConfig=" + this.f48733s + ", retryPolicyConfig=" + this.f48734t + ", obtainServerTime=" + this.f48735u + ", firstStartupServerTime=" + this.f48736v + ", outdated=" + this.f48737w + ", autoInappCollectingConfig=" + this.f48738x + ", cacheControl=" + this.f48739y + ", attributionConfig=" + this.f48740z + ", startupUpdateConfig=" + this.f48712A + ", modulesRemoteConfigs=" + this.f48713B + ", externalAttributionConfig=" + this.f48714C + '}';
    }
}
