package io.appmetrica.analytics.impl;

import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.process.interaction.ipc.IpcMessageConstants;
import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import io.appmetrica.analytics.internal.CounterConfiguration;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.ab */
/* loaded from: classes6.dex */
public final class C16128ab {

    /* renamed from: a */
    public final byte[] f47295a;

    /* renamed from: b */
    public final String f47296b;

    /* renamed from: c */
    public final int f47297c;

    /* renamed from: d */
    public final HashMap f47298d;

    /* renamed from: e */
    public final String f47299e;

    /* renamed from: f */
    public final Integer f47300f;

    /* renamed from: g */
    public final String f47301g;

    /* renamed from: h */
    public final String f47302h;

    /* renamed from: i */
    public final EnumC15906R5 f47303i;

    /* renamed from: j */
    public final String f47304j;

    public C16128ab(@NonNull String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        JSONObject jSONObject2 = jSONObject.getJSONObject("event");
        this.f47295a = Base64.decode(jSONObject2.getString("jvm_crash"), 0);
        this.f47296b = jSONObject2.getString("name");
        this.f47297c = jSONObject2.getInt("bytes_truncated");
        this.f47304j = JsonUtils.optStringOrNull(jSONObject2, "environment");
        String strOptString = jSONObject2.optString("trimmed_fields");
        this.f47298d = new HashMap();
        if (strOptString != null) {
            try {
                HashMap mapM54439c = AbstractC16055Xa.m54439c(strOptString);
                if (mapM54439c != null) {
                    for (Map.Entry entry : mapM54439c.entrySet()) {
                        this.f47298d.put(EnumC16322i4.valueOf((String) entry.getKey()), Integer.valueOf(Integer.parseInt((String) entry.getValue())));
                    }
                }
            } catch (Throwable unused) {
            }
        }
        JSONObject jSONObject3 = jSONObject.getJSONObject("process_configuration");
        this.f47299e = jSONObject3.getString("package_name");
        this.f47300f = Integer.valueOf(jSONObject3.getInt(IpcMessageConstants.EXTRA_PID));
        this.f47301g = jSONObject3.getString("psid");
        JSONObject jSONObject4 = jSONObject.getJSONObject("reporter_configuration");
        this.f47302h = jSONObject4.getString("api_key");
        this.f47303i = m54565a(jSONObject4);
    }

    /* renamed from: a */
    public final String m54566a() {
        return this.f47302h;
    }

    /* renamed from: b */
    public final int m54567b() {
        return this.f47297c;
    }

    /* renamed from: c */
    public final byte[] m54568c() {
        return this.f47295a;
    }

    @Nullable
    /* renamed from: d */
    public final String m54569d() {
        return this.f47304j;
    }

    /* renamed from: e */
    public final String m54570e() {
        return this.f47296b;
    }

    /* renamed from: f */
    public final String m54571f() {
        return this.f47299e;
    }

    /* renamed from: g */
    public final Integer m54572g() {
        return this.f47300f;
    }

    /* renamed from: h */
    public final String m54573h() {
        return this.f47301g;
    }

    @NonNull
    /* renamed from: i */
    public final EnumC15906R5 m54574i() {
        return this.f47303i;
    }

    @NonNull
    /* renamed from: j */
    public final HashMap<EnumC16322i4, Integer> m54575j() {
        return this.f47298d;
    }

    /* renamed from: k */
    public final String m54576k() throws JSONException {
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f47298d.entrySet()) {
            map.put(((EnumC16322i4) entry.getKey()).name(), entry.getValue());
        }
        return new JSONObject().put("process_configuration", new JSONObject().put(IpcMessageConstants.EXTRA_PID, this.f47300f).put("psid", this.f47301g).put("package_name", this.f47299e)).put("reporter_configuration", new JSONObject().put("api_key", this.f47302h).put("reporter_type", this.f47303i.f46771a)).put("event", new JSONObject().put("jvm_crash", Base64.encodeToString(this.f47295a, 0)).put("name", this.f47296b).put("bytes_truncated", this.f47297c).put("trimmed_fields", AbstractC16055Xa.m54437b(map)).putOpt("environment", this.f47304j)).toString();
    }

    /* renamed from: a */
    public static EnumC15906R5 m54565a(JSONObject jSONObject) throws JSONException {
        EnumC15906R5 enumC15906R5;
        if (!jSONObject.has("reporter_type")) {
            return EnumC15906R5.f46763b;
        }
        String string = jSONObject.getString("reporter_type");
        EnumC15906R5[] enumC15906R5ArrValues = EnumC15906R5.values();
        int length = enumC15906R5ArrValues.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                enumC15906R5 = null;
                break;
            }
            enumC15906R5 = enumC15906R5ArrValues[i11];
            if (Intrinsics.areEqual(enumC15906R5.f46771a, string)) {
                break;
            }
            i11++;
        }
        return enumC15906R5 == null ? EnumC15906R5.f46763b : enumC15906R5;
    }

    public C16128ab(@NonNull C15954T5 c15954t5, @NonNull C16297h4 c16297h4, @Nullable HashMap<EnumC16322i4, Integer> map) {
        this.f47295a = c15954t5.getValueBytes();
        this.f47296b = c15954t5.getName();
        this.f47297c = c15954t5.getBytesTruncated();
        if (map != null) {
            this.f47298d = map;
        } else {
            this.f47298d = new HashMap();
        }
        C16035We c16035WeM54911a = c16297h4.m54911a();
        this.f47299e = c16035WeM54911a.m54393f();
        this.f47300f = c16035WeM54911a.m54394g();
        this.f47301g = c16035WeM54911a.m54395h();
        CounterConfiguration counterConfigurationM54912b = c16297h4.m54912b();
        this.f47302h = counterConfigurationM54912b.getApiKey();
        this.f47303i = counterConfigurationM54912b.getReporterType();
        this.f47304j = c15954t5.m54275f();
    }
}
