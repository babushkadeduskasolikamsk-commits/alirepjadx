package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.C9377je;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import d00.AbstractC13910m;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.e6 */
/* loaded from: classes.dex */
public final class C10432e6 {

    /* renamed from: a */
    public final String f31593a;

    /* renamed from: b */
    public final Bundle f31594b;

    /* renamed from: c */
    public Bundle f31595c;

    /* renamed from: d */
    public final /* synthetic */ C10496i6 f31596d;

    public C10432e6(C10496i6 c10496i6, String str, Bundle bundle) {
        Objects.requireNonNull(c10496i6);
        this.f31596d = c10496i6;
        AbstractC13910m.m49329f(str);
        this.f31593a = str;
        this.f31594b = new Bundle();
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00fc A[Catch: NumberFormatException | JSONException -> 0x010c, NumberFormatException | JSONException -> 0x010c, TRY_LEAVE, TryCatch #1 {NumberFormatException | JSONException -> 0x010c, blocks: (B:10:0x0027, B:24:0x005b, B:24:0x005b, B:26:0x006c, B:26:0x006c, B:28:0x007e, B:28:0x007e, B:29:0x0087, B:29:0x0087, B:51:0x00fc, B:51:0x00fc, B:33:0x0094, B:33:0x0094, B:35:0x00a5, B:35:0x00a5, B:37:0x00b7, B:37:0x00b7, B:38:0x00c0, B:38:0x00c0, B:42:0x00cc, B:42:0x00cc, B:46:0x00dc, B:46:0x00dc, B:50:0x00f0, B:50:0x00f0), top: B:65:0x0027, outer: #0 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.os.Bundle m36864a() {
        /*
            Method dump skipped, instructions count: 331
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10432e6.m36864a():android.os.Bundle");
    }

    /* renamed from: b */
    public final void m36865b(Bundle bundle) {
        Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        C10496i6 c10496i6 = this.f31596d;
        SharedPreferences.Editor editorEdit = c10496i6.m37080p().edit();
        if (bundle2.size() == 0) {
            editorEdit.remove(this.f31593a);
        } else {
            String str = this.f31593a;
            JSONArray jSONArray = new JSONArray();
            for (String str2 : bundle2.keySet()) {
                Object obj = bundle2.get(str2);
                if (obj != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("n", str2);
                        C9377je.m35061a();
                        C10433e7 c10433e7 = c10496i6.f31753a;
                        if (c10433e7.m36904w().m37142H(null, AbstractC10734x4.f32355R0)) {
                            if (obj instanceof String) {
                                jSONObject.put(MtopJSBridge.MtopJSParam.f38572V, obj.toString());
                                jSONObject.put("t", "s");
                            } else if (obj instanceof Long) {
                                jSONObject.put(MtopJSBridge.MtopJSParam.f38572V, obj.toString());
                                jSONObject.put("t", "l");
                            } else if (obj instanceof int[]) {
                                jSONObject.put(MtopJSBridge.MtopJSParam.f38572V, Arrays.toString((int[]) obj));
                                jSONObject.put("t", "ia");
                            } else if (obj instanceof long[]) {
                                jSONObject.put(MtopJSBridge.MtopJSParam.f38572V, Arrays.toString((long[]) obj));
                                jSONObject.put("t", "la");
                            } else if (obj instanceof Double) {
                                jSONObject.put(MtopJSBridge.MtopJSParam.f38572V, obj.toString());
                                jSONObject.put("t", "d");
                            } else {
                                c10433e7.mo36887a().m37580o().m37557b("Cannot serialize bundle value to SharedPreferences. Type", obj.getClass());
                            }
                            jSONArray.put(jSONObject);
                        } else {
                            jSONObject.put(MtopJSBridge.MtopJSParam.f38572V, obj.toString());
                            if (obj instanceof String) {
                                jSONObject.put("t", "s");
                            } else if (obj instanceof Long) {
                                jSONObject.put("t", "l");
                            } else if (obj instanceof Double) {
                                jSONObject.put("t", "d");
                            } else {
                                c10433e7.mo36887a().m37580o().m37557b("Cannot serialize bundle value to SharedPreferences. Type", obj.getClass());
                            }
                            jSONArray.put(jSONObject);
                        }
                    } catch (JSONException e11) {
                        this.f31596d.f31753a.mo36887a().m37580o().m37557b("Cannot serialize bundle value to SharedPreferences", e11);
                    }
                }
            }
            editorEdit.putString(str, jSONArray.toString());
        }
        editorEdit.apply();
        this.f31595c = bundle2;
    }
}
