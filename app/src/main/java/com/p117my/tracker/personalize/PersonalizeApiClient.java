package com.p117my.tracker.personalize;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import com.p117my.tracker.MyTracker;
import com.p117my.tracker.MyTrackerConfig;
import com.p117my.tracker.obfuscated.AbstractC12719t;
import com.p117my.tracker.obfuscated.C12650d;
import com.p117my.tracker.obfuscated.C12728v0;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class PersonalizeApiClient {

    /* renamed from: a */
    private final C12747a f38435a;

    public static final class Builder {

        /* renamed from: a */
        private List<String> f38436a;

        /* renamed from: b */
        private Context f38437b;

        public PersonalizeApiClient build() {
            String id2 = MyTracker.getTrackerConfig().getId();
            if (TextUtils.isEmpty(id2)) {
                C12728v0.m46439a("Builder: MyTracker hasn't been initialized. Initialize it before using Personalize API");
                return null;
            }
            Context context = this.f38437b;
            return new PersonalizeApiClient(new C12747a(id2, context != null ? MyTracker.getInstanceId(context) : null, this.f38436a));
        }

        public Builder withTestDevices(Context context, List<String> list) {
            this.f38436a = list;
            this.f38437b = context;
            return this;
        }
    }

    public interface OnCompleteListener<T> {
        void onRequestComplete(PersonalizeApiClient personalizeApiClient, PersonalizeRequest<T> personalizeRequest, PersonalizeResponse<T> personalizeResponse);
    }

    public PersonalizeApiClient(C12747a c12747a) {
        this.f38435a = c12747a;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public <T> void sendRequest(final PersonalizeRequest<T> personalizeRequest, final Handler handler, final OnCompleteListener<T> onCompleteListener) {
        final String strM46502a = m46502a(personalizeRequest, this.f38435a);
        C12650d.m45995b(new Runnable() { // from class: com.my.tracker.personalize.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f38449a.m46508a(strM46502a, personalizeRequest, handler, onCompleteListener);
            }
        });
    }

    /* renamed from: a */
    private String m46502a(PersonalizeRequest<?> personalizeRequest, C12747a c12747a) {
        String str = c12747a.f38446b + "/api/v1/recommendation" + personalizeRequest.mo46511a();
        Map<String, List<String>> mapMo46513b = personalizeRequest.mo46513b();
        mapMo46513b.remove("sdk_key");
        if (mapMo46513b.isEmpty()) {
            return str;
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        for (Map.Entry<String, List<String>> entry : mapMo46513b.entrySet()) {
            String key = entry.getKey();
            Iterator<String> it = entry.getValue().iterator();
            while (it.hasNext()) {
                builderBuildUpon.appendQueryParameter(key, it.next());
            }
        }
        builderBuildUpon.appendQueryParameter("sdk_key", c12747a.f38445a);
        return builderBuildUpon.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m46503a(OnCompleteListener onCompleteListener, PersonalizeRequest personalizeRequest, PersonalizeResponse personalizeResponse) {
        onCompleteListener.onRequestComplete(this, personalizeRequest, personalizeResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m46504a(OnCompleteListener onCompleteListener, PersonalizeRequest personalizeRequest, String str) {
        onCompleteListener.onRequestComplete(this, personalizeRequest, new PersonalizeResponse(null, str, null));
    }

    /* renamed from: a */
    private <T> void m46506a(PersonalizeRequest<T> personalizeRequest, AbstractC12719t.b<String> bVar, Handler handler, OnCompleteListener<T> onCompleteListener) {
        if (bVar == null) {
            C12728v0.m46439a("PersonalizeApiClient: MyTracker hasn't been initialized yet");
            m46507a(personalizeRequest, null, null, handler, "MyTracker hasn't been initialized yet", onCompleteListener);
            return;
        }
        String strM46423a = bVar.m46423a();
        if (TextUtils.isEmpty(strM46423a)) {
            C12728v0.m46439a("PersonalizeApiClient: HTTP response is empty");
            m46507a(personalizeRequest, null, null, handler, "HTTP response is empty", onCompleteListener);
            return;
        }
        try {
            C12749c<T> c12749cMo46515a = personalizeRequest.mo46514c().mo46515a(new JSONObject(strM46423a));
            String strM46516a = c12749cMo46515a.m46516a();
            if (strM46516a != null) {
                m46507a(personalizeRequest, null, null, handler, strM46516a, onCompleteListener);
            } else {
                m46507a(personalizeRequest, c12749cMo46515a.m46517b(), strM46423a, handler, null, onCompleteListener);
            }
        } catch (Throwable th2) {
            String str = "Can't parse JSON with error: " + th2.getMessage();
            C12728v0.m46439a("PersonalizeApiClient: " + str);
            m46507a(personalizeRequest, null, null, handler, str, onCompleteListener);
        }
    }

    /* renamed from: a */
    private <T> void m46507a(final PersonalizeRequest<T> personalizeRequest, T t11, String str, Handler handler, final String str2, final OnCompleteListener<T> onCompleteListener) {
        Runnable runnable;
        if (handler == null) {
            handler = C12650d.f37947a;
        }
        if (TextUtils.isEmpty(str2)) {
            final PersonalizeResponse personalizeResponse = new PersonalizeResponse(t11, null, str);
            runnable = new Runnable() { // from class: com.my.tracker.personalize.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f38458a.m46503a(onCompleteListener, personalizeRequest, personalizeResponse);
                }
            };
        } else {
            C12728v0.m46443b("PersonalizeApiClient: " + str2);
            runnable = new Runnable() { // from class: com.my.tracker.personalize.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f38454a.m46504a(onCompleteListener, personalizeRequest, str2);
                }
            };
        }
        handler.post(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m46508a(String str, PersonalizeRequest personalizeRequest, Handler handler, OnCompleteListener onCompleteListener) {
        m46506a(personalizeRequest, AbstractC12719t.m46419a((MyTrackerConfig.OkHttpClientProvider) null).mo46050a(str), handler, onCompleteListener);
    }
}
