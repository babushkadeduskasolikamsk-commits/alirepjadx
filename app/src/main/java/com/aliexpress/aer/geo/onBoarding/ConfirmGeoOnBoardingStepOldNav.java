package com.aliexpress.aer.geo.onBoarding;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import androidx.paging.AbstractC2394o;
import bj.InterfaceC3409a;
import com.aliexpress.aer.geo.dto.GeoInfo;
import com.aliexpress.aer.geo.dto.GeoItem;
import com.aliexpress.aer.geo.repository.C5499a;
import com.aliexpress.aer.geo.repository.GetAutoGeoInfoRepositoryImpl;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.eventcenter.InterfaceC8163a;
import com.aliexpress.service.nav.Nav;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.AbstractC18522y;
import kotlinx.coroutines.C18457p1;
import kotlinx.coroutines.InterfaceC18514w;
import org.jetbrains.annotations.Nullable;
import p340jr.C17534b;
import p465ol.AbstractC19824d;

/* loaded from: classes.dex */
public final class ConfirmGeoOnBoardingStepOldNav extends AbstractC19824d implements InterfaceC8163a {

    /* renamed from: j */
    public static final C5488a f18815j = new C5488a(null);

    /* renamed from: d */
    public final FragmentActivity f18816d;

    /* renamed from: e */
    public final InterfaceC3409a f18817e;

    /* renamed from: f */
    public final C17534b f18818f;

    /* renamed from: g */
    public final GetAutoGeoInfoRepositoryImpl f18819g;

    /* renamed from: h */
    public final C5499a f18820h;

    /* renamed from: i */
    public final InterfaceC18514w f18821i;

