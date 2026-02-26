package ru.aliexpress.mobile.performance;

import com.taobao.accs.common.Constants;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import org.jetbrains.annotations.NotNull;
import qa0.InterfaceC20416a;
import qa0.InterfaceC20417b;
import qa0.InterfaceC20427l;
import ra0.AbstractC20722a;
import ru.aliexpress.mobile.performance.Counter;
import ru.aliexpress.mobile.performance.Histogram;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;
import ua0.AbstractC22084b2;
import ua0.AbstractC22159q2;
import ua0.C22101f;
import ua0.C22109g2;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 22\u00020\u0001:\u0002\u001a2BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fBY\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0011J'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001dR \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010\u001b\u0012\u0004\b\"\u0010\u001f\u001a\u0004\b!\u0010\u001dR \u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b#\u0010\u001b\u0012\u0004\b%\u0010\u001f\u001a\u0004\b$\u0010\u001dR(\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u0010'\u0012\u0004\b*\u0010\u001f\u001a\u0004\b(\u0010)R(\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010'\u0012\u0004\b-\u0010\u001f\u001a\u0004\b,\u0010)R\u0011\u00101\u001a\u00020.8F¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00063"}, m57991d2 = {"Lru/aliexpress/mobile/performance/Batch;", "", "", "platform", Constants.KEY_PACKAGE_NAME, "version", "", "Lru/aliexpress/mobile/performance/Histogram;", "histograms", "Lru/aliexpress/mobile/performance/Counter;", "counters", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "", "seen0", "Lua0/q2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "g", "(Lru/aliexpress/mobile/performance/Batch;Lta0/d;Lsa0/f;)V", "a", "Ljava/lang/String;", "getPlatform", "()Ljava/lang/String;", "getPlatform$annotations", "()V", "b", "getPackageName", "getPackageName$annotations", "c", "getVersion", "getVersion$annotations", "d", "Ljava/util/List;", "getHistograms", "()Ljava/util/List;", "getHistograms$annotations", "e", "getCounters", "getCounters$annotations", "", "f", "()Z", "isEmpty", "Companion", "client_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@Serializable
@SourceDebugExtension({"SMAP\nBatch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Batch.kt\nru/aliexpress/mobile/performance/Batch\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,44:1\n1869#2,2:45\n1869#2,2:47\n*S KotlinDebug\n*F\n+ 1 Batch.kt\nru/aliexpress/mobile/performance/Batch\n*L\n20#1:45,2\n32#1:47,2\n*E\n"})
/* loaded from: classes3.dex */
public final class Batch {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final Lazy[] f62241f;

    /* renamed from: a, reason: from kotlin metadata */
    public final String platform;

    /* renamed from: b, reason: from kotlin metadata */
    public final String packageName;

    /* renamed from: c, reason: from kotlin metadata */
    public final String version;

    /* renamed from: d, reason: from kotlin metadata */
    public final List histograms;

    /* renamed from: e, reason: from kotlin metadata */
    public final List counters;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lru/aliexpress/mobile/performance/Batch$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lru/aliexpress/mobile/performance/Batch;", "serializer", "()Lqa0/b;", "client_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C20971a.f62247a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: ru.aliexpress.mobile.performance.Batch$a */
    public /* synthetic */ class C20971a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C20971a f62247a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C20971a c20971a = new C20971a();
            f62247a = c20971a;
            C22109g2 c22109g2 = new C22109g2("ru.aliexpress.mobile.performance.Batch", c20971a, 5);
            c22109g2.m70506o("platform", false);
            c22109g2.m70506o("package", false);
            c22109g2.m70506o("version", false);
            c22109g2.m70506o("histograms", true);
            c22109g2.m70506o("counters", true);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Batch deserialize(InterfaceC21831e decoder) {
            int i11;
            String str;
            String str2;
            String str3;
            List list;
            List list2;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            Lazy[] lazyArr = Batch.f62241f;
            String strMo60357D = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                String strMo60357D2 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                String strMo60357D3 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 1);
                String strMo60357D4 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 2);
                List list3 = (List) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, (InterfaceC20416a) lazyArr[3].getValue(), null);
                list2 = (List) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 4, (InterfaceC20416a) lazyArr[4].getValue(), null);
                str = strMo60357D2;
                str3 = strMo60357D4;
                list = list3;
                str2 = strMo60357D3;
                i11 = 31;
            } else {
                String strMo60357D5 = null;
                String strMo60357D6 = null;
                List list4 = null;
                List list5 = null;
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
                        strMo60357D5 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 1);
                        i12 |= 2;
                    } else if (iMo60093w == 2) {
                        strMo60357D6 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 2);
                        i12 |= 4;
                    } else if (iMo60093w == 3) {
                        list4 = (List) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 3, (InterfaceC20416a) lazyArr[3].getValue(), list4);
                        i12 |= 8;
                    } else {
                        if (iMo60093w != 4) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        list5 = (List) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 4, (InterfaceC20416a) lazyArr[4].getValue(), list5);
                        i12 |= 16;
                    }
                }
                i11 = i12;
                str = strMo60357D;
                str2 = strMo60357D5;
                str3 = strMo60357D6;
                list = list4;
                list2 = list5;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new Batch(i11, str, str2, str3, list, list2, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, Batch value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            Batch.m67205g(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            Lazy[] lazyArr = Batch.f62241f;
            InterfaceC20417b interfaceC20417bM66310u = AbstractC20722a.m66310u((InterfaceC20417b) lazyArr[3].getValue());
            InterfaceC20417b interfaceC20417bM66310u2 = AbstractC20722a.m66310u((InterfaceC20417b) lazyArr[4].getValue());
            C22180v2 c22180v2 = C22180v2.f65818a;
            return new InterfaceC20417b[]{c22180v2, c22180v2, c22180v2, interfaceC20417bM66310u, interfaceC20417bM66310u2};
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
        f62241f = new Lazy[]{null, null, null, LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: ru.aliexpress.mobile.performance.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Batch.m67202c();
            }
        }), LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: ru.aliexpress.mobile.performance.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Batch.m67203d();
            }
        })};
    }

    public /* synthetic */ Batch(int i11, String str, String str2, String str3, List list, List list2, AbstractC22159q2 abstractC22159q2) {
        if (7 != (i11 & 7)) {
            AbstractC22084b2.m70440a(i11, 7, C20971a.f62247a.getDescriptor());
        }
        this.platform = str;
        this.packageName = str2;
        this.version = str3;
        if ((i11 & 8) == 0) {
            this.histograms = null;
        } else {
            this.histograms = list;
        }
        if ((i11 & 16) == 0) {
            this.counters = null;
        } else {
            this.counters = list2;
        }
    }

    /* renamed from: c */
    public static final /* synthetic */ InterfaceC20417b m67202c() {
        return new C22101f(Histogram.C20973a.f62260a);
    }

    /* renamed from: d */
    public static final /* synthetic */ InterfaceC20417b m67203d() {
        return new C22101f(Counter.C20972a.f62253a);
    }

    /* renamed from: g */
    public static final /* synthetic */ void m67205g(Batch self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        Lazy[] lazyArr = f62241f;
        output.mo69759s(serialDesc, 0, self.platform);
        output.mo69759s(serialDesc, 1, self.packageName);
        output.mo69759s(serialDesc, 2, self.version);
        if (output.mo60133u(serialDesc, 3) || self.histograms != null) {
            output.mo60156D(serialDesc, 3, (InterfaceC20427l) lazyArr[3].getValue(), self.histograms);
        }
        if (!output.mo60133u(serialDesc, 4) && self.counters == null) {
            return;
        }
        output.mo60156D(serialDesc, 4, (InterfaceC20427l) lazyArr[4].getValue(), self.counters);
    }

    /* renamed from: f */
    public final boolean m67206f() {
        List list = this.histograms;
        if (list != null && !list.isEmpty()) {
            return false;
        }
        List list2 = this.counters;
        return list2 == null || list2.isEmpty();
    }

    public Batch(String platform, String packageName, String version, List list, List list2) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(version, "version");
        this.platform = platform;
        this.packageName = packageName;
        this.version = version;
        this.histograms = list;
        this.counters = list2;
    }
}
