package com.p117my.tracker.recsys;

import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import com.p117my.tracker.MyTracker;
import com.p117my.tracker.obfuscated.AbstractC12719t;
import com.p117my.tracker.obfuscated.C12650d;
import com.p117my.tracker.obfuscated.C12728v0;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class OfferRequest {

    /* renamed from: a */
    final OnCompleteListener f38464a;

    /* renamed from: b */
    final Handler f38465b;
    public final String data;
    public final List<String> placementIds;
    public final Boolean reset;
    public final String userId;

    /* renamed from: d */
    private final AtomicBoolean f38467d = new AtomicBoolean(false);

    /* renamed from: c */
    final String f38466c = "https://recsys.tracker.my.com/api/public/v3/rec/item";

    public interface OnCompleteListener {
        void onComplete(OfferRequest offerRequest, List<Offer> list, String str);
    }

    /* renamed from: com.my.tracker.recsys.OfferRequest$a */
    public class C12754a implements AbstractC12719t.a {
        public C12754a() {
        }

        @Override // com.p117my.tracker.obfuscated.AbstractC12719t.a
        /* renamed from: a */
        public String mo46252a() {
            return MimeType.JSON;
        }

        @Override // com.p117my.tracker.obfuscated.AbstractC12719t.a
        /* renamed from: a */
        public void mo46259a(OutputStream outputStream) throws IOException {
            if (TextUtils.isEmpty(OfferRequest.this.data)) {
                return;
            }
            outputStream.write(OfferRequest.this.data.getBytes(Constants.ENCODING));
        }
    }

    public OfferRequest(String str, List<String> list, String str2, Boolean bool, OnCompleteListener onCompleteListener, Handler handler) {
        this.userId = str;
        this.placementIds = list;
        this.data = str2;
        this.reset = bool;
        this.f38464a = onCompleteListener;
        this.f38465b = handler;
    }

    /* renamed from: a */
    public String m46529a(String str, String str2) {
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        builderBuildUpon.appendQueryParameter("custom_user_id", this.userId);
        builderBuildUpon.appendQueryParameter("sdk_key", str2);
        Boolean bool = this.reset;
        if (bool != null) {
            builderBuildUpon.appendQueryParameter("reset", String.valueOf(bool));
        }
        if (!this.placementIds.isEmpty()) {
            int size = this.placementIds.size();
            for (int i11 = 0; i11 < size; i11++) {
                builderBuildUpon.appendQueryParameter("placement_id", this.placementIds.get(i11));
            }
        }
        return builderBuildUpon.toString();
    }

    public void send() {
        if (this.f38464a == null) {
            C12728v0.m46439a("OfferRequest: listener is null, offers from response can not be returned");
        } else if (this.f38467d.compareAndSet(false, true)) {
            C12650d.m45995b(new Runnable() { // from class: com.my.tracker.recsys.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f38475a.m46524a();
                }
            });
        } else {
            C12728v0.m46439a("OfferRequest: send has already been called");
        }
    }

    /* renamed from: a */
    public static List<Offer> m46523a(String str) {
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONArray("data");
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i11 = 0; i11 < length; i11++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i11);
                    String strOptString = jSONObject.optString("placement_id");
                    int iOptInt = jSONObject.optInt("test_id");
                    int iOptInt2 = jSONObject.optInt("split_id");
                    JSONObject jSONObject2 = jSONObject.getJSONObject("offer");
                    arrayList.add(new Offer(strOptString, jSONObject2.optString("item_id"), jSONObject2.optDouble("price"), jSONObject2.optDouble("discount_price"), jSONObject2.optInt("value"), jSONObject2.optInt("discount_value"), iOptInt, iOptInt2));
                } catch (Throwable unused) {
                    C12728v0.m46439a("OfferRequest: json response has invalid item");
                }
            }
            return arrayList;
        } catch (Throwable unused2) {
            C12728v0.m46439a("OfferRequest: error occurred while parsing values from json response");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m46524a() {
        String id2 = MyTracker.getTrackerConfig().getId();
        if (TextUtils.isEmpty(id2)) {
            C12728v0.m46443b("OfferRequest: MyTracker hasn't been initialized yet, MyTracker.initTracker() should be called first");
            m46526a(this, this.f38465b, this.f38464a, (AbstractC12719t.b<String>) null);
        } else {
            m46526a(this, this.f38465b, this.f38464a, AbstractC12719t.m46420a(new C12754a(), null, false).mo46050a(m46529a(this.f38466c, id2)));
        }
    }

    /* renamed from: a */
    public static void m46526a(final OfferRequest offerRequest, Handler handler, final OnCompleteListener onCompleteListener, AbstractC12719t.b<String> bVar) {
        final String str;
        final List<Offer> list = null;
        if (bVar == null) {
            str = "MyTracker hasn't been initialized yet";
        } else if (bVar.m46424b()) {
            String strM46423a = bVar.m46423a();
            if (TextUtils.isEmpty(strM46423a)) {
                C12728v0.m46439a("OfferRequest: http response is empty ");
                str = "Empty response";
            } else {
                List<Offer> listM46523a = m46523a(strM46423a);
                if (listM46523a == null) {
                    C12728v0.m46439a("OfferRequest: error while parsing offers from response");
                    str = "Offers parsing error";
                } else {
                    list = listM46523a;
                    str = null;
                }
            }
        } else {
            C12728v0.m46439a("OfferRequest: http response is unsuccessful");
            str = "Unsuccessful response";
        }
        handler.post(new Runnable() { // from class: com.my.tracker.recsys.b
            @Override // java.lang.Runnable
            public final void run() {
                onCompleteListener.onComplete(offerRequest, list, str);
            }
        });
    }
}
