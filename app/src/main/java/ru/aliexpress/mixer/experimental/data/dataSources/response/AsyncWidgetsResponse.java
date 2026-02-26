package ru.aliexpress.mixer.experimental.data.dataSources.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import org.jetbrains.annotations.NotNull;
import qa0.InterfaceC20417b;
import ru.aliexpress.mixer.experimental.data.dataSources.response.WidgetResponse;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;
import ua0.AbstractC22159q2;
import ua0.C22101f;
import ua0.C22109g2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002\u001c\"B-\b\u0011\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0001\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ(\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eHÁ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR&\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u0012\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001f¨\u0006#"}, m57991d2 = {"Lru/aliexpress/mixer/experimental/data/dataSources/response/AsyncWidgetsResponse;", "", "", "seen1", "", "Lru/aliexpress/mixer/experimental/data/dataSources/response/WidgetResponse;", "widgets", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/util/List;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "c", "(Lru/aliexpress/mixer/experimental/data/dataSources/response/AsyncWidgetsResponse;Lta0/d;Lsa0/f;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "getWidgets$annotations", "()V", "Companion", "mixer_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes6.dex */
public final /* data */ class AsyncWidgetsResponse {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: b */
    public static final InterfaceC20417b[] f62040b = {new C22101f(WidgetResponse.C20924a.f62070a)};

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final List widgets;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lru/aliexpress/mixer/experimental/data/dataSources/response/AsyncWidgetsResponse$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lru/aliexpress/mixer/experimental/data/dataSources/response/AsyncWidgetsResponse;", "serializer", "()Lqa0/b;", "mixer_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C20920a.f62042a;
        }

        public Companion() {
        }
    }

    /* renamed from: ru.aliexpress.mixer.experimental.data.dataSources.response.AsyncWidgetsResponse$a */
    public static final class C20920a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C20920a f62042a;
        private static final /* synthetic */ C22109g2 descriptor;

        static {
            C20920a c20920a = new C20920a();
            f62042a = c20920a;
            C22109g2 c22109g2 = new C22109g2("ru.aliexpress.mixer.experimental.data.dataSources.response.AsyncWidgetsResponse", c20920a, 1);
            c22109g2.m70506o("widgets", true);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AsyncWidgetsResponse deserialize(InterfaceC21831e decoder) {
            List list;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f descriptor2 = getDescriptor();
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(descriptor2);
            InterfaceC20417b[] interfaceC20417bArr = AsyncWidgetsResponse.f62040b;
            int i11 = 1;
            AbstractC22159q2 abstractC22159q2 = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                list = (List) interfaceC21829cMo60071b.mo60215u(descriptor2, 0, interfaceC20417bArr[0], null);
            } else {
                List list2 = null;
                boolean z11 = true;
                int i12 = 0;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(descriptor2);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else {
                        if (iMo60093w != 0) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        list2 = (List) interfaceC21829cMo60071b.mo60215u(descriptor2, 0, interfaceC20417bArr[0], list2);
                        i12 = 1;
                    }
                }
                list = list2;
                i11 = i12;
            }
            interfaceC21829cMo60071b.mo60072c(descriptor2);
            return new AsyncWidgetsResponse(i11, list, abstractC22159q2);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void serialize(InterfaceC21832f encoder, AsyncWidgetsResponse value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f descriptor2 = getDescriptor();
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(descriptor2);
            AsyncWidgetsResponse.m67001c(value, interfaceC21830dMo60114b, descriptor2);
            interfaceC21830dMo60114b.mo60221c(descriptor2);
        }

        @Override // ua0.InterfaceC22137m0
        public InterfaceC20417b[] childSerializers() {
            return new InterfaceC20417b[]{AsyncWidgetsResponse.f62040b[0]};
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

    public /* synthetic */ AsyncWidgetsResponse(int i11, List list, AbstractC22159q2 abstractC22159q2) {
        if ((i11 & 1) == 0) {
            this.widgets = CollectionsKt.emptyList();
        } else {
            this.widgets = list;
        }
    }

    /* renamed from: c */
    public static final /* synthetic */ void m67001c(AsyncWidgetsResponse self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        InterfaceC20417b[] interfaceC20417bArr = f62040b;
        if (!output.mo60133u(serialDesc, 0) && Intrinsics.areEqual(self.widgets, CollectionsKt.emptyList())) {
            return;
        }
        output.mo69755k(serialDesc, 0, interfaceC20417bArr[0], self.widgets);
    }

    /* renamed from: b, reason: from getter */
    public final List getWidgets() {
        return this.widgets;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AsyncWidgetsResponse) && Intrinsics.areEqual(this.widgets, ((AsyncWidgetsResponse) other).widgets);
    }

    public int hashCode() {
        return this.widgets.hashCode();
    }

    public String toString() {
        return "AsyncWidgetsResponse(widgets=" + this.widgets + ")";
    }
}
