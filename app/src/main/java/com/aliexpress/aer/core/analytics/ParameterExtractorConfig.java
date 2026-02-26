package com.aliexpress.aer.core.analytics;

import com.taobao.accs.AccsClientConfig;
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

@Metadata(m57990d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0002\u001e#B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bBC\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001f\u001a\u0004\b!\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b\u001e\u0010\u0017¨\u0006$"}, m57991d2 = {"Lcom/aliexpress/aer/core/analytics/ParameterExtractorConfig;", "", "", "source", "target", "regex", AccsClientConfig.DEFAULT_CONFIGTAG, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lua0/q2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "e", "(Lcom/aliexpress/aer/core/analytics/ParameterExtractorConfig;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", "d", "Companion", "core-analytics_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes.dex */
public final /* data */ class ParameterExtractorConfig {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String source;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String target;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String regex;

    /* renamed from: d, reason: from kotlin metadata */
    public final String default;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/core/analytics/ParameterExtractorConfig$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/aliexpress/aer/core/analytics/ParameterExtractorConfig;", "serializer", "()Lqa0/b;", "core-analytics_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C4700a.f16982a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.aliexpress.aer.core.analytics.ParameterExtractorConfig$a */
    public /* synthetic */ class C4700a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C4700a f16982a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C4700a c4700a = new C4700a();
            f16982a = c4700a;
            C22109g2 c22109g2 = new C22109g2("com.aliexpress.aer.core.analytics.ParameterExtractorConfig", c4700a, 4);
            c22109g2.m70506o("source", false);
            c22109g2.m70506o("target", false);
            c22109g2.m70506o("regex", true);
            c22109g2.m70506o(AccsClientConfig.DEFAULT_CONFIGTAG, true);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ParameterExtractorConfig deserialize(InterfaceC21831e decoder) {
            int i11;
            String str;
            String str2;
            String str3;
            String str4;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            String strMo60357D = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                String strMo60357D2 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                String strMo60357D3 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 1);
                C22180v2 c22180v2 = C22180v2.f65818a;
                String str5 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, c22180v2, null);
                str = strMo60357D2;
                str4 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, c22180v2, null);
                str3 = str5;
                str2 = strMo60357D3;
                i11 = 15;
            } else {
                String strMo60357D4 = null;
                String str6 = null;
                String str7 = null;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                        i12 |= 1;
                    } else if (iMo60093w == 1) {
                        strMo60357D4 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 1);
                        i12 |= 2;
                    } else if (iMo60093w == 2) {
                        str6 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, C22180v2.f65818a, str6);
                        i12 |= 4;
                    } else {
                        if (iMo60093w != 3) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        str7 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, C22180v2.f65818a, str7);
                        i12 |= 8;
                    }
                }
                i11 = i12;
                str = strMo60357D;
                str2 = strMo60357D4;
                str3 = str6;
                str4 = str7;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new ParameterExtractorConfig(i11, str, str2, str3, str4, (AbstractC22159q2) null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, ParameterExtractorConfig value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            ParameterExtractorConfig.m19644e(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            C22180v2 c22180v2 = C22180v2.f65818a;
            return new InterfaceC20417b[]{c22180v2, c22180v2, AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22180v2)};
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

    public /* synthetic */ ParameterExtractorConfig(int i11, String str, String str2, String str3, String str4, AbstractC22159q2 abstractC22159q2) {
        if (3 != (i11 & 3)) {
            AbstractC22084b2.m70440a(i11, 3, C4700a.f16982a.getDescriptor());
        }
        this.source = str;
        this.target = str2;
        if ((i11 & 4) == 0) {
            this.regex = null;
        } else {
            this.regex = str3;
        }
        if ((i11 & 8) == 0) {
            this.default = null;
        } else {
            this.default = str4;
        }
    }

    /* renamed from: e */
    public static final /* synthetic */ void m19644e(ParameterExtractorConfig self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        output.mo69759s(serialDesc, 0, self.source);
        output.mo69759s(serialDesc, 1, self.target);
        if (output.mo60133u(serialDesc, 2) || self.regex != null) {
            output.mo60156D(serialDesc, 2, C22180v2.f65818a, self.regex);
        }
        if (!output.mo60133u(serialDesc, 3) && self.default == null) {
            return;
        }
        output.mo60156D(serialDesc, 3, C22180v2.f65818a, self.default);
    }

    /* renamed from: a, reason: from getter */
    public final String getDefault() {
        return this.default;
    }

    /* renamed from: b, reason: from getter */
    public final String getRegex() {
        return this.regex;
    }

    /* renamed from: c, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* renamed from: d, reason: from getter */
    public final String getTarget() {
        return this.target;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParameterExtractorConfig)) {
            return false;
        }
        ParameterExtractorConfig parameterExtractorConfig = (ParameterExtractorConfig) other;
        return Intrinsics.areEqual(this.source, parameterExtractorConfig.source) && Intrinsics.areEqual(this.target, parameterExtractorConfig.target) && Intrinsics.areEqual(this.regex, parameterExtractorConfig.regex) && Intrinsics.areEqual(this.default, parameterExtractorConfig.default);
    }

    public int hashCode() {
        int iHashCode = ((this.source.hashCode() * 31) + this.target.hashCode()) * 31;
        String str = this.regex;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.default;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "ParameterExtractorConfig(source=" + this.source + ", target=" + this.target + ", regex=" + this.regex + ", default=" + this.default + ")";
    }

    public ParameterExtractorConfig(String source, String target, String str, String str2) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        this.source = source;
        this.target = target;
        this.regex = str;
        this.default = str2;
    }

    public /* synthetic */ ParameterExtractorConfig(String str, String str2, String str3, String str4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : str4);
    }
}
