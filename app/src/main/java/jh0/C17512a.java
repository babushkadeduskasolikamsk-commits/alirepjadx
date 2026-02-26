package jh0;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.webkit.CookieManager;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import java.io.IOException;
import java.util.EnumSet;
import java.util.Map;
import java.util.TreeMap;
import kh0.AbstractC17770a;
import kh0.AbstractC17772c;
import kh0.AbstractC17773d;
import kh0.AbstractC17774e;
import kh0.C17771b;
import org.json.JSONException;
import org.json.JSONObject;
import ru.p590ok.android.sdk.OkAuthActivity;
import ru.p590ok.android.sdk.OkRequestMode;
import ru.p590ok.android.sdk.util.OkAuthType;

/* renamed from: jh0.a */
/* loaded from: classes6.dex */
public class C17512a {

    /* renamed from: l */
    public static C17512a f50585l;

    /* renamed from: a */
    public Context f50586a;

    /* renamed from: b */
    public final String f50587b;

    /* renamed from: c */
    public final String f50588c;

    /* renamed from: d */
    public String f50589d;

    /* renamed from: e */
    public String f50590e;

    /* renamed from: f */
    public String f50591f;

    /* renamed from: i */
    public final C17771b f50594i;

    /* renamed from: j */
    public boolean f50595j;

    /* renamed from: g */
    public String f50592g = "https://api.ok.ru/";

    /* renamed from: h */
    public String f50593h = "https://connect.ok.ru/";

    /* renamed from: k */
    public boolean f50596k = true;

    /* renamed from: jh0.a$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC17514c f50597a;

        /* renamed from: b */
        public final /* synthetic */ String f50598b;

