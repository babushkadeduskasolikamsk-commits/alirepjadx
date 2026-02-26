package ru.aliexpress.mixer.experimental.data.dataSources.response;

import fe0.C14475b;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import org.jetbrains.annotations.NotNull;
import qa0.InterfaceC20417b;
import ra0.AbstractC20722a;
import ru.aliexpress.mixer.experimental.data.dataSources.response.WidgetResponse;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;
import ua0.AbstractC22084b2;
import ua0.AbstractC22159q2;
import ua0.C22101f;
import ua0.C22109g2;
import ua0.C22178v0;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\t\b\u0087\b\u0018\u0000 =2\u00020\u0001:\u0002#=B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fBY\b\u0011\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\u0010\b\u0001\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000b\u0010\u0010J(\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014HÁ\u0001¢\u0006\u0004\b\u0017\u0010\u0018JJ\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b#\u0010$\u0012\u0004\b&\u0010'\u001a\u0004\b%\u0010\u001eR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010(\u0012\u0004\b*\u0010'\u001a\u0004\b)\u0010\u001cR \u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010$\u0012\u0004\b-\u0010'\u001a\u0004\b,\u0010\u001eR&\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010.\u0012\u0004\b1\u0010'\u001a\u0004\b/\u00100R\"\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b2\u0010(\u0012\u0004\b4\u0010'\u001a\u0004\b3\u0010\u001cR \u00109\u001a\u0002058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b)\u00106\u0012\u0004\b8\u0010'\u001a\u0004\b2\u00107R\u0013\u0010<\u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006>"}, m57991d2 = {"Lru/aliexpress/mixer/experimental/data/dataSources/response/LayoutResponse;", "", "", "id", "", "name", "version", "", "Lru/aliexpress/mixer/experimental/data/dataSources/response/WidgetResponse;", "widgetInstances", "pageViewId", "<init>", "(ILjava/lang/String;ILjava/util/List;Ljava/lang/String;)V", "seen1", "Lua0/q2;", "serializationConstructorMarker", "(IILjava/lang/String;ILjava/util/List;Ljava/lang/String;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "j", "(Lru/aliexpress/mixer/experimental/data/dataSources/response/LayoutResponse;Lta0/d;Lsa0/f;)V", "b", "(ILjava/lang/String;ILjava/util/List;Ljava/lang/String;)Lru/aliexpress/mixer/experimental/data/dataSources/response/LayoutResponse;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "d", "getId$annotations", "()V", "Ljava/lang/String;", "f", "getName$annotations", "c", "getVersion", "getVersion$annotations", "Ljava/util/List;", "i", "()Ljava/util/List;", "getWidgetInstances$annotations", "e", "g", "getPageViewId$annotations", "Lfe0/b;", "Lfe0/b;", "()Lfe0/b;", "getLayoutMesh$annotations", "layoutMesh", "h", "()Lru/aliexpress/mixer/experimental/data/dataSources/response/WidgetResponse;", "rootWidget", "Companion", "mixer_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes6.dex */
public final /* data */ class LayoutResponse {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: g */
    public static final InterfaceC20417b[] f62043g = {null, null, null, new C22101f(WidgetResponse.C20924a.f62070a), null};

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int id;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String name;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int version;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List widgetInstances;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String pageViewId;

    /* renamed from: f, reason: from kotlin metadata */
    public final C14475b layoutMesh;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lru/aliexpress/mixer/experimental/data/dataSources/response/LayoutResponse$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lru/aliexpress/mixer/experimental/data/dataSources/response/LayoutResponse;", "serializer", "()Lqa0/b;", "mixer_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C20921a.f62050a;
        }

        public Companion() {
        }
    }

    /* renamed from: ru.aliexpress.mixer.experimental.data.dataSources.response.LayoutResponse$a */
    public static final class C20921a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C20921a f62050a;
        private static final /* synthetic */ C22109g2 descriptor;

        static {
            C20921a c20921a = new C20921a();
            f62050a = c20921a;
            C22109g2 c22109g2 = new C22109g2("ru.aliexpress.mixer.experimental.data.dataSources.response.LayoutResponse", c20921a, 5);
            c22109g2.m70506o("id", false);
            c22109g2.m70506o("name", false);
            c22109g2.m70506o("version", false);
            c22109g2.m70506o("widgetInstances", false);
            c22109g2.m70506o("pageViewId", true);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LayoutResponse deserialize(InterfaceC21831e decoder) {
            int iMo60356C;
            int i11;
            int i12;
            String str;
            List list;
            String str2;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f descriptor2 = getDescriptor();
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(descriptor2);
            InterfaceC20417b[] interfaceC20417bArr = LayoutResponse.f62043g;
            if (interfaceC21829cMo60071b.mo60364n()) {
                iMo60356C = interfaceC21829cMo60071b.mo60356C(descriptor2, 0);
                String strMo60357D = interfaceC21829cMo60071b.mo60357D(descriptor2, 1);
                int iMo60356C2 = interfaceC21829cMo60071b.mo60356C(descriptor2, 2);
                list = (List) interfaceC21829cMo60071b.mo60215u(descriptor2, 3, interfaceC20417bArr[3], null);
                str2 = (String) interfaceC21829cMo60071b.mo60363l(descriptor2, 4, C22180v2.f65818a, null);
                i11 = iMo60356C2;
                str = strMo60357D;
                i12 = 31;
            } else {
                String strMo60357D2 = null;
                List list2 = null;
                String str3 = null;
                iMo60356C = 0;
                int iMo60356C3 = 0;
                int i13 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(descriptor2);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        iMo60356C = interfaceC21829cMo60071b.mo60356C(descriptor2, 0);
                        i13 |= 1;
                    } else if (iMo60093w == 1) {
                        strMo60357D2 = interfaceC21829cMo60071b.mo60357D(descriptor2, 1);
                        i13 |= 2;
                    } else if (iMo60093w == 2) {
                        iMo60356C3 = interfaceC21829cMo60071b.mo60356C(descriptor2, 2);
                        i13 |= 4;
                    } else if (iMo60093w == 3) {
                        list2 = (List) interfaceC21829cMo60071b.mo60215u(descriptor2, 3, interfaceC20417bArr[3], list2);
                        i13 |= 8;
                    } else {
                        if (iMo60093w != 4) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        str3 = (String) interfaceC21829cMo60071b.mo60363l(descriptor2, 4, C22180v2.f65818a, str3);
                        i13 |= 16;
                    }
                }
                i11 = iMo60356C3;
                i12 = i13;
                str = strMo60357D2;
                list = list2;
                str2 = str3;
            }
            int i14 = iMo60356C;
            interfaceC21829cMo60071b.mo60072c(descriptor2);
            return new LayoutResponse(i12, i14, str, i11, list, str2, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void serialize(InterfaceC21832f encoder, LayoutResponse value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f descriptor2 = getDescriptor();
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(descriptor2);
            LayoutResponse.m67007j(value, interfaceC21830dMo60114b, descriptor2);
            interfaceC21830dMo60114b.mo60221c(descriptor2);
        }

        @Override // ua0.InterfaceC22137m0
        public InterfaceC20417b[] childSerializers() {
            InterfaceC20417b[] interfaceC20417bArr = LayoutResponse.f62043g;
            C22180v2 c22180v2 = C22180v2.f65818a;
            InterfaceC20417b interfaceC20417b = interfaceC20417bArr[3];
            InterfaceC20417b interfaceC20417bM66310u = AbstractC20722a.m66310u(c22180v2);
            C22178v0 c22178v0 = C22178v0.f65814a;
            return new InterfaceC20417b[]{c22178v0, c22180v2, c22178v0, interfaceC20417b, interfaceC20417bM66310u};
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

    public /* synthetic */ LayoutResponse(int i11, int i12, String str, int i13, List list, String str2, AbstractC22159q2 abstractC22159q2) {
        if (15 != (i11 & 15)) {
            AbstractC22084b2.m70440a(i11, 15, C20921a.f62050a.getDescriptor());
        }
        this.id = i12;
        this.name = str;
        this.version = i13;
        this.widgetInstances = list;
        if ((i11 & 16) == 0) {
            this.pageViewId = null;
        } else {
            this.pageViewId = str2;
        }
        this.layoutMesh = new C14475b(i12, i13);
    }

    /* renamed from: c */
    public static /* synthetic */ LayoutResponse m67006c(LayoutResponse layoutResponse, int i11, String str, int i12, List list, String str2, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = layoutResponse.id;
        }
        if ((i13 & 2) != 0) {
            str = layoutResponse.name;
        }
        if ((i13 & 4) != 0) {
            i12 = layoutResponse.version;
        }
        if ((i13 & 8) != 0) {
            list = layoutResponse.widgetInstances;
        }
        if ((i13 & 16) != 0) {
            str2 = layoutResponse.pageViewId;
        }
        String str3 = str2;
        int i14 = i12;
        return layoutResponse.m67008b(i11, str, i14, list, str3);
    }

    /* renamed from: j */
    public static final /* synthetic */ void m67007j(LayoutResponse self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        InterfaceC20417b[] interfaceC20417bArr = f62043g;
        output.mo69757m(serialDesc, 0, self.id);
        output.mo69759s(serialDesc, 1, self.name);
        output.mo69757m(serialDesc, 2, self.version);
        output.mo69755k(serialDesc, 3, interfaceC20417bArr[3], self.widgetInstances);
        if (!output.mo60133u(serialDesc, 4) && self.pageViewId == null) {
            return;
        }
        output.mo60156D(serialDesc, 4, C22180v2.f65818a, self.pageViewId);
    }

    /* renamed from: b */
    public final LayoutResponse m67008b(int id2, String name, int version, List widgetInstances, String pageViewId) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(widgetInstances, "widgetInstances");
        return new LayoutResponse(id2, name, version, widgetInstances, pageViewId);
    }

    /* renamed from: d, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* renamed from: e, reason: from getter */
    public final C14475b getLayoutMesh() {
        return this.layoutMesh;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LayoutResponse)) {
            return false;
        }
        LayoutResponse layoutResponse = (LayoutResponse) other;
        return this.id == layoutResponse.id && Intrinsics.areEqual(this.name, layoutResponse.name) && this.version == layoutResponse.version && Intrinsics.areEqual(this.widgetInstances, layoutResponse.widgetInstances) && Intrinsics.areEqual(this.pageViewId, layoutResponse.pageViewId);
    }

    /* renamed from: f, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: g, reason: from getter */
    public final String getPageViewId() {
        return this.pageViewId;
    }

    /* renamed from: h */
    public final WidgetResponse m67013h() {
        return (WidgetResponse) CollectionsKt.firstOrNull(this.widgetInstances);
    }

    public int hashCode() {
        int iHashCode = ((((((this.id * 31) + this.name.hashCode()) * 31) + this.version) * 31) + this.widgetInstances.hashCode()) * 31;
        String str = this.pageViewId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    /* renamed from: i, reason: from getter */
    public final List getWidgetInstances() {
        return this.widgetInstances;
    }

    public String toString() {
        return "LayoutResponse(id=" + this.id + ", name=" + this.name + ", version=" + this.version + ", widgetInstances=" + this.widgetInstances + ", pageViewId=" + this.pageViewId + ")";
    }

    public LayoutResponse(int i11, String name, int i12, List widgetInstances, String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(widgetInstances, "widgetInstances");
        this.id = i11;
        this.name = name;
        this.version = i12;
        this.widgetInstances = widgetInstances;
        this.pageViewId = str;
        this.layoutMesh = new C14475b(i11, i12);
    }
}
