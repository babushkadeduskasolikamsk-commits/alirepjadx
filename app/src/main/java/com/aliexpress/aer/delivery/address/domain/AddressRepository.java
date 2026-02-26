package com.aliexpress.aer.delivery.address.domain;

import com.aliexpress.aer.delivery.address.data.model.ResultData;
import com.aliexpress.aer.delivery.address.domain.model.GeoAddress;
import com.aliexpress.aer.delivery.address.domain.model.Location;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.InterfaceC18367v0;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes4.dex */
public abstract class AddressRepository {

    /* renamed from: a */
    public static final C5374b f18531a = new C5374b(null);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/delivery/address/domain/AddressRepository$State;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "LOADING", "ERROR", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class State {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ State[] $VALUES;
        public static final State IDLE = new State("IDLE", 0);
        public static final State LOADING = new State("LOADING", 1);
        public static final State ERROR = new State("ERROR", 2);

        private static final /* synthetic */ State[] $values() {
            return new State[]{IDLE, LOADING, ERROR};
        }

        static {
            State[] stateArr$values = $values();
            $VALUES = stateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr$values);
        }

        private State(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m57991d2 = {"Lcom/aliexpress/aer/delivery/address/domain/AddressRepository$UnsuccessfulResponseException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class UnsuccessfulResponseException extends Exception {

        @Nullable
        private final String message;

        public UnsuccessfulResponseException(@Nullable String str) {
            super(str);
            this.message = str;
        }

        @Override // java.lang.Throwable
        @Nullable
        public String getMessage() {
            return this.message;
        }
    }

    /* renamed from: com.aliexpress.aer.delivery.address.domain.AddressRepository$a */
    public static final class C5373a {

        /* renamed from: a */
        public final Location f18532a;

        /* renamed from: b */
        public final GeoAddress f18533b;

        /* renamed from: c */
        public final Exception f18534c;

        public C5373a(Location location, GeoAddress geoAddress, Exception exc) {
            Intrinsics.checkNotNullParameter(location, "location");
            this.f18532a = location;
            this.f18533b = geoAddress;
            this.f18534c = exc;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C5373a)) {
                return false;
            }
            C5373a c5373a = (C5373a) obj;
            return Intrinsics.areEqual(this.f18532a, c5373a.f18532a) && Intrinsics.areEqual(this.f18533b, c5373a.f18533b) && Intrinsics.areEqual(this.f18534c, c5373a.f18534c);
        }

        public int hashCode() {
            int iHashCode = this.f18532a.hashCode() * 31;
            GeoAddress geoAddress = this.f18533b;
            int iHashCode2 = (iHashCode + (geoAddress == null ? 0 : geoAddress.hashCode())) * 31;
            Exception exc = this.f18534c;
            return iHashCode2 + (exc != null ? exc.hashCode() : 0);
        }

        public String toString() {
            return "AddressUpdate(location=" + this.f18532a + ", address=" + this.f18533b + ", error=" + this.f18534c + ")";
        }
    }

    /* renamed from: com.aliexpress.aer.delivery.address.domain.AddressRepository$b */
    public static final class C5374b {
        public /* synthetic */ C5374b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C5374b() {
        }
    }

    /* renamed from: com.aliexpress.aer.delivery.address.domain.AddressRepository$c */
    public static final class C5375c {

        /* renamed from: a */
        public final Exception f18535a;

        public C5375c(Exception exc) {
            this.f18535a = exc;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C5375c) && Intrinsics.areEqual(this.f18535a, ((C5375c) obj).f18535a);
        }

        public int hashCode() {
            Exception exc = this.f18535a;
            if (exc == null) {
                return 0;
            }
            return exc.hashCode();
        }

        public String toString() {
            return "Error(exception=" + this.f18535a + ")";
        }
    }

    /* renamed from: a */
    public static final /* synthetic */ InterfaceC5387g m21776a(AddressRepository addressRepository) {
        throw null;
    }

    /* renamed from: b */
    public static final /* synthetic */ InterfaceC5389i m21777b(AddressRepository addressRepository) {
        throw null;
    }

    /* renamed from: c */
    public static final /* synthetic */ InterfaceC18367v0 m21778c(AddressRepository addressRepository) {
        throw null;
    }

    /* renamed from: d */
    public static final /* synthetic */ InterfaceC18367v0 m21779d(AddressRepository addressRepository) {
        throw null;
    }

    /* renamed from: e */
    public static final /* synthetic */ InterfaceC18369w0 m21780e(AddressRepository addressRepository) {
        throw null;
    }

    /* renamed from: f */
    public static final /* synthetic */ Object m21781f(AddressRepository addressRepository, ResultData resultData, Continuation continuation) {
        throw null;
    }

    /* renamed from: g */
    public static final /* synthetic */ Object m21782g(AddressRepository addressRepository, Location location, ResultData resultData, Continuation continuation) {
        throw null;
    }
}
