package com.aliexpress.aer.core.cookie.usecase;

import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import com.aliexpress.aer.core.cookie.InterfaceC4856f;
import com.aliexpress.aer.core.cookie.InterfaceC4860j;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.aer.login.user.data.InterfaceC7034a;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import p364kf.C17759a;
import s30.C21415i;

/* loaded from: classes.dex */
public final class LoadChinaCookiesAndSetUseCase {

    /* renamed from: a */
    public final CookieManager f17364a;

    /* renamed from: b */
    public final InterfaceC4860j f17365b;

    /* renamed from: c */
    public final InterfaceC4856f f17366c;

    /* renamed from: d */
    public final InterfaceC7034a f17367d;

    public LoadChinaCookiesAndSetUseCase(CookieManager androidCookieManager, InterfaceC4860j ssoCookieCreateRepository, InterfaceC4856f domainsStorage, InterfaceC7034a user) {
        Intrinsics.checkNotNullParameter(androidCookieManager, "androidCookieManager");
        Intrinsics.checkNotNullParameter(ssoCookieCreateRepository, "ssoCookieCreateRepository");
        Intrinsics.checkNotNullParameter(domainsStorage, "domainsStorage");
        Intrinsics.checkNotNullParameter(user, "user");
        this.f17364a = androidCookieManager;
        this.f17365b = ssoCookieCreateRepository;
        this.f17366c = domainsStorage;
        this.f17367d = user;
    }

    /* renamed from: i */
    public static final void m20274i(String str, String str2, String str3, Boolean bool) {
        if (bool.booleanValue()) {
            return;
        }
        String str4 = "Set failed for domain=" + str2 + " cookieName=" + str + " cookieValue=" + str3 + "; clear all = " + (!C17759a.m57859q());
        Log.e("CookiesUseCase", str4);
        C21415i.m68740b().m68743e(new AerSetCookieFailedException(str4));
    }