    /* renamed from: com.aliexpress.aer.geo.onBoarding.ConfirmGeoOnBoardingStepOldNav$a */
    public static final class C5488a {
        public /* synthetic */ C5488a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C5488a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConfirmGeoOnBoardingStepOldNav(FragmentActivity hostActivity, InterfaceC3409a geoAnalytics, C17534b updateShipToUseCase) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(hostActivity, "hostActivity");
        Intrinsics.checkNotNullParameter(geoAnalytics, "geoAnalytics");
        Intrinsics.checkNotNullParameter(updateShipToUseCase, "updateShipToUseCase");
        this.f18816d = hostActivity;
        this.f18817e = geoAnalytics;
        this.f18818f = updateShipToUseCase;
        this.f18819g = new GetAutoGeoInfoRepositoryImpl();
        Context contextM30717b = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b, "getContext(...)");
        this.f18820h = new C5499a(contextM30717b);
        this.f18821i = AbstractC18522y.m59429b(null, 1, null);
    }

    @Override // p465ol.AbstractC19824d
    /* renamed from: c */
    public void mo22134c(boolean z11) {
        EventCenter.m30729a().m30737i(this);
        super.mo22134c(z11);
    }

    @Override // p465ol.AbstractC19824d
    /* renamed from: d */
    public void mo22135d() {
        EventCenter.m30729a().m30735g(this, EventType.build("GeoOnboardingStepScreenClosed", 0));
        m64049f(AbstractC18431j.m59116d(C18457p1.f53675a, null, null, new ConfirmGeoOnBoardingStepOldNav$prepare$1(this, null), 3, null));
    }

    @Override // p465ol.AbstractC19824d
    /* renamed from: g */
    public void mo22136g() {
        AbstractC18431j.m59116d(C18457p1.f53675a, null, null, new ConfirmGeoOnBoardingStepOldNav$start$1(this, null), 3, null);
    }

    /* renamed from: m */
    public final void m22137m(GeoInfo geoInfo) {
        GeoItem country;
        if (((geoInfo == null || (country = geoInfo.getCountry()) == null) ? null : country.getCode()) != null) {
            C17534b c17534b = this.f18818f;
            String code = geoInfo.getCountry().getCode();
            GeoItem region = geoInfo.getRegion();
            String code2 = region != null ? region.getCode() : null;
            GeoItem region2 = geoInfo.getRegion();
            String name = region2 != null ? region2.getName() : null;
            GeoItem city = geoInfo.getCity();
            String code3 = city != null ? city.getCode() : null;
            GeoItem city2 = geoInfo.getCity();
            String name2 = city2 != null ? city2.getName() : null;
            GeoInfo.Gps gps = geoInfo.getGps();
            Double dValueOf = gps != null ? Double.valueOf(gps.getLatitude()) : null;
            GeoInfo.Gps gps2 = geoInfo.getGps();
            c17534b.m57281a(code, code2, name, code3, name2, dValueOf, gps2 != null ? Double.valueOf(gps2.getLongitude()) : null, geoInfo.getPostalCode(), null, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0055  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m22138n(com.aliexpress.aer.geo.dto.AccountGeo r8) {
        /*
            r7 = this;
            com.aliexpress.aer.geo.dto.GeoInfo r0 = r8.getUserGeoInfo()
            com.aliexpress.aer.geo.dto.GeoInfo r3 = r8.getAutoGeoInfo()
            r1 = 0
            if (r0 == 0) goto L16
            com.aliexpress.aer.geo.dto.GeoItem r2 = r0.getRegion()
            if (r2 == 0) goto L16
            java.lang.String r2 = r2.getCode()
            goto L17
        L16:
            r2 = r1
        L17:
            if (r2 != 0) goto L55
            if (r0 == 0) goto L26
            com.aliexpress.aer.geo.dto.GeoItem r2 = r0.getCity()
            if (r2 == 0) goto L26
            java.lang.String r2 = r2.getCode()
            goto L27
        L26:
            r2 = r1
        L27:
            if (r2 != 0) goto L55
            if (r3 == 0) goto L36
            com.aliexpress.aer.geo.dto.GeoItem r2 = r3.getCountry()
            if (r2 == 0) goto L36
            java.lang.String r2 = r2.getCode()
            goto L37
        L36:
            r2 = r1
        L37:
            if (r2 == 0) goto L55
            com.aliexpress.aer.geo.dto.GeoItem r2 = r3.getCountry()
            java.lang.String r2 = r2.getCode()
            if (r0 == 0) goto L4d
            com.aliexpress.aer.geo.dto.GeoItem r4 = r0.getCountry()
            if (r4 == 0) goto L4d
            java.lang.String r1 = r4.getCode()
        L4d:
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r1 == 0) goto L55
            r2 = r3
            goto L56
        L55:
            r2 = r0
        L56:
            r7.m22137m(r2)
            boolean r8 = r8.isShowGeoPanel()
            if (r8 == 0) goto L70
            if (r2 != 0) goto L62
            goto L70
        L62:
            androidx.fragment.app.FragmentActivity r8 = r7.f18816d
            com.aliexpress.aer.geo.onBoarding.ConfirmGeoOnBoardingStepOldNav$ConfirmGeoModalParams r1 = new com.aliexpress.aer.geo.onBoarding.ConfirmGeoOnBoardingStepOldNav$ConfirmGeoModalParams
            r5 = 4
            r6 = 0
            r4 = 0
            r1.<init>(r2, r3, r4, r5, r6)
            r7.m22139o(r8, r1)
            return
        L70:
            r8 = 0
            r7.mo22134c(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.geo.onBoarding.ConfirmGeoOnBoardingStepOldNav.m22138n(com.aliexpress.aer.geo.dto.AccountGeo):void");
    }

    /* renamed from: o */
    public final void m22139o(Activity activity, ConfirmGeoModalParams confirmGeoModalParams) {
        String string = Uri.parse("aliexpress://mixer/open/flow/bottom-sheet").buildUpon().appendQueryParameter("path", "mobile-layout/geo/confirmationModal").appendQueryParameter("interceptors", "[\"mtop\",\"mixer\"]").appendQueryParameter("params", new Gson().m44593w(confirmGeoModalParams)).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Nav.m30740h(activity).m30750D(string);
    }

    @Override // com.aliexpress.service.eventcenter.InterfaceC8163a
    public void onEventHandler(@Nullable EventBean eventBean) {
        Object obj = eventBean != null ? eventBean.object : null;
        Map map = obj instanceof Map ? (Map) obj : null;
        Object obj2 = map != null ? map.get("isFlowFinished") : null;
        Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        mo22134c(true);
    }

    @Metadata(m57990d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m57991d2 = {"Lcom/aliexpress/aer/geo/onBoarding/ConfirmGeoOnBoardingStepOldNav$ConfirmGeoModalParams;", "", "Lcom/aliexpress/aer/geo/dto/GeoInfo;", "popupGeoInfo", "formGeoInfo", "", "analyticsNeedTrackPage", "<init>", "(Lcom/aliexpress/aer/geo/dto/GeoInfo;Lcom/aliexpress/aer/geo/dto/GeoInfo;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/aliexpress/aer/geo/dto/GeoInfo;", "getPopupGeoInfo", "()Lcom/aliexpress/aer/geo/dto/GeoInfo;", "getFormGeoInfo", "Z", "getAnalyticsNeedTrackPage", "()Z", "module-geo_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class ConfirmGeoModalParams {

        @SerializedName("analyticsNeedTrackPage")
        private final boolean analyticsNeedTrackPage;

        @SerializedName("formGeoInfo")
        @Nullable
        private final GeoInfo formGeoInfo;

        @SerializedName("popupGeoInfo")
        @Nullable
        private final GeoInfo popupGeoInfo;

        public ConfirmGeoModalParams(@Nullable GeoInfo geoInfo, @Nullable GeoInfo geoInfo2, boolean z11) {
            this.popupGeoInfo = geoInfo;
            this.formGeoInfo = geoInfo2;
            this.analyticsNeedTrackPage = z11;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ConfirmGeoModalParams)) {
                return false;
            }
            ConfirmGeoModalParams confirmGeoModalParams = (ConfirmGeoModalParams) other;
            return Intrinsics.areEqual(this.popupGeoInfo, confirmGeoModalParams.popupGeoInfo) && Intrinsics.areEqual(this.formGeoInfo, confirmGeoModalParams.formGeoInfo) && this.analyticsNeedTrackPage == confirmGeoModalParams.analyticsNeedTrackPage;
        }

        public int hashCode() {
            GeoInfo geoInfo = this.popupGeoInfo;
            int iHashCode = (geoInfo == null ? 0 : geoInfo.hashCode()) * 31;
            GeoInfo geoInfo2 = this.formGeoInfo;
            return ((iHashCode + (geoInfo2 != null ? geoInfo2.hashCode() : 0)) * 31) + AbstractC2394o.m11299a(this.analyticsNeedTrackPage);
        }

        public String toString() {
            return "ConfirmGeoModalParams(popupGeoInfo=" + this.popupGeoInfo + ", formGeoInfo=" + this.formGeoInfo + ", analyticsNeedTrackPage=" + this.analyticsNeedTrackPage + ")";
        }

        public /* synthetic */ ConfirmGeoModalParams(GeoInfo geoInfo, GeoInfo geoInfo2, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(geoInfo, geoInfo2, (i11 & 4) != 0 ? false : z11);
        }
    }
}
