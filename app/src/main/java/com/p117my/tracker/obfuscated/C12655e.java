package com.p117my.tracker.obfuscated;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.p117my.tracker.MyTracker;
import com.p117my.tracker.MyTrackerAttribution;
import java.net.URLDecoder;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* renamed from: com.my.tracker.obfuscated.e */
/* loaded from: classes.dex */
public final class C12655e {

    /* renamed from: a */
    final AtomicBoolean f37961a = new AtomicBoolean(false);

    /* renamed from: b */
    final C12732w0 f37962b;

    /* renamed from: c */
    final Context f37963c;

    public C12655e(C12732w0 c12732w0, Context context) {
        this.f37962b = c12732w0;
        this.f37963c = context.getApplicationContext();
    }

    /* renamed from: a */
    public static C12655e m45999a(C12732w0 c12732w0, Context context) {
        return new C12655e(c12732w0, context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m46000a(MyTracker.AttributionListener attributionListener, MyTrackerAttribution myTrackerAttribution) {
        try {
            attributionListener.onReceiveAttribution(myTrackerAttribution);
        } catch (Throwable unused) {
            C12728v0.m46443b("AttributionHandler error: exception at AttributionListener::onReceiveAttribution()");
        }
    }

    /* renamed from: b */
    public void m46005b(String str) {
        String str2;
        if (m46004a()) {
            C12728v0.m46439a("AttributionHandler: attribution has already been received");
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("attribution");
            if (jSONObjectOptJSONObject == null) {
                str2 = "AttributionHandler: empty attribution object has been returned";
            } else {
                if (!jSONObjectOptJSONObject.has("error")) {
                    m46003a(jSONObjectOptJSONObject);
                    return;
                }
                str2 = "AttributionHandler: attribution response returned error " + jSONObjectOptJSONObject.optInt("error");
            }
            C12728v0.m46439a(str2);
        } catch (Throwable th2) {
            C12728v0.m46444b("AttributionHandler error: handling server attribution failed with error: ", th2);
        }
    }

    /* renamed from: a */
    public void m46002a(String str) {
        if (TextUtils.isEmpty(str)) {
            C12728v0.m46439a("AttributionHandler: referrer is empty");
            return;
        }
        if (m46004a()) {
            C12728v0.m46439a("AttributionHandler: attribution has already been received");
            return;
        }
        try {
            String queryParameter = Uri.parse("https://my.com/?" + URLDecoder.decode(str, Constants.ENCODING)).getQueryParameter("mt_deeplink");
            if (TextUtils.isEmpty(queryParameter)) {
                C12728v0.m46439a("AttributionHandler: deeplink is empty");
            } else {
                m46003a(new JSONObject().put(Constants.DEEPLINK, queryParameter));
            }
        } catch (Throwable th2) {
            C12728v0.m46444b("AttributionHandler error: handling referrer failed with error: ", th2);
        }
    }

    /* renamed from: a */
    public void m46003a(JSONObject jSONObject) {
        String strOptString = jSONObject.optString(Constants.DEEPLINK);
        if (TextUtils.isEmpty(strOptString)) {
            C12728v0.m46439a("AttributionHandler: deeplink is empty");
            return;
        }
        if (!this.f37961a.compareAndSet(false, true)) {
            C12728v0.m46439a("AttributionHandler: attribution has already been received");
            return;
        }
        C12688l0 c12688l0M46097a = C12688l0.m46097a(this.f37963c);
        if (!TextUtils.isEmpty(c12688l0M46097a.m46115f())) {
            C12728v0.m46439a("AttributionHandler: attribution has already been received");
            return;
        }
        c12688l0M46097a.m46122i(jSONObject.toString());
        final MyTracker.AttributionListener attributionListenerM46468d = this.f37962b.m46468d();
        if (attributionListenerM46468d == null) {
            return;
        }
        Handler handlerM46464c = this.f37962b.m46464c();
        if (handlerM46464c == null) {
            handlerM46464c = C12650d.f37947a;
        }
        final MyTrackerAttribution myTrackerAttributionNewAttribution = MyTrackerAttribution.newAttribution(strOptString);
        try {
            handlerM46464c.post(new Runnable() { // from class: com.my.tracker.obfuscated.f1
                @Override // java.lang.Runnable
                public final void run() {
                    C12655e.m46000a(attributionListenerM46468d, myTrackerAttributionNewAttribution);
                }
            });
        } catch (Throwable th2) {
            C12728v0.m46444b("AttributionHandler error: exception occurred while post runnable", th2);
        }
    }

    /* renamed from: a */
    public boolean m46004a() {
        if (this.f37961a.get()) {
            return true;
        }
        return !TextUtils.isEmpty(C12688l0.m46097a(this.f37963c).m46115f());
    }
}
