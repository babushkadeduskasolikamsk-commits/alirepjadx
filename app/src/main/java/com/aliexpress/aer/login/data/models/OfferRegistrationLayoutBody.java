package com.aliexpress.aer.login.data.models;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m57991d2 = {"Lcom/aliexpress/aer/login/data/models/OfferRegistrationLayoutBody;", "", "phone", "", "<init>", "(Ljava/lang/String;)V", "getPhone", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "module-login_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class OfferRegistrationLayoutBody {

    @Nullable
    private final String phone;

    public OfferRegistrationLayoutBody(@Nullable String str) {
        this.phone = str;
    }

    public static /* synthetic */ OfferRegistrationLayoutBody copy$default(OfferRegistrationLayoutBody offerRegistrationLayoutBody, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = offerRegistrationLayoutBody.phone;
        }
        return offerRegistrationLayoutBody.copy(str);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getPhone() {
        return this.phone;
    }

    @NotNull
    public final OfferRegistrationLayoutBody copy(@Nullable String phone) {
        return new OfferRegistrationLayoutBody(phone);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OfferRegistrationLayoutBody) && Intrinsics.areEqual(this.phone, ((OfferRegistrationLayoutBody) other).phone);
    }

    @Nullable
    public final String getPhone() {
        return this.phone;
    }

    public int hashCode() {
        String str = this.phone;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @NotNull
    public String toString() {
        return "OfferRegistrationLayoutBody(phone=" + this.phone + ")";
    }
}
