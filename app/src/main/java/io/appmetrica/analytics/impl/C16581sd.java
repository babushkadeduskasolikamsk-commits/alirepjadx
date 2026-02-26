package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.BuildConfig;
import io.appmetrica.analytics.coreutils.internal.executors.BlockingExecutor;
import io.appmetrica.analytics.coreutils.internal.network.UserAgent;
import io.appmetrica.analytics.networktasks.internal.AESRSARequestBodyEncrypter;
import io.appmetrica.analytics.networktasks.internal.AllHostsExponentialBackoffPolicy;
import io.appmetrica.analytics.networktasks.internal.DefaultResponseValidityChecker;
import io.appmetrica.analytics.networktasks.internal.ExponentialBackoffDataHolder;
import io.appmetrica.analytics.networktasks.internal.FullUrlFormer;
import io.appmetrica.analytics.networktasks.internal.NetworkTask;
import io.appmetrica.analytics.networktasks.internal.RequestDataHolder;
import io.appmetrica.analytics.networktasks.internal.ResponseDataHolder;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt;

/* renamed from: io.appmetrica.analytics.impl.sd */
/* loaded from: classes6.dex */
public final class C16581sd {

    /* renamed from: a */
    public static final C16581sd f48556a = new C16581sd();

    /* renamed from: b */
    public static final LinkedHashMap f48557b = new LinkedHashMap();

    /* renamed from: c */
    public static final String f48558c = UserAgent.getFor(BuildConfig.LIBRARY_PACKAGE_NAME, "6.3.0", "50067115");

    /* renamed from: a */
    public final synchronized ExponentialBackoffDataHolder m55375a(EnumC16531qd enumC16531qd) {
        Object exponentialBackoffDataHolder;
        try {
            LinkedHashMap linkedHashMap = f48557b;
            exponentialBackoffDataHolder = linkedHashMap.get(enumC16531qd);
            if (exponentialBackoffDataHolder == null) {
                exponentialBackoffDataHolder = new ExponentialBackoffDataHolder(new C16503pa(C16278ga.f47728C.m54878w(), enumC16531qd));
                linkedHashMap.put(enumC16531qd, exponentialBackoffDataHolder);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (ExponentialBackoffDataHolder) exponentialBackoffDataHolder;
    }

    /* renamed from: a */
    public static final NetworkTask m55374a(C16348j5 c16348j5) {
        AESRSARequestBodyEncrypter aESRSARequestBodyEncrypter = new AESRSARequestBodyEncrypter();
        C15526Bg c15526Bg = new C15526Bg(aESRSARequestBodyEncrypter);
        C16454nb c16454nb = new C16454nb(c16348j5);
        return new NetworkTask(new BlockingExecutor(), new C16627u9(c16348j5.f47952a), new AllHostsExponentialBackoffPolicy(f48556a.m55375a(EnumC16531qd.REPORT)), new C16037Wg(c16348j5, c15526Bg, c16454nb, new FullUrlFormer(c15526Bg, c16454nb), new RequestDataHolder(), new ResponseDataHolder(new DefaultResponseValidityChecker()), c16348j5.m54995h(), c16348j5.m55002o(), c16348j5.m55008u(), aESRSARequestBodyEncrypter), CollectionsKt.listOf(new C16366jn()), f48558c);
    }
}
