package com.aliexpress.aer.affiliate.tracker.model;

import androidx.paging.AbstractC2394o;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qa0.InterfaceC20417b;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21830d;
import ua0.AbstractC22084b2;
import ua0.AbstractC22159q2;
import ua0.C22180v2;

@Metadata(m57990d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001a\b\u0081\b\u0018\u0000 ,2\u00020\u0001:\u0002-,B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tB?\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0019J:\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0019J\u0010\u0010!\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010$\u001a\u00020\u00042\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010(\u001a\u0004\b)\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010(\u001a\u0004\b*\u0010\u001bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b+\u0010\u0019¨\u0006."}, m57991d2 = {"Lcom/aliexpress/aer/affiliate/tracker/model/AffiliateState;", "", "", "legacyAffiliateParameter", "", "trackPageView", "trackRecommendation", "passThroughParams", "<init>", "(Ljava/lang/String;ZZLjava/lang/String;)V", "", "seen0", "Lua0/q2;", "serializationConstructorMarker", "(ILjava/lang/String;ZZLjava/lang/String;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "write$Self$module_affiliate_tracker_release", "(Lcom/aliexpress/aer/affiliate/tracker/model/AffiliateState;Lta0/d;Lsa0/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "component4", "copy", "(Ljava/lang/String;ZZLjava/lang/String;)Lcom/aliexpress/aer/affiliate/tracker/model/AffiliateState;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLegacyAffiliateParameter", "Z", "getTrackPageView", "getTrackRecommendation", "getPassThroughParams", "Companion", "$serializer", "module-affiliate-tracker_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class AffiliateState {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("legacy_affiliate_parameter")
    @NotNull
    private final String legacyAffiliateParameter;

    @SerializedName("pass_through_params")
    @Nullable
    private final String passThroughParams;

    @SerializedName("track_page_view")
    private final boolean trackPageView;

    @SerializedName("track_recommendation")
    private final boolean trackRecommendation;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/affiliate/tracker/model/AffiliateState$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/aliexpress/aer/affiliate/tracker/model/AffiliateState;", "serializer", "()Lqa0/b;", "module-affiliate-tracker_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return AffiliateState$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ AffiliateState(int i11, String str, boolean z11, boolean z12, String str2, AbstractC22159q2 abstractC22159q2) {
        if (1 != (i11 & 1)) {
            AbstractC22084b2.m70440a(i11, 1, AffiliateState$$serializer.INSTANCE.getDescriptor());
        }
        this.legacyAffiliateParameter = str;
        if ((i11 & 2) == 0) {
            this.trackPageView = false;
        } else {
            this.trackPageView = z11;
        }
        if ((i11 & 4) == 0) {
            this.trackRecommendation = false;
        } else {
            this.trackRecommendation = z12;
        }
        if ((i11 & 8) == 0) {
            this.passThroughParams = null;
        } else {
            this.passThroughParams = str2;
        }
    }

    public static /* synthetic */ AffiliateState copy$default(AffiliateState affiliateState, String str, boolean z11, boolean z12, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = affiliateState.legacyAffiliateParameter;
        }
        if ((i11 & 2) != 0) {
            z11 = affiliateState.trackPageView;
        }
        if ((i11 & 4) != 0) {
            z12 = affiliateState.trackRecommendation;
        }
        if ((i11 & 8) != 0) {
            str2 = affiliateState.passThroughParams;
        }
        return affiliateState.copy(str, z11, z12, str2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$module_affiliate_tracker_release(AffiliateState self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        output.mo69759s(serialDesc, 0, self.legacyAffiliateParameter);
        if (output.mo60133u(serialDesc, 1) || self.trackPageView) {
            output.mo69749C(serialDesc, 1, self.trackPageView);
        }
        if (output.mo60133u(serialDesc, 2) || self.trackRecommendation) {
            output.mo69749C(serialDesc, 2, self.trackRecommendation);
        }
        if (!output.mo60133u(serialDesc, 3) && self.passThroughParams == null) {
            return;
        }
        output.mo60156D(serialDesc, 3, C22180v2.f65818a, self.passThroughParams);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getLegacyAffiliateParameter() {
        return this.legacyAffiliateParameter;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getTrackPageView() {
        return this.trackPageView;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getTrackRecommendation() {
        return this.trackRecommendation;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final String getPassThroughParams() {
        return this.passThroughParams;
    }

    @NotNull
    public final AffiliateState copy(@NotNull String legacyAffiliateParameter, boolean trackPageView, boolean trackRecommendation, @Nullable String passThroughParams) {
        Intrinsics.checkNotNullParameter(legacyAffiliateParameter, "legacyAffiliateParameter");
        return new AffiliateState(legacyAffiliateParameter, trackPageView, trackRecommendation, passThroughParams);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliateState)) {
            return false;
        }
        AffiliateState affiliateState = (AffiliateState) other;
        return Intrinsics.areEqual(this.legacyAffiliateParameter, affiliateState.legacyAffiliateParameter) && this.trackPageView == affiliateState.trackPageView && this.trackRecommendation == affiliateState.trackRecommendation && Intrinsics.areEqual(this.passThroughParams, affiliateState.passThroughParams);
    }

    @NotNull
    public final String getLegacyAffiliateParameter() {
        return this.legacyAffiliateParameter;
    }

    @Nullable
    public final String getPassThroughParams() {
        return this.passThroughParams;
    }

    public final boolean getTrackPageView() {
        return this.trackPageView;
    }

    public final boolean getTrackRecommendation() {
        return this.trackRecommendation;
    }

    public int hashCode() {
        int iHashCode = ((((this.legacyAffiliateParameter.hashCode() * 31) + AbstractC2394o.m11299a(this.trackPageView)) * 31) + AbstractC2394o.m11299a(this.trackRecommendation)) * 31;
        String str = this.passThroughParams;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "AffiliateState(legacyAffiliateParameter=" + this.legacyAffiliateParameter + ", trackPageView=" + this.trackPageView + ", trackRecommendation=" + this.trackRecommendation + ", passThroughParams=" + this.passThroughParams + ")";
    }

    public AffiliateState(@NotNull String legacyAffiliateParameter, boolean z11, boolean z12, @Nullable String str) {
        Intrinsics.checkNotNullParameter(legacyAffiliateParameter, "legacyAffiliateParameter");
        this.legacyAffiliateParameter = legacyAffiliateParameter;
        this.trackPageView = z11;
        this.trackRecommendation = z12;
        this.passThroughParams = str;
    }

    public /* synthetic */ AffiliateState(String str, boolean z11, boolean z12, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? false : z11, (i11 & 4) != 0 ? false : z12, (i11 & 8) != 0 ? null : str2);
    }
}
