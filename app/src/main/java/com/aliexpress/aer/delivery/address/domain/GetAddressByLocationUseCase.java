package com.aliexpress.aer.delivery.address.domain;

import com.aliexpress.aer.delivery.address.domain.model.Location;
import com.aliexpress.aer.delivery.address.presentation.p075vm.state.InterfaceC5474j;
import com.aliexpress.service.utils.AbstractC8190i;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.InterfaceC18512v1;
import org.jetbrains.annotations.NotNull;
import p746xi.InterfaceC23006a;

/* loaded from: classes4.dex */
public final class GetAddressByLocationUseCase {

    /* renamed from: g */
    public static final C5377a f18539g = new C5377a(null);

    /* renamed from: a */
    public final InterfaceC5389i f18540a;

    /* renamed from: b */
    public final InterfaceC23006a f18541b;

    /* renamed from: c */
    public final InterfaceC5474j f18542c;

    /* renamed from: d */
    public final C5381a f18543d;

    /* renamed from: e */
    public final InterfaceC18448n0 f18544e;

    /* renamed from: f */
    public InterfaceC18512v1 f18545f;

    @Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\u0012\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/delivery/address/domain/GetAddressByLocationUseCase$UnsuccessfulResponseException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "cause", "<init>", "(Ljava/lang/Exception;)V", "getCause", "()Ljava/lang/Exception;", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class UnsuccessfulResponseException extends Exception {

        @NotNull
        private final Exception cause;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnsuccessfulResponseException(@NotNull Exception cause) {
            super(cause);
            Intrinsics.checkNotNullParameter(cause, "cause");
            this.cause = cause;
        }

        @Override // java.lang.Throwable
        @NotNull
        public Exception getCause() {
            return this.cause;
        }
    }

    /* renamed from: com.aliexpress.aer.delivery.address.domain.GetAddressByLocationUseCase$a */
    public static final class C5377a {
        public /* synthetic */ C5377a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C5377a() {
        }
    }

    /* renamed from: com.aliexpress.aer.delivery.address.domain.GetAddressByLocationUseCase$b */
    public interface InterfaceC5378b {

        /* renamed from: com.aliexpress.aer.delivery.address.domain.GetAddressByLocationUseCase$b$a */
        public static final class a implements InterfaceC5378b {

            /* renamed from: a */
            public final Exception f18546a;

            public a(Exception exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                this.f18546a = exception;
            }

            /* renamed from: a */
            public final Exception m21790a() {
                return this.f18546a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.areEqual(this.f18546a, ((a) obj).f18546a);
            }

            public int hashCode() {
                return this.f18546a.hashCode();
            }

            public String toString() {
                return "Error(exception=" + this.f18546a + ")";
            }
        }
    }

    public GetAddressByLocationUseCase(InterfaceC5389i reverseGeocodingRepository, InterfaceC23006a addressStateConsumer, InterfaceC5474j resultSignalConsumer, C5381a addressModifier, InterfaceC18448n0 coroutineScope) {
        Intrinsics.checkNotNullParameter(reverseGeocodingRepository, "reverseGeocodingRepository");
        Intrinsics.checkNotNullParameter(addressStateConsumer, "addressStateConsumer");
        Intrinsics.checkNotNullParameter(resultSignalConsumer, "resultSignalConsumer");
        Intrinsics.checkNotNullParameter(addressModifier, "addressModifier");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.f18540a = reverseGeocodingRepository;
        this.f18541b = addressStateConsumer;
        this.f18542c = resultSignalConsumer;
        this.f18543d = addressModifier;
        this.f18544e = coroutineScope;
    }

    /* renamed from: e */
    public final void m21788e() {
        AbstractC8190i.m30863a("GetAddressByLocationUseCase", "cancel()", new Object[0]);
        InterfaceC18512v1 interfaceC18512v1 = this.f18545f;
        if (interfaceC18512v1 != null) {
            InterfaceC18512v1.a.m59396a(interfaceC18512v1, null, 1, null);
        }
    }

    /* renamed from: f */
    public final void m21789f(Location location) {
        Intrinsics.checkNotNullParameter(location, "location");
        InterfaceC18512v1 interfaceC18512v1 = this.f18545f;
        if (interfaceC18512v1 != null) {
            InterfaceC18512v1.a.m59396a(interfaceC18512v1, null, 1, null);
        }
        this.f18545f = AbstractC18431j.m59116d(this.f18544e, C18527z0.m59437b(), null, new GetAddressByLocationUseCase$execute$1(this, location, null), 2, null);
    }
}
