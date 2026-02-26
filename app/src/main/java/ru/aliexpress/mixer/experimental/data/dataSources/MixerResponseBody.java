package ru.aliexpress.mixer.experimental.data.dataSources;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;
import qa0.InterfaceC20417b;
import ra0.AbstractC20722a;
import ru.aliexpress.mixer.experimental.data.dataSources.response.LayoutResponse;
import ru.aliexpress.mixer.experimental.data.models.ABTest;
import ru.aliexpress.mixer.experimental.data.models.I18N;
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
import va0.C22444a0;

@Metadata(m57990d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0087\b\u0018\u0000 B2\u00020\u0001:\u0002(BBY\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000f\u0010\u0010Bu\b\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0001\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u000f\u0010\u0015J(\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019HÁ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJf\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010)\u0012\u0004\b+\u0010,\u001a\u0004\b*\u0010!R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010-\u0012\u0004\b0\u0010,\u001a\u0004\b.\u0010/R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b1\u00102\u0012\u0004\b5\u0010,\u001a\u0004\b3\u00104R(\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b6\u00107\u0012\u0004\b9\u0010,\u001a\u0004\b6\u00108R\"\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b:\u0010)\u0012\u0004\b;\u0010,\u001a\u0004\b:\u0010!R\"\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u0010<\u0012\u0004\b?\u0010,\u001a\u0004\b=\u0010>R\"\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b=\u0010)\u0012\u0004\bA\u0010,\u001a\u0004\b@\u0010!¨\u0006C"}, m57991d2 = {"Lru/aliexpress/mixer/experimental/data/dataSources/MixerResponseBody;", "", "", "alias", "Lru/aliexpress/mixer/experimental/data/dataSources/response/LayoutResponse;", "layout", "Lkotlinx/serialization/json/JsonObject;", "resolveParameters", "", "Lru/aliexpress/mixer/experimental/data/models/ABTest;", "abtesting", "aerAbTestIds", "Lru/aliexpress/mixer/experimental/data/models/I18N;", "i18n", "time", "<init>", "(Ljava/lang/String;Lru/aliexpress/mixer/experimental/data/dataSources/response/LayoutResponse;Lkotlinx/serialization/json/JsonObject;Ljava/util/List;Ljava/lang/String;Lru/aliexpress/mixer/experimental/data/models/I18N;Ljava/lang/String;)V", "", "seen1", "Lua0/q2;", "serializationConstructorMarker", "(ILjava/lang/String;Lru/aliexpress/mixer/experimental/data/dataSources/response/LayoutResponse;Lkotlinx/serialization/json/JsonObject;Ljava/util/List;Ljava/lang/String;Lru/aliexpress/mixer/experimental/data/models/I18N;Ljava/lang/String;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "k", "(Lru/aliexpress/mixer/experimental/data/dataSources/MixerResponseBody;Lta0/d;Lsa0/f;)V", "b", "(Ljava/lang/String;Lru/aliexpress/mixer/experimental/data/dataSources/response/LayoutResponse;Lkotlinx/serialization/json/JsonObject;Ljava/util/List;Ljava/lang/String;Lru/aliexpress/mixer/experimental/data/models/I18N;Ljava/lang/String;)Lru/aliexpress/mixer/experimental/data/dataSources/MixerResponseBody;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "f", "getAlias$annotations", "()V", "Lru/aliexpress/mixer/experimental/data/dataSources/response/LayoutResponse;", "h", "()Lru/aliexpress/mixer/experimental/data/dataSources/response/LayoutResponse;", "getLayout$annotations", "c", "Lkotlinx/serialization/json/JsonObject;", "i", "()Lkotlinx/serialization/json/JsonObject;", "getResolveParameters$annotations", "d", "Ljava/util/List;", "()Ljava/util/List;", "getAbtesting$annotations", "e", "getAerAbTestIds$annotations", "Lru/aliexpress/mixer/experimental/data/models/I18N;", "g", "()Lru/aliexpress/mixer/experimental/data/models/I18N;", "getI18n$annotations", "j", "getTime$annotations", "Companion", "mixer_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes3.dex */
public final /* data */ class MixerResponseBody {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: h */
    public static final InterfaceC20417b[] f62027h = {null, null, null, new C22101f(ABTest.C20925a.f62075a), null, null, null};

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String alias;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final LayoutResponse layout;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final JsonObject resolveParameters;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List abtesting;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String aerAbTestIds;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final I18N i18n;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String time;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lru/aliexpress/mixer/experimental/data/dataSources/MixerResponseBody$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lru/aliexpress/mixer/experimental/data/dataSources/MixerResponseBody;", "serializer", "()Lqa0/b;", "mixer_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C20916a.f62035a;
        }

        public Companion() {
        }
    }

    /* renamed from: ru.aliexpress.mixer.experimental.data.dataSources.MixerResponseBody$a */
    public static final class C20916a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C20916a f62035a;
        private static final /* synthetic */ C22109g2 descriptor;

        static {
            C20916a c20916a = new C20916a();
            f62035a = c20916a;
            C22109g2 c22109g2 = new C22109g2("ru.aliexpress.mixer.experimental.data.dataSources.MixerResponseBody", c20916a, 7);
            c22109g2.m70506o("alias", false);
            c22109g2.m70506o("layout", false);
            c22109g2.m70506o("resolveParams", true);
            c22109g2.m70506o("abtesting", true);
            c22109g2.m70506o("aerAbTestIds", true);
            c22109g2.m70506o("i18n", true);
            c22109g2.m70506o("time", true);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MixerResponseBody deserialize(InterfaceC21831e decoder) {
            int i11;
            String str;
            I18N i18n;
            String str2;
            LayoutResponse layoutResponse;
            JsonObject jsonObject;
            List list;
            String str3;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f descriptor2 = getDescriptor();
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(descriptor2);
            InterfaceC20417b[] interfaceC20417bArr = MixerResponseBody.f62027h;
            int i12 = 6;
            String strMo60357D = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                String strMo60357D2 = interfaceC21829cMo60071b.mo60357D(descriptor2, 0);
                LayoutResponse layoutResponse2 = (LayoutResponse) interfaceC21829cMo60071b.mo60215u(descriptor2, 1, LayoutResponse.C20921a.f62050a, null);
                JsonObject jsonObject2 = (JsonObject) interfaceC21829cMo60071b.mo60363l(descriptor2, 2, C22444a0.f66725a, null);
                List list2 = (List) interfaceC21829cMo60071b.mo60363l(descriptor2, 3, interfaceC20417bArr[3], null);
                C22180v2 c22180v2 = C22180v2.f65818a;
                String str4 = (String) interfaceC21829cMo60071b.mo60363l(descriptor2, 4, c22180v2, null);
                I18N i18n2 = (I18N) interfaceC21829cMo60071b.mo60363l(descriptor2, 5, I18N.C20926a.f62079a, null);
                list = list2;
                str2 = strMo60357D2;
                str = (String) interfaceC21829cMo60071b.mo60363l(descriptor2, 6, c22180v2, null);
                i18n = i18n2;
                str3 = str4;
                jsonObject = jsonObject2;
                layoutResponse = layoutResponse2;
                i11 = 127;
            } else {
                String str5 = null;
                I18N i18n3 = null;
                LayoutResponse layoutResponse3 = null;
                JsonObject jsonObject3 = null;
                List list3 = null;
                String str6 = null;
                int i13 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(descriptor2);
                    switch (iMo60093w) {
                        case -1:
                            z11 = false;
                        case 0:
                            strMo60357D = interfaceC21829cMo60071b.mo60357D(descriptor2, 0);
                            i13 |= 1;
                            i12 = 6;
                        case 1:
                            layoutResponse3 = (LayoutResponse) interfaceC21829cMo60071b.mo60215u(descriptor2, 1, LayoutResponse.C20921a.f62050a, layoutResponse3);
                            i13 |= 2;
                            i12 = 6;
                        case 2:
                            jsonObject3 = (JsonObject) interfaceC21829cMo60071b.mo60363l(descriptor2, 2, C22444a0.f66725a, jsonObject3);
                            i13 |= 4;
                            i12 = 6;
                        case 3:
                            list3 = (List) interfaceC21829cMo60071b.mo60363l(descriptor2, 3, interfaceC20417bArr[3], list3);
                            i13 |= 8;
                        case 4:
                            str6 = (String) interfaceC21829cMo60071b.mo60363l(descriptor2, 4, C22180v2.f65818a, str6);
                            i13 |= 16;
                        case 5:
                            i18n3 = (I18N) interfaceC21829cMo60071b.mo60363l(descriptor2, 5, I18N.C20926a.f62079a, i18n3);
                            i13 |= 32;
                        case 6:
                            str5 = (String) interfaceC21829cMo60071b.mo60363l(descriptor2, i12, C22180v2.f65818a, str5);
                            i13 |= 64;
                        default:
                            throw new UnknownFieldException(iMo60093w);
                    }
                }
                i11 = i13;
                str = str5;
                i18n = i18n3;
                str2 = strMo60357D;
                layoutResponse = layoutResponse3;
                jsonObject = jsonObject3;
                list = list3;
                str3 = str6;
            }
            interfaceC21829cMo60071b.mo60072c(descriptor2);
            return new MixerResponseBody(i11, str2, layoutResponse, jsonObject, list, str3, i18n, str, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void serialize(InterfaceC21832f encoder, MixerResponseBody value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f descriptor2 = getDescriptor();
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(descriptor2);
            MixerResponseBody.m66987k(value, interfaceC21830dMo60114b, descriptor2);
            interfaceC21830dMo60114b.mo60221c(descriptor2);
        }

        @Override // ua0.InterfaceC22137m0
        public InterfaceC20417b[] childSerializers() {
            InterfaceC20417b[] interfaceC20417bArr = MixerResponseBody.f62027h;
            C22180v2 c22180v2 = C22180v2.f65818a;
            return new InterfaceC20417b[]{c22180v2, LayoutResponse.C20921a.f62050a, AbstractC20722a.m66310u(C22444a0.f66725a), AbstractC20722a.m66310u(interfaceC20417bArr[3]), AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(I18N.C20926a.f62079a), AbstractC20722a.m66310u(c22180v2)};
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

    public /* synthetic */ MixerResponseBody(int i11, String str, LayoutResponse layoutResponse, JsonObject jsonObject, List list, String str2, I18N i18n, String str3, AbstractC22159q2 abstractC22159q2) {
        if (3 != (i11 & 3)) {
            AbstractC22084b2.m70440a(i11, 3, C20916a.f62035a.getDescriptor());
        }
        this.alias = str;
        this.layout = layoutResponse;
        if ((i11 & 4) == 0) {
            this.resolveParameters = null;
        } else {
            this.resolveParameters = jsonObject;
        }
        if ((i11 & 8) == 0) {
            this.abtesting = null;
        } else {
            this.abtesting = list;
        }
        if ((i11 & 16) == 0) {
            this.aerAbTestIds = null;
        } else {
            this.aerAbTestIds = str2;
        }
        if ((i11 & 32) == 0) {
            this.i18n = null;
        } else {
            this.i18n = i18n;
        }
        if ((i11 & 64) == 0) {
            this.time = null;
        } else {
            this.time = str3;
        }
    }

    /* renamed from: c */
    public static /* synthetic */ MixerResponseBody m66986c(MixerResponseBody mixerResponseBody, String str, LayoutResponse layoutResponse, JsonObject jsonObject, List list, String str2, I18N i18n, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = mixerResponseBody.alias;
        }
        if ((i11 & 2) != 0) {
            layoutResponse = mixerResponseBody.layout;
        }
        if ((i11 & 4) != 0) {
            jsonObject = mixerResponseBody.resolveParameters;
        }
        if ((i11 & 8) != 0) {
            list = mixerResponseBody.abtesting;
        }
        if ((i11 & 16) != 0) {
            str2 = mixerResponseBody.aerAbTestIds;
        }
        if ((i11 & 32) != 0) {
            i18n = mixerResponseBody.i18n;
        }
        if ((i11 & 64) != 0) {
            str3 = mixerResponseBody.time;
        }
        I18N i18n2 = i18n;
        String str4 = str3;
        String str5 = str2;
        JsonObject jsonObject2 = jsonObject;
        return mixerResponseBody.m66988b(str, layoutResponse, jsonObject2, list, str5, i18n2, str4);
    }

    /* renamed from: k */
    public static final /* synthetic */ void m66987k(MixerResponseBody self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        InterfaceC20417b[] interfaceC20417bArr = f62027h;
        output.mo69759s(serialDesc, 0, self.alias);
        output.mo69755k(serialDesc, 1, LayoutResponse.C20921a.f62050a, self.layout);
        if (output.mo60133u(serialDesc, 2) || self.resolveParameters != null) {
            output.mo60156D(serialDesc, 2, C22444a0.f66725a, self.resolveParameters);
        }
        if (output.mo60133u(serialDesc, 3) || self.abtesting != null) {
            output.mo60156D(serialDesc, 3, interfaceC20417bArr[3], self.abtesting);
        }
        if (output.mo60133u(serialDesc, 4) || self.aerAbTestIds != null) {
            output.mo60156D(serialDesc, 4, C22180v2.f65818a, self.aerAbTestIds);
        }
        if (output.mo60133u(serialDesc, 5) || self.i18n != null) {
            output.mo60156D(serialDesc, 5, I18N.C20926a.f62079a, self.i18n);
        }
        if (!output.mo60133u(serialDesc, 6) && self.time == null) {
            return;
        }
        output.mo60156D(serialDesc, 6, C22180v2.f65818a, self.time);
    }

    /* renamed from: b */
    public final MixerResponseBody m66988b(String alias, LayoutResponse layout, JsonObject resolveParameters, List abtesting, String aerAbTestIds, I18N i18n, String time) {
        Intrinsics.checkNotNullParameter(alias, "alias");
        Intrinsics.checkNotNullParameter(layout, "layout");
        return new MixerResponseBody(alias, layout, resolveParameters, abtesting, aerAbTestIds, i18n, time);
    }

    /* renamed from: d, reason: from getter */
    public final List getAbtesting() {
        return this.abtesting;
    }

    /* renamed from: e, reason: from getter */
    public final String getAerAbTestIds() {
        return this.aerAbTestIds;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MixerResponseBody)) {
            return false;
        }
        MixerResponseBody mixerResponseBody = (MixerResponseBody) other;
        return Intrinsics.areEqual(this.alias, mixerResponseBody.alias) && Intrinsics.areEqual(this.layout, mixerResponseBody.layout) && Intrinsics.areEqual(this.resolveParameters, mixerResponseBody.resolveParameters) && Intrinsics.areEqual(this.abtesting, mixerResponseBody.abtesting) && Intrinsics.areEqual(this.aerAbTestIds, mixerResponseBody.aerAbTestIds) && Intrinsics.areEqual(this.i18n, mixerResponseBody.i18n) && Intrinsics.areEqual(this.time, mixerResponseBody.time);
    }

    /* renamed from: f, reason: from getter */
    public final String getAlias() {
        return this.alias;
    }

    /* renamed from: g, reason: from getter */
    public final I18N getI18n() {
        return this.i18n;
    }

    /* renamed from: h, reason: from getter */
    public final LayoutResponse getLayout() {
        return this.layout;
    }

    public int hashCode() {
        int iHashCode = ((this.alias.hashCode() * 31) + this.layout.hashCode()) * 31;
        JsonObject jsonObject = this.resolveParameters;
        int iHashCode2 = (iHashCode + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
        List list = this.abtesting;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.aerAbTestIds;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        I18N i18n = this.i18n;
        int iHashCode5 = (iHashCode4 + (i18n == null ? 0 : i18n.hashCode())) * 31;
        String str2 = this.time;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final JsonObject getResolveParameters() {
        return this.resolveParameters;
    }

    /* renamed from: j, reason: from getter */
    public final String getTime() {
        return this.time;
    }

    public String toString() {
        return "MixerResponseBody(alias=" + this.alias + ", layout=" + this.layout + ", resolveParameters=" + this.resolveParameters + ", abtesting=" + this.abtesting + ", aerAbTestIds=" + this.aerAbTestIds + ", i18n=" + this.i18n + ", time=" + this.time + ")";
    }

    public MixerResponseBody(String alias, LayoutResponse layout, JsonObject jsonObject, List list, String str, I18N i18n, String str2) {
        Intrinsics.checkNotNullParameter(alias, "alias");
        Intrinsics.checkNotNullParameter(layout, "layout");
        this.alias = alias;
        this.layout = layout;
        this.resolveParameters = jsonObject;
        this.abtesting = list;
        this.aerAbTestIds = str;
        this.i18n = i18n;
        this.time = str2;
    }
}
