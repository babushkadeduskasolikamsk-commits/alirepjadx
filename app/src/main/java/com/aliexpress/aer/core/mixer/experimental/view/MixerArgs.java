package com.aliexpress.aer.core.mixer.experimental.view;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.paging.AbstractC2394o;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.aliexpress.aer.core.utils.C5296h;
import com.aliexpress.common.util.AbstractC7863e;
import com.p125uc.webview.export.extension.UCCore;
import com.taobao.accs.common.Constants;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ki.C17775a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.parcelize.Parcelize;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kw.AbstractC18807q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qa0.InterfaceC20416a;
import qa0.InterfaceC20417b;
import ra0.AbstractC20722a;
import ru.aliexpress.mixer.data.MixerRequestMeta;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;
import ua0.AbstractC22084b2;
import ua0.AbstractC22117i0;
import ua0.AbstractC22159q2;
import ua0.C22101f;
import ua0.C22109g2;
import ua0.C22180v2;
import ua0.C22183w1;
import ua0.InterfaceC22137m0;
import va0.AbstractC22443a;
import va0.AbstractC22454i;
import va0.AbstractC22465t;
import va0.C22444a0;
import va0.C22449d;

@Parcelize
@Keep
@Metadata(m57990d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u0000 U2\u00020\u0001:\u0003UVWB\u0087\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00070\u0006\u0012\u0018\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00070\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000f\u0010\u0010B³\u0001\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u001a\u0010\b\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0007\u0018\u00010\u0006\u0012\u001a\u0010\t\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u000f\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÂ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÂ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ'\u0010$\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0001¢\u0006\u0004\b\"\u0010#J\u001f\u0010(\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00022\b\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u0002¢\u0006\u0004\b*\u0010\u001aJ\u001d\u0010.\u001a\u00020!2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u0011¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\u0011¢\u0006\u0004\b0\u00101J\u0012\u00102\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b2\u0010\u001aJ\u0012\u00103\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b3\u0010\u001aJ\u0012\u00104\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b4\u0010\u001aJ\"\u00105\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b5\u00106J\"\u00107\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b7\u00106J\u0016\u00108\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006HÆ\u0003¢\u0006\u0004\b8\u00106J\u0012\u00109\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b9\u0010:J \u0001\u0010;\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00070\u00062\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00070\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b;\u0010<J\u0010\u0010=\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b=\u0010\u001aJ\u0010\u0010>\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b>\u00101J\u001a\u0010A\u001a\u00020@2\b\u0010?\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\bA\u0010BR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010C\u001a\u0004\bD\u0010\u001aR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010C\u001a\u0004\bE\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010C\u001a\u0004\bF\u0010\u001aR)\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010G\u001a\u0004\bH\u00106R)\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010G\u001a\u0004\bI\u00106R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010G\u001a\u0004\bJ\u00106R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010CR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010K\u001a\u0004\bL\u0010:R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010CR\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b\u0014\u0010M\u0012\u0004\bN\u0010OR\u001f\u0010\u0015\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\u0012\n\u0004\b\u0015\u0010M\u0012\u0004\bR\u0010O\u001a\u0004\bP\u0010QR\u0013\u0010T\u001a\u0004\u0018\u00010\u00138F¢\u0006\u0006\u001a\u0004\bS\u0010Q¨\u0006X"}, m57991d2 = {"Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs;", "Landroid/os/Parcelable;", "", "originalUrl", MixerArgs.BASE_URL, MixerArgs.PATH, "", "Lkotlin/Pair;", MixerArgs.QUERY, MixerArgs.HEADERS, MixerArgs.INTERCEPTORS, MixerArgs.PARAMS, "Lru/aliexpress/mixer/data/MixerRequestMeta$Method;", "method", "body", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lru/aliexpress/mixer/data/MixerRequestMeta$Method;Ljava/lang/String;)V", "", "seen0", "Lkotlinx/serialization/json/JsonObject;", "_paramsJsonElement", "bodyJsonElement", "Lua0/q2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lru/aliexpress/mixer/data/MixerRequestMeta$Method;Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Lkotlinx/serialization/json/JsonObject;Lua0/q2;)V", "component7", "()Ljava/lang/String;", "component9", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "write$Self$core_mixer_release", "(Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs;Lta0/d;Lsa0/f;)V", "write$Self", ExperimentGroupDO.COLUMN_KEY, "", "value", "putToParams", "(Ljava/lang/String;Ljava/lang/Object;)V", "toJsonString", "Landroid/os/Parcel;", "dest", Constants.KEY_FLAGS, "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "component2", "component3", "component4", "()Ljava/util/List;", "component5", "component6", "component8", "()Lru/aliexpress/mixer/data/MixerRequestMeta$Method;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lru/aliexpress/mixer/data/MixerRequestMeta$Method;Ljava/lang/String;)Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getOriginalUrl", "getBaseUrl", "getPath", "Ljava/util/List;", "getQuery", "getHeaders", "getInterceptors", "Lru/aliexpress/mixer/data/MixerRequestMeta$Method;", "getMethod", "Lkotlinx/serialization/json/JsonObject;", "get_paramsJsonElement$annotations", "()V", "getBodyJsonElement", "()Lkotlinx/serialization/json/JsonObject;", "getBodyJsonElement$annotations", "getParamsJsonElement", "paramsJsonElement", "Companion", "Builder", "a", "core-mixer_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@Serializable
@SourceDebugExtension({"SMAP\nMixerArgs.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MixerArgs.kt\ncom/aliexpress/aer/core/mixer/experimental/view/MixerArgs\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SerialFormat.kt\nkotlinx/serialization/SerialFormatKt\n*L\n1#1,257:1\n1#2:258\n113#3:259\n*S KotlinDebug\n*F\n+ 1 MixerArgs.kt\ncom/aliexpress/aer/core/mixer/experimental/view/MixerArgs\n*L\n58#1:259\n*E\n"})
/* loaded from: classes.dex */
public final /* data */ class MixerArgs implements Parcelable {

    @JvmField
    @NotNull
    private static final Lazy<InterfaceC20417b>[] $childSerializers;

    @NotNull
    private static final String BASE_URL = "baseUrl";

    @NotNull
    private static final String BODY = "body";

    @NotNull
    private static final String HEADERS = "headers";

    @NotNull
    private static final String INTERCEPTORS = "interceptors";

    @NotNull
    private static final String METHOD = "method";

    @NotNull
    private static final String MIXER_CONTAINER_URL = "aliexpress://mixer/open/";

    @NotNull
    private static final String PARAMS = "params";

    @NotNull
    private static final String PATH = "path";

    @NotNull
    private static final String QUERY = "query";

    @NotNull
    private static final AbstractC22443a json;

    @Nullable
    private JsonObject _paramsJsonElement;

    @Nullable
    private final String baseUrl;

    @Nullable
    private final String body;

    @Nullable
    private final JsonObject bodyJsonElement;

    @NotNull
    private final List<Pair<String, String>> headers;

    @NotNull
    private final List<String> interceptors;

    @Nullable
    private final MixerRequestMeta.Method method;

    @Nullable
    private final String originalUrl;

    @Nullable
    private final String params;

    @Nullable
    private final String path;

    @NotNull
    private final List<Pair<String, String>> query;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<MixerArgs> CREATOR = new C4991b();

    public static final class Builder {

        /* renamed from: a */
        public final String f17653a;

        /* renamed from: b */
        public boolean f17654b;

        /* renamed from: c */
        public String f17655c;

        /* renamed from: d */
        public C4989a f17656d;

        /* renamed from: e */
        public List f17657e;

        /* renamed from: f */
        public Map f17658f;

        /* renamed from: g */
        public Map f17659g;

        /* renamed from: h */
        public Map f17660h;

        /* renamed from: i */
        public MixerRequestMeta.Method f17661i;

        /* renamed from: j */
        public String f17662j;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m57991d2 = {"Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs$Builder$MixerInterceptor;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "MTOP", "MIXER", "core-mixer_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final class MixerInterceptor {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ MixerInterceptor[] $VALUES;

            @NotNull
            private final String value;
            public static final MixerInterceptor MTOP = new MixerInterceptor("MTOP", 0, "mtop");
            public static final MixerInterceptor MIXER = new MixerInterceptor("MIXER", 1, "mixer");

            private static final /* synthetic */ MixerInterceptor[] $values() {
                return new MixerInterceptor[]{MTOP, MIXER};
            }

            static {
                MixerInterceptor[] mixerInterceptorArr$values = $values();
                $VALUES = mixerInterceptorArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(mixerInterceptorArr$values);
            }

            private MixerInterceptor(String str, int i11, String str2) {
                this.value = str2;
            }

            @NotNull
            public static EnumEntries<MixerInterceptor> getEntries() {
                return $ENTRIES;
            }

            public static MixerInterceptor valueOf(String str) {
                return (MixerInterceptor) Enum.valueOf(MixerInterceptor.class, str);
            }

            public static MixerInterceptor[] values() {
                return (MixerInterceptor[]) $VALUES.clone();
            }

            @NotNull
            public final String getValue() {
                return this.value;
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        @Metadata(m57990d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m57991d2 = {"Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs$Builder$ScreenType;", "", "pathUrl", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getPathUrl", "()Ljava/lang/String;", "BOTTOM_SHEET", "FULLSCREEN", "SCREEN_ADD", "core-mixer_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        /* loaded from: classes4.dex */
        public static final class ScreenType {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ ScreenType[] $VALUES;
            public static final ScreenType BOTTOM_SHEET = new ScreenType("BOTTOM_SHEET", 0, "flow/bottom-sheet");
            public static final ScreenType FULLSCREEN = new ScreenType("FULLSCREEN", 1, "flow/fullscreen");
            public static final ScreenType SCREEN_ADD = new ScreenType("SCREEN_ADD", 2, "screen/add");

            @NotNull
            private final String pathUrl;

            private static final /* synthetic */ ScreenType[] $values() {
                return new ScreenType[]{BOTTOM_SHEET, FULLSCREEN, SCREEN_ADD};
            }

            static {
                ScreenType[] screenTypeArr$values = $values();
                $VALUES = screenTypeArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(screenTypeArr$values);
            }

            private ScreenType(String str, int i11, String str2) {
                this.pathUrl = str2;
            }

            @NotNull
            public static EnumEntries<ScreenType> getEntries() {
                return $ENTRIES;
            }

            public static ScreenType valueOf(String str) {
                return (ScreenType) Enum.valueOf(ScreenType.class, str);
            }

            public static ScreenType[] values() {
                return (ScreenType[]) $VALUES.clone();
            }

            @NotNull
            public final String getPathUrl() {
                return this.pathUrl;
            }
        }

        /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.MixerArgs$Builder$a */
        public static final class C4989a {

            /* renamed from: a */
            public final String f17663a;

            /* renamed from: b */
            public final boolean f17664b;

            public C4989a(String pageName, boolean z11) {
                Intrinsics.checkNotNullParameter(pageName, "pageName");
                this.f17663a = pageName;
                this.f17664b = z11;
            }

            /* renamed from: a */
            public final boolean m20735a() {
                return this.f17664b;
            }

            /* renamed from: b */
            public final String m20736b() {
                return this.f17663a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C4989a)) {
                    return false;
                }
                C4989a c4989a = (C4989a) obj;
                return Intrinsics.areEqual(this.f17663a, c4989a.f17663a) && this.f17664b == c4989a.f17664b;
            }

            public int hashCode() {
                return (this.f17663a.hashCode() * 31) + AbstractC2394o.m11299a(this.f17664b);
            }

            public String toString() {
                return "Analytics(pageName=" + this.f17663a + ", needTrack=" + this.f17664b + ")";
            }
        }

        public Builder(String templatePath) {
            Intrinsics.checkNotNullParameter(templatePath, "templatePath");
            this.f17653a = templatePath;
            this.f17657e = CollectionsKt.listOf((Object[]) new MixerInterceptor[]{MixerInterceptor.MTOP, MixerInterceptor.MIXER});
            this.f17658f = MapsKt.emptyMap();
            this.f17659g = MapsKt.emptyMap();
            this.f17660h = MapsKt.emptyMap();
            this.f17661i = MixerRequestMeta.Method.GET;
        }

        /* renamed from: g */
        public static final CharSequence m20721g(MixerInterceptor it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return "\"" + it.getValue() + "\"";
        }

        /* renamed from: b */
        public final MixerArgs m20722b() {
            HashMap mapM29441c = AbstractC7863e.m29441c(m20724d(null));
            Intrinsics.checkNotNullExpressionValue(mapM29441c, "getParams(...)");
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(mapM29441c.size()));
            for (Map.Entry entry : mapM29441c.entrySet()) {
                Object key = entry.getKey();
                Companion companion = MixerArgs.INSTANCE;
                Object value = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                linkedHashMap.put(key, companion.m20738b((String) value));
            }
            return MixerArgs.INSTANCE.m20740d(this.f17662j, linkedHashMap);
        }

        /* renamed from: c */
        public final String m20723c(ScreenType screenType) {
            Intrinsics.checkNotNullParameter(screenType, "screenType");
            return m20724d(screenType);
        }

        /* renamed from: d */
        public final String m20724d(ScreenType screenType) {
            String str;
            String pathUrl;
            Map mapM20725e = m20725e();
            if (screenType == null || (pathUrl = screenType.getPathUrl()) == null) {
                str = null;
            } else {
                str = MixerArgs.MIXER_CONTAINER_URL + pathUrl;
            }
            return m20726f(str, this.f17653a, this.f17657e, this.f17658f, MapsKt.plus(mapM20725e, this.f17659g), this.f17655c, this.f17660h, this.f17661i);
        }

        /* renamed from: e */
        public final Map m20725e() {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("reloadOnAppear", Boolean.valueOf(this.f17654b));
            C4989a c4989a = this.f17656d;
            if (c4989a != null) {
                linkedHashMap.put("analyticsPageName", c4989a.m20736b());
                linkedHashMap.put("analyticsNeedTrackPage", Boolean.valueOf(c4989a.m20735a()));
            }
            return linkedHashMap;
        }

        /* renamed from: f */
        public final String m20726f(String str, String str2, List list, Map map, Map map2, String str3, Map map3, MixerRequestMeta.Method method) {
            String strJoinToString$default = CollectionsKt.joinToString$default(list, ",", null, null, 0, null, new Function1() { // from class: com.aliexpress.aer.core.mixer.experimental.view.l0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MixerArgs.Builder.m20721g((MixerArgs.Builder.MixerInterceptor) obj);
                }
            }, 30, null);
            String strM57927a = C17775a.f52774a.m57927a();
            if (strM57927a == null) {
                throw new IllegalArgumentException("Host must not be null");
            }
            if (str == null) {
                str = strM57927a;
            }
            C5296h c5296hM21563b = C5296h.m21563b(C5296h.m21563b(C5296h.m21563b(new C5296h(str), MixerArgs.PATH, str2, false, 4, null), MixerArgs.INTERCEPTORS, "[" + strJoinToString$default + "]", false, 4, null), "method", method.name(), false, 4, null);
            if (str3 != null && str3.length() != 0) {
                C5296h.m21563b(c5296hM21563b, MixerArgs.QUERY, str3, false, 4, null);
            }
            if (!map2.isEmpty()) {
                String strM60513h = AbstractC18807q.m60513h(AbstractC18807q.m60506a(map2));
                C5296h.m21563b(c5296hM21563b, MixerArgs.PARAMS, strM60513h == null ? "" : strM60513h, false, 4, null);
            }
            if (!map.isEmpty()) {
                String strM60513h2 = AbstractC18807q.m60513h(AbstractC18807q.m60506a(map));
                if (strM60513h2 == null) {
                    strM60513h2 = "";
                }
                C5296h.m21563b(c5296hM21563b, MixerArgs.HEADERS, strM60513h2, false, 4, null);
            }
            if (!map3.isEmpty()) {
                String strM60513h3 = AbstractC18807q.m60513h(AbstractC18807q.m60506a(map3));
                C5296h.m21563b(c5296hM21563b, "body", strM60513h3 != null ? strM60513h3 : "", false, 4, null);
            }
            return c5296hM21563b.m21565c();
        }

        /* renamed from: h */
        public final void m20727h(C4989a c4989a) {
            this.f17656d = c4989a;
        }

        /* renamed from: i */
        public final void m20728i(Map map) {
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            this.f17660h = map;
        }

        /* renamed from: j */
        public final void m20729j(Map map) {
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            this.f17658f = map;
        }

        /* renamed from: k */
        public final void m20730k(List list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.f17657e = list;
        }

        /* renamed from: l */
        public final void m20731l(MixerRequestMeta.Method method) {
            Intrinsics.checkNotNullParameter(method, "<set-?>");
            this.f17661i = method;
        }

        /* renamed from: m */
        public final void m20732m(String str) {
            this.f17662j = str;
        }

        /* renamed from: n */
        public final void m20733n(Map map) {
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            this.f17659g = map;
        }

        /* renamed from: o */
        public final void m20734o(String str) {
            this.f17655c = str;
        }
    }

    @Metadata(m57990d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J-\u0010\u000b\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0014\u001a\n \u0013*\u0004\u0018\u00010\u00070\u0007*\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001aR\u0014\u0010 \u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010\u001aR\u0014\u0010!\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b!\u0010\u001aR\u0014\u0010\"\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010\u001a¨\u0006#"}, m57991d2 = {"Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs$Companion;", "", "<init>", "()V", "Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs;", "c", "()Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs;", "", com.adjust.sdk.Constants.DEEPLINK, "", "decodedMap", "d", "(Ljava/lang/String;Ljava/util/Map;)Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs;", "jsonString", "e", "(Ljava/lang/String;)Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs;", "Lqa0/b;", "serializer", "()Lqa0/b;", "kotlin.jvm.PlatformType", "b", "(Ljava/lang/String;)Ljava/lang/String;", "Lva0/a;", "json", "Lva0/a;", "MIXER_CONTAINER_URL", "Ljava/lang/String;", "PATH", "BASE_URL", "QUERY", "HEADERS", "INTERCEPTORS", "PARAMS", "BODY", "METHOD", "core-mixer_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    @SourceDebugExtension({"SMAP\nMixerArgs.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MixerArgs.kt\ncom/aliexpress/aer/core/mixer/experimental/view/MixerArgs$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,257:1\n1#2:258\n126#3:259\n153#3,3:260\n126#3:263\n153#3,3:264\n1563#4:267\n1634#4,3:268\n*S KotlinDebug\n*F\n+ 1 MixerArgs.kt\ncom/aliexpress/aer/core/mixer/experimental/view/MixerArgs$Companion\n*L\n124#1:259\n124#1:260,3\n125#1:263\n125#1:264,3\n126#1:267\n126#1:268,3\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public final String m20738b(String str) {
            return URLDecoder.decode(str, com.adjust.sdk.Constants.ENCODING);
        }

        /* renamed from: c */
        public final MixerArgs m20739c() {
            return new MixerArgs(null, null, "notFound", CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), null, null, null);
        }

        /* JADX WARN: Removed duplicated region for block: B:114:0x0144  */
        /* JADX WARN: Removed duplicated region for block: B:12:0x0020  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x003b  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x008f  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x00b9  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x00e3  */
        /* JADX WARN: Removed duplicated region for block: B:93:0x010d  */
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final com.aliexpress.aer.core.mixer.experimental.view.MixerArgs m20740d(java.lang.String r14, java.util.Map r15) {
            /*
                Method dump skipped, instructions count: 526
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.mixer.experimental.view.MixerArgs.Companion.m20740d(java.lang.String, java.util.Map):com.aliexpress.aer.core.mixer.experimental.view.MixerArgs");
        }

        /* renamed from: e */
        public final MixerArgs m20741e(String jsonString) {
            Object objM74317constructorimpl;
            Intrinsics.checkNotNullParameter(jsonString, "jsonString");
            try {
                Result.Companion companion = Result.INSTANCE;
                objM74317constructorimpl = Result.m74317constructorimpl((MixerArgs) MixerArgs.json.mo65389c(serializer(), jsonString));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
                objM74317constructorimpl = null;
            }
            return (MixerArgs) objM74317constructorimpl;
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C4990a.f17665a;
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.MixerArgs$a */
    public /* synthetic */ class C4990a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C4990a f17665a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C4990a c4990a = new C4990a();
            f17665a = c4990a;
            C22109g2 c22109g2 = new C22109g2("com.aliexpress.aer.core.mixer.experimental.view.MixerArgs", c4990a, 11);
            c22109g2.m70506o("originalUrl", false);
            c22109g2.m70506o(MixerArgs.BASE_URL, false);
            c22109g2.m70506o(MixerArgs.PATH, false);
            c22109g2.m70506o(MixerArgs.QUERY, false);
            c22109g2.m70506o(MixerArgs.HEADERS, false);
            c22109g2.m70506o(MixerArgs.INTERCEPTORS, false);
            c22109g2.m70506o(MixerArgs.PARAMS, false);
            c22109g2.m70506o("method", true);
            c22109g2.m70506o("body", false);
            c22109g2.m70506o("_paramsJsonElement", true);
            c22109g2.m70506o("bodyJsonElement", true);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final MixerArgs deserialize(InterfaceC21831e decoder) {
            JsonObject jsonObject;
            int i11;
            String str;
            String str2;
            List list;
            JsonObject jsonObject2;
            MixerRequestMeta.Method method;
            List list2;
            String str3;
            List list3;
            String str4;
            String str5;
            Lazy[] lazyArr;
            Lazy[] lazyArr2;
            Lazy[] lazyArr3;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            Lazy[] lazyArr4 = MixerArgs.$childSerializers;
            String str6 = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                C22180v2 c22180v2 = C22180v2.f65818a;
                String str7 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 0, c22180v2, null);
                String str8 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, c22180v2, null);
                String str9 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, c22180v2, null);
                List list4 = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 3, (InterfaceC20416a) lazyArr4[3].getValue(), null);
                List list5 = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 4, (InterfaceC20416a) lazyArr4[4].getValue(), null);
                List list6 = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 5, (InterfaceC20416a) lazyArr4[5].getValue(), null);
                String str10 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 6, c22180v2, null);
                MixerRequestMeta.Method method2 = (MixerRequestMeta.Method) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 7, (InterfaceC20416a) lazyArr4[7].getValue(), null);
                String str11 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 8, c22180v2, null);
                C22444a0 c22444a0 = C22444a0.f66725a;
                JsonObject jsonObject3 = (JsonObject) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 9, c22444a0, null);
                jsonObject = (JsonObject) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 10, c22444a0, null);
                method = method2;
                str2 = str11;
                list3 = list4;
                jsonObject2 = jsonObject3;
                str3 = str10;
                str4 = str9;
                list2 = list6;
                list = list5;
                str = str8;
                str5 = str7;
                i11 = UCCore.SPEEDUP_DEXOPT_POLICY_ALL;
            } else {
                String str12 = null;
                String str13 = null;
                jsonObject = null;
                List list7 = null;
                JsonObject jsonObject4 = null;
                MixerRequestMeta.Method method3 = null;
                List list8 = null;
                String str14 = null;
                List list9 = null;
                String str15 = null;
                int i12 = 0;
                char c11 = 3;
                char c12 = 4;
                char c13 = 5;
                char c14 = 7;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    switch (iMo60093w) {
                        case -1:
                            lazyArr4 = lazyArr4;
                            c11 = 3;
                            c12 = 4;
                            c13 = 5;
                            c14 = 7;
                            z11 = false;
                        case 0:
                            lazyArr2 = lazyArr4;
                            str6 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 0, C22180v2.f65818a, str6);
                            i12 |= 1;
                            lazyArr4 = lazyArr2;
                            c11 = 3;
                            c12 = 4;
                            c13 = 5;
                            c14 = 7;
                        case 1:
                            lazyArr2 = lazyArr4;
                            str12 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 1, C22180v2.f65818a, str12);
                            i12 |= 2;
                            lazyArr4 = lazyArr2;
                            c11 = 3;
                            c12 = 4;
                            c13 = 5;
                            c14 = 7;
                        case 2:
                            lazyArr2 = lazyArr4;
                            str15 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 2, C22180v2.f65818a, str15);
                            i12 |= 4;
                            lazyArr4 = lazyArr2;
                            c11 = 3;
                            c12 = 4;
                            c13 = 5;
                            c14 = 7;
                        case 3:
                            lazyArr2 = lazyArr4;
                            list9 = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 3, (InterfaceC20416a) lazyArr2[c11].getValue(), list9);
                            i12 |= 8;
                            lazyArr4 = lazyArr2;
                            c11 = 3;
                            c12 = 4;
                            c13 = 5;
                            c14 = 7;
                        case 4:
                            Lazy[] lazyArr5 = lazyArr4;
                            list7 = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 4, (InterfaceC20416a) lazyArr5[c12].getValue(), list7);
                            i12 |= 16;
                            lazyArr4 = lazyArr5;
                            c12 = 4;
                            c13 = 5;
                            c14 = 7;
                        case 5:
                            Lazy[] lazyArr6 = lazyArr4;
                            list8 = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 5, (InterfaceC20416a) lazyArr6[c13].getValue(), list8);
                            i12 |= 32;
                            lazyArr4 = lazyArr6;
                            c13 = 5;
                            c14 = 7;
                        case 6:
                            lazyArr3 = lazyArr4;
                            str14 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 6, C22180v2.f65818a, str14);
                            i12 |= 64;
                            lazyArr4 = lazyArr3;
                            c14 = 7;
                        case 7:
                            lazyArr3 = lazyArr4;
                            method3 = (MixerRequestMeta.Method) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 7, (InterfaceC20416a) lazyArr3[c14].getValue(), method3);
                            i12 |= 128;
                            lazyArr4 = lazyArr3;
                            c14 = 7;
                        case 8:
                            lazyArr = lazyArr4;
                            str13 = (String) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 8, C22180v2.f65818a, str13);
                            i12 |= 256;
                            lazyArr4 = lazyArr;
                        case 9:
                            lazyArr = lazyArr4;
                            jsonObject4 = (JsonObject) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 9, C22444a0.f66725a, jsonObject4);
                            i12 |= 512;
                            lazyArr4 = lazyArr;
                        case 10:
                            lazyArr = lazyArr4;
                            jsonObject = (JsonObject) interfaceC21829cMo60071b.mo60363l(interfaceC21492f, 10, C22444a0.f66725a, jsonObject);
                            i12 |= 1024;
                            lazyArr4 = lazyArr;
                        default:
                            throw new UnknownFieldException(iMo60093w);
                    }
                }
                i11 = i12;
                str = str12;
                str2 = str13;
                list = list7;
                jsonObject2 = jsonObject4;
                method = method3;
                list2 = list8;
                str3 = str14;
                list3 = list9;
                str4 = str15;
                str5 = str6;
            }
            JsonObject jsonObject5 = jsonObject;
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new MixerArgs(i11, str5, str, str4, list3, list, list2, str3, method, str2, jsonObject2, jsonObject5, null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, MixerArgs value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            MixerArgs.write$Self$core_mixer_release(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            Lazy[] lazyArr = MixerArgs.$childSerializers;
            C22180v2 c22180v2 = C22180v2.f65818a;
            C22444a0 c22444a0 = C22444a0.f66725a;
            return new InterfaceC20417b[]{AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22180v2), lazyArr[3].getValue(), lazyArr[4].getValue(), lazyArr[5].getValue(), AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u((InterfaceC20417b) lazyArr[7].getValue()), AbstractC20722a.m66310u(c22180v2), AbstractC20722a.m66310u(c22444a0), AbstractC20722a.m66310u(c22444a0)};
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

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.MixerArgs$b */
    public static final class C4991b implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final MixerArgs createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            int i11 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i11);
            for (int i12 = 0; i12 != i11; i12++) {
                arrayList.add(parcel.readSerializable());
            }
            int i13 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i13);
            for (int i14 = 0; i14 != i13; i14++) {
                arrayList2.add(parcel.readSerializable());
            }
            return new MixerArgs(string, string2, string3, arrayList, arrayList2, parcel.createStringArrayList(), parcel.readString(), parcel.readInt() == 0 ? null : MixerRequestMeta.Method.valueOf(parcel.readString()), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final MixerArgs[] newArray(int i11) {
            return new MixerArgs[i11];
        }
    }

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        $childSerializers = new Lazy[]{null, null, null, LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: com.aliexpress.aer.core.mixer.experimental.view.g0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MixerArgs._childSerializers$_anonymous_();
            }
        }), LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: com.aliexpress.aer.core.mixer.experimental.view.h0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MixerArgs._childSerializers$_anonymous_$14();
            }
        }), LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: com.aliexpress.aer.core.mixer.experimental.view.i0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MixerArgs._childSerializers$_anonymous_$15();
            }
        }), null, LazyKt.lazy(lazyThreadSafetyMode, new Function0() { // from class: com.aliexpress.aer.core.mixer.experimental.view.j0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MixerArgs._childSerializers$_anonymous_$16();
            }
        }), null, null, null};
        json = AbstractC22465t.m71739b(null, new Function1() { // from class: com.aliexpress.aer.core.mixer.experimental.view.k0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MixerArgs.json$lambda$17((C22449d) obj);
            }
        }, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ MixerArgs(int i11, String str, String str2, String str3, List list, List list2, List list3, String str4, MixerRequestMeta.Method method, String str5, JsonObject jsonObject, JsonObject jsonObject2, AbstractC22159q2 abstractC22159q2) {
        JsonObject jsonObjectM74317constructorimpl;
        Object objM74317constructorimpl;
        JsonObject jsonObject3;
        if (383 != (i11 & 383)) {
            AbstractC22084b2.m70440a(i11, 383, C4990a.f17665a.getDescriptor());
        }
        this.originalUrl = str;
        this.baseUrl = str2;
        this.path = str3;
        this.query = list;
        this.headers = list2;
        this.interceptors = list3;
        this.params = str4;
        if ((i11 & 128) == 0) {
            this.method = null;
        } else {
            this.method = method;
        }
        this.body = str5;
        if ((i11 & 512) == 0) {
            if (str4 != null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM74317constructorimpl = Result.m74317constructorimpl(AbstractC22454i.m71709l(json.m71661h(str4)));
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
                }
                jsonObject3 = (JsonObject) (Result.m74323isFailureimpl(objM74317constructorimpl) ? null : objM74317constructorimpl);
            } else {
                jsonObject3 = null;
            }
            this._paramsJsonElement = jsonObject3;
        } else {
            this._paramsJsonElement = jsonObject;
        }
        if ((i11 & 1024) != 0) {
            this.bodyJsonElement = jsonObject2;
            return;
        }
        String str6 = this.body;
        if (str6 != null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                jsonObjectM74317constructorimpl = Result.m74317constructorimpl(AbstractC22454i.m71709l(json.m71661h(str6)));
            } catch (Throwable th3) {
                Result.Companion companion4 = Result.INSTANCE;
                jsonObjectM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th3));
            }
            jsonObject = Result.m74323isFailureimpl(jsonObjectM74317constructorimpl) ? null : jsonObjectM74317constructorimpl;
        }
        this.bodyJsonElement = jsonObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ InterfaceC20417b _childSerializers$_anonymous_() {
        C22180v2 c22180v2 = C22180v2.f65818a;
        return new C22101f(new C22183w1(c22180v2, c22180v2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ InterfaceC20417b _childSerializers$_anonymous_$14() {
        C22180v2 c22180v2 = C22180v2.f65818a;
        return new C22101f(new C22183w1(c22180v2, c22180v2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ InterfaceC20417b _childSerializers$_anonymous_$15() {
        return new C22101f(C22180v2.f65818a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ InterfaceC20417b _childSerializers$_anonymous_$16() {
        return AbstractC22117i0.m70533b("ru.aliexpress.mixer.data.MixerRequestMeta.Method", MixerRequestMeta.Method.values());
    }

    /* renamed from: component7, reason: from getter */
    private final String getParams() {
        return this.params;
    }

    /* renamed from: component9, reason: from getter */
    private final String getBody() {
        return this.body;
    }

    public static /* synthetic */ MixerArgs copy$default(MixerArgs mixerArgs, String str, String str2, String str3, List list, List list2, List list3, String str4, MixerRequestMeta.Method method, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = mixerArgs.originalUrl;
        }
        if ((i11 & 2) != 0) {
            str2 = mixerArgs.baseUrl;
        }
        if ((i11 & 4) != 0) {
            str3 = mixerArgs.path;
        }
        if ((i11 & 8) != 0) {
            list = mixerArgs.query;
        }
        if ((i11 & 16) != 0) {
            list2 = mixerArgs.headers;
        }
        if ((i11 & 32) != 0) {
            list3 = mixerArgs.interceptors;
        }
        if ((i11 & 64) != 0) {
            str4 = mixerArgs.params;
        }
        if ((i11 & 128) != 0) {
            method = mixerArgs.method;
        }
        if ((i11 & 256) != 0) {
            str5 = mixerArgs.body;
        }
        MixerRequestMeta.Method method2 = method;
        String str6 = str5;
        List list4 = list3;
        String str7 = str4;
        List list5 = list2;
        String str8 = str3;
        return mixerArgs.copy(str, str2, str8, list, list5, list4, str7, method2, str6);
    }

    public static /* synthetic */ void getBodyJsonElement$annotations() {
    }

    private static /* synthetic */ void get_paramsJsonElement$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$17(C22449d Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.m71675e(true);
        Json.m71673c(true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a3  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ void write$Self$core_mixer_release(com.aliexpress.aer.core.mixer.experimental.view.MixerArgs r5, ta0.InterfaceC21830d r6, sa0.InterfaceC21492f r7) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.mixer.experimental.view.MixerArgs.write$Self$core_mixer_release(com.aliexpress.aer.core.mixer.experimental.view.MixerArgs, ta0.d, sa0.f):void");
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final String getOriginalUrl() {
        return this.originalUrl;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final String getBaseUrl() {
        return this.baseUrl;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    @NotNull
    public final List<Pair<String, String>> component4() {
        return this.query;
    }

    @NotNull
    public final List<Pair<String, String>> component5() {
        return this.headers;
    }

    @NotNull
    public final List<String> component6() {
        return this.interceptors;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final MixerRequestMeta.Method getMethod() {
        return this.method;
    }

    @NotNull
    public final MixerArgs copy(@Nullable String originalUrl, @Nullable String baseUrl, @Nullable String path, @NotNull List<Pair<String, String>> query, @NotNull List<Pair<String, String>> headers, @NotNull List<String> interceptors, @Nullable String params, @Nullable MixerRequestMeta.Method method, @Nullable String body) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        return new MixerArgs(originalUrl, baseUrl, path, query, headers, interceptors, params, method, body);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MixerArgs)) {
            return false;
        }
        MixerArgs mixerArgs = (MixerArgs) other;
        return Intrinsics.areEqual(this.originalUrl, mixerArgs.originalUrl) && Intrinsics.areEqual(this.baseUrl, mixerArgs.baseUrl) && Intrinsics.areEqual(this.path, mixerArgs.path) && Intrinsics.areEqual(this.query, mixerArgs.query) && Intrinsics.areEqual(this.headers, mixerArgs.headers) && Intrinsics.areEqual(this.interceptors, mixerArgs.interceptors) && Intrinsics.areEqual(this.params, mixerArgs.params) && this.method == mixerArgs.method && Intrinsics.areEqual(this.body, mixerArgs.body);
    }

    @Nullable
    public final String getBaseUrl() {
        return this.baseUrl;
    }

    @Nullable
    public final JsonObject getBodyJsonElement() {
        return this.bodyJsonElement;
    }

    @NotNull
    public final List<Pair<String, String>> getHeaders() {
        return this.headers;
    }

    @NotNull
    public final List<String> getInterceptors() {
        return this.interceptors;
    }

    @Nullable
    public final MixerRequestMeta.Method getMethod() {
        return this.method;
    }

    @Nullable
    public final String getOriginalUrl() {
        return this.originalUrl;
    }

    @Nullable
    /* renamed from: getParamsJsonElement, reason: from getter */
    public final JsonObject get_paramsJsonElement() {
        return this._paramsJsonElement;
    }

    @Nullable
    public final String getPath() {
        return this.path;
    }

    @NotNull
    public final List<Pair<String, String>> getQuery() {
        return this.query;
    }

    public int hashCode() {
        String str = this.originalUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.baseUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.path;
        int iHashCode3 = (((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.query.hashCode()) * 31) + this.headers.hashCode()) * 31) + this.interceptors.hashCode()) * 31;
        String str4 = this.params;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        MixerRequestMeta.Method method = this.method;
        int iHashCode5 = (iHashCode4 + (method == null ? 0 : method.hashCode())) * 31;
        String str5 = this.body;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final void putToParams(@NotNull String key, @Nullable Object value) {
        JsonObject jsonObject;
        Map mutableMap;
        Intrinsics.checkNotNullParameter(key, "key");
        JsonElement jsonElementM60506a = AbstractC18807q.m60506a(value);
        if (jsonElementM60506a == null) {
            return;
        }
        JsonObject jsonObject2 = get_paramsJsonElement();
        if (jsonObject2 == null || (mutableMap = MapsKt.toMutableMap(jsonObject2)) == null) {
            jsonObject = null;
        } else {
            mutableMap.put(key, jsonElementM60506a);
            jsonObject = new JsonObject(mutableMap);
        }
        this._paramsJsonElement = jsonObject;
    }

    @NotNull
    public final String toJsonString() {
        AbstractC22443a abstractC22443a = json;
        abstractC22443a.mo65355a();
        return abstractC22443a.mo65388b(INSTANCE.serializer(), this);
    }

    @NotNull
    public String toString() {
        return "MixerArgs(originalUrl=" + this.originalUrl + ", baseUrl=" + this.baseUrl + ", path=" + this.path + ", query=" + this.query + ", headers=" + this.headers + ", interceptors=" + this.interceptors + ", params=" + this.params + ", method=" + this.method + ", body=" + this.body + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.originalUrl);
        dest.writeString(this.baseUrl);
        dest.writeString(this.path);
        List<Pair<String, String>> list = this.query;
        dest.writeInt(list.size());
        Iterator<Pair<String, String>> it = list.iterator();
        while (it.hasNext()) {
            dest.writeSerializable(it.next());
        }
        List<Pair<String, String>> list2 = this.headers;
        dest.writeInt(list2.size());
        Iterator<Pair<String, String>> it2 = list2.iterator();
        while (it2.hasNext()) {
            dest.writeSerializable(it2.next());
        }
        dest.writeStringList(this.interceptors);
        dest.writeString(this.params);
        MixerRequestMeta.Method method = this.method;
        if (method == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(method.name());
        }
        dest.writeString(this.body);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MixerArgs(@Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull List<Pair<String, String>> query, @NotNull List<Pair<String, String>> headers, @NotNull List<String> interceptors, @Nullable String str4, @Nullable MixerRequestMeta.Method method, @Nullable String str5) {
        Object objM74317constructorimpl;
        JsonObject jsonObject;
        JsonObject jsonObjectM74317constructorimpl;
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        this.originalUrl = str;
        this.baseUrl = str2;
        this.path = str3;
        this.query = query;
        this.headers = headers;
        this.interceptors = interceptors;
        this.params = str4;
        this.method = method;
        this.body = str5;
        if (str4 != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM74317constructorimpl = Result.m74317constructorimpl(AbstractC22454i.m71709l(json.m71661h(str4)));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
            }
            jsonObject = (JsonObject) (Result.m74323isFailureimpl(objM74317constructorimpl) ? null : objM74317constructorimpl);
        } else {
            jsonObject = null;
        }
        this._paramsJsonElement = jsonObject;
        String str6 = this.body;
        if (str6 != null) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                jsonObjectM74317constructorimpl = Result.m74317constructorimpl(AbstractC22454i.m71709l(json.m71661h(str6)));
            } catch (Throwable th3) {
                Result.Companion companion4 = Result.INSTANCE;
                jsonObjectM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th3));
            }
            jsonObject = Result.m74323isFailureimpl(jsonObjectM74317constructorimpl) ? null : jsonObjectM74317constructorimpl;
        }
        this.bodyJsonElement = jsonObject;
    }

    public /* synthetic */ MixerArgs(String str, String str2, String str3, List list, List list2, List list3, String str4, MixerRequestMeta.Method method, String str5, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, list, list2, list3, str4, (i11 & 128) != 0 ? null : method, str5);
    }
}
