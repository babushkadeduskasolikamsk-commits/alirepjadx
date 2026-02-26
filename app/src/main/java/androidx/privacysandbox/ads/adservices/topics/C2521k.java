package androidx.privacysandbox.ads.adservices.topics;

import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.TopicsManager;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.privacysandbox.ads.adservices.topics.k */
/* loaded from: classes3.dex */
public final class C2521k extends TopicsManagerImplCommon {
    /* JADX WARN: Illegal instructions before constructor call */
    public C2521k(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        TopicsManager topicsManager = TopicsManager.get(context);
        Intrinsics.checkNotNullExpressionValue(topicsManager, "get(context)");
        super(topicsManager);
    }

    @Override // androidx.privacysandbox.ads.adservices.topics.TopicsManagerImplCommon
    /* renamed from: c */
    public GetTopicsRequest mo11550c(AbstractC2512b request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return C2514d.f8949a.m11554a(request);
    }

    @Override // androidx.privacysandbox.ads.adservices.topics.TopicsManagerImplCommon
    /* renamed from: d */
    public C2515e mo11551d(GetTopicsResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        return C2518h.f8952a.m11558b(response);
    }
}
