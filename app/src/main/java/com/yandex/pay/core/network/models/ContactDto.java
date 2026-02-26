package com.yandex.pay.core.network.models;

import com.yandex.pay.core.network.models.contacts.ContactId;
import com.yandex.pay.core.network.models.contacts.ContactOwnerService;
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

@Metadata(m57990d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u0000 42\u00020\u0001:\u0002\u00174BW\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010!\u0012\u0004\b#\u0010$\u001a\u0004\b\"\u0010\u001aR \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010!\u0012\u0004\b'\u0010$\u001a\u0004\b&\u0010\u001aR\"\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010!\u0012\u0004\b*\u0010$\u001a\u0004\b)\u0010\u001aR\"\u0010\n\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010!\u0012\u0004\b-\u0010$\u001a\u0004\b,\u0010\u001aR\"\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b.\u0010!\u0012\u0004\b0\u0010$\u001a\u0004\b/\u0010\u001aR\"\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b1\u0010!\u0012\u0004\b3\u0010$\u001a\u0004\b2\u0010\u001a¨\u00065"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/ContactDto;", "", "", "seen0", "Lcom/yandex/pay/core/network/models/contacts/ContactId;", "id", "Lcom/yandex/pay/core/network/models/contacts/ContactOwnerService;", "ownerService", "", "firstName", "lastName", "phoneNumber", "email", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lua0/q2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "a", "(Lcom/yandex/pay/core/network/models/ContactDto;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId-3YhfmYc", "getId-3YhfmYc$annotations", "()V", "b", "getOwnerService-kt6qZHg", "getOwnerService-kt6qZHg$annotations", "c", "getFirstName", "getFirstName$annotations", "d", "getLastName", "getLastName$annotations", "e", "getPhoneNumber", "getPhoneNumber$annotations", "f", "getEmail", "getEmail$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class ContactDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String id;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String ownerService;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String firstName;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String lastName;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String phoneNumber;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String email;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/ContactDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/ContactDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13555a.f40279a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.ContactDto$a */
    public /* synthetic */ class C13555a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13555a f40279a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13555a c13555a = new C13555a();
            f40279a = c13555a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.ContactDto", c13555a, 6);
            c22109g2.m70506o("id", false);
            c22109g2.m70506o("owner_service", false);
            c22109g2.m70506o("first_name", true);
            c22109g2.m70506o("last_name", true);
            c22109g2.m70506o("phone_number", true);
            c22109g2.m70506o("email", true);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ContactDto deserialize(InterfaceC21831e decoder) {
            String value;
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            int i11;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            if (interfaceC21829cMo60071b.mo60364n()) {
                ContactId contactId = (ContactId) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, ContactId.C13636a.f40610a, null);
                value = contactId != null ? contactId.getValue() : null;
                ContactOwnerService contactOwnerService = (ContactOwnerService) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, ContactOwnerService.C13637a.f40612a, null);
                String value2 = contactOwnerService != null ? contactOwnerService.getValue() : null;
                C22180v2 c22180v2 = C22180v2.f65818a;
                String str6 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, c22180v2, null);
                String str7 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, c22180v2, null);
                String str8 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 4, c22180v2, null);
                str = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 5, c22180v2, null);
                str2 = str7;
                str3 = str8;
                str4 = str6;
                str5 = value2;
                i11 = 63;
            } else {
                value = null;
                String str9 = null;
                String str10 = null;
                String str11 = null;
                String str12 = null;
                String value3 = null;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    switch (iMo60093w) {
                        case -1:
                            z11 = false;
                            break;
                        case 0:
                            ContactId contactId2 = (ContactId) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, ContactId.C13636a.f40610a, value != null ? ContactId.m48434a(value) : null);
                            value = contactId2 != null ? contactId2.getValue() : null;
                            i12 |= 1;
                            break;
                        case 1:
                            ContactOwnerService contactOwnerService2 = (ContactOwnerService) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, ContactOwnerService.C13637a.f40612a, value3 != null ? ContactOwnerService.m48443a(value3) : null);
                            value3 = contactOwnerService2 != null ? contactOwnerService2.getValue() : null;
                            i12 |= 2;
                            break;
                        case 2:
                            str12 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, C22180v2.f65818a, str12);
                            i12 |= 4;
                            break;
                        case 3:
                            str10 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, C22180v2.f65818a, str10);
                            i12 |= 8;
                            break;
                        case 4:
                            str11 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 4, C22180v2.f65818a, str11);
                            i12 |= 16;
                            break;
                        case 5:
                            str9 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 5, C22180v2.f65818a, str9);
                            i12 |= 32;
                            break;
                        default:
                            throw new UnknownFieldException(iMo60093w);
                    }
                }
                str = str9;
                str2 = str10;
                str3 = str11;
                str4 = str12;
                str5 = value3;
                i11 = i12;
            }
            String str13 = value;
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new ContactDto(i11, str13, str5, str4, str2, str3, str, null, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, ContactDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            ContactDto.m48115a(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            C22180v2 c22180v2 = C22180v2.f65818a;
            return new InterfaceC20417b[]{ContactId.C13636a.f40610a, ContactOwnerService.C13637a.f40612a, AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22180v2)};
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

    public /* synthetic */ ContactDto(int i11, String str, String str2, String str3, String str4, String str5, String str6, AbstractC22159q2 abstractC22159q2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, str, str2, str3, str4, str5, str6, abstractC22159q2);
    }

    /* renamed from: a */
    public static final /* synthetic */ void m48115a(ContactDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        output.mo69755k(serialDesc, 0, ContactId.C13636a.f40610a, ContactId.m48434a(self.id));
        output.mo69755k(serialDesc, 1, ContactOwnerService.C13637a.f40612a, ContactOwnerService.m48443a(self.ownerService));
        if (output.mo60133u(serialDesc, 2) || self.firstName != null) {
            output.mo60156D(serialDesc, 2, C22180v2.f65818a, self.firstName);
        }
        if (output.mo60133u(serialDesc, 3) || self.lastName != null) {
            output.mo60156D(serialDesc, 3, C22180v2.f65818a, self.lastName);
        }
        if (output.mo60133u(serialDesc, 4) || self.phoneNumber != null) {
            output.mo60156D(serialDesc, 4, C22180v2.f65818a, self.phoneNumber);
        }
        if (!output.mo60133u(serialDesc, 5) && self.email == null) {
            return;
        }
        output.mo60156D(serialDesc, 5, C22180v2.f65818a, self.email);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContactDto)) {
            return false;
        }
        ContactDto contactDto = (ContactDto) other;
        return ContactId.m48437d(this.id, contactDto.id) && ContactOwnerService.m48446d(this.ownerService, contactDto.ownerService) && Intrinsics.areEqual(this.firstName, contactDto.firstName) && Intrinsics.areEqual(this.lastName, contactDto.lastName) && Intrinsics.areEqual(this.phoneNumber, contactDto.phoneNumber) && Intrinsics.areEqual(this.email, contactDto.email);
    }

    public int hashCode() {
        int iM48438e = ((ContactId.m48438e(this.id) * 31) + ContactOwnerService.m48447e(this.ownerService)) * 31;
        String str = this.firstName;
        int iHashCode = (iM48438e + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.lastName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.phoneNumber;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.email;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "ContactDto(id=" + ContactId.m48439f(this.id) + ", ownerService=" + ContactOwnerService.m48448f(this.ownerService) + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", phoneNumber=" + this.phoneNumber + ", email=" + this.email + ")";
    }

    public /* synthetic */ ContactDto(int i11, String str, String str2, String str3, String str4, String str5, String str6, AbstractC22159q2 abstractC22159q2) {
        if (3 != (i11 & 3)) {
            AbstractC22084b2.m70440a(i11, 3, C13555a.f40279a.getDescriptor());
        }
        this.id = str;
        this.ownerService = str2;
        if ((i11 & 4) == 0) {
            this.firstName = null;
        } else {
            this.firstName = str3;
        }
        if ((i11 & 8) == 0) {
            this.lastName = null;
        } else {
            this.lastName = str4;
        }
        if ((i11 & 16) == 0) {
            this.phoneNumber = null;
        } else {
            this.phoneNumber = str5;
        }
        if ((i11 & 32) == 0) {
            this.email = null;
        } else {
            this.email = str6;
        }
    }
}
