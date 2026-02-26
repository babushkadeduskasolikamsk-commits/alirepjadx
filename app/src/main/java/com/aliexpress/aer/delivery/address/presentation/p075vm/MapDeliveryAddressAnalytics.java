package com.aliexpress.aer.delivery.address.presentation.p075vm;

import com.aliexpress.aer.delivery.address.domain.model.Address;
import com.aliexpress.aer.delivery.address.domain.model.AddressConverterKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes4.dex */
public interface MapDeliveryAddressAnalytics {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m57991d2 = {"Lcom/aliexpress/aer/delivery/address/presentation/vm/MapDeliveryAddressAnalytics$AddressField;", "", "localName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getLocalName", "()Ljava/lang/String;", "ADDRESS", "ZIP_CODE", "APARTMENT", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class AddressField {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AddressField[] $VALUES;

        @NotNull
        private final String localName;
        public static final AddressField ADDRESS = new AddressField("ADDRESS", 0, "address");
        public static final AddressField ZIP_CODE = new AddressField("ZIP_CODE", 1, "postalCode");
        public static final AddressField APARTMENT = new AddressField("APARTMENT", 2, AddressConverterKt.EXTRA_APARTMENT);

        private static final /* synthetic */ AddressField[] $values() {
            return new AddressField[]{ADDRESS, ZIP_CODE, APARTMENT};
        }

        static {
            AddressField[] addressFieldArr$values = $values();
            $VALUES = addressFieldArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(addressFieldArr$values);
        }

        private AddressField(String str, int i11, String str2) {
            this.localName = str2;
        }

        @NotNull
        public static EnumEntries<AddressField> getEntries() {
            return $ENTRIES;
        }

        public static AddressField valueOf(String str) {
            return (AddressField) Enum.valueOf(AddressField.class, str);
        }

        public static AddressField[] values() {
            return (AddressField[]) $VALUES.clone();
        }

        @NotNull
        public final String getLocalName() {
            return this.localName;
        }
    }

    /* renamed from: a */
    void mo21937a();

    /* renamed from: b */
    void mo21938b();

    /* renamed from: c */
    void mo21939c(AddressField addressField, String str);

    /* renamed from: d */
    void mo21940d(Address address);

    /* renamed from: e */
    void mo21941e();

    /* renamed from: f */
    void mo21942f();

    /* renamed from: g */
    void mo21943g();

    String getPageName();

    /* renamed from: h */
    void mo21944h(boolean z11);

    /* renamed from: i */
    void mo21945i();

    /* renamed from: j */
    void mo21946j(boolean z11);
}
