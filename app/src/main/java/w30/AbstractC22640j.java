package w30;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import e40.InterfaceC14144a;
import g40.C14746d;
import org.json.JSONObject;

/* renamed from: w30.j */
/* loaded from: classes5.dex */
public abstract class AbstractC22640j {

    /* renamed from: a */
    public static final InterfaceC14144a f67316a = new C14746d().m51881j(C22631a.f67267a).m51880i();

    /* renamed from: a */
    public static AbstractC22640j m72132a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        return m72133b(jSONObject.getString("rolloutId"), jSONObject.getString("parameterKey"), jSONObject.getString("parameterValue"), jSONObject.getString("variantId"), jSONObject.getLong("templateVersion"));
    }

    /* renamed from: b */
    public static AbstractC22640j m72133b(String str, String str2, String str3, String str4, long j11) {
        return new C22632b(str, str2, m72134i(str3), str4, j11);
    }

    /* renamed from: i */
    public static String m72134i(String str) {
        return str.length() > 256 ? str.substring(0, 256) : str;
    }

    /* renamed from: c */
    public abstract String mo72057c();

    /* renamed from: d */
    public abstract String mo72058d();

    /* renamed from: e */
    public abstract String mo72059e();

    /* renamed from: f */
    public abstract long mo72060f();

    /* renamed from: g */
    public abstract String mo72061g();

    /* renamed from: h */
    public CrashlyticsReport.Session.Event.RolloutAssignment m72135h() {
        return CrashlyticsReport.Session.Event.RolloutAssignment.builder().setRolloutVariant(CrashlyticsReport.Session.Event.RolloutAssignment.RolloutVariant.builder().setVariantId(mo72061g()).setRolloutId(mo72059e()).build()).setParameterKey(mo72057c()).setParameterValue(mo72058d()).setTemplateVersion(mo72060f()).build();
    }
}
