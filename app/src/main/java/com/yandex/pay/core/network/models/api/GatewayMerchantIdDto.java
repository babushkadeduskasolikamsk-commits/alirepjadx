package com.yandex.pay.core.network.models.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.taobao.accs.common.Constants;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;
import qa0.InterfaceC20417b;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;
import ua0.C22162r0;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Parcelize
@Metadata(m57990d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087@\u0018\u0000 \u001a2\u00020\u0001:\u0002\u0016\u001aB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0005J\u0010\u0010\u0010\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u000eJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u001b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/api/GatewayMerchantIdDto;", "Landroid/os/Parcelable;", "", "value", "b", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "", Constants.KEY_FLAGS, "", "i", "(Ljava/lang/String;Landroid/os/Parcel;I)V", "c", "(Ljava/lang/String;)I", "g", "f", "", "other", "", "d", "(Ljava/lang/String;Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
@JvmInline
/* loaded from: classes4.dex */
public final class GatewayMerchantIdDto implements Parcelable {

    /* renamed from: a, reason: from kotlin metadata */
    public final String value;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<GatewayMerchantIdDto> CREATOR = new C13615b();

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/api/GatewayMerchantIdDto$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/api/GatewayMerchantIdDto;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13614a.f40530a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.api.GatewayMerchantIdDto$a */
    public /* synthetic */ class C13614a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13614a f40530a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13614a c13614a = new C13614a();
            f40530a = c13614a;
            C22162r0 c22162r0 = new C22162r0("com.yandex.pay.core.network.models.api.GatewayMerchantIdDto", c13614a);
            c22162r0.m70506o("value", false);
            descriptor = c22162r0;
        }

        /* renamed from: a */
        public final String m48330a(InterfaceC21831e decoder) {
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            return GatewayMerchantIdDto.m48322b(decoder.mo60076j(descriptor).mo60198E());
        }

        /* renamed from: b */
        public final void m48331b(InterfaceC21832f encoder, String value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21832f interfaceC21832fMo60117g = encoder.mo60117g(descriptor);
            if (interfaceC21832fMo60117g == null) {
                return;
            }
            interfaceC21832fMo60117g.mo60135F(value);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            return new InterfaceC20417b[]{C22180v2.f65818a};
        }

        @Override // qa0.InterfaceC20416a
        public /* bridge */ /* synthetic */ Object deserialize(InterfaceC21831e interfaceC21831e) {
            return GatewayMerchantIdDto.m48321a(m48330a(interfaceC21831e));
        }

        @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
        public final InterfaceC21492f getDescriptor() {
            return descriptor;
        }

        @Override // qa0.InterfaceC20427l
        public /* bridge */ /* synthetic */ void serialize(InterfaceC21832f interfaceC21832f, Object obj) {
            m48331b(interfaceC21832f, ((GatewayMerchantIdDto) obj).getValue());
        }

        @Override // ua0.InterfaceC22137m0
        public InterfaceC20417b[] typeParametersSerializers() {
            return InterfaceC22137m0.a.m70582a(this);
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.api.GatewayMerchantIdDto$b */
    public static final class C13615b implements Parcelable.Creator {
        /* renamed from: a */
        public final String m48332a(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return GatewayMerchantIdDto.m48322b(parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final GatewayMerchantIdDto[] newArray(int i11) {
            return new GatewayMerchantIdDto[i11];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
            return GatewayMerchantIdDto.m48321a(m48332a(parcel));
        }
    }

    public /* synthetic */ GatewayMerchantIdDto(String str) {
        this.value = str;
    }

    /* renamed from: a */
    public static final /* synthetic */ GatewayMerchantIdDto m48321a(String str) {
        return new GatewayMerchantIdDto(str);
    }

    /* renamed from: b */
    public static String m48322b(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return value;
    }

    /* renamed from: c */
    public static final int m48323c(String str) {
        return 0;
    }

    /* renamed from: d */
    public static boolean m48324d(String str, Object obj) {
        return (obj instanceof GatewayMerchantIdDto) && Intrinsics.areEqual(str, ((GatewayMerchantIdDto) obj).getValue());
    }

    /* renamed from: e */
    public static final boolean m48325e(String str, String str2) {
        return Intrinsics.areEqual(str, str2);
    }

    /* renamed from: f */
    public static int m48326f(String str) {
        return str.hashCode();
    }

    /* renamed from: g */
    public static String m48327g(String str) {
        return "GatewayMerchantIdDto(value=" + str + ")";
    }

    /* renamed from: i */
    public static final void m48328i(String str, Parcel dest, int i11) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return m48323c(this.value);
    }

    public boolean equals(Object obj) {
        return m48324d(this.value, obj);
    }

    /* renamed from: h, reason: from getter */
    public final /* synthetic */ String getValue() {
        return this.value;
    }

    public int hashCode() {
        return m48326f(this.value);
    }

    public String toString() {
        return m48327g(this.value);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i11) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        m48328i(this.value, dest, i11);
    }
}
