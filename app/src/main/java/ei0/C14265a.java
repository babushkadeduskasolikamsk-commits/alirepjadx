package ei0;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import com.taobao.accs.common.Constants;
import di0.C14055a;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p369io.CloseableKt;
import kotlin.text.StringsKt;
import mh0.AbstractC19176a;
import nh0.AbstractC19465a;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ph0.C20197a;
import qh0.AbstractC20484a;
import qh0.AbstractC20485b;
import ru.p590ok.tracer.lite.TracerLite;
import ru.p590ok.tracer.lite.performance.metrics.C21298a;
import ru.p590ok.tracer.lite.upload.TracerLiteHttpClientHolder;
import sh0.AbstractC21546a;
import th0.C21868g;
import th0.C21870i;
import th0.InterfaceC21869h;
import th0.InterfaceC21871j;
import xh0.AbstractC23005b;
import zh0.C23417a;

/* renamed from: ei0.a */
/* loaded from: classes6.dex */
public final class C14265a {

    /* renamed from: a */
    public final TracerLite f42101a;

    /* renamed from: b */
    public final String f42102b;

    /* renamed from: c */
    public final long f42103c;

    /* renamed from: d */
    public final String f42104d;

    /* renamed from: e */
    public final TracerLiteHttpClientHolder f42105e;

    /* renamed from: f */
    public final C14055a f42106f;

    /* renamed from: g */
    public final C20197a f42107g;

