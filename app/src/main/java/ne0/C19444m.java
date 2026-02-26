package ne0;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import kw.C18799i;
import ru.aliexpress.mixer.experimental.data.dataSources.MixerResponseBody;
import ru.aliexpress.mixer.experimental.data.models.ABTest;
import ru.aliexpress.mixer.experimental.data.models.I18N;
import va0.AbstractC22454i;

/* renamed from: ne0.m */
/* loaded from: classes3.dex */
public final class C19444m {

    /* renamed from: a */
    public final C18799i f57056a = new C18799i(null);

    /* renamed from: b */
    public final C18799i f57057b = new C18799i(null);

    /* renamed from: c */
    public final C18799i f57058c = new C18799i(null);

    /* renamed from: d */
    public final C18799i f57059d = new C18799i(null);

    /* renamed from: e */
    public final C18799i f57060e = new C18799i("response");

    /* renamed from: a */
    public final Map m62360a(List list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ABTest aBTest = (ABTest) it.next();
            String alias = aBTest.getAlias();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("alias", aBTest.getAlias());
            linkedHashMap2.put("value", aBTest.getValue());
            linkedHashMap2.put("bucketId", aBTest.getBucketId());
            linkedHashMap2.put("bucketValue", aBTest.getBucketValue());
            linkedHashMap.put(alias, linkedHashMap2);
        }
        return linkedHashMap;
    }

    /* renamed from: b */
    public final C18799i m62361b() {
        return this.f57059d;
    }

    /* renamed from: c */
    public final C18799i m62362c() {
        return this.f57058c;
    }

    /* renamed from: d */
    public final C18799i m62363d() {
        return this.f57057b;
    }

    /* renamed from: e */
    public final C18799i m62364e() {
        return this.f57056a;
    }

    /* renamed from: f */
    public final C18799i m62365f() {
        return this.f57060e;
    }

    /* renamed from: g */
    public final Map m62366g(JsonObject jsonObject) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
            String key = entry.getKey();
            JsonElement value = entry.getValue();
            String strM71703f = null;
            JsonPrimitive jsonPrimitive = value instanceof JsonPrimitive ? (JsonPrimitive) value : null;
            if (jsonPrimitive != null) {
                strM71703f = AbstractC22454i.m71703f(jsonPrimitive);
            }
            linkedHashMap.put(key, strM71703f);
        }
        return linkedHashMap;
    }

    /* renamed from: h */
    public final void m62367h(MixerResponseBody mixerResponseBody, String source) {
        Intrinsics.checkNotNullParameter(mixerResponseBody, "mixerResponseBody");
        Intrinsics.checkNotNullParameter(source, "source");
        C18799i c18799i = this.f57057b;
        I18N i18n = mixerResponseBody.getI18n();
        c18799i.m60491c(i18n != null ? i18n.getLang() : null);
        C18799i c18799i2 = this.f57058c;
        I18N i18n2 = mixerResponseBody.getI18n();
        c18799i2.m60490b(i18n2 != null ? i18n2.getTranslates() : null);
        C18799i c18799i3 = this.f57056a;
        JsonObject resolveParameters = mixerResponseBody.getResolveParameters();
        c18799i3.m60490b(resolveParameters != null ? m62366g(resolveParameters) : null);
        C18799i c18799i4 = this.f57059d;
        List abtesting = mixerResponseBody.getAbtesting();
        c18799i4.m60490b(abtesting != null ? m62360a(abtesting) : null);
        this.f57060e.m60491c(source);
    }
}
