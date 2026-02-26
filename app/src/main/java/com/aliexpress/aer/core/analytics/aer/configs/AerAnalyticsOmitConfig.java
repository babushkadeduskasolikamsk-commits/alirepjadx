package com.aliexpress.aer.core.analytics.aer.configs;

import com.aliexpress.aer.core.analytics.aer.configs.AerAnalyticsOmitConfig;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import org.jetbrains.annotations.NotNull;
import qa0.InterfaceC20416a;
import qa0.InterfaceC20417b;
import qa0.InterfaceC20427l;
import ra0.AbstractC20722a;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;
import ua0.AbstractC22084b2;
import ua0.AbstractC22159q2;
import ua0.C22078a1;
import ua0.C22101f;
import ua0.C22109g2;
import ua0.C22116i;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0015\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0002\u001d'BA\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u001a\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R4\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b!\u0010\"\u0012\u0004\b%\u0010&\u001a\u0004\b#\u0010$¨\u0006("}, m57991d2 = {"Lcom/aliexpress/aer/core/analytics/aer/configs/AerAnalyticsOmitConfig;", "", "", "seen0", "", "enabled", "", "", "", "omitFields", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/Boolean;Ljava/util/Map;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "f", "(Lcom/aliexpress/aer/core/analytics/aer/configs/AerAnalyticsOmitConfig;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Boolean;", "d", "()Ljava/lang/Boolean;", "b", "Ljava/util/Map;", "e", "()Ljava/util/Map;", "getOmitFields$annotations", "()V", "Companion", "core-analytics_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes.dex */
public final /* data */ class AerAnalyticsOmitConfig {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    public static final Lazy[] f17004c = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: le.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AerAnalyticsOmitConfig.m19703b();
        }
    })};

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final Boolean enabled;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Map omitFields;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/core/analytics/aer/configs/AerAnalyticsOmitConfig$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/aliexpress/aer/core/analytics/aer/configs/AerAnalyticsOmitConfig;", "serializer", "()Lqa0/b;", "core-analytics_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C4710a.f17007a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.aliexpress.aer.core.analytics.aer.configs.AerAnalyticsOmitConfig$a */
    public /* synthetic */ class C4710a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C4710a f17007a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C4710a c4710a = new C4710a();
            f17007a = c4710a;
            C22109g2 c22109g2 = new C22109g2("com.aliexpress.aer.core.analytics.aer.configs.AerAnalyticsOmitConfig", c4710a, 2);
            c22109g2.m70506o("enabled", false);
            c22109g2.m70506o("omit_fields", false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AerAnalyticsOmitConfig deserialize(InterfaceC21831e decoder) {
            Map map;
            Boolean bool;
            int i11;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            Lazy[] lazyArr = AerAnalyticsOmitConfig.f17004c;
            AbstractC22159q2 abstractC22159q2 = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                bool = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 0, C22116i.f65724a, null);
                map = (Map) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, (InterfaceC20416a) lazyArr[1].getValue(), null);
                i11 = 3;
            } else {
                Map map2 = null;
                Boolean bool2 = null;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        bool2 = (Boolean) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 0, C22116i.f65724a, bool2);
                        i12 |= 1;
                    } else {
                        if (iMo60093w != 1) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        map2 = (Map) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, (InterfaceC20416a) lazyArr[1].getValue(), map2);
                        i12 |= 2;
                    }
                }
                map = map2;
                bool = bool2;
                i11 = i12;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new AerAnalyticsOmitConfig(i11, bool, map, abstractC22159q2);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, AerAnalyticsOmitConfig value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            AerAnalyticsOmitConfig.m19705f(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            return new InterfaceC20417b[]{AbstractC20722a.m66310u(C22116i.f65724a), AbstractC20722a.m66310u((InterfaceC20417b) AerAnalyticsOmitConfig.f17004c[1].getValue())};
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

    public /* synthetic */ AerAnalyticsOmitConfig(int i11, Boolean bool, Map map, AbstractC22159q2 abstractC22159q2) {
        if (3 != (i11 & 3)) {
            AbstractC22084b2.m70440a(i11, 3, C4710a.f17007a.getDescriptor());
        }
        this.enabled = bool;
        this.omitFields = map;
    }

    /* renamed from: b */
    public static final /* synthetic */ InterfaceC20417b m19703b() {
        C22180v2 c22180v2 = C22180v2.f65818a;
        return new C22078a1(c22180v2, new C22101f(c22180v2));
    }

    /* renamed from: f */
    public static final /* synthetic */ void m19705f(AerAnalyticsOmitConfig self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        Lazy[] lazyArr = f17004c;
        output.mo60156D(serialDesc, 0, C22116i.f65724a, self.enabled);
        output.mo60156D(serialDesc, 1, (InterfaceC20427l) lazyArr[1].getValue(), self.omitFields);
    }

    /* renamed from: d, reason: from getter */
    public final Boolean getEnabled() {
        return this.enabled;
    }

    /* renamed from: e, reason: from getter */
    public final Map getOmitFields() {
        return this.omitFields;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AerAnalyticsOmitConfig)) {
            return false;
        }
        AerAnalyticsOmitConfig aerAnalyticsOmitConfig = (AerAnalyticsOmitConfig) other;
        return Intrinsics.areEqual(this.enabled, aerAnalyticsOmitConfig.enabled) && Intrinsics.areEqual(this.omitFields, aerAnalyticsOmitConfig.omitFields);
    }

    public int hashCode() {
        Boolean bool = this.enabled;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Map map = this.omitFields;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "AerAnalyticsOmitConfig(enabled=" + this.enabled + ", omitFields=" + this.omitFields + ")";
    }
}
