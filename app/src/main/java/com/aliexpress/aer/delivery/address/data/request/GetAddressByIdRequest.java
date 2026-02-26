package com.aliexpress.aer.delivery.address.data.request;

import androidx.annotation.Keep;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.aliexpress.aer.delivery.address.data.model.Address;
import gh.AbstractC14850c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005a1.AbstractC0051k;
import ph.AbstractC20196j;

/* loaded from: classes4.dex */
public final class GetAddressByIdRequest extends AbstractC14850c {

    /* renamed from: d */
    public final Class f18473d;

    /* renamed from: e */
    public final Task.Post f18474e;

    @Keep
    @Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m57991d2 = {"Lcom/aliexpress/aer/delivery/address/data/request/GetAddressByIdRequest$Body;", "", "addressId", "", "<init>", "(J)V", "getAddressId", "()J", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class Body {
        private final long addressId;

        public Body(long j11) {
            this.addressId = j11;
        }

        public static /* synthetic */ Body copy$default(Body body, long j11, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                j11 = body.addressId;
            }
            return body.copy(j11);
        }

        /* renamed from: component1, reason: from getter */
        public final long getAddressId() {
            return this.addressId;
        }

        @NotNull
        public final Body copy(long addressId) {
            return new Body(addressId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Body) && this.addressId == ((Body) other).addressId;
        }

        public final long getAddressId() {
            return this.addressId;
        }

        public int hashCode() {
            return AbstractC0051k.m126a(this.addressId);
        }

        @NotNull
        public String toString() {
            return "Body(addressId=" + this.addressId + ")";
        }
    }

    /* renamed from: com.aliexpress.aer.delivery.address.data.request.GetAddressByIdRequest$a */
    public static final class C5362a implements Function1 {

        /* renamed from: com.aliexpress.aer.delivery.address.data.request.GetAddressByIdRequest$a$a */
        public static final class a implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return "aer-jsonapi/bl/maps/v1/address/app/address-by-id";
            }
        }

        /* renamed from: a */
        public final void m21756a(RequestBuilder configure) {
            Intrinsics.checkNotNullParameter(configure, "$this$configure");
            configure.path(new a());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m21756a((RequestBuilder) obj);
            return Unit.INSTANCE;
        }
    }

    public GetAddressByIdRequest(Body body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.f18473d = Address.class;
        this.f18474e = AbstractC20196j.m64681f(this, body);
        m52098a(new C5362a());
    }

    @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Task.Post getTask() {
        return this.f18474e;
    }

    @Override // com.aliexpress.aer.core.network.model.request.Request
    public Class getResponseClass() {
        return this.f18473d;
    }
}
