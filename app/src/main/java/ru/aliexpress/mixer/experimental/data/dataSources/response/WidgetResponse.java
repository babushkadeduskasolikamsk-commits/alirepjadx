package ru.aliexpress.mixer.experimental.data.dataSources.response;

import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.List;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.json.JsonObject;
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
import ua0.C22101f;
import ua0.C22109g2;
import ua0.C22116i;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;
import va0.C22444a0;

@Metadata(m57990d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b!\b\u0087\b\u0018\u0000 C2\u00020\u0001:\u0004\u001eCDEB_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00000\r¢\u0006\u0004\b\u000f\u0010\u0010B\u0081\u0001\b\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0010\b\u0001\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\r\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u000f\u0010\u0015J(\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019HÁ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJn\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00000\rHÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010(\u0012\u0004\b*\u0010+\u001a\u0004\b)\u0010!R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b,\u0010(\u0012\u0004\b.\u0010+\u001a\u0004\b-\u0010!R \u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b/\u0010(\u0012\u0004\b1\u0010+\u001a\u0004\b0\u0010!R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b2\u0010(\u0012\u0004\b3\u0010+\u001a\u0004\b/\u0010!R\"\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b-\u00104\u0012\u0004\b7\u0010+\u001a\u0004\b5\u00106R\"\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b5\u00108\u0012\u0004\b;\u0010+\u001a\u0004\b9\u0010:R\"\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b<\u0010=\u0012\u0004\b?\u0010+\u001a\u0004\b<\u0010>R&\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00000\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b9\u0010@\u0012\u0004\bB\u0010+\u001a\u0004\b2\u0010A¨\u0006F"}, m57991d2 = {"Lru/aliexpress/mixer/experimental/data/dataSources/response/WidgetResponse;", "", "", CommonUrlParts.UUID, "name", "version", "asyncType", "Lkotlinx/serialization/json/JsonObject;", "props", "Lru/aliexpress/mixer/experimental/data/dataSources/response/WidgetResponse$StaticProps;", "staticProps", "Lru/aliexpress/mixer/experimental/data/dataSources/response/WidgetResponse$State;", "state", "", "children", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lru/aliexpress/mixer/experimental/data/dataSources/response/WidgetResponse$StaticProps;Lru/aliexpress/mixer/experimental/data/dataSources/response/WidgetResponse$State;Ljava/util/List;)V", "", "seen1", "Lua0/q2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lru/aliexpress/mixer/experimental/data/dataSources/response/WidgetResponse$StaticProps;Lru/aliexpress/mixer/experimental/data/dataSources/response/WidgetResponse$State;Ljava/util/List;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "k", "(Lru/aliexpress/mixer/experimental/data/dataSources/response/WidgetResponse;Lta0/d;Lsa0/f;)V", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lru/aliexpress/mixer/experimental/data/dataSources/response/WidgetResponse$StaticProps;Lru/aliexpress/mixer/experimental/data/dataSources/response/WidgetResponse$State;Ljava/util/List;)Lru/aliexpress/mixer/experimental/data/dataSources/response/WidgetResponse;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "i", "getUuid$annotations", "()V", "b", "e", "getName$annotations", "c", "j", "getVersion$annotations", "d", "getAsyncType$annotations", "Lkotlinx/serialization/json/JsonObject;", "f", "()Lkotlinx/serialization/json/JsonObject;", "getProps$annotations", "Lru/aliexpress/mixer/experimental/data/dataSources/response/WidgetResponse$StaticProps;", "h", "()Lru/aliexpress/mixer/experimental/data/dataSources/response/WidgetResponse$StaticProps;", "getStaticProps$annotations", "g", "Lru/aliexpress/mixer/experimental/data/dataSources/response/WidgetResponse$State;", "()Lru/aliexpress/mixer/experimental/data/dataSources/response/WidgetResponse$State;", "getState$annotations", "Ljava/util/List;", "()Ljava/util/List;", "getChildren$annotations", "Companion", "State", "StaticProps", "mixer_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes6.dex */
public final /* data */ class WidgetResponse {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String uuid;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String name;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String version;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String asyncType;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final JsonObject props;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final StaticProps staticProps;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final State state;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List children;

    @Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\f"}, m57991d2 = {"Lru/aliexpress/mixer/experimental/data/dataSources/response/WidgetResponse$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lru/aliexpress/mixer/experimental/data/dataSources/response/WidgetResponse;", "serializer", "()Lqa0/b;", "", "ASYNC_TYPE_DISPLAYED", "Ljava/lang/String;", "ASYNC_TYPE_IMMEDIATELY", "mixer_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C20924a.f62070a;
        }

        public Companion() {
        }
    }

    @Metadata(m57990d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0002\u001d.B?\b\u0011\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ(\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010HÁ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b \u0010!\u001a\u0004\b\u001d\u0010\u001fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\"\u0010#\u0012\u0004\b$\u0010!R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0002X\u0083\u0004¢\u0006\f\n\u0004\b%\u0010#\u0012\u0004\b&\u0010!R\"\u0010(\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010#\u0012\u0004\b'\u0010!\u001a\u0004\b\"\u0010\u0016R \u0010-\u001a\u00020\u001a8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b)\u0010*\u0012\u0004\b,\u0010!\u001a\u0004\b%\u0010+¨\u0006/"}, m57991d2 = {"Lru/aliexpress/mixer/experimental/data/dataSources/response/WidgetResponse$State;", "", "", "seen1", "Lkotlinx/serialization/json/JsonObject;", "data", "", "status", "error", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILkotlinx/serialization/json/JsonObject;Ljava/lang/String;Ljava/lang/String;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "d", "(Lru/aliexpress/mixer/experimental/data/dataSources/response/WidgetResponse$State;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lkotlinx/serialization/json/JsonObject;", "()Lkotlinx/serialization/json/JsonObject;", "getData$annotations", "()V", "b", "Ljava/lang/String;", "getStatus$annotations", "c", "getError$annotations", "getRealError$annotations", "realError", "e", "Z", "()Z", "isHidden$annotations", "isHidden", "Companion", "mixer_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    @Serializable
    public static final /* data */ class State {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final JsonObject data;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String status;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String error;

        /* renamed from: d, reason: from kotlin metadata */
        public final String realError;

        /* renamed from: e, reason: from kotlin metadata */
        public final boolean isHidden;

        @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lru/aliexpress/mixer/experimental/data/dataSources/response/WidgetResponse$State$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lru/aliexpress/mixer/experimental/data/dataSources/response/WidgetResponse$State;", "serializer", "()Lqa0/b;", "mixer_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final InterfaceC20417b serializer() {
                return C20922a.f62064a;
            }

            public Companion() {
            }
        }

        /* renamed from: ru.aliexpress.mixer.experimental.data.dataSources.response.WidgetResponse$State$a */
        public static final class C20922a implements InterfaceC22137m0 {

            /* renamed from: a */
            public static final C20922a f62064a;
            private static final /* synthetic */ C22109g2 descriptor;

            static {
                C20922a c20922a = new C20922a();
                f62064a = c20922a;
                C22109g2 c22109g2 = new C22109g2("ru.aliexpress.mixer.experimental.data.dataSources.response.WidgetResponse.State", c20922a, 3);
                c22109g2.m70506o("data", true);
                c22109g2.m70506o("status", true);
                c22109g2.m70506o("error", true);
                descriptor = c22109g2;
            }

            @Override // qa0.InterfaceC20416a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public State deserialize(InterfaceC21831e decoder) {
                int i11;
                JsonObject jsonObject;
                String str;
                String str2;
                Intrinsics.checkNotNullParameter(decoder, "decoder");
                InterfaceC21492f descriptor2 = getDescriptor();
                InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(descriptor2);
                JsonObject jsonObject2 = null;
                if (interfaceC21829cMo60071b.mo60364n()) {
                    JsonObject jsonObject3 = (JsonObject) interfaceC21829cMo60071b.mo60363l(descriptor2, 0, C22444a0.f66725a, null);
                    C22180v2 c22180v2 = C22180v2.f65818a;
                    String str3 = (String) interfaceC21829cMo60071b.mo60363l(descriptor2, 1, c22180v2, null);
                    jsonObject = jsonObject3;
                    str2 = (String) interfaceC21829cMo60071b.mo60363l(descriptor2, 2, c22180v2, null);
                    str = str3;
                    i11 = 7;
                } else {
                    String str4 = null;
                    String str5 = null;
                    int i12 = 0;
                    boolean z11 = true;
                    while (z11) {
                        int iMo60093w = interfaceC21829cMo60071b.mo60093w(descriptor2);
                        if (iMo60093w == -1) {
                            z11 = false;
                        } else if (iMo60093w == 0) {
                            jsonObject2 = (JsonObject) interfaceC21829cMo60071b.mo60363l(descriptor2, 0, C22444a0.f66725a, jsonObject2);
                            i12 |= 1;
                        } else if (iMo60093w == 1) {
                            str4 = (String) interfaceC21829cMo60071b.mo60363l(descriptor2, 1, C22180v2.f65818a, str4);
                            i12 |= 2;
                        } else {
                            if (iMo60093w != 2) {
                                throw new UnknownFieldException(iMo60093w);
                            }
                            str5 = (String) interfaceC21829cMo60071b.mo60363l(descriptor2, 2, C22180v2.f65818a, str5);
                            i12 |= 4;
                        }
                    }
                    i11 = i12;
                    jsonObject = jsonObject2;
                    str = str4;
                    str2 = str5;
                }
                interfaceC21829cMo60071b.mo60072c(descriptor2);
                return new State(i11, jsonObject, str, str2, null);
            }

            @Override // qa0.InterfaceC20427l
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public void serialize(InterfaceC21832f encoder, State value) {
                Intrinsics.checkNotNullParameter(encoder, "encoder");
                Intrinsics.checkNotNullParameter(value, "value");
                InterfaceC21492f descriptor2 = getDescriptor();
                InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(descriptor2);
                State.m67028d(value, interfaceC21830dMo60114b, descriptor2);
                interfaceC21830dMo60114b.mo60221c(descriptor2);
            }

            @Override // ua0.InterfaceC22137m0
            public InterfaceC20417b[] childSerializers() {
                InterfaceC20417b interfaceC20417bM66310u = AbstractC20722a.m66310u(C22444a0.f66725a);
                C22180v2 c22180v2 = C22180v2.f65818a;
                return new InterfaceC20417b[]{interfaceC20417bM66310u, AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22180v2)};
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

        public /* synthetic */ State(int i11, JsonObject jsonObject, String str, String str2, AbstractC22159q2 abstractC22159q2) {
            if ((i11 & 1) == 0) {
                this.data = null;
            } else {
                this.data = jsonObject;
            }
            if ((i11 & 2) == 0) {
                this.status = null;
            } else {
                this.status = str;
            }
            if ((i11 & 4) == 0) {
                this.error = null;
            } else {
                this.error = str2;
            }
            String str3 = this.error;
            this.realError = str3 == null ? this.data == null ? "state.data is not provided" : null : str3;
            this.isHidden = StringsKt.equals$default(this.status, "HIDDEN", false, 2, null);
        }

        /* renamed from: d */
        public static final /* synthetic */ void m67028d(State self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
            if (output.mo60133u(serialDesc, 0) || self.data != null) {
                output.mo60156D(serialDesc, 0, C22444a0.f66725a, self.data);
            }
            if (output.mo60133u(serialDesc, 1) || self.status != null) {
                output.mo60156D(serialDesc, 1, C22180v2.f65818a, self.status);
            }
            if (!output.mo60133u(serialDesc, 2) && self.error == null) {
                return;
            }
            output.mo60156D(serialDesc, 2, C22180v2.f65818a, self.error);
        }

        /* renamed from: a, reason: from getter */
        public final JsonObject getData() {
            return this.data;
        }

        /* renamed from: b, reason: from getter */
        public final String getRealError() {
            return this.realError;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getIsHidden() {
            return this.isHidden;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof State)) {
                return false;
            }
            State state = (State) other;
            return Intrinsics.areEqual(this.data, state.data) && Intrinsics.areEqual(this.status, state.status) && Intrinsics.areEqual(this.error, state.error);
        }

        public int hashCode() {
            JsonObject jsonObject = this.data;
            int iHashCode = (jsonObject == null ? 0 : jsonObject.hashCode()) * 31;
            String str = this.status;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.error;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "State(data=" + this.data + ", status=" + this.status + ", error=" + this.error + ")";
        }
    }

    @Metadata(m57990d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0019\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002\u001e,BK\b\u0011\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ(\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012HÁ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b!\u0010\"\u001a\u0004\b \u0010\u0018R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b#\u0010\u001f\u0012\u0004\b$\u0010\"\u001a\u0004\b#\u0010\u0018R\"\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010&\u0012\u0004\b(\u0010\"\u001a\u0004\b%\u0010'R\"\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010)\u0012\u0004\b+\u0010\"\u001a\u0004\b\u001e\u0010*¨\u0006-"}, m57991d2 = {"Lru/aliexpress/mixer/experimental/data/dataSources/response/WidgetResponse$StaticProps;", "", "", "seen1", "", "engineName", "moleculeUrl", "Lkotlinx/serialization/json/JsonObject;", "params", "", "includeInMetaTemplate", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Ljava/lang/Boolean;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "d", "(Lru/aliexpress/mixer/experimental/data/dataSources/response/WidgetResponse$StaticProps;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getEngineName", "getEngineName$annotations", "()V", "b", "getMoleculeUrl$annotations", "c", "Lkotlinx/serialization/json/JsonObject;", "()Lkotlinx/serialization/json/JsonObject;", "getParams$annotations", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "getIncludeInMetaTemplate$annotations", "Companion", "mixer_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    @Serializable
    public static final /* data */ class StaticProps {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String engineName;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String moleculeUrl;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final JsonObject params;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Boolean includeInMetaTemplate;

        @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lru/aliexpress/mixer/experimental/data/dataSources/response/WidgetResponse$StaticProps$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lru/aliexpress/mixer/experimental/data/dataSources/response/WidgetResponse$StaticProps;", "serializer", "()Lqa0/b;", "mixer_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final InterfaceC20417b serializer() {
                return C20923a.f62069a;
            }

            public Companion() {
            }
        }

        /* renamed from: ru.aliexpress.mixer.experimental.data.dataSources.response.WidgetResponse$StaticProps$a */
        public static final class C20923a implements InterfaceC22137m0 {

            /* renamed from: a */
            public static final C20923a f62069a;
            private static final /* synthetic */ C22109g2 descriptor;

            static {
                C20923a c20923a = new C20923a();
                f62069a = c20923a;
                C22109g2 c22109g2 = new C22109g2("ru.aliexpress.mixer.experimental.data.dataSources.response.WidgetResponse.StaticProps", c20923a, 4);
                c22109g2.m70506o("engineName", true);
                c22109g2.m70506o("moleculeUrl", true);
                c22109g2.m70506o("params", true);
                c22109g2.m70506o("includeInMetaTemplate", true);
                descriptor = c22109g2;
            }

            @Override // qa0.InterfaceC20416a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public StaticProps deserialize(InterfaceC21831e decoder) {
                int i11;
                String str;
                String str2;
                JsonObject jsonObject;
                Boolean bool;
                Intrinsics.checkNotNullParameter(decoder, "decoder");
                InterfaceC21492f descriptor2 = getDescriptor();
                InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(descriptor2);
                String str3 = null;
                if (interfaceC21829cMo60071b.mo60364n()) {
                    C22180v2 c22180v2 = C22180v2.f65818a;
                    String str4 = (String) interfaceC21829cMo60071b.mo60363l(descriptor2, 0, c22180v2, null);
                    String str5 = (String) interfaceC21829cMo60071b.mo60363l(descriptor2, 1, c22180v2, null);
                    JsonObject jsonObject2 = (JsonObject) interfaceC21829cMo60071b.mo60363l(descriptor2, 2, C22444a0.f66725a, null);
                    str2 = str5;
                    bool = (Boolean) interfaceC21829cMo60071b.mo60363l(descriptor2, 3, C22116i.f65724a, null);
                    jsonObject = jsonObject2;
                    str = str4;
                    i11 = 15;
                } else {
                    String str6 = null;
                    JsonObject jsonObject3 = null;
                    Boolean bool2 = null;
                    int i12 = 0;
                    boolean z11 = true;
                    while (z11) {
                        int iMo60093w = interfaceC21829cMo60071b.mo60093w(descriptor2);
                        if (iMo60093w == -1) {
                            z11 = false;
                        } else if (iMo60093w == 0) {
                            str3 = (String) interfaceC21829cMo60071b.mo60363l(descriptor2, 0, C22180v2.f65818a, str3);
                            i12 |= 1;
                        } else if (iMo60093w == 1) {
                            str6 = (String) interfaceC21829cMo60071b.mo60363l(descriptor2, 1, C22180v2.f65818a, str6);
                            i12 |= 2;
                        } else if (iMo60093w == 2) {
                            jsonObject3 = (JsonObject) interfaceC21829cMo60071b.mo60363l(descriptor2, 2, C22444a0.f66725a, jsonObject3);
                            i12 |= 4;
                        } else {
                            if (iMo60093w != 3) {
                                throw new UnknownFieldException(iMo60093w);
                            }
                            bool2 = (Boolean) interfaceC21829cMo60071b.mo60363l(descriptor2, 3, C22116i.f65724a, bool2);
                            i12 |= 8;
                        }
                    }
                    i11 = i12;
                    str = str3;
                    str2 = str6;
                    jsonObject = jsonObject3;
                    bool = bool2;
                }
                interfaceC21829cMo60071b.mo60072c(descriptor2);
                return new StaticProps(i11, str, str2, jsonObject, bool, null);
            }

            @Override // qa0.InterfaceC20427l
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public void serialize(InterfaceC21832f encoder, StaticProps value) {
                Intrinsics.checkNotNullParameter(encoder, "encoder");
                Intrinsics.checkNotNullParameter(value, "value");
                InterfaceC21492f descriptor2 = getDescriptor();
                InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(descriptor2);
                StaticProps.m67034d(value, interfaceC21830dMo60114b, descriptor2);
                interfaceC21830dMo60114b.mo60221c(descriptor2);
            }

            @Override // ua0.InterfaceC22137m0
            public InterfaceC20417b[] childSerializers() {
                C22180v2 c22180v2 = C22180v2.f65818a;
                return new InterfaceC20417b[]{AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(C22444a0.f66725a), AbstractC20722a.m66310u(C22116i.f65724a)};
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

        public /* synthetic */ StaticProps(int i11, String str, String str2, JsonObject jsonObject, Boolean bool, AbstractC22159q2 abstractC22159q2) {
            if ((i11 & 1) == 0) {
                this.engineName = null;
            } else {
                this.engineName = str;
            }
            if ((i11 & 2) == 0) {
                this.moleculeUrl = null;
            } else {
                this.moleculeUrl = str2;
            }
            if ((i11 & 4) == 0) {
                this.params = null;
            } else {
                this.params = jsonObject;
            }
            if ((i11 & 8) == 0) {
                this.includeInMetaTemplate = null;
            } else {
                this.includeInMetaTemplate = bool;
            }
        }

        /* renamed from: d */
        public static final /* synthetic */ void m67034d(StaticProps self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
            if (output.mo60133u(serialDesc, 0) || self.engineName != null) {
                output.mo60156D(serialDesc, 0, C22180v2.f65818a, self.engineName);
            }
            if (output.mo60133u(serialDesc, 1) || self.moleculeUrl != null) {
                output.mo60156D(serialDesc, 1, C22180v2.f65818a, self.moleculeUrl);
            }
            if (output.mo60133u(serialDesc, 2) || self.params != null) {
                output.mo60156D(serialDesc, 2, C22444a0.f66725a, self.params);
            }
            if (!output.mo60133u(serialDesc, 3) && self.includeInMetaTemplate == null) {
                return;
            }
            output.mo60156D(serialDesc, 3, C22116i.f65724a, self.includeInMetaTemplate);
        }

        /* renamed from: a, reason: from getter */
        public final Boolean getIncludeInMetaTemplate() {
            return this.includeInMetaTemplate;
        }

        /* renamed from: b, reason: from getter */
        public final String getMoleculeUrl() {
            return this.moleculeUrl;
        }

        /* renamed from: c, reason: from getter */
        public final JsonObject getParams() {
            return this.params;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StaticProps)) {
                return false;
            }
            StaticProps staticProps = (StaticProps) other;
            return Intrinsics.areEqual(this.engineName, staticProps.engineName) && Intrinsics.areEqual(this.moleculeUrl, staticProps.moleculeUrl) && Intrinsics.areEqual(this.params, staticProps.params) && Intrinsics.areEqual(this.includeInMetaTemplate, staticProps.includeInMetaTemplate);
        }

        public int hashCode() {
            String str = this.engineName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.moleculeUrl;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            JsonObject jsonObject = this.params;
            int iHashCode3 = (iHashCode2 + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
            Boolean bool = this.includeInMetaTemplate;
            return iHashCode3 + (bool != null ? bool.hashCode() : 0);
        }

        public String toString() {
            return "StaticProps(engineName=" + this.engineName + ", moleculeUrl=" + this.moleculeUrl + ", params=" + this.params + ", includeInMetaTemplate=" + this.includeInMetaTemplate + ")";
        }
    }

    /* renamed from: ru.aliexpress.mixer.experimental.data.dataSources.response.WidgetResponse$a */
    public static final class C20924a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C20924a f62070a;
        private static final /* synthetic */ C22109g2 descriptor;

        static {
            C20924a c20924a = new C20924a();
            f62070a = c20924a;
            C22109g2 c22109g2 = new C22109g2("ru.aliexpress.mixer.experimental.data.dataSources.response.WidgetResponse", c20924a, 8);
            c22109g2.m70506o(CommonUrlParts.UUID, false);
            c22109g2.m70506o("name", false);
            c22109g2.m70506o("version", false);
            c22109g2.m70506o("asyncType", true);
            c22109g2.m70506o("props", true);
            c22109g2.m70506o("staticProps", true);
            c22109g2.m70506o("state", true);
            c22109g2.m70506o("children", true);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WidgetResponse deserialize(InterfaceC21831e decoder) {
            int i11;
            List list;
            State state;
            StaticProps staticProps;
            String str;
            String str2;
            String str3;
            String str4;
            JsonObject jsonObject;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f descriptor2 = getDescriptor();
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(descriptor2);
            int i12 = 7;
            String strMo60357D = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                String strMo60357D2 = interfaceC21829cMo60071b.mo60357D(descriptor2, 0);
                String strMo60357D3 = interfaceC21829cMo60071b.mo60357D(descriptor2, 1);
                String strMo60357D4 = interfaceC21829cMo60071b.mo60357D(descriptor2, 2);
                String str5 = (String) interfaceC21829cMo60071b.mo60363l(descriptor2, 3, C22180v2.f65818a, null);
                JsonObject jsonObject2 = (JsonObject) interfaceC21829cMo60071b.mo60363l(descriptor2, 4, C22444a0.f66725a, null);
                StaticProps staticProps2 = (StaticProps) interfaceC21829cMo60071b.mo60363l(descriptor2, 5, StaticProps.C20923a.f62069a, null);
                State state2 = (State) interfaceC21829cMo60071b.mo60363l(descriptor2, 6, State.C20922a.f62064a, null);
                str = strMo60357D2;
                list = (List) interfaceC21829cMo60071b.mo60215u(descriptor2, 7, new C22101f(f62070a), null);
                state = state2;
                staticProps = staticProps2;
                str4 = str5;
                jsonObject = jsonObject2;
                str3 = strMo60357D4;
                str2 = strMo60357D3;
                i11 = KotlinVersion.MAX_COMPONENT_VALUE;
            } else {
                List list2 = null;
                State state3 = null;
                StaticProps staticProps3 = null;
                String strMo60357D5 = null;
                String strMo60357D6 = null;
                String str6 = null;
                JsonObject jsonObject3 = null;
                int i13 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(descriptor2);
                    switch (iMo60093w) {
                        case -1:
                            z11 = false;
                        case 0:
                            i13 |= 1;
                            strMo60357D = interfaceC21829cMo60071b.mo60357D(descriptor2, 0);
                            i12 = 7;
                        case 1:
                            i13 |= 2;
                            strMo60357D5 = interfaceC21829cMo60071b.mo60357D(descriptor2, 1);
                            i12 = 7;
                        case 2:
                            strMo60357D6 = interfaceC21829cMo60071b.mo60357D(descriptor2, 2);
                            i13 |= 4;
                            i12 = 7;
                        case 3:
                            str6 = (String) interfaceC21829cMo60071b.mo60363l(descriptor2, 3, C22180v2.f65818a, str6);
                            i13 |= 8;
                            i12 = 7;
                        case 4:
                            jsonObject3 = (JsonObject) interfaceC21829cMo60071b.mo60363l(descriptor2, 4, C22444a0.f66725a, jsonObject3);
                            i13 |= 16;
                        case 5:
                            staticProps3 = (StaticProps) interfaceC21829cMo60071b.mo60363l(descriptor2, 5, StaticProps.C20923a.f62069a, staticProps3);
                            i13 |= 32;
                        case 6:
                            state3 = (State) interfaceC21829cMo60071b.mo60363l(descriptor2, 6, State.C20922a.f62064a, state3);
                            i13 |= 64;
                        case 7:
                            list2 = (List) interfaceC21829cMo60071b.mo60215u(descriptor2, i12, new C22101f(f62070a), list2);
                            i13 |= 128;
                        default:
                            throw new UnknownFieldException(iMo60093w);
                    }
                }
                i11 = i13;
                list = list2;
                state = state3;
                staticProps = staticProps3;
                str = strMo60357D;
                str2 = strMo60357D5;
                str3 = strMo60357D6;
                str4 = str6;
                jsonObject = jsonObject3;
            }
            interfaceC21829cMo60071b.mo60072c(descriptor2);
            return new WidgetResponse(i11, str, str2, str3, str4, jsonObject, staticProps, state, list, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void serialize(InterfaceC21832f encoder, WidgetResponse value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f descriptor2 = getDescriptor();
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(descriptor2);
            WidgetResponse.m67018k(value, interfaceC21830dMo60114b, descriptor2);
            interfaceC21830dMo60114b.mo60221c(descriptor2);
        }

        @Override // ua0.InterfaceC22137m0
        public InterfaceC20417b[] childSerializers() {
            C22180v2 c22180v2 = C22180v2.f65818a;
            return new InterfaceC20417b[]{c22180v2, c22180v2, c22180v2, AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(C22444a0.f66725a), AbstractC20722a.m66310u(StaticProps.C20923a.f62069a), AbstractC20722a.m66310u(State.C20922a.f62064a), new C22101f(f62070a)};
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

    public /* synthetic */ WidgetResponse(int i11, String str, String str2, String str3, String str4, JsonObject jsonObject, StaticProps staticProps, State state, List list, AbstractC22159q2 abstractC22159q2) {
        if (7 != (i11 & 7)) {
            AbstractC22084b2.m70440a(i11, 7, C20924a.f62070a.getDescriptor());
        }
        this.uuid = str;
        this.name = str2;
        this.version = str3;
        if ((i11 & 8) == 0) {
            this.asyncType = null;
        } else {
            this.asyncType = str4;
        }
        if ((i11 & 16) == 0) {
            this.props = null;
        } else {
            this.props = jsonObject;
        }
        if ((i11 & 32) == 0) {
            this.staticProps = null;
        } else {
            this.staticProps = staticProps;
        }
        if ((i11 & 64) == 0) {
            this.state = null;
        } else {
            this.state = state;
        }
        if ((i11 & 128) == 0) {
            this.children = CollectionsKt.emptyList();
        } else {
            this.children = list;
        }
    }

    /* renamed from: b */
    public static /* synthetic */ WidgetResponse m67017b(WidgetResponse widgetResponse, String str, String str2, String str3, String str4, JsonObject jsonObject, StaticProps staticProps, State state, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = widgetResponse.uuid;
        }
        if ((i11 & 2) != 0) {
            str2 = widgetResponse.name;
        }
        if ((i11 & 4) != 0) {
            str3 = widgetResponse.version;
        }
        if ((i11 & 8) != 0) {
            str4 = widgetResponse.asyncType;
        }
        if ((i11 & 16) != 0) {
            jsonObject = widgetResponse.props;
        }
        if ((i11 & 32) != 0) {
            staticProps = widgetResponse.staticProps;
        }
        if ((i11 & 64) != 0) {
            state = widgetResponse.state;
        }
        if ((i11 & 128) != 0) {
            list = widgetResponse.children;
        }
        State state2 = state;
        List list2 = list;
        JsonObject jsonObject2 = jsonObject;
        StaticProps staticProps2 = staticProps;
        return widgetResponse.m67019a(str, str2, str3, str4, jsonObject2, staticProps2, state2, list2);
    }

    /* renamed from: k */
    public static final /* synthetic */ void m67018k(WidgetResponse self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        output.mo69759s(serialDesc, 0, self.uuid);
        output.mo69759s(serialDesc, 1, self.name);
        output.mo69759s(serialDesc, 2, self.version);
        if (output.mo60133u(serialDesc, 3) || self.asyncType != null) {
            output.mo60156D(serialDesc, 3, C22180v2.f65818a, self.asyncType);
        }
        if (output.mo60133u(serialDesc, 4) || self.props != null) {
            output.mo60156D(serialDesc, 4, C22444a0.f66725a, self.props);
        }
        if (output.mo60133u(serialDesc, 5) || self.staticProps != null) {
            output.mo60156D(serialDesc, 5, StaticProps.C20923a.f62069a, self.staticProps);
        }
        if (output.mo60133u(serialDesc, 6) || self.state != null) {
            output.mo60156D(serialDesc, 6, State.C20922a.f62064a, self.state);
        }
        if (!output.mo60133u(serialDesc, 7) && Intrinsics.areEqual(self.children, CollectionsKt.emptyList())) {
            return;
        }
        output.mo69755k(serialDesc, 7, new C22101f(C20924a.f62070a), self.children);
    }

    /* renamed from: a */
    public final WidgetResponse m67019a(String uuid, String name, String version, String asyncType, JsonObject props, StaticProps staticProps, State state, List children) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(children, "children");
        return new WidgetResponse(uuid, name, version, asyncType, props, staticProps, state, children);
    }

    /* renamed from: c, reason: from getter */
    public final String getAsyncType() {
        return this.asyncType;
    }

    /* renamed from: d, reason: from getter */
    public final List getChildren() {
        return this.children;
    }

    /* renamed from: e, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WidgetResponse)) {
            return false;
        }
        WidgetResponse widgetResponse = (WidgetResponse) other;
        return Intrinsics.areEqual(this.uuid, widgetResponse.uuid) && Intrinsics.areEqual(this.name, widgetResponse.name) && Intrinsics.areEqual(this.version, widgetResponse.version) && Intrinsics.areEqual(this.asyncType, widgetResponse.asyncType) && Intrinsics.areEqual(this.props, widgetResponse.props) && Intrinsics.areEqual(this.staticProps, widgetResponse.staticProps) && Intrinsics.areEqual(this.state, widgetResponse.state) && Intrinsics.areEqual(this.children, widgetResponse.children);
    }

    /* renamed from: f, reason: from getter */
    public final JsonObject getProps() {
        return this.props;
    }

    /* renamed from: g, reason: from getter */
    public final State getState() {
        return this.state;
    }

    /* renamed from: h, reason: from getter */
    public final StaticProps getStaticProps() {
        return this.staticProps;
    }

    public int hashCode() {
        int iHashCode = ((((this.uuid.hashCode() * 31) + this.name.hashCode()) * 31) + this.version.hashCode()) * 31;
        String str = this.asyncType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        JsonObject jsonObject = this.props;
        int iHashCode3 = (iHashCode2 + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
        StaticProps staticProps = this.staticProps;
        int iHashCode4 = (iHashCode3 + (staticProps == null ? 0 : staticProps.hashCode())) * 31;
        State state = this.state;
        return ((iHashCode4 + (state != null ? state.hashCode() : 0)) * 31) + this.children.hashCode();
    }

    /* renamed from: i, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    /* renamed from: j, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    public String toString() {
        return "WidgetResponse(uuid=" + this.uuid + ", name=" + this.name + ", version=" + this.version + ", asyncType=" + this.asyncType + ", props=" + this.props + ", staticProps=" + this.staticProps + ", state=" + this.state + ", children=" + this.children + ")";
    }

    public WidgetResponse(String uuid, String name, String version, String str, JsonObject jsonObject, StaticProps staticProps, State state, List children) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(children, "children");
        this.uuid = uuid;
        this.name = name;
        this.version = version;
        this.asyncType = str;
        this.props = jsonObject;
        this.staticProps = staticProps;
        this.state = state;
        this.children = children;
    }
}
