package com.yandex.pay.core.network.models.renderdetails;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;
import qa0.InterfaceC20417b;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;
import ua0.C22162r0;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087@\u0018\u0000 \u00122\u00020\u0001:\u0002\u000e\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0005J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0013"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/renderdetails/ExternalId;", "", "", "value", "b", "(Ljava/lang/String;)Ljava/lang/String;", "f", "", "e", "(Ljava/lang/String;)I", "other", "", "c", "(Ljava/lang/String;Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@JvmInline
@Serializable
/* loaded from: classes4.dex */
public final class ExternalId {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    public final String value;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/models/renderdetails/ExternalId$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/models/renderdetails/ExternalId;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13660a.f40690a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.yandex.pay.core.network.models.renderdetails.ExternalId$a */
    public /* synthetic */ class C13660a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C13660a f40690a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C13660a c13660a = new C13660a();
            f40690a = c13660a;
            C22162r0 c22162r0 = new C22162r0("com.yandex.pay.core.network.models.renderdetails.ExternalId", c13660a);
            c22162r0.m70506o("value", false);
            descriptor = c22162r0;
        }

        /* renamed from: a */
        public final String m48572a(InterfaceC21831e decoder) {
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            return ExternalId.m48566b(decoder.mo60076j(descriptor).mo60198E());
        }

        /* renamed from: b */
        public final void m48573b(InterfaceC21832f encoder, String value) {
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
            return ExternalId.m48565a(m48572a(interfaceC21831e));
        }

        @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
        public final InterfaceC21492f getDescriptor() {
            return descriptor;
        }

        @Override // qa0.InterfaceC20427l
        public /* bridge */ /* synthetic */ void serialize(InterfaceC21832f interfaceC21832f, Object obj) {
            m48573b(interfaceC21832f, ((ExternalId) obj).getValue());
        }

        @Override // ua0.InterfaceC22137m0
        public InterfaceC20417b[] typeParametersSerializers() {
            return InterfaceC22137m0.a.m70582a(this);
        }
    }

    public /* synthetic */ ExternalId(String str) {
        this.value = str;
    }

    /* renamed from: a */
    public static final /* synthetic */ ExternalId m48565a(String str) {
        return new ExternalId(str);
    }

    /* renamed from: b */
    public static String m48566b(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return value;
    }

    /* renamed from: c */
    public static boolean m48567c(String str, Object obj) {
        return (obj instanceof ExternalId) && Intrinsics.areEqual(str, ((ExternalId) obj).getValue());
    }

    /* renamed from: d */
    public static final boolean m48568d(String str, String str2) {
        return Intrinsics.areEqual(str, str2);
    }

    /* renamed from: e */
    public static int m48569e(String str) {
        return str.hashCode();
    }

    /* renamed from: f */
    public static String m48570f(String str) {
        return "ExternalId(value=" + str + ")";
    }

    public boolean equals(Object obj) {
        return m48567c(this.value, obj);
    }

    /* renamed from: g, reason: from getter */
    public final /* synthetic */ String getValue() {
        return this.value;
    }

    public int hashCode() {
        return m48569e(this.value);
    }

    public String toString() {
        return m48570f(this.value);
    }
}