    /* renamed from: k */
    public static final void m20275k(Boolean bool) {
        if (bool.booleanValue()) {
            return;
        }
        Log.e("CookiesUseCase", "Remove all cookies failed");
        C21415i.m68740b().m68743e(new AerRemoveCookieFailedException("Remove all cookies failed"));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m20276d(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.aliexpress.aer.core.cookie.usecase.LoadChinaCookiesAndSetUseCase$execute$1
            if (r0 == 0) goto L13
            r0 = r5
            com.aliexpress.aer.core.cookie.usecase.LoadChinaCookiesAndSetUseCase$execute$1 r0 = (com.aliexpress.aer.core.cookie.usecase.LoadChinaCookiesAndSetUseCase$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.core.cookie.usecase.LoadChinaCookiesAndSetUseCase$execute$1 r0 = new com.aliexpress.aer.core.cookie.usecase.LoadChinaCookiesAndSetUseCase$execute$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Throwable -> L29
            goto L3f
        L29:
            r5 = move-exception
            goto L44
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L33:
            kotlin.ResultKt.throwOnFailure(r5)
            r0.label = r3     // Catch: java.lang.Throwable -> L29
            java.lang.Object r5 = r4.m20277e(r0)     // Catch: java.lang.Throwable -> L29
            if (r5 != r1) goto L3f
            return r1
        L3f:
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r5
        L44:
            java.lang.String r0 = "CookiesUseCase"
            java.lang.String r1 = "Load and set cookies failed"
            android.util.Log.e(r0, r1, r5)
            s30.i r0 = s30.C21415i.m68740b()
            r0.m68743e(r5)
            r5 = 0
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.cookie.usecase.LoadChinaCookiesAndSetUseCase.m20276d(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0058, code lost:
    
        if (m20281j(r6, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m20277e(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.aliexpress.aer.core.cookie.usecase.LoadChinaCookiesAndSetUseCase$executeInternal$1
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.aer.core.cookie.usecase.LoadChinaCookiesAndSetUseCase$executeInternal$1 r0 = (com.aliexpress.aer.core.cookie.usecase.LoadChinaCookiesAndSetUseCase$executeInternal$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.core.cookie.usecase.LoadChinaCookiesAndSetUseCase$executeInternal$1 r0 = new com.aliexpress.aer.core.cookie.usecase.LoadChinaCookiesAndSetUseCase$executeInternal$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r6)
            goto L5b
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L34:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L46
        L38:
            kotlin.ResultKt.throwOnFailure(r6)
            com.aliexpress.aer.core.cookie.j r6 = r5.f17365b
            r0.label = r4
            java.lang.Object r6 = r6.mo20256a(r0)
            if (r6 != r1) goto L46
            goto L5a
        L46:
            com.aliexpress.aer.core.cookie.j$a r6 = (com.aliexpress.aer.core.cookie.InterfaceC4860j.a) r6
            boolean r2 = r6 instanceof com.aliexpress.aer.core.cookie.InterfaceC4860j.a.b
            if (r2 == 0) goto L5e
            com.aliexpress.aer.core.cookie.j$a$b r6 = (com.aliexpress.aer.core.cookie.InterfaceC4860j.a.b) r6
            java.util.Map r6 = r6.m20257a()
            r0.label = r3
            java.lang.Object r6 = r5.m20281j(r6, r0)
            if (r6 != r1) goto L5b
        L5a:
            return r1
        L5b:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L5e:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.cookie.usecase.LoadChinaCookiesAndSetUseCase.m20277e(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: f */
    public final Map m20278f() {
        if (!C17759a.m57832a0()) {
            return MapsKt.emptyMap();
        }
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{".aerwallet.ru", "https://aerwallet.ru", ".wallet-fe-main-master.wdev1.aerwallet.ru", "https://wallet-fe-main-master.wdev1.aerwallet.ru"});
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listListOf, 10)), 16));
        for (Object obj : listListOf) {
            linkedHashMap.put(obj, AbstractC4868c.m20285a(this.f17364a.getCookie((String) obj)));
        }
        return linkedHashMap;
    }

    /* renamed from: g */
    public final Map m20279g(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            String str = (String) entry.getKey();
            linkedHashMap.put(key, MapsKt.plus(AbstractC4868c.m20285a(this.f17364a.getCookie(str)), (Map) entry.getValue()));
        }
        return MapsKt.plus(linkedHashMap, m20278f());
    }

    /* renamed from: h */
    public final void m20280h(final String str, final String str2, final String str3) {
        str3.length();
        this.f17364a.setCookie(str, str2 + "=" + str3, new ValueCallback() { // from class: com.aliexpress.aer.core.cookie.usecase.b
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                LoadChinaCookiesAndSetUseCase.m20274i(str2, str, str3, (Boolean) obj);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m20281j(java.util.Map r13, kotlin.coroutines.Continuation r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof com.aliexpress.aer.core.cookie.usecase.LoadChinaCookiesAndSetUseCase$setCookies$1
            if (r0 == 0) goto L14
            r0 = r14
            com.aliexpress.aer.core.cookie.usecase.LoadChinaCookiesAndSetUseCase$setCookies$1 r0 = (com.aliexpress.aer.core.cookie.usecase.LoadChinaCookiesAndSetUseCase$setCookies$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r14 = r0
            goto L1a
        L14:
            com.aliexpress.aer.core.cookie.usecase.LoadChinaCookiesAndSetUseCase$setCookies$1 r0 = new com.aliexpress.aer.core.cookie.usecase.LoadChinaCookiesAndSetUseCase$setCookies$1
            r0.<init>(r12, r14)
            goto L12
        L1a:
            java.lang.Object r0 = r14.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r14.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r13 = r14.L$0
            java.util.Map r13 = (java.util.Map) r13
            kotlin.ResultKt.throwOnFailure(r0)
            goto Lb8
        L30:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L38:
            kotlin.ResultKt.throwOnFailure(r0)
            java.util.LinkedList r2 = new java.util.LinkedList
            r2.<init>()
            java.util.Map r0 = r12.m20279g(r13)     // Catch: java.lang.Throwable -> L55
            boolean r4 = p364kf.C17759a.m57859q()     // Catch: java.lang.Throwable -> L55
            if (r4 != 0) goto L57
            android.webkit.CookieManager r4 = r12.f17364a     // Catch: java.lang.Throwable -> L55
            com.aliexpress.aer.core.cookie.usecase.a r5 = new com.aliexpress.aer.core.cookie.usecase.a     // Catch: java.lang.Throwable -> L55
            r5.<init>()     // Catch: java.lang.Throwable -> L55
            r4.removeAllCookies(r5)     // Catch: java.lang.Throwable -> L55
            goto L57
        L55:
            r0 = move-exception
            goto L9f
        L57:
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L55
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L55
        L5f:
            boolean r4 = r0.hasNext()     // Catch: java.lang.Throwable -> L55
            if (r4 == 0) goto La6
            java.lang.Object r4 = r0.next()     // Catch: java.lang.Throwable -> L55
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4     // Catch: java.lang.Throwable -> L55
            java.lang.Object r5 = r4.getKey()     // Catch: java.lang.Throwable -> L55
            r6 = r5
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6     // Catch: java.lang.Throwable -> L55
            java.lang.String r5 = ","
            java.lang.String[] r7 = new java.lang.String[]{r5}     // Catch: java.lang.Throwable -> L55
            r10 = 6
            r11 = 0
            r8 = 0
            r9 = 0
            java.util.List r5 = kotlin.text.StringsKt.split$default(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L55
            java.lang.Iterable r5 = (java.lang.Iterable) r5     // Catch: java.lang.Throwable -> L55
            java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> L55
        L86:
            boolean r6 = r5.hasNext()     // Catch: java.lang.Throwable -> L55
            if (r6 == 0) goto L5f
            java.lang.Object r6 = r5.next()     // Catch: java.lang.Throwable -> L55
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Throwable -> L55
            java.lang.Object r7 = r4.getValue()     // Catch: java.lang.Throwable -> L55
            java.util.Map r7 = (java.util.Map) r7     // Catch: java.lang.Throwable -> L55
            r12.m20282l(r6, r7)     // Catch: java.lang.Throwable -> L55
            r2.add(r6)     // Catch: java.lang.Throwable -> L55
            goto L86
        L9f:
            java.lang.String r4 = "CookiesUseCase"
            java.lang.String r5 = "Set cookies failed"
            android.util.Log.e(r4, r5, r0)
        La6:
            android.webkit.CookieManager r0 = r12.f17364a
            r0.flush()
            com.aliexpress.aer.core.cookie.f r0 = r12.f17366c
            r14.L$0 = r13
            r14.label = r3
            java.lang.Object r14 = r0.mo20237a(r2, r14)
            if (r14 != r1) goto Lb8
            return r1
        Lb8:
            r12.m20283m(r13)
            r12.m20284n(r13)
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.cookie.usecase.LoadChinaCookiesAndSetUseCase.m20281j(java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: l */
    public final void m20282l(String str, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            m20280h(str, (String) entry.getKey(), (String) entry.getValue());
        }
    }

    /* renamed from: m */
    public final Object m20283m(Map domainsMap) {
        Intrinsics.checkNotNullParameter(domainsMap, "domainsMap");
        try {
            Result.Companion companion = Result.INSTANCE;
            LinkedList linkedList = new LinkedList();
            for (Map.Entry entry : domainsMap.entrySet()) {
                Iterator it = StringsKt.split$default((CharSequence) entry.getKey(), new String[]{","}, false, 0, 6, (Object) null).iterator();
                while (it.hasNext()) {
                    Map mapM20285a = AbstractC4868c.m20285a(this.f17364a.getCookie((String) it.next()));
                    for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                        if (!Intrinsics.areEqual(entry2.getValue(), mapM20285a.get(entry2.getKey()))) {
                            linkedList.add(entry2.getKey());
                        }
                    }
                }
            }
            if (!linkedList.isEmpty()) {
                String str = "Values from android cookie manager and from response from back-end does not match for cookies: " + CollectionsKt.joinToString$default(linkedList, AVFSCacheConstants.COMMA_SEP, null, null, 0, null, null, 62, null);
                Log.e("CookiesUseCase", str);
                C21415i.m68740b().m68743e(new AerVerifySetCookiesFailedException(str));
            }
            return Result.m74317constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
    }

    /* renamed from: n */
    public final void m20284n(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) ((Map) entry.getValue()).get("xman_t");
            if (str != null) {
                if (this.f17367d.mo26839a() && str.length() == 64) {
                    String str2 = "User is logged in and xman_t cookie length is 64 for domain=" + entry.getKey();
                    Log.e("CookiesUseCase", str2);
                    C21415i.m68740b().m68743e(new AerXmantLoggedInCookieLength64Exception(str2));
                } else if (!this.f17367d.mo26839a() && str.length() != 64) {
                    String str3 = "User is not logged in and xman_t cookie length is not 64 for domain=" + entry.getKey();
                    Log.e("CookiesUseCase", str3);
                    C21415i.m68740b().m68743e(new AerXmantNotLoggedInCookieLengthNot64Exception(str3));
                }
            }
        }
    }

    public /* synthetic */ LoadChinaCookiesAndSetUseCase(CookieManager cookieManager, InterfaceC4860j interfaceC4860j, InterfaceC4856f interfaceC4856f, InterfaceC7034a interfaceC7034a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(cookieManager, interfaceC4860j, interfaceC4856f, (i11 & 8) != 0 ? C7039f.f22165a : interfaceC7034a);
    }
}
