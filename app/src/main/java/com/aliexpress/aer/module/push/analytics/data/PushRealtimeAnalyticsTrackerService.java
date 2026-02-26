package com.aliexpress.aer.module.push.analytics.data;

import com.aliexpress.aer.module.push.analytics.data.model.pojo.PushRealtimeAnalyticsBody;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19769x;
import org.android.agoo.common.AgooConstants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.C20800u;
import retrofit2.C20801v;
import retrofit2.http.Body;
import retrofit2.http.POST;
import xc0.C22968a;

@Metadata(m57990d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 \b2\u00020\u0001:\u0001\bJ \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m57991d2 = {"Lcom/aliexpress/aer/module/push/analytics/data/PushRealtimeAnalyticsTrackerService;", "", "Lcom/aliexpress/aer/module/push/analytics/data/model/pojo/PushRealtimeAnalyticsBody;", AgooConstants.MESSAGE_BODY, "Lretrofit2/u;", "Ljava/lang/Void;", "track", "(Lcom/aliexpress/aer/module/push/analytics/data/model/pojo/PushRealtimeAnalyticsBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "module-push-analytics_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public interface PushRealtimeAnalyticsTrackerService {

    /* renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f22188a;

    /* renamed from: com.aliexpress.aer.module.push.analytics.data.PushRealtimeAnalyticsTrackerService$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f22188a = new Companion();

        /* renamed from: a */
        public final PushRealtimeAnalyticsTrackerService m26882a() throws SecurityException {
            Object objM66607b = new C20801v.b().m66617b(m26883b()).m66621f(new C19769x.a().m63630d()).m66616a(C22968a.m72818f()).m66619d().m66607b(PushRealtimeAnalyticsTrackerService.class);
            Intrinsics.checkNotNullExpressionValue(objM66607b, "create(...)");
            return (PushRealtimeAnalyticsTrackerService) objM66607b;
        }

        /* renamed from: b */
        public final String m26883b() {
            return "https://aemetrics.aliexpress.ru/";
        }
    }

    @POST("v2/collect/mobile/push")
    @Nullable
    Object track(@Body @NotNull PushRealtimeAnalyticsBody pushRealtimeAnalyticsBody, @NotNull Continuation<? super C20800u<Void>> continuation);
}
