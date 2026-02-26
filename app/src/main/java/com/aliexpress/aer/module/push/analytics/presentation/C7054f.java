package com.aliexpress.aer.module.push.analytics.presentation;

import com.aliexpress.module.share.service.ShareConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.android.agoo.common.AgooConstants;
import va0.AbstractC22443a;
import va0.AbstractC22465t;
import va0.C22449d;

/* renamed from: com.aliexpress.aer.module.push.analytics.presentation.f */
/* loaded from: classes4.dex */
public final class C7054f {

    /* renamed from: g */
    public static final a f22197g = new a(null);

    /* renamed from: h */
    public static final AbstractC22443a f22198h = AbstractC22465t.m71739b(null, new Function1() { // from class: com.aliexpress.aer.module.push.analytics.presentation.e
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return C7054f.m26905i((C22449d) obj);
        }
    }, 1, null);

    /* renamed from: a */
    public final JsonObject f22199a;

    /* renamed from: b */
    public final b f22200b;

    /* renamed from: c */
    public final String f22201c;

    /* renamed from: d */
    public final String f22202d;

    /* renamed from: e */
    public final String f22203e;

    /* renamed from: f */
    public final String f22204f;

    /* renamed from: com.aliexpress.aer.module.push.analytics.presentation.f$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final AbstractC22443a m26911a() {
            return C7054f.f22198h;
        }

        public a() {
        }
    }

    /* renamed from: com.aliexpress.aer.module.push.analytics.presentation.f$b */
    public static final class b {

        /* renamed from: a */
        public final JsonObject f22205a;

        /* renamed from: b */
        public final String f22206b;

        /* renamed from: c */
        public final String f22207c;

        /* renamed from: d */
        public final String f22208d;

        /* renamed from: e */
        public final String f22209e;

        public b(JsonObject paramsJson) {
            Intrinsics.checkNotNullParameter(paramsJson, "paramsJson");
            this.f22205a = paramsJson;
            Object obj = paramsJson.get(AgooConstants.MESSAGE_BODY);
            JsonPrimitive jsonPrimitive = obj instanceof JsonPrimitive ? (JsonPrimitive) obj : null;
            this.f22206b = jsonPrimitive != null ? jsonPrimitive.mo59971b() : null;
            Object obj2 = paramsJson.get(ShareConstants.SHARE_TITLE);
            JsonPrimitive jsonPrimitive2 = obj2 instanceof JsonPrimitive ? (JsonPrimitive) obj2 : null;
            this.f22207c = jsonPrimitive2 != null ? jsonPrimitive2.mo59971b() : null;
            Object obj3 = paramsJson.get("url");
            JsonPrimitive jsonPrimitive3 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
            this.f22208d = jsonPrimitive3 != null ? jsonPrimitive3.mo59971b() : null;
            Object obj4 = paramsJson.get("touchIdentifier");
            JsonPrimitive jsonPrimitive4 = obj4 instanceof JsonPrimitive ? (JsonPrimitive) obj4 : null;
            this.f22209e = jsonPrimitive4 != null ? jsonPrimitive4.mo59971b() : null;
        }

        /* renamed from: a */
        public final String m26912a() {
            return C7054f.f22197g.m26911a().mo65388b(JsonObject.INSTANCE.serializer(), this.f22205a);
        }

        /* renamed from: b */
        public final String m26913b() {
            return this.f22206b;
        }

        /* renamed from: c */
        public final String m26914c() {
            return this.f22207c;
        }

        /* renamed from: d */
        public final String m26915d() {
            return this.f22209e;
        }

        /* renamed from: e */
        public final String m26916e() {
            return this.f22208d;
        }
    }

    public C7054f(String payload) {
        JsonObject jsonObject;
        Intrinsics.checkNotNullParameter(payload, "payload");
        try {
            jsonObject = (JsonObject) f22198h.mo65389c(JsonObject.INSTANCE.serializer(), payload);
        } catch (SerializationException unused) {
            jsonObject = null;
        }
        this.f22199a = jsonObject;
        JsonElement jsonElement = jsonObject != null ? (JsonElement) jsonObject.get("params") : null;
        JsonObject jsonObject2 = jsonElement instanceof JsonObject ? (JsonObject) jsonElement : null;
        this.f22200b = jsonObject2 != null ? new b(jsonObject2) : null;
        JsonElement jsonElement2 = jsonObject != null ? (JsonElement) jsonObject.get("bizid") : null;
        JsonPrimitive jsonPrimitive = jsonElement2 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement2 : null;
        this.f22201c = jsonPrimitive != null ? jsonPrimitive.mo59971b() : null;
        JsonElement jsonElement3 = jsonObject != null ? (JsonElement) jsonObject.get("bizcode") : null;
        JsonPrimitive jsonPrimitive2 = jsonElement3 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement3 : null;
        this.f22202d = jsonPrimitive2 != null ? jsonPrimitive2.mo59971b() : null;
        JsonElement jsonElement4 = jsonObject != null ? (JsonElement) jsonObject.get("biztype") : null;
        JsonPrimitive jsonPrimitive3 = jsonElement4 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement4 : null;
        this.f22203e = jsonPrimitive3 != null ? jsonPrimitive3.mo59971b() : null;
        JsonElement jsonElement5 = jsonObject != null ? (JsonElement) jsonObject.get("sourceid") : null;
        JsonPrimitive jsonPrimitive4 = jsonElement5 instanceof JsonPrimitive ? (JsonPrimitive) jsonElement5 : null;
        this.f22204f = jsonPrimitive4 != null ? jsonPrimitive4.mo59971b() : null;
    }

    /* renamed from: i */
    public static final Unit m26905i(C22449d Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.m71676f(false);
        return Unit.INSTANCE;
    }

    /* renamed from: d */
    public final String m26906d() {
        return this.f22202d;
    }

    /* renamed from: e */
    public final String m26907e() {
        return this.f22201c;
    }

    /* renamed from: f */
    public final String m26908f() {
        return this.f22203e;
    }

    /* renamed from: g */
    public final b m26909g() {
        return this.f22200b;
    }

    /* renamed from: h */
    public final String m26910h() {
        return this.f22204f;
    }
}
