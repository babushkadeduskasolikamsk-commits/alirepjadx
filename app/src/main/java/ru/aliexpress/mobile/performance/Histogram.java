package ru.aliexpress.mobile.performance;

import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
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
import ua0.C22082b0;
import ua0.C22108g1;
import ua0.C22109g2;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001a\b\u0007\u0018\u0000 02\u00020\u0001:\u0002\u001a0BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\u0004\b\u000b\u0010\fBc\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0011J'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001dR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010\u001b\u0012\u0004\b\"\u0010\u001f\u001a\u0004\b!\u0010\u001dR,\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b#\u0010$\u0012\u0004\b'\u0010\u001f\u001a\u0004\b%\u0010&R \u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010)\u0012\u0004\b,\u0010\u001f\u001a\u0004\b*\u0010+R,\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b-\u0010$\u0012\u0004\b/\u0010\u001f\u001a\u0004\b.\u0010&¨\u00061"}, m57991d2 = {"Lru/aliexpress/mobile/performance/Histogram;", "", "", "name", "page", "", "labels", "", "sum", "", "buckets", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;DLjava/util/Map;)V", "", "seen0", "Lua0/q2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/Map;DLjava/util/Map;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "f", "(Lru/aliexpress/mobile/performance/Histogram;Lta0/d;Lsa0/f;)V", "a", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "getName$annotations", "()V", "b", "getPage", "getPage$annotations", "c", "Ljava/util/Map;", "getLabels", "()Ljava/util/Map;", "getLabels$annotations", "d", "D", "getSum", "()D", "getSum$annotations", "e", "getBuckets", "getBuckets$annotations", "Companion", "client_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes3.dex */
public final class Histogram {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final Lazy[] f62254f;

    /* renamed from: a, reason: from kotlin metadata */
    public final String name;

    /* renamed from: b, reason: from kotlin metadata */
    public final String page;

    /* renamed from: c, reason: from kotlin metadata */
    public final Map labels;

    /* renamed from: d, reason: from kotlin metadata */
    public final double sum;

    /* renamed from: e, reason: from kotlin metadata */
    public final Map buckets;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lru/aliexpress/mobile/performance/Histogram$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lru/aliexpress/mobile/performance/Histogram;", "serializer", "()Lqa0/b;", "client_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C20973a.f62260a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: ru.aliexpress.mobile.performance.Histogram$a */
    public /* synthetic */ class C20973a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C20973a f62260a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C20973a c20973a = new C20973a();
            f62260a = c20973a;
            C22109g2 c22109g2 = new C22109g2("ru.aliexpress.mobile.performance.Histogram", c20973a, 5);
            c22109g2.m70506o("name", false);
            c22109g2.m70506o("page", true);
            c22109g2.m70506o("labels", true);
            c22109g2.m70506o("sum", false);
            c22109g2.m70506o("buckets", false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Histogram deserialize(InterfaceC21831e decoder) {
            int i11;
            String str;
            String str2;
            Map map;
            Map map2;
            double d11;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            Lazy[] lazyArr = Histogram.f62254f;
            String strMo60357D = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                String strMo60357D2 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                String str3 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, C22180v2.f65818a, null);
                Map map3 = (Map) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 2, (InterfaceC20416a) lazyArr[2].getValue(), null);
                double dMo60358G = interfaceC21829cMo60071b.mo60358G(interfaceC21492f, 3);
                map2 = (Map) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 4, (InterfaceC20416a) lazyArr[4].getValue(), null);
                str = strMo60357D2;
                map = map3;
                str2 = str3;
                d11 = dMo60358G;
                i11 = 31;
            } else {
                Map map4 = null;
                double dMo60358G2 = 0.0d;
                int i12 = 0;
                boolean z11 = true;
                String str4 = null;
                Map map5 = null;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                        i12 |= 1;
                    } else if (iMo60093w == 1) {
                        str4 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, C22180v2.f65818a, str4);
                        i12 |= 2;
                    } else if (iMo60093w == 2) {
                        map5 = (Map) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 2, (InterfaceC20416a) lazyArr[2].getValue(), map5);
                        i12 |= 4;
                    } else if (iMo60093w == 3) {
                        dMo60358G2 = interfaceC21829cMo60071b.mo60358G(interfaceC21492f, 3);
                        i12 |= 8;
                    } else {
                        if (iMo60093w != 4) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        map4 = (Map) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 4, (InterfaceC20416a) lazyArr[4].getValue(), map4);
                        i12 |= 16;
                    }
                }
                i11 = i12;
                str = strMo60357D;
                str2 = str4;
                map = map5;
                map2 = map4;
                d11 = dMo60358G2;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new Histogram(i11, str, str2, map, d11, map2, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, Histogram value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            Histogram.m67220f(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            Lazy[] lazyArr = Histogram.f62254f;
            C22180v2 c22180v2 = C22180v2.f65818a;
            return new InterfaceC20417b[]{c22180v2, AbstractC20722a.m66310u(c22180v2), lazyArr[2].getValue(), C22082b0.f65661a, lazyArr[4].getValue()};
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

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        f62254f = new Lazy[]{null, null, LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: ru.aliexpress.mobile.performance.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Histogram.m67217c();
            }
        }), null, LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: ru.aliexpress.mobile.performance.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Histogram.m67218d();
            }
        })};
    }

    public /* synthetic */ Histogram(int i11, String str, String str2, Map map, double d11, Map map2, AbstractC22159q2 abstractC22159q2) {
        if (25 != (i11 & 25)) {
            AbstractC22084b2.m70440a(i11, 25, C20973a.f62260a.getDescriptor());
        }
        this.name = str;
        if ((i11 & 2) == 0) {
            this.page = null;
        } else {
            this.page = str2;
        }
        if ((i11 & 4) == 0) {
            this.labels = MapsKt.emptyMap();
        } else {
            this.labels = map;
        }
        this.sum = d11;
        this.buckets = map2;
    }

    /* renamed from: c */
    public static final /* synthetic */ InterfaceC20417b m67217c() {
        C22180v2 c22180v2 = C22180v2.f65818a;
        return new C22078a1(c22180v2, c22180v2);
    }

    /* renamed from: d */
    public static final /* synthetic */ InterfaceC20417b m67218d() {
        return new C22078a1(C22180v2.f65818a, C22108g1.f65701a);
    }

    /* renamed from: f */
    public static final /* synthetic */ void m67220f(Histogram self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        Lazy[] lazyArr = f62254f;
        output.mo69759s(serialDesc, 0, self.name);
        if (output.mo60133u(serialDesc, 1) || self.page != null) {
            output.mo60156D(serialDesc, 1, C22180v2.f65818a, self.page);
        }
        if (output.mo60133u(serialDesc, 2) || !Intrinsics.areEqual(self.labels, MapsKt.emptyMap())) {
            output.mo69755k(serialDesc, 2, (InterfaceC20427l) lazyArr[2].getValue(), self.labels);
        }
        output.mo69752e(serialDesc, 3, self.sum);
        output.mo69755k(serialDesc, 4, (InterfaceC20427l) lazyArr[4].getValue(), self.buckets);
    }

    public Histogram(String name, String str, Map labels, double d11, Map buckets) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(labels, "labels");
        Intrinsics.checkNotNullParameter(buckets, "buckets");
        this.name = name;
        this.page = str;
        this.labels = labels;
        this.sum = d11;
        this.buckets = buckets;
    }
}