    public C14265a(TracerLite tracer) throws PackageManager.NameNotFoundException {
        Intrinsics.checkNotNullParameter(tracer, "tracer");
        this.f42101a = tracer;
        Context contextM68438c = tracer.m68438c();
        PackageManager packageManager = contextM68438c.getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "context.packageManager");
        String packageName = contextM68438c.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "context.packageName");
        PackageInfo packageInfoM65489a = AbstractC20485b.m65489a(packageManager, packageName, 0);
        String str = packageInfoM65489a.versionName;
        Intrinsics.checkNotNullExpressionValue(str, "packageInfo.versionName");
        this.f42102b = str;
        this.f42103c = AbstractC20484a.m65488a(packageInfoM65489a);
        String str2 = packageInfoM65489a.packageName;
        Intrinsics.checkNotNullExpressionValue(str2, "packageInfo.packageName");
        this.f42104d = str2;
        this.f42105e = TracerLiteHttpClientHolder.f63232e.m68497a(tracer);
        C14055a c14055aM49703a = C14055a.f41591c.m49703a(tracer);
        this.f42106f = c14055aM49703a;
        this.f42107g = new C20197a.a().m64691f(c14055aM49703a).m64690e("PERFORMANCE_METRICS").m64686a();
    }

    /* renamed from: a */
    public final JSONObject m50340a(Map map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof String) {
                jSONObject.put(str, value);
            } else if (value instanceof Boolean) {
                jSONObject.put(str, ((Boolean) value).booleanValue());
            } else if (value instanceof Long) {
                jSONObject.put(str, ((Number) value).longValue());
            } else if (value instanceof Double) {
                jSONObject.put(str, ((Number) value).doubleValue());
            } else if (value instanceof Byte) {
                jSONObject.put(str, value);
            } else if (value instanceof Short) {
                jSONObject.put(str, value);
            } else if (value instanceof Integer) {
                jSONObject.put(str, ((Number) value).intValue());
            } else if (value instanceof Float) {
                jSONObject.put(str, value);
            } else {
                jSONObject.put(str, value.toString());
            }
        }
        return jSONObject;
    }

    /* renamed from: b */
    public final JSONObject m50341b(Map map) {
        if (map != null) {
            return m50340a(map);
        }
        return null;
    }

    /* renamed from: c */
    public final JSONArray m50342c(List list) {
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(m50343d((C21298a) it.next()));
        }
        return jSONArray;
    }

    /* renamed from: d */
    public final JSONObject m50343d(C21298a c21298a) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("timeUnixNano", c21298a.m68490c());
        jSONObject.put("name", c21298a.m68489b());
        jSONObject.put("value", c21298a.m68492e());
        jSONObject.put("unit", c21298a.m68491d());
        Map mapM68488a = c21298a.m68488a();
        if (mapM68488a.isEmpty()) {
            mapM68488a = null;
        }
        jSONObject.put("attributes", m50341b(mapM68488a));
        return jSONObject;
    }

    /* renamed from: e */
    public final void m50344e(List samples) {
        byte[] bArrMo69874O0;
        Intrinsics.checkNotNullParameter(samples, "samples");
        try {
            String strM68441f = this.f42101a.m68441f();
            if (strM68441f == null) {
                throw new IllegalStateException("No lib token");
            }
            String strM61475a = AbstractC19176a.m61475a(this.f42101a.m68438c());
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("versionName", this.f42102b);
            jSONObject.put("versionCode", this.f42103c);
            jSONObject.put(Constants.KEY_PACKAGE_NAME, this.f42104d);
            jSONObject.put("buildUuid", AbstractC19465a.m62401a(this.f42101a.m68438c()));
            jSONObject.put("sessionUuid", AbstractC23005b.m72889b());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(Constants.KEY_PACKAGE_NAME, this.f42101a.m68442g().m68463b());
            jSONObject2.put("versionName", this.f42101a.m68442g().m68464c());
            jSONObject2.put("buildUuid", this.f42101a.m68442g().m68462a());
            Unit unit = Unit.INSTANCE;
            jSONObject.put("libraryInfo", jSONObject2);
            jSONObject.put("deviceId", AbstractC21546a.m69154a(this.f42101a.m68438c()));
            jSONObject.put("device", Build.MODEL);
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put("osVersion", String.valueOf(Build.VERSION.SDK_INT));
            jSONObject.put("clientTimeUnixNano", C23417a.m74129a());
            jSONObject.put("samples", m50342c(samples));
            Uri.Builder builderAppendQueryParameter = Uri.parse(this.f42101a.m68437b().m68448a()).buildUpon().appendEncodedPath("api/perf/upload").appendQueryParameter("crashToken", strM68441f);
            if (strM61475a != null) {
                builderAppendQueryParameter.appendQueryParameter("crashHostAppToken", strM61475a);
            }
            String string = builderAppendQueryParameter.toString();
            Intrinsics.checkNotNullExpressionValue(string, "tracer.configuration.api…}\n            .toString()");
            InterfaceC21869h.a aVar = InterfaceC21869h.f64955o0;
            String string2 = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "bodyJsonObject.toString()");
            try {
                C21870i c21870iMo69875a = this.f42105e.m68496d().mo69875a(new C21868g(string, InterfaceC21869h.a.m69894c(aVar, "application/json; charset=utf-8", string2, null, 4, null)));
                try {
                    int iM69899c = c21870iMo69875a.m69899c();
                    String strM69898b = c21870iMo69875a.m69898b();
                    InterfaceC21871j interfaceC21871jM69897a = c21870iMo69875a.m69897a();
                    String contentType = interfaceC21871jM69897a != null ? interfaceC21871jM69897a.getContentType() : null;
                    InterfaceC21871j interfaceC21871jM69897a2 = c21870iMo69875a.m69897a();
                    this.f42107g.m64684a(contentType, (interfaceC21871jM69897a2 == null || (bArrMo69874O0 = interfaceC21871jM69897a2.mo69874O0()) == null) ? null : StringsKt.decodeToString(bArrMo69874O0));
                    if (iM69899c == 200) {
                        CloseableKt.closeFinally(c21870iMo69875a, null);
                        return;
                    }
                    throw new IOException("HTTP " + iM69899c + ' ' + strM69898b);
                } finally {
                }
            } catch (IOException e11) {
                Log.e("ru.ok.tracer", "Tracer crash report failed", e11);
            }
        } catch (Exception unused) {
            Log.e("Tracer", "No lib token");
        }
    }
}
