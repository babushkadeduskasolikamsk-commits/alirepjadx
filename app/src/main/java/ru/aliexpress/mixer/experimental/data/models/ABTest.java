package ru.aliexpress.mixer.experimental.data.models;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import org.jetbrains.annotations.NotNull;
import qa0.InterfaceC20417b;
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

@Metadata(m57990d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0002\u001d'BK\b\u0011\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ(\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010HÁ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u0016R \u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b!\u0010\u001e\u0012\u0004\b#\u0010 \u001a\u0004\b\"\u0010\u0016R \u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010\u001e\u0012\u0004\b%\u0010 \u001a\u0004\b!\u0010\u0016R \u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010\u001e\u0012\u0004\b&\u0010 \u001a\u0004\b$\u0010\u0016¨\u0006("}, m57991d2 = {"Lru/aliexpress/mixer/experimental/data/models/ABTest;", "", "", "seen1", "", "alias", "value", "bucketId", "bucketValue", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "e", "(Lru/aliexpress/mixer/experimental/data/models/ABTest;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getAlias$annotations", "()V", "b", "d", "getValue$annotations", "c", "getBucketId$annotations", "getBucketValue$annotations", "Companion", "mixer_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes3.dex */
public final /* data */ class ABTest {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String alias;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String value;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String bucketId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String bucketValue;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lru/aliexpress/mixer/experimental/data/models/ABTest$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lru/aliexpress/mixer/experimental/data/models/ABTest;", "serializer", "()Lqa0/b;", "mixer_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C20925a.f62075a;
        }

        public Companion() {
        }
    }

    /* renamed from: ru.aliexpress.mixer.experimental.data.models.ABTest$a */
    public static final class C20925a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C20925a f62075a;
        private static final /* synthetic */ C22109g2 descriptor;

        static {
            C20925a c20925a = new C20925a();
            f62075a = c20925a;
            C22109g2 c22109g2 = new C22109g2("ru.aliexpress.mixer.experimental.data.models.ABTest", c20925a, 4);
            c22109g2.m70506o("alias", false);
            c22109g2.m70506o("value", false);
            c22109g2.m70506o("bucket_id", false);
            c22109g2.m70506o("bucket_value", false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ABTest deserialize(InterfaceC21831e decoder) {
            String strMo60357D;
            String strMo60357D2;
            String str;
            String str2;
            int i11;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f descriptor2 = getDescriptor();
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(descriptor2);
            if (interfaceC21829cMo60071b.mo60364n()) {
                strMo60357D = interfaceC21829cMo60071b.mo60357D(descriptor2, 0);
                String strMo60357D3 = interfaceC21829cMo60071b.mo60357D(descriptor2, 1);
                String strMo60357D4 = interfaceC21829cMo60071b.mo60357D(descriptor2, 2);
                strMo60357D2 = interfaceC21829cMo60071b.mo60357D(descriptor2, 3);
                str = strMo60357D4;
                str2 = strMo60357D3;
                i11 = 15;
            } else {
                strMo60357D = null;
                String strMo60357D5 = null;
                String strMo60357D6 = null;
                String strMo60357D7 = null;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(descriptor2);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        strMo60357D = interfaceC21829cMo60071b.mo60357D(descriptor2, 0);
                        i12 |= 1;
                    } else if (iMo60093w == 1) {
                        strMo60357D7 = interfaceC21829cMo60071b.mo60357D(descriptor2, 1);
                        i12 |= 2;
                    } else if (iMo60093w == 2) {
                        strMo60357D6 = interfaceC21829cMo60071b.mo60357D(descriptor2, 2);
                        i12 |= 4;
                    } else {
                        if (iMo60093w != 3) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        strMo60357D5 = interfaceC21829cMo60071b.mo60357D(descriptor2, 3);
                        i12 |= 8;
                    }
                }
                strMo60357D2 = strMo60357D5;
                str = strMo60357D6;
                str2 = strMo60357D7;
                i11 = i12;
            }
            String str3 = strMo60357D;
            interfaceC21829cMo60071b.mo60072c(descriptor2);
            return new ABTest(i11, str3, str2, str, strMo60357D2, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void serialize(InterfaceC21832f encoder, ABTest value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f descriptor2 = getDescriptor();
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(descriptor2);
            ABTest.m67042e(value, interfaceC21830dMo60114b, descriptor2);
            interfaceC21830dMo60114b.mo60221c(descriptor2);
        }

        @Override // ua0.InterfaceC22137m0
        public InterfaceC20417b[] childSerializers() {
            C22180v2 c22180v2 = C22180v2.f65818a;
            return new InterfaceC20417b[]{c22180v2, c22180v2, c22180v2, c22180v2};
        }

        @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
        public InterfaceC21492f getDescriptor() {
            return descriptor;
        }

        @Override // ua0.InterfaceC22137m0
        public InterfaceC20417b[] typeParametersSerializers() {
            return InterfaceC22137m0.a.m70582a(this);
        }
    }

    public /* synthetic */ ABTest(int i11, String str, String str2, String str3, String str4, AbstractC22159q2 abstractC22159q2) {
        if (15 != (i11 & 15)) {
            AbstractC22084b2.m70440a(i11, 15, C20925a.f62075a.getDescriptor());
        }
        this.alias = str;
        this.value = str2;
        this.bucketId = str3;
        this.bucketValue = str4;
    }

    /* renamed from: e */
    public static final /* synthetic */ void m67042e(ABTest self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        output.mo69759s(serialDesc, 0, self.alias);
        output.mo69759s(serialDesc, 1, self.value);
        output.mo69759s(serialDesc, 2, self.bucketId);
        output.mo69759s(serialDesc, 3, self.bucketValue);
    }

    /* renamed from: a, reason: from getter */
    public final String getAlias() {
        return this.alias;
    }

    /* renamed from: b, reason: from getter */
    public final String getBucketId() {
        return this.bucketId;
    }

    /* renamed from: c, reason: from getter */
    public final String getBucketValue() {
        return this.bucketValue;
    }

    /* renamed from: d, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ABTest)) {
            return false;
        }
        ABTest aBTest = (ABTest) other;
        return Intrinsics.areEqual(this.alias, aBTest.alias) && Intrinsics.areEqual(this.value, aBTest.value) && Intrinsics.areEqual(this.bucketId, aBTest.bucketId) && Intrinsics.areEqual(this.bucketValue, aBTest.bucketValue);
    }

    public int hashCode() {
        return (((((this.alias.hashCode() * 31) + this.value.hashCode()) * 31) + this.bucketId.hashCode()) * 31) + this.bucketValue.hashCode();
    }

    public String toString() {
        return "ABTest(alias=" + this.alias + ", value=" + this.value + ", bucketId=" + this.bucketId + ", bucketValue=" + this.bucketValue + ")";
    }
}
