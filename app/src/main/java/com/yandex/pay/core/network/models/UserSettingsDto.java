package com.yandex.pay.core.network.models;

import com.aliexpress.aer.delivery.address.domain.model.AddressConverterKt;
import com.yandex.pay.core.network.models.cards.CardId;
import com.yandex.pay.core.network.models.contacts.ContactId;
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
import ua0.AbstractC22159q2;
import ua0.C22109g2;
import ua0.C22116i;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001c\b\u0087\b\u0018\u0000 12\u00020\u0001:\u0002\u00171BM\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010 \u0012\u0004\b\"\u0010#\u001a\u0004\b!\u0010\u001aR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010 \u0012\u0004\b&\u0010#\u001a\u0004\b%\u0010\u001aR\"\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b'\u0010 \u0012\u0004\b)\u0010#\u001a\u0004\b(\u0010\u001aR\"\u0010\n\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u0010 \u0012\u0004\b,\u0010#\u001a\u0004\b+\u0010\u001aR\"\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b-\u0010.\u0012\u0004\b0\u0010#\u001a\u0004\b\f\u0010/¨\u00062"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/UserSettingsDto;", "", "", "seen0", "Lcom/yandex/pay/core/network/models/cards/CardId;", "cardId", "", "addressId", "Lcom/yandex/pay/core/network/models/contacts/ContactId;", "billingContactId", "shippingContactId", "", "isCheckoutOnboarded", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lua0/q2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "a", "(Lcom/yandex/pay/core/network/models/UserSettingsDto;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCardId-j2IKFTo", "getCardId-j2IKFTo$annotations", "()V", "b", "getAddressId", "getAddressId$annotations", "c", "getBillingContactId-2algkXs", "getBillingContactId-2algkXs$annotations", "d", "getShippingContactId-2algkXs", "getShippingContactId-2algkXs$annotations", "e", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "isCheckoutOnboarded$annotations", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class UserSettingsDto {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    public final String cardId;

    /* renamed from: b, reason: from kotlin metadata */
    public final String addressId;

    /* renamed from: c, reason: from kotlin metadata */
    public final String billingContactId;

    /* renamed from: d, reason: from kotlin metadata */
    public final String shippingContactId;

    /* renamed from: e, reason: from kotlin metadata */
    public final Boolean isCheckoutOnboarded;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/UserSettingsDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/UserSettingsDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13606a.f40511a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.UserSettingsDto$a */
    public /* synthetic */ class C13606a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13606a f40511a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13606a c13606a = new C13606a();
            f40511a = c13606a;
            C22109g2 c22109g2 = new C22109g2("com.yandex.pay.core.network.models.UserSettingsDto", c13606a, 5);
            c22109g2.m70506o("card_id", true);
            c22109g2.m70506o(AddressConverterKt.EXTRA_ADDRESS_ID, true);
            c22109g2.m70506o("billing_contact_id", true);
            c22109g2.m70506o("contact_id", true);
            c22109g2.m70506o("is_checkout_onboarded", true);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final UserSettingsDto deserialize(InterfaceC21831e decoder) {
            String value;
            String value2;
            Boolean bool;
            String str;
            String str2;
            int i11;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            if (interfaceC21829cMo60071b.mo60364n()) {
                CardId cardId = (CardId) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 0, CardId.C13619a.f40548a, null);
                value = cardId != null ? cardId.getValue() : null;
                String str3 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, C22180v2.f65818a, null);
                ContactId.C13636a c13636a = ContactId.C13636a.f40610a;
                ContactId contactId = (ContactId) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, c13636a, null);
                String value3 = contactId != null ? contactId.getValue() : null;
                ContactId contactId2 = (ContactId) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, c13636a, null);
                value2 = contactId2 != null ? contactId2.getValue() : null;
                bool = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 4, C22116i.f65724a, null);
                str = value3;
                str2 = str3;
                i11 = 31;
            } else {
                value = null;
                String value4 = null;
                Boolean bool2 = null;
                String value5 = null;
                String str4 = null;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        CardId cardId2 = (CardId) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 0, CardId.C13619a.f40548a, value != null ? CardId.m48350a(value) : null);
                        value = cardId2 != null ? cardId2.getValue() : null;
                        i12 |= 1;
                    } else if (iMo60093w == 1) {
                        str4 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, C22180v2.f65818a, str4);
                        i12 |= 2;
                    } else if (iMo60093w == 2) {
                        ContactId contactId3 = (ContactId) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, ContactId.C13636a.f40610a, value5 != null ? ContactId.m48434a(value5) : null);
                        value5 = contactId3 != null ? contactId3.getValue() : null;
                        i12 |= 4;
                    } else if (iMo60093w == 3) {
                        ContactId contactId4 = (ContactId) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, ContactId.C13636a.f40610a, value4 != null ? ContactId.m48434a(value4) : null);
                        value4 = contactId4 != null ? contactId4.getValue() : null;
                        i12 |= 8;
                    } else {
                        if (iMo60093w != 4) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        bool2 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 4, C22116i.f65724a, bool2);
                        i12 |= 16;
                    }
                }
                value2 = value4;
                bool = bool2;
                str = value5;
                str2 = str4;
                i11 = i12;
            }
            String str5 = value;
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new UserSettingsDto(i11, str5, str2, str, value2, bool, null, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, UserSettingsDto value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            UserSettingsDto.m48293a(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            InterfaceC20417b interfaceC20417bM66310u = AbstractC20722a.m66310u(CardId.C13619a.f40548a);
            InterfaceC20417b interfaceC20417bM66310u2 = AbstractC20722a.m66310u(C22180v2.f65818a);
            ContactId.C13636a c13636a = ContactId.C13636a.f40610a;
            return new InterfaceC20417b[]{interfaceC20417bM66310u, interfaceC20417bM66310u2, AbstractC20722a.m66310u(c13636a), AbstractC20722a.m66310u(c13636a), AbstractC20722a.m66310u(C22116i.f65724a)};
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

    public /* synthetic */ UserSettingsDto(int i11, String str, String str2, String str3, String str4, Boolean bool, AbstractC22159q2 abstractC22159q2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, str, str2, str3, str4, bool, abstractC22159q2);
    }

    /* renamed from: a */
    public static final /* synthetic */ void m48293a(UserSettingsDto self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        if (output.mo60133u(serialDesc, 0) || self.cardId != null) {
            CardId.C13619a c13619a = CardId.C13619a.f40548a;
            String str = self.cardId;
            output.mo60156D(serialDesc, 0, c13619a, str != null ? CardId.m48350a(str) : null);
        }
        if (output.mo60133u(serialDesc, 1) || self.addressId != null) {
            output.mo60156D(serialDesc, 1, C22180v2.f65818a, self.addressId);
        }
        if (output.mo60133u(serialDesc, 2) || self.billingContactId != null) {
            ContactId.C13636a c13636a = ContactId.C13636a.f40610a;
            String str2 = self.billingContactId;
            output.mo60156D(serialDesc, 2, c13636a, str2 != null ? ContactId.m48434a(str2) : null);
        }
        if (output.mo60133u(serialDesc, 3) || self.shippingContactId != null) {
            ContactId.C13636a c13636a2 = ContactId.C13636a.f40610a;
            String str3 = self.shippingContactId;
            output.mo60156D(serialDesc, 3, c13636a2, str3 != null ? ContactId.m48434a(str3) : null);
        }
        if (!output.mo60133u(serialDesc, 4) && Intrinsics.areEqual(self.isCheckoutOnboarded, Boolean.FALSE)) {
            return;
        }
        output.mo60156D(serialDesc, 4, C22116i.f65724a, self.isCheckoutOnboarded);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.yandex.pay.core.network.models.UserSettingsDto
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.yandex.pay.core.network.models.UserSettingsDto r5 = (com.yandex.pay.core.network.models.UserSettingsDto) r5
            java.lang.String r1 = r4.cardId
            java.lang.String r3 = r5.cardId
            if (r1 != 0) goto L18
            if (r3 != 0) goto L16
            r1 = 1
            goto L1f
        L16:
            r1 = 0
            goto L1f
        L18:
            if (r3 != 0) goto L1b
            goto L16
        L1b:
            boolean r1 = com.yandex.pay.core.network.models.cards.CardId.m48353d(r1, r3)
        L1f:
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.addressId
            java.lang.String r3 = r5.addressId
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r4.billingContactId
            java.lang.String r3 = r5.billingContactId
            if (r1 != 0) goto L39
            if (r3 != 0) goto L37
            r1 = 1
            goto L40
        L37:
            r1 = 0
            goto L40
        L39:
            if (r3 != 0) goto L3c
            goto L37
        L3c:
            boolean r1 = com.yandex.pay.core.network.models.contacts.ContactId.m48437d(r1, r3)
        L40:
            if (r1 != 0) goto L43
            return r2
        L43:
            java.lang.String r1 = r4.shippingContactId
            java.lang.String r3 = r5.shippingContactId
            if (r1 != 0) goto L4f
            if (r3 != 0) goto L4d
            r1 = 1
            goto L56
        L4d:
            r1 = 0
            goto L56
        L4f:
            if (r3 != 0) goto L52
            goto L4d
        L52:
            boolean r1 = com.yandex.pay.core.network.models.contacts.ContactId.m48437d(r1, r3)
        L56:
            if (r1 != 0) goto L59
            return r2
        L59:
            java.lang.Boolean r1 = r4.isCheckoutOnboarded
            java.lang.Boolean r5 = r5.isCheckoutOnboarded
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L64
            return r2
        L64:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.pay.core.network.models.UserSettingsDto.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        String str = this.cardId;
        int iM48354e = (str == null ? 0 : CardId.m48354e(str)) * 31;
        String str2 = this.addressId;
        int iHashCode = (iM48354e + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.billingContactId;
        int iM48438e = (iHashCode + (str3 == null ? 0 : ContactId.m48438e(str3))) * 31;
        String str4 = this.shippingContactId;
        int iM48438e2 = (iM48438e + (str4 == null ? 0 : ContactId.m48438e(str4))) * 31;
        Boolean bool = this.isCheckoutOnboarded;
        return iM48438e2 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        String str = this.cardId;
        String strM48355f = str == null ? "null" : CardId.m48355f(str);
        String str2 = this.addressId;
        String str3 = this.billingContactId;
        String strM48439f = str3 == null ? "null" : ContactId.m48439f(str3);
        String str4 = this.shippingContactId;
        return "UserSettingsDto(cardId=" + strM48355f + ", addressId=" + str2 + ", billingContactId=" + strM48439f + ", shippingContactId=" + (str4 != null ? ContactId.m48439f(str4) : "null") + ", isCheckoutOnboarded=" + this.isCheckoutOnboarded + ")";
    }

    public /* synthetic */ UserSettingsDto(int i11, String str, String str2, String str3, String str4, Boolean bool, AbstractC22159q2 abstractC22159q2) {
        if ((i11 & 1) == 0) {
            this.cardId = null;
        } else {
            this.cardId = str;
        }
        if ((i11 & 2) == 0) {
            this.addressId = null;
        } else {
            this.addressId = str2;
        }
        if ((i11 & 4) == 0) {
            this.billingContactId = null;
        } else {
            this.billingContactId = str3;
        }
        if ((i11 & 8) == 0) {
            this.shippingContactId = null;
        } else {
            this.shippingContactId = str4;
        }
        if ((i11 & 16) == 0) {
            this.isCheckoutOnboarded = Boolean.FALSE;
        } else {
            this.isCheckoutOnboarded = bool;
        }
    }
}
