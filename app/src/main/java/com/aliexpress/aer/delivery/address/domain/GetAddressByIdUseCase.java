package com.aliexpress.aer.delivery.address.domain;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p746xi.InterfaceC23006a;

/* loaded from: classes4.dex */
public final class GetAddressByIdUseCase {

    /* renamed from: c */
    public static final C5376a f18536c = new C5376a(null);

    /* renamed from: a */
    public final InterfaceC5387g f18537a;

    /* renamed from: b */
    public final InterfaceC23006a f18538b;

    @Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\u0012\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/delivery/address/domain/GetAddressByIdUseCase$UnsuccessfulResponseException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "cause", "<init>", "(Ljava/lang/Exception;)V", "getCause", "()Ljava/lang/Exception;", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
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

    /* renamed from: com.aliexpress.aer.delivery.address.domain.GetAddressByIdUseCase$a */
    public static final class C5376a {
        public /* synthetic */ C5376a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C5376a() {
        }
    }

    public GetAddressByIdUseCase(InterfaceC5387g idAddressRepository, InterfaceC23006a addressStateConsumer) {
        Intrinsics.checkNotNullParameter(idAddressRepository, "idAddressRepository");
        Intrinsics.checkNotNullParameter(addressStateConsumer, "addressStateConsumer");
        this.f18537a = idAddressRepository;
        this.f18538b = addressStateConsumer;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0064 A[Catch: Exception -> 0x0030, TryCatch #0 {Exception -> 0x0030, blocks: (B:12:0x002c, B:23:0x005e, B:25:0x0064, B:27:0x007f, B:34:0x008b, B:35:0x0099, B:37:0x009d, B:38:0x00b1, B:39:0x00b6), top: B:45:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0099 A[Catch: Exception -> 0x0030, TryCatch #0 {Exception -> 0x0030, blocks: (B:12:0x002c, B:23:0x005e, B:25:0x0064, B:27:0x007f, B:34:0x008b, B:35:0x0099, B:37:0x009d, B:38:0x00b1, B:39:0x00b6), top: B:45:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m21783a(long r7, kotlin.coroutines.Continuation r9) {
        /*
            Method dump skipped, instructions count: 212
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.delivery.address.domain.GetAddressByIdUseCase.m21783a(long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
