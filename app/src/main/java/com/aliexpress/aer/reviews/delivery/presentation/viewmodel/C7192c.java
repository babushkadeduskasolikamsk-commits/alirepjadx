package com.aliexpress.aer.reviews.delivery.presentation.viewmodel;

import com.aliexpress.aer.core.analytics.C4777h;
import com.aliexpress.aer.reviews.delivery.data.pojo.GetDeliveryReviewConfigTrackInfo;
import com.aliexpress.aer.reviews.product.data.pojo.AnalyticsEventDto;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p222fn.AbstractC14512a;

/* renamed from: com.aliexpress.aer.reviews.delivery.presentation.viewmodel.c */
/* loaded from: classes4.dex */
public final class C7192c extends C4777h {

    /* renamed from: l */
    public GetDeliveryReviewConfigTrackInfo f22617l;

    /* renamed from: m */
    public final Map f22618m;

    public /* synthetic */ C7192c(GetDeliveryReviewConfigTrackInfo getDeliveryReviewConfigTrackInfo, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : getDeliveryReviewConfigTrackInfo);
    }

    /* renamed from: S */
    public static final Unit m27426S(C7192c c7192c) {
        AnalyticsEventDto textInputClick;
        GetDeliveryReviewConfigTrackInfo getDeliveryReviewConfigTrackInfo = c7192c.f22617l;
        if (getDeliveryReviewConfigTrackInfo != null && (textInputClick = getDeliveryReviewConfigTrackInfo.getTextInputClick()) != null) {
            AbstractC14512a.m51068c(textInputClick);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: P */
    public final void m27427P(GetDeliveryReviewConfigTrackInfo getDeliveryReviewConfigTrackInfo) {
        this.f22617l = getDeliveryReviewConfigTrackInfo;
    }

    /* renamed from: Q */
    public final void m27428Q() {
        AnalyticsEventDto snippetExposure;
        GetDeliveryReviewConfigTrackInfo getDeliveryReviewConfigTrackInfo = this.f22617l;
        if (getDeliveryReviewConfigTrackInfo == null || (snippetExposure = getDeliveryReviewConfigTrackInfo.getSnippetExposure()) == null) {
            return;
        }
        AbstractC14512a.m51070e(snippetExposure);
    }

    /* renamed from: R */
    public final void m27429R(int i11) {
        AnalyticsEventDto publishButtonClick;
        GetDeliveryReviewConfigTrackInfo getDeliveryReviewConfigTrackInfo = this.f22617l;
        if (getDeliveryReviewConfigTrackInfo == null || (publishButtonClick = getDeliveryReviewConfigTrackInfo.getPublishButtonClick()) == null) {
            return;
        }
        AbstractC14512a.m51069d(publishButtonClick, TuplesKt.m57998to("quantity_checkbox", Integer.valueOf(i11)));
    }

    /* renamed from: h */
    public final void m27430h() {
        AbstractC14512a.m51067b(this.f22618m, "tracked_text_area_click", new Function0() { // from class: com.aliexpress.aer.reviews.delivery.presentation.viewmodel.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C7192c.m27426S(this.f22616a);
            }
        });
    }

    public C7192c(GetDeliveryReviewConfigTrackInfo getDeliveryReviewConfigTrackInfo) {
        super("My_Reviews");
        this.f22617l = getDeliveryReviewConfigTrackInfo;
        this.f22618m = new LinkedHashMap();
    }
}
