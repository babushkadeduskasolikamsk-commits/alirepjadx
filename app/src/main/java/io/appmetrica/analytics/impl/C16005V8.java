package io.appmetrica.analytics.impl;

import androidx.annotation.VisibleForTesting;
import java.util.HashMap;
import java.util.LinkedList;

/* renamed from: io.appmetrica.analytics.impl.V8 */
/* loaded from: classes6.dex */
public final class C16005V8 extends AbstractC16083Ye {

    /* renamed from: a */
    public final C15871Ph f46961a;

    /* renamed from: b */
    public final HashMap f46962b;

    /* renamed from: c */
    public final C15664H4 f46963c;

    public C16005V8(C16348j5 c16348j5) {
        C15871Ph c15871Ph = new C15871Ph(c16348j5);
        this.f46961a = c15871Ph;
        this.f46963c = new C15664H4(c15871Ph);
        this.f46962b = m54346a();
    }

    /* renamed from: a */
    public final HashMap m54346a() {
        HashMap map = new HashMap();
        map.put(EnumC15935Sa.EVENT_TYPE_ACTIVATION, new C16317i(this.f46961a));
        map.put(EnumC15935Sa.EVENT_TYPE_START, new C15826Nk(this.f46961a));
        map.put(EnumC15935Sa.EVENT_TYPE_REGULAR, new C16259fg(this.f46961a));
        C16103Za c16103Za = new C16103Za(this.f46961a);
        map.put(EnumC15935Sa.EVENT_TYPE_EXCEPTION_USER_PROTOBUF, c16103Za);
        map.put(EnumC15935Sa.EVENT_TYPE_EXCEPTION_USER_CUSTOM_PROTOBUF, c16103Za);
        map.put(EnumC15935Sa.EVENT_TYPE_SEND_REFERRER, c16103Za);
        map.put(EnumC15935Sa.EVENT_TYPE_CUSTOM_EVENT, c16103Za);
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_SET_SESSION_EXTRA;
        C15871Ph c15871Ph = this.f46961a;
        map.put(enumC15935Sa, new C15705Ik(c15871Ph, c15871Ph.f46686t));
        map.put(EnumC15935Sa.EVENT_TYPE_APP_OPEN, new C16434mg(this.f46961a));
        map.put(EnumC15935Sa.EVENT_TYPE_PURGE_BUFFER, new C16433mf(this.f46961a));
        map.put(EnumC15935Sa.EVENT_TYPE_CURRENT_SESSION_NATIVE_CRASH_PROTOBUF, new C16599t6(this.f46961a));
        map.put(EnumC15935Sa.EVENT_TYPE_PREV_SESSION_NATIVE_CRASH_PROTOBUF, new C15915Re(this.f46961a));
        map.put(EnumC15935Sa.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_FILE, new C15995Um(this.f46961a));
        C15971Tm c15971Tm = new C15971Tm(this.f46961a);
        map.put(EnumC15935Sa.EVENT_TYPE_EXCEPTION_UNHANDLED_PROTOBUF, c15971Tm);
        map.put(EnumC15935Sa.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_INTENT, c15971Tm);
        map.put(EnumC15935Sa.EVENT_TYPE_ANR, c16103Za);
        EnumC15935Sa enumC15935Sa2 = EnumC15935Sa.EVENT_TYPE_APP_ENVIRONMENT_UPDATED;
        C15871Ph c15871Ph2 = this.f46961a;
        map.put(enumC15935Sa2, new C15705Ik(c15871Ph2, c15871Ph2.f46671e));
        EnumC15935Sa enumC15935Sa3 = EnumC15935Sa.EVENT_TYPE_APP_ENVIRONMENT_CLEARED;
        C15871Ph c15871Ph3 = this.f46961a;
        map.put(enumC15935Sa3, new C15705Ik(c15871Ph3, c15871Ph3.f46672f));
        map.put(EnumC15935Sa.EVENT_TYPE_SEND_USER_PROFILE, c16103Za);
        EnumC15935Sa enumC15935Sa4 = EnumC15935Sa.EVENT_TYPE_SET_USER_PROFILE_ID;
        C15871Ph c15871Ph4 = this.f46961a;
        map.put(enumC15935Sa4, new C15705Ik(c15871Ph4, c15871Ph4.f46677k));
        map.put(EnumC15935Sa.EVENT_TYPE_SEND_REVENUE_EVENT, c16103Za);
        map.put(EnumC15935Sa.EVENT_TYPE_SEND_AD_REVENUE_EVENT, c16103Za);
        map.put(EnumC15935Sa.EVENT_TYPE_CLEANUP, c16103Za);
        map.put(EnumC15935Sa.EVENT_TYPE_SEND_ECOMMERCE_EVENT, c16103Za);
        map.put(EnumC15935Sa.EVENT_TYPE_WEBVIEW_SYNC, c16103Za);
        map.put(EnumC15935Sa.EVENT_CLIENT_EXTERNAL_ATTRIBUTION, new C15519B9(this.f46961a));
        return map;
    }

    /* renamed from: b */
    public final C15871Ph m54348b() {
        return this.f46961a;
    }

    /* renamed from: a */
    public final void m54347a(EnumC15935Sa enumC15935Sa, AbstractC16303ha abstractC16303ha) {
        this.f46962b.put(enumC15935Sa, abstractC16303ha);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16083Ye
    /* renamed from: a */
    public final AbstractC15981U8 mo54245a(int i11) {
        LinkedList linkedList = new LinkedList();
        EnumC15935Sa enumC15935SaM54226a = EnumC15935Sa.m54226a(i11);
        C15664H4 c15664h4 = this.f46963c;
        if (c15664h4 != null) {
            c15664h4.m53843a(enumC15935SaM54226a, linkedList);
        }
        AbstractC16303ha abstractC16303ha = (AbstractC16303ha) this.f46962b.get(enumC15935SaM54226a);
        if (abstractC16303ha != null) {
            abstractC16303ha.mo53662a(linkedList);
        }
        return new C15957T8(linkedList);
    }

    @VisibleForTesting
    /* renamed from: a */
    public final AbstractC16303ha m54345a(EnumC15935Sa enumC15935Sa) {
        return (AbstractC16303ha) this.f46962b.get(enumC15935Sa);
    }
}