        public a(InterfaceC17514c interfaceC17514c, String str) {
            this.f50597a = interfaceC17514c;
            this.f50598b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f50597a.onError(this.f50598b);
        }
    }

    /* renamed from: jh0.a$b */
    public class b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC17514c f50600a;

        /* renamed from: b */
        public final /* synthetic */ JSONObject f50601b;

        public b(InterfaceC17514c interfaceC17514c, JSONObject jSONObject) {
            this.f50600a = interfaceC17514c;
            this.f50601b = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f50600a.mo18879a(this.f50601b);
        }
    }

    /* renamed from: jh0.a$c */
    public class c extends AsyncTask {

        /* renamed from: a */
        public final /* synthetic */ String f50603a;

        /* renamed from: b */
        public final /* synthetic */ Map f50604b;

        /* renamed from: c */
        public final /* synthetic */ EnumSet f50605c;

        /* renamed from: d */
        public final /* synthetic */ InterfaceC17514c f50606d;

        public c(String str, Map map, EnumSet enumSet, InterfaceC17514c interfaceC17514c) {
            this.f50603a = str;
            this.f50604b = map;
            this.f50605c = enumSet;
            this.f50606d = interfaceC17514c;
        }

        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            C17512a.this.m57232o(this.f50603a, this.f50604b, this.f50605c, this.f50606d);
            return null;
        }
    }

    /* renamed from: jh0.a$d */
    public class d implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC17514c f50608a;

        public d(InterfaceC17514c interfaceC17514c) {
            this.f50608a = interfaceC17514c;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            try {
                String strM57231n = C17512a.this.m57231n("users.getLoggedInUser", null, null);
                if (strM57231n == null || strM57231n.length() <= 2 || !TextUtils.isDigitsOnly(strM57231n.substring(1, strM57231n.length() - 1))) {
                    try {
                        JSONObject jSONObject = new JSONObject(strM57231n);
                        if (jSONObject.has("error_msg")) {
                            C17512a.this.m57227j(this.f50608a, jSONObject.getString("error_msg"));
                            return;
                        }
                    } catch (JSONException unused) {
                    }
                    C17512a.this.m57227j(this.f50608a, strM57231n);
                    return;
                }
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put(InsAccessToken.ACCESS_TOKEN, C17512a.this.f50589d);
                    jSONObject2.put("session_secret_key", C17512a.this.f50590e);
                    jSONObject2.put("logged_in_user", strM57231n);
                } catch (JSONException unused2) {
                }
                C17512a.this.m57230m();
                C17512a.this.m57228k(this.f50608a, jSONObject2);
            } catch (IOException e11) {
                C17512a.this.m57227j(this.f50608a, e11.getMessage());
            }
        }
    }

    public C17512a(Context context, String str, String str2) {
        this.f50586a = context;
        this.f50587b = str;
        this.f50588c = str2;
        this.f50594i = new C17771b(context);
        this.f50589d = AbstractC17520i.m57242c(context);
        this.f50590e = AbstractC17520i.m57243d(context);
        this.f50591f = AbstractC17520i.m57241b(context);
    }

    /* renamed from: e */
    public static C17512a m57219e(Context context, String str, String str2) {
        if (str == null || str2 == null) {
            throw new IllegalArgumentException(context.getString(AbstractC17518g.f50631o));
        }
        if (f50585l == null) {
            f50585l = new C17512a(context.getApplicationContext(), str, str2);
        }
        return f50585l;
    }

    /* renamed from: h */
    public static C17512a m57220h() {
        C17512a c17512a = f50585l;
        if (c17512a != null) {
            return c17512a;
        }
        throw new IllegalStateException("No instance available. Odnoklassniki.createInstance() needs to be called before Odnoklassniki.getInstance()");
    }

    /* renamed from: b */
    public final void m57221b(InterfaceC17514c interfaceC17514c) {
        if (this.f50589d == null || this.f50590e == null) {
            m57227j(interfaceC17514c, this.f50586a.getString(AbstractC17518g.f50633q));
        } else {
            new Thread(new d(interfaceC17514c)).start();
        }
    }

    /* renamed from: c */
    public final void m57222c() {
        CookieManager.getInstance().removeAllCookies(null);
    }

    /* renamed from: d */
    public final void m57223d() {
        this.f50589d = null;
        this.f50590e = null;
        this.f50591f = null;
        AbstractC17520i.m57244e(this.f50586a);
        m57222c();
    }

    /* renamed from: f */
    public String m57224f() {
        return this.f50592g;
    }

    /* renamed from: g */
    public String m57225g() {
        return this.f50593h;
    }

    /* renamed from: i */
    public boolean m57226i(int i11) {
        return i11 == 22890;
    }

    /* renamed from: j */
    public final void m57227j(InterfaceC17514c interfaceC17514c, String str) {
        if (interfaceC17514c != null) {
            AbstractC17773d.m57922a(new a(interfaceC17514c, str));
        }
    }

    /* renamed from: k */
    public final void m57228k(InterfaceC17514c interfaceC17514c, JSONObject jSONObject) {
        if (interfaceC17514c != null) {
            AbstractC17773d.m57922a(new b(interfaceC17514c, jSONObject));
        }
    }

    /* renamed from: l */
    public boolean m57229l(int i11, int i12, Intent intent, InterfaceC17514c interfaceC17514c) throws JSONException {
        if (!m57226i(i11)) {
            return false;
        }
        if (intent == null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("activity_result", i12);
            } catch (JSONException unused) {
            }
            interfaceC17514c.onError(jSONObject.toString());
            return true;
        }
        String stringExtra = intent.getStringExtra(InsAccessToken.ACCESS_TOKEN);
        if (stringExtra == null) {
            String stringExtra2 = intent.getStringExtra("error");
            if (i12 == 3 && (interfaceC17514c instanceof InterfaceC17513b)) {
                ((InterfaceC17513b) interfaceC17514c).mo18880b(stringExtra2);
                return true;
            }
            interfaceC17514c.onError(stringExtra2);
            return true;
        }
        String stringExtra3 = intent.getStringExtra("session_secret_key");
        String stringExtra4 = intent.getStringExtra("refresh_token");
        long longExtra = intent.getLongExtra(InsAccessToken.EXPIRES_IN, 0L);
        this.f50589d = stringExtra;
        if (stringExtra3 == null) {
            stringExtra3 = stringExtra4;
        }
        this.f50590e = stringExtra3;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(InsAccessToken.ACCESS_TOKEN, this.f50589d);
            jSONObject2.put("session_secret_key", this.f50590e);
            if (longExtra > 0) {
                jSONObject2.put(InsAccessToken.EXPIRES_IN, longExtra);
            }
        } catch (JSONException unused2) {
        }
        m57230m();
        interfaceC17514c.mo18879a(jSONObject2);
        return true;
    }

    /* renamed from: m */
    public final void m57230m() {
        this.f50594i.m57901d();
    }

    /* renamed from: n */
    public final String m57231n(String str, Map map, EnumSet enumSet) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException(this.f50586a.getString(AbstractC17518g.f50617a));
        }
        if (enumSet == null) {
            enumSet = OkRequestMode.DEFAULT;
        }
        TreeMap treeMap = new TreeMap();
        if (map != null && !map.isEmpty()) {
            treeMap.putAll(map);
        }
        treeMap.put("application_key", this.f50588c);
        treeMap.put("method", str);
        if (!enumSet.contains(OkRequestMode.NO_PLATFORM_REPORTING)) {
            treeMap.put("platform", "ANDROID");
        }
        if (enumSet.contains(OkRequestMode.SDK_SESSION)) {
            if (TextUtils.isEmpty(this.f50591f)) {
                throw new IllegalArgumentException("SDK token is required for method call, have not forget to call sdkInit?");
            }
            treeMap.put("sdkToken", this.f50591f);
        }
        if (enumSet.contains(OkRequestMode.SIGNED)) {
            m57235r(treeMap);
            treeMap.put(InsAccessToken.ACCESS_TOKEN, this.f50589d);
        }
        return AbstractC17772c.m57918d(treeMap);
    }

    /* renamed from: o */
    public final boolean m57232o(String str, Map map, EnumSet enumSet, InterfaceC17514c interfaceC17514c) {
        try {
            String strM57231n = m57231n(str, map, enumSet);
            try {
                JSONObject jSONObject = new JSONObject(strM57231n);
                if (jSONObject.has("error_msg")) {
                    m57227j(interfaceC17514c, jSONObject.optString("error_msg"));
                    return false;
                }
                m57228k(interfaceC17514c, jSONObject);
                return true;
            } catch (JSONException unused) {
                m57228k(interfaceC17514c, AbstractC17774e.m57926a(IWaStat.KEY_VERIFY_RESULT, strM57231n));
                return true;
            }
        } catch (IOException e11) {
            m57227j(interfaceC17514c, AbstractC17774e.m57926a(UCCore.EVENT_EXCEPTION, e11.getMessage()).toString());
            return false;
        }
    }

    /* renamed from: p */
    public final AsyncTask m57233p(String str, Map map, EnumSet enumSet, InterfaceC17514c interfaceC17514c) {
        return new c(str, map, enumSet, interfaceC17514c).execute(new Void[0]);
    }

    /* renamed from: q */
    public final void m57234q(Activity activity, String str, OkAuthType okAuthType, String... strArr) {
        Intent intent = new Intent(activity, (Class<?>) OkAuthActivity.class);
        intent.putExtra("client_id", this.f50587b);
        intent.putExtra("application_key", this.f50588c);
        intent.putExtra("redirect_uri", str);
        intent.putExtra("auth_type", okAuthType);
        intent.putExtra("scopes", strArr);
        intent.putExtra("allowDebugOkSso", this.f50595j);
        activity.startActivityForResult(intent, 22890);
    }

    /* renamed from: r */
    public final void m57235r(Map map) {
        StringBuilder sb2 = new StringBuilder(100);
        for (Map.Entry entry : map.entrySet()) {
            sb2.append((String) entry.getKey());
            sb2.append("=");
            sb2.append((String) entry.getValue());
        }
        map.put("sig", AbstractC17770a.m57897a(sb2.toString() + this.f50590e));
    }
}
