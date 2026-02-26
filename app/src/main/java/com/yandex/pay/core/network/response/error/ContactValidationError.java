package com.yandex.pay.core.network.response.error;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import org.jetbrains.annotations.NotNull;
import qa0.InterfaceC20417b;
import ra0.AbstractC20722a;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;
import ua0.AbstractC22084b2;
import ua0.AbstractC22159q2;
import ua0.C22109g2;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0003\u001e\u0014\u001dB/\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013R \u0010\u0005\u001a\u00020\u00048\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0014\u0010\u0016R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u0019\u0012\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, m57991d2 = {"Lcom/yandex/pay/core/network/response/error/ContactValidationError;", "Lcom/yandex/pay/core/network/response/error/YPayApiErrorDetails;", "", "seen0", "", "message", "Lcom/yandex/pay/core/network/response/error/ContactValidationError$Params;", "params", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Lcom/yandex/pay/core/network/response/error/ContactValidationError$Params;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "b", "(Lcom/yandex/pay/core/network/response/error/ContactValidationError;Lta0/d;Lsa0/f;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "getMessage$annotations", "()V", "Lcom/yandex/pay/core/network/response/error/ContactValidationError$Params;", "getParams", "()Lcom/yandex/pay/core/network/response/error/ContactValidationError$Params;", "getParams$annotations", "Companion", "Params", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final class ContactValidationError extends YPayApiErrorDetails {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    public final String message;

    /* renamed from: b, reason: from kotlin metadata */
    public final Params params;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/response/error/ContactValidationError$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/response/error/ContactValidationError;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13682a.f40782a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(m57990d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002\u0011\"B/\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u001b\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001c\u0010\u0014R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010\u001b\u0012\u0004\b!\u0010\u001e\u001a\u0004\b \u0010\u0014¨\u0006#"}, m57991d2 = {"Lcom/yandex/pay/core/network/response/error/ContactValidationError$Params;", "", "", "seen0", "", "description", "responseStatus", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "a", "(Lcom/yandex/pay/core/network/response/error/ContactValidationError$Params;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDescription", "getDescription$annotations", "()V", "b", "getResponseStatus", "getResponseStatus$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    @Serializable
    public static final /* data */ class Params {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String description;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String responseStatus;

        @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/response/error/ContactValidationError$Params$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/response/error/ContactValidationError$Params;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
        public static final class Companion {
            public Companion() {
            }

            @NotNull
            public final InterfaceC20417b serializer() {
                return C13681a.f40781a;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* renamed from: com.yandex.pay.core.network.response.error.ContactValidationError$Params$a */
        public /* synthetic */ class C13681a implements InterfaceC22137m0 {

            /* renamed from: a */
            public static final C13681a f40781a;

            @NotNull
            private static final InterfaceC21492f descriptor;

            static {
                C13681a c13681a = new C13681a();
                f40781a = c13681a;
                C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.response.error.ContactValidationError.Params", c13681a, 2);
                c22109g2.m70506o("description", true);
                c22109g2.m70506o("response_status", true);
                descriptor = c22109g2;
            }

            @Override // qa0.InterfaceC20416a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Params deserialize(InterfaceC21831e decoder) {
                String str;
                int i11;
                String str2;
                Intrinsics.checkNotNullParameter(decoder, "decoder");
                InterfaceC21492f interfaceC21492f = descriptor;
                InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
                AbstractC22159q2 abstractC22159q2 = null;
                if (interfaceC21829cMo60071b.mo60364n()) {
                    C22180v2 c22180v2 = C22180v2.f65818a;
                    str2 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 0, c22180v2, null);
                    str = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, c22180v2, null);
                    i11 = 3;
                } else {
                    str = null;
                    String str3 = null;
                    int i12 = 0;
                    boolean z11 = true;
                    while (z11) {
                        int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                        if (iMo60093w == -1) {
                            z11 = false;
                        } else if (iMo60093w == 0) {
                            str3 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 0, C22180v2.f65818a, str3);
                            i12 |= 1;
                        } else {
                            if (iMo60093w != 1) {
                                throw new UnknownFieldException(iMo60093w);
                            }
                            str = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, C22180v2.f65818a, str);
                            i12 |= 2;
                        }
                    }
                    i11 = i12;
                    str2 = str3;
                }
                interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
                return new Params(i11, str2, str, abstractC22159q2);
            }

            @Override // qa0.InterfaceC20427l
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final void serialize(InterfaceC21832f encoder, Params value) {
                Intrinsics.checkNotNullParameter(encoder, "encoder");
                Intrinsics.checkNotNullParameter(value, "value");
                InterfaceC21492f interfaceC21492f = descriptor;
                InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
                Params.m48652a(value, interfaceC21830dMo60114b, interfaceC21492f);
                interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
            }

            @Override // ua0.InterfaceC22137m0
            public final InterfaceC20417b[] childSerializers() {
                C22180v2 c22180v2 = C22180v2.f65818a;
                return new InterfaceC20417b[]{AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22180v2)};
            }

            @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
            public final InterfaceC21492f getDescriptor() {
                return descriptor;
            }

            @Override // ua0.InterfaceC22137m0
            public InterfaceC20417b[] typeParametersSerializers() {
                return InterfaceC22137m0.a.m70582a(this);
            }
        }

        public /* synthetic */ Params(int i11, String str, String str2, AbstractC22159q2 abstractC22159q2) {
            if ((i11 & 1) == 0) {
                this.description = null;
            } else {
                this.description = str;
            }
            if ((i11 & 2) == 0) {
                this.responseStatus = null;
            } else {
                this.responseStatus = str2;
            }
        }

        /* renamed from: a */
        public static final /* synthetic */ void m48652a(Params self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
            if (output.mo60133u(serialDesc, 0) || self.description != null) {
                output.mo60156D(serialDesc, 0, C22180v2.f65818a, self.description);
            }
            if (!output.mo60133u(serialDesc, 1) && self.responseStatus == null) {
                return;
            }
            output.mo60156D(serialDesc, 1, C22180v2.f65818a, self.responseStatus);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Params)) {
                return false;
            }
            Params params = (Params) other;
            return Intrinsics.areEqual(this.description, params.description) && Intrinsics.areEqual(this.responseStatus, params.responseStatus);
        }

        public int hashCode() {
            String str = this.description;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.responseStatus;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "Params(description=" + this.description + ", responseStatus=" + this.responseStatus + ")";
        }
    }

    /* renamed from: com.yandex.pay.core.network.response.error.ContactValidationError$a */
    public /* synthetic */ class C13682a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13682a f40782a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13682a c13682a = new C13682a();
            f40782a = c13682a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.response.error.ContactValidationError", c13682a, 2);
            c22109g2.m70506o("message", true);
            c22109g2.m70506o("params", false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ContactValidationError deserialize(InterfaceC21831e decoder) {
            String strMo60357D;
            Params params;
            int i11;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            AbstractC22159q2 abstractC22159q2 = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                params = (Params) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, Params.C13681a.f40781a, null);
                i11 = 3;
            } else {
                strMo60357D = null;
                Params params2 = null;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                        i12 |= 1;
                    } else {
                        if (iMo60093w != 1) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        params2 = (Params) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, Params.C13681a.f40781a, params2);
                        i12 |= 2;
                    }
                }
                params = params2;
                i11 = i12;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new ContactValidationError(i11, strMo60357D, params, abstractC22159q2);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, ContactValidationError value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            ContactValidationError.m48651b(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            return new InterfaceC20417b[]{C22180v2.f65818a, Params.C13681a.f40781a};
        }

        @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
        public final InterfaceC21492f getDescriptor() {
            return descriptor;
        }

        @Override // ua0.InterfaceC22137m0
        public InterfaceC20417b[] typeParametersSerializers() {
            return InterfaceC22137m0.a.m70582a(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ContactValidationError(int i11, String str, Params params, AbstractC22159q2 abstractC22159q2) {
        super(null);
        if (2 != (i11 & 2)) {
            AbstractC22084b2.m70440a(i11, 2, C13682a.f40782a.getDescriptor());
        }
        if ((i11 & 1) == 0) {
            this.message = "CONTACT_VALIDATION_ERROR";
        } else {
            this.message = str;
        }
        this.params = params;
    }

    /* renamed from: b */
    public static final /* synthetic */ void m48651b(ContactValidationError self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        if (output.mo60133u(serialDesc, 0) || !Intrinsics.areEqual(self.getMessage(), "CONTACT_VALIDATION_ERROR")) {
            output.mo69759s(serialDesc, 0, self.getMessage());
        }
        output.mo69755k(serialDesc, 1, Params.C13681a.f40781a, self.params);
    }

    @Override // com.yandex.pay.core.network.response.error.YPayApiErrorDetails
    /* renamed from: a, reason: from getter */
    public String getMessage() {
        return this.message;
    }
}
