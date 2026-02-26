package com.aliexpress.aer.webview.data.pojo;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005a1.AbstractC0051k;

@Metadata(m57990d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 (2\u00020\u0001:\u0001(B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\u001c\u0010\u0017\u001a\u00020\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007H\u0002J\u001c\u0010\u0018\u001a\u00020\u00002\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007J\u000e\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0005J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\u0015\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003JI\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\bHÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\"\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011¨\u0006)"}, m57991d2 = {"Lcom/aliexpress/aer/webview/data/pojo/Event;", "Ljava/io/Serializable;", "tag", "", "type", "", "payload", "", "", "source", "Lcom/aliexpress/aer/webview/data/pojo/SourceType;", AerWebViewHeaders.HEADER_KEY_ORIGIN, "<init>", "(JLjava/lang/String;Ljava/util/Map;Lcom/aliexpress/aer/webview/data/pojo/SourceType;Ljava/lang/String;)V", "getTag", "()J", "getType", "()Ljava/lang/String;", "getPayload", "()Ljava/util/Map;", "getSource", "()Lcom/aliexpress/aer/webview/data/pojo/SourceType;", "getOrigin", "makeResponse", "makeSuccess", "dataValues", "makeError", "error", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "module-aer-webview_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class Event implements Serializable {

    @NotNull
    public static final String DATA = "data";

    @NotNull
    public static final String ERROR = "error";

    @NotNull
    public static final String SUCCESS = "success";

    @SerializedName(AerWebViewHeaders.HEADER_KEY_ORIGIN)
    @Expose(deserialize = true, serialize = false)
    @Nullable
    private final String origin;

    @SerializedName("payload")
    @Expose
    @NotNull
    private final Map<String, Object> payload;

    @SerializedName("source")
    @Expose
    @NotNull
    private final SourceType source;

    @SerializedName("tag")
    @Expose
    private final long tag;

    @SerializedName("type")
    @Expose
    @NotNull
    private final String type;

    public Event(long j11, @NotNull String type, @NotNull Map<String, ? extends Object> payload, @NotNull SourceType source, @Nullable String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(source, "source");
        this.tag = j11;
        this.type = type;
        this.payload = payload;
        this.source = source;
        this.origin = str;
    }

    public static /* synthetic */ Event copy$default(Event event, long j11, String str, Map map, SourceType sourceType, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j11 = event.tag;
        }
        long j12 = j11;
        if ((i11 & 2) != 0) {
            str = event.type;
        }
        String str3 = str;
        if ((i11 & 4) != 0) {
            map = event.payload;
        }
        Map map2 = map;
        if ((i11 & 8) != 0) {
            sourceType = event.source;
        }
        SourceType sourceType2 = sourceType;
        if ((i11 & 16) != 0) {
            str2 = event.origin;
        }
        return event.copy(j12, str3, map2, sourceType2, str2);
    }

    private final Event makeResponse(Map<String, ? extends Object> payload) {
        return new Event(this.tag, this.type, payload, SourceType.NATIVE, this.origin);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Event makeSuccess$default(Event event, Map map, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            map = MapsKt.emptyMap();
        }
        return event.makeSuccess(map);
    }

    /* renamed from: component1, reason: from getter */
    public final long getTag() {
        return this.tag;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final Map<String, Object> component3() {
        return this.payload;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final SourceType getSource() {
        return this.source;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final String getOrigin() {
        return this.origin;
    }

    @NotNull
    public final Event copy(long tag, @NotNull String type, @NotNull Map<String, ? extends Object> payload, @NotNull SourceType source, @Nullable String origin) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(source, "source");
        return new Event(tag, type, payload, source, origin);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Event)) {
            return false;
        }
        Event event = (Event) other;
        return this.tag == event.tag && Intrinsics.areEqual(this.type, event.type) && Intrinsics.areEqual(this.payload, event.payload) && this.source == event.source && Intrinsics.areEqual(this.origin, event.origin);
    }

    @Nullable
    public final String getOrigin() {
        return this.origin;
    }

    @NotNull
    public final Map<String, Object> getPayload() {
        return this.payload;
    }

    @NotNull
    public final SourceType getSource() {
        return this.source;
    }

    public final long getTag() {
        return this.tag;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iM126a = ((((((AbstractC0051k.m126a(this.tag) * 31) + this.type.hashCode()) * 31) + this.payload.hashCode()) * 31) + this.source.hashCode()) * 31;
        String str = this.origin;
        return iM126a + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public final Event makeError(@NotNull String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        return makeResponse(MapsKt.mapOf(TuplesKt.m57998to("error", error)));
    }

    @NotNull
    public final Event makeSuccess(@NotNull Map<String, ? extends Object> dataValues) {
        Intrinsics.checkNotNullParameter(dataValues, "dataValues");
        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.m57998to("success", Boolean.TRUE));
        mapMutableMapOf.putAll(dataValues);
        Unit unit = Unit.INSTANCE;
        return makeResponse(MapsKt.mapOf(TuplesKt.m57998to("data", mapMutableMapOf)));
    }

    @NotNull
    public String toString() {
        return "Event(tag=" + this.tag + ", type=" + this.type + ", payload=" + this.payload + ", source=" + this.source + ", origin=" + this.origin + ")";
    }
}
