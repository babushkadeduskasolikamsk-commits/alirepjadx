package p202f;

import android.text.TextUtils;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import org.json.JSONException;
import org.json.JSONObject;
import p173e0.C14105c;
import p235g0.AbstractC14661b;

/* renamed from: f.j */
/* loaded from: classes.dex */
public class C14328j {

    /* renamed from: c */
    public static volatile C14328j f42403c;

    /* renamed from: a */
    public String f42404a = null;

    /* renamed from: b */
    public String f42405b = null;

    /* renamed from: f.j$a */
    /* loaded from: classes3.dex */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ JSONObject f42406a;

        public a(JSONObject jSONObject) {
            this.f42406a = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC14661b.m51683m("wv_main_config", CommonUrlParts.LOCALE, this.f42406a.toString());
        }
    }

    /* renamed from: a */
    public static C14328j m50542a() {
        if (f42403c == null) {
            synchronized (C14328j.class) {
                try {
                    if (f42403c == null) {
                        f42403c = new C14328j();
                    }
                } finally {
                }
            }
        }
        return f42403c;
    }

    /* renamed from: b */
    public void m50543b() {
        try {
            String strM51679i = AbstractC14661b.m51679i("wv_main_config", CommonUrlParts.LOCALE);
            if (TextUtils.isEmpty(strM51679i)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(strM51679i);
            this.f42404a = jSONObject.optString("currentLocale", null);
            this.f42405b = jSONObject.optString("lastLocale", null);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: c */
    public boolean m50544c() throws JSONException {
        boolean z11;
        String str = this.f42404a;
        boolean z12 = true;
        if (str == null) {
            z11 = false;
        } else {
            String str2 = this.f42405b;
            if (str2 == null) {
                this.f42405b = str;
            } else {
                if (!str.equals(str2)) {
                    this.f42405b = this.f42404a;
                }
                z11 = false;
            }
            z11 = true;
        }
        if (this.f42405b == null || this.f42404a != null) {
            z12 = z11;
        } else {
            this.f42405b = null;
        }
        if (z12) {
            m50545d();
        }
        return z12;
    }

    /* renamed from: d */
    public void m50545d() throws JSONException {
        if (this.f42404a == null && this.f42405b == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("currentLocale", this.f42404a);
            jSONObject.put("lastLocale", this.f42405b);
            C14105c.m49823d().m49824a(new a(jSONObject));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }
}
