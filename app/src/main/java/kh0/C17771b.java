package kh0;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: kh0.b */
/* loaded from: classes6.dex */
public class C17771b {

    /* renamed from: a */
    public final Queue f52763a = new ConcurrentLinkedQueue();

    /* renamed from: b */
    public final SharedPreferences f52764b;

    /* renamed from: kh0.b$b */
    public class b {

        /* renamed from: a */
        public String f52765a;

        /* renamed from: b */
        public String f52766b;

        /* renamed from: c */
        public String f52767c;

        /* renamed from: d */
        public int f52768d;

        public b() {
        }

        /* renamed from: i */
        public static /* synthetic */ int m57913i(b bVar) {
            int i11 = bVar.f52768d;
            bVar.f52768d = i11 + 1;
            return i11;
        }
    }

    /* renamed from: kh0.b$c */
    public class c extends AsyncTask {
        public c() {
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0088  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x009e A[SYNTHETIC] */
        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Void doInBackground(java.lang.Void... r5) {
            /*
                r4 = this;
                java.util.HashMap r5 = new java.util.HashMap
                r5.<init>()
            L5:
                kh0.b r0 = kh0.C17771b.this
                java.util.Queue r0 = kh0.C17771b.m57898a(r0)
                java.lang.Object r0 = r0.peek()
                kh0.b$b r0 = (kh0.C17771b.b) r0
                if (r0 == 0) goto La3
                r5.clear()
                java.lang.String r1 = "trx_id"
                java.lang.String r2 = kh0.C17771b.b.m57905a(r0)
                r5.put(r1, r2)
                java.lang.String r1 = "amount"
                java.lang.String r2 = kh0.C17771b.b.m57907c(r0)
                r5.put(r1, r2)
                java.lang.String r1 = "currency"
                java.lang.String r2 = kh0.C17771b.b.m57909e(r0)
                r5.put(r1, r2)
                jh0.a r1 = jh0.C17512a.m57220h()     // Catch: org.json.JSONException -> L5d java.io.IOException -> L5f
                java.lang.String r2 = "sdk.reportPayment"
                ru.ok.android.sdk.OkRequestMode r3 = ru.p590ok.android.sdk.OkRequestMode.SIGNED     // Catch: org.json.JSONException -> L5d java.io.IOException -> L5f
                java.util.EnumSet r3 = java.util.EnumSet.of(r3)     // Catch: org.json.JSONException -> L5d java.io.IOException -> L5f
                java.lang.String r1 = r1.m57231n(r2, r5, r3)     // Catch: org.json.JSONException -> L5d java.io.IOException -> L5f
                org.json.JSONObject r2 = new org.json.JSONObject     // Catch: org.json.JSONException -> L5d java.io.IOException -> L5f
                r2.<init>(r1)     // Catch: org.json.JSONException -> L5d java.io.IOException -> L5f
                java.lang.String r1 = "result"
                boolean r1 = r2.optBoolean(r1)     // Catch: org.json.JSONException -> L5d java.io.IOException -> L5f
                if (r1 == 0) goto L61
                kh0.b r1 = kh0.C17771b.this     // Catch: org.json.JSONException -> L5d java.io.IOException -> L5f
                java.util.Queue r1 = kh0.C17771b.m57898a(r1)     // Catch: org.json.JSONException -> L5d java.io.IOException -> L5f
                r1.remove()     // Catch: org.json.JSONException -> L5d java.io.IOException -> L5f
                kh0.b r1 = kh0.C17771b.this     // Catch: org.json.JSONException -> L5d java.io.IOException -> L5f
                kh0.C17771b.m57899b(r1)     // Catch: org.json.JSONException -> L5d java.io.IOException -> L5f
                goto L5
            L5d:
                r1 = move-exception
                goto L77
            L5f:
                r1 = move-exception
                goto L77
            L61:
                r2.toString()     // Catch: org.json.JSONException -> L5d java.io.IOException -> L5f
                java.lang.String r1 = "error_code"
                r3 = 0
                int r1 = r2.optInt(r1, r3)     // Catch: org.json.JSONException -> L5d java.io.IOException -> L5f
                r2 = 10
                if (r1 != r2) goto L7d
                java.lang.String r1 = "ok_android_sdk"
                java.lang.String r2 = "Did not you forgot to ask moderators for permission to access sdk.reportPayment?"
                android.util.Log.e(r1, r2)     // Catch: org.json.JSONException -> L5d java.io.IOException -> L5f
                goto L7d
            L77:
                r5.toString()
                r1.getMessage()
            L7d:
                kh0.C17771b.b.m57913i(r0)
                int r1 = kh0.C17771b.b.m57911g(r0)
                r2 = 20
                if (r1 <= r2) goto L9e
                r5.toString()
                kh0.C17771b.b.m57911g(r0)
                kh0.b r0 = kh0.C17771b.this
                java.util.Queue r0 = kh0.C17771b.m57898a(r0)
                r0.remove()
                kh0.b r0 = kh0.C17771b.this
                kh0.C17771b.m57899b(r0)
                goto L5
            L9e:
                kh0.b r5 = kh0.C17771b.this
                kh0.C17771b.m57899b(r5)
            La3:
                r5 = 0
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: kh0.C17771b.c.doInBackground(java.lang.Void[]):java.lang.Void");
        }
    }

    public C17771b(Context context) {
        this.f52764b = context.getSharedPreferences("ok.payment", 0);
    }

    /* renamed from: c */
    public final List m57900c(String str) throws JSONException {
        ArrayList arrayList = new ArrayList();
        if (str != null && !str.isEmpty()) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i11);
                    b bVar = new b();
                    bVar.f52765a = jSONObject.getString("id");
                    bVar.f52766b = jSONObject.getString("amount");
                    bVar.f52767c = jSONObject.getString("currency");
                    bVar.f52768d = jSONObject.optInt("tries");
                    arrayList.add(bVar);
                }
            } catch (JSONException e11) {
                Log.e("ok_android_sdk", "Reading TRX queue from " + str + ": " + e11.getMessage(), e11);
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    public void m57901d() {
        this.f52763a.clear();
        this.f52763a.addAll(m57900c(this.f52764b.getString("queue", null)));
        m57904g();
    }

    /* renamed from: e */
    public final void m57902e() {
        SharedPreferences.Editor editorEdit = this.f52764b.edit();
        editorEdit.putString("queue", m57903f());
        editorEdit.apply();
    }

    /* renamed from: f */
    public final String m57903f() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        try {
            for (b bVar : this.f52763a) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", bVar.f52765a);
                jSONObject.put("amount", bVar.f52766b);
                jSONObject.put("currency", bVar.f52767c);
                if (bVar.f52768d > 0) {
                    jSONObject.put("tries", bVar.f52768d);
                }
                jSONArray.put(jSONObject);
            }
        } catch (JSONException e11) {
            Log.e("ok_android_sdk", "Writing transactions queue: " + e11.getMessage(), e11);
        }
        return jSONArray.toString();
    }

    /* renamed from: g */
    public final void m57904g() {
        if (this.f52763a.isEmpty()) {
            return;
        }
        new c().execute(new Void[0]);
    }
}
