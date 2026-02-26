package android.taobao.windvane.jsbridge.api;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.AsyncTask;
import android.provider.ContactsContract;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.text.TextUtils;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p028b0.AbstractC3127a;
import p142d0.C13871d;
import p173e0.C14105c;
import p235g0.AbstractC14671l;

/* loaded from: classes.dex */
public class WVContacts extends WVApiPlugin {
    private static final String KEY_NAME = "name";
    private static final String KEY_PHONE = "phone";
    private static final String[] PHONES_PROJECTION = {"display_name", "data1"};
    private static final String TAG = "WVContacts";
    private WVCallBackContext mCallback = null;

    /* renamed from: android.taobao.windvane.jsbridge.api.WVContacts$a */
    /* loaded from: classes3.dex */
    public class RunnableC0372a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ WVCallBackContext f1001a;

        public RunnableC0372a(WVCallBackContext wVCallBackContext) {
            this.f1001a = wVCallBackContext;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            WVResult wVResult = new WVResult();
            wVResult.addData("msg", "NO_PERMISSION");
            this.f1001a.error(wVResult);
        }
    }

    /* renamed from: android.taobao.windvane.jsbridge.api.WVContacts$b */
    /* loaded from: classes3.dex */
    public class RunnableC0373b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f1003a;

        /* renamed from: b */
        public final /* synthetic */ WVCallBackContext f1004b;

        /* renamed from: android.taobao.windvane.jsbridge.api.WVContacts$b$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC0373b runnableC0373b = RunnableC0373b.this;
                WVContacts.this.choose(runnableC0373b.f1003a, runnableC0373b.f1004b);
            }
        }

        public RunnableC0373b(String str, WVCallBackContext wVCallBackContext) {
            this.f1003a = str;
            this.f1004b = wVCallBackContext;
        }

        @Override // java.lang.Runnable
        public void run() {
            C14105c.m49823d().m49824a(new a());
        }
    }

    /* renamed from: android.taobao.windvane.jsbridge.api.WVContacts$c */
    /* loaded from: classes3.dex */
    public class RunnableC0374c implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ WVCallBackContext f1007a;

        public RunnableC0374c(WVCallBackContext wVCallBackContext) {
            this.f1007a = wVCallBackContext;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            WVResult wVResult = new WVResult();
            wVResult.addData("msg", "NO_PERMISSION");
            this.f1007a.error(wVResult);
        }
    }

    /* renamed from: android.taobao.windvane.jsbridge.api.WVContacts$d */
    /* loaded from: classes3.dex */
    public class RunnableC0375d implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f1009a;

        /* renamed from: b */
        public final /* synthetic */ WVCallBackContext f1010b;

        /* renamed from: android.taobao.windvane.jsbridge.api.WVContacts$d$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                RunnableC0375d runnableC0375d = RunnableC0375d.this;
                WVContacts.this.find(runnableC0375d.f1009a, runnableC0375d.f1010b);
            }
        }

        public RunnableC0375d(String str, WVCallBackContext wVCallBackContext) {
            this.f1009a = str;
            this.f1010b = wVCallBackContext;
        }

        @Override // java.lang.Runnable
        public void run() {
            C14105c.m49823d().m49824a(new a());
        }
    }

    /* renamed from: android.taobao.windvane.jsbridge.api.WVContacts$e */
    /* loaded from: classes3.dex */
    public class RunnableC0376e implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ WVCallBackContext f1013a;

        public RunnableC0376e(WVCallBackContext wVCallBackContext) {
            this.f1013a = wVCallBackContext;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException {
            WVResult wVResult = new WVResult();
            wVResult.addData("msg", "NO_PERMISSION");
            this.f1013a.error(wVResult);
        }
    }

    /* renamed from: android.taobao.windvane.jsbridge.api.WVContacts$f */
    /* loaded from: classes3.dex */
    public class RunnableC0377f implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ WVCallBackContext f1015a;

        /* renamed from: android.taobao.windvane.jsbridge.api.WVContacts$f$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RunnableC0377f runnableC0377f = RunnableC0377f.this;
                WVContacts.this.authStatus(runnableC0377f.f1015a);
            }
        }

        public RunnableC0377f(WVCallBackContext wVCallBackContext) {
            this.f1015a = wVCallBackContext;
        }

        @Override // java.lang.Runnable
        public void run() {
            C14105c.m49823d().m49824a(new a());
        }
    }

    /* renamed from: android.taobao.windvane.jsbridge.api.WVContacts$g */
    /* loaded from: classes3.dex */
    public class AsyncTaskC0378g extends AsyncTask {

        /* renamed from: a */
        public final /* synthetic */ WVCallBackContext f1018a;

        public AsyncTaskC0378g(WVCallBackContext wVCallBackContext) {
            this.f1018a = wVCallBackContext;
        }

        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) throws JSONException {
            Cursor cursorQuery;
            WVResult wVResult = new WVResult();
            try {
                cursorQuery = ((WVApiPlugin) WVContacts.this).mContext.getContentResolver().query(Uri.parse("content://com.android.contacts/contacts"), new String[]{"_id"}, null, null, null);
            } catch (Exception unused) {
                cursorQuery = null;
            }
            if (cursorQuery == null) {
                wVResult.addData("isAuthed", "0");
            } else {
                wVResult.addData("isAuthed", "1");
            }
            this.f1018a.success(wVResult);
            if (cursorQuery != null) {
                try {
                    cursorQuery.close();
                } catch (Exception unused2) {
                }
            }
            return null;
        }
    }

    /* renamed from: android.taobao.windvane.jsbridge.api.WVContacts$h */
    /* loaded from: classes3.dex */
    public class C0379h {

        /* renamed from: a */
        public String f1020a;

        /* renamed from: b */
        public String f1021b;

        public C0379h() {
        }

        public /* synthetic */ C0379h(WVContacts wVContacts, RunnableC0372a runnableC0372a) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void authStatus(WVCallBackContext wVCallBackContext) {
        new AsyncTaskC0378g(wVCallBackContext).execute(new Void[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void choose(String str, WVCallBackContext wVCallBackContext) {
        this.mCallback = wVCallBackContext;
        Intent intent = new Intent("android.intent.action.PICK", ContactsContract.CommonDataKinds.Phone.CONTENT_URI);
        Context context = this.mContext;
        if (context instanceof Activity) {
            try {
                ((Activity) context).startActivityForResult(intent, 4003);
            } catch (Exception e11) {
                AbstractC14671l.m51722d("WVContacts", "open pick activity fail, " + e11.getMessage());
                wVCallBackContext.error();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void find(java.lang.String r9, android.taobao.windvane.jsbridge.WVCallBackContext r10) throws java.lang.Throwable {
        /*
            r8 = this;
            java.lang.String r0 = "phone"
            java.lang.String r1 = "name"
            java.lang.String r2 = "WVContacts"
            r3 = 0
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: org.json.JSONException -> L1d
            r4.<init>(r9)     // Catch: org.json.JSONException -> L1d
            java.lang.String r5 = "filter"
            org.json.JSONObject r4 = r4.optJSONObject(r5)     // Catch: org.json.JSONException -> L1d
            if (r4 == 0) goto L1f
            java.lang.String r5 = r4.optString(r1)     // Catch: org.json.JSONException -> L1d
            java.lang.String r9 = r4.optString(r0)     // Catch: org.json.JSONException -> L22
            goto L37
        L1d:
            r5 = r3
            goto L22
        L1f:
            r9 = r3
            r5 = r9
            goto L37
        L22:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r6 = "find contacts when parse params to JSON error, params="
            r4.append(r6)
            r4.append(r9)
            java.lang.String r9 = r4.toString()
            p235g0.AbstractC14671l.m51722d(r2, r9)
            r9 = r3
        L37:
            java.util.List r9 = r8.getPhoneContacts(r3, r5, r9)
            if (r9 != 0) goto L4b
            java.lang.String r9 = "find contacts failed"
            p235g0.AbstractC14671l.m51739u(r2, r9)
            android.taobao.windvane.jsbridge.WVResult r9 = new android.taobao.windvane.jsbridge.WVResult
            r9.<init>()
            r10.error(r9)
            return
        L4b:
            android.taobao.windvane.jsbridge.WVResult r3 = new android.taobao.windvane.jsbridge.WVResult
            r3.<init>()
            org.json.JSONArray r4 = new org.json.JSONArray
            r4.<init>()
            java.util.Iterator r9 = r9.iterator()     // Catch: org.json.JSONException -> L78
        L59:
            boolean r5 = r9.hasNext()     // Catch: org.json.JSONException -> L78
            if (r5 == 0) goto L91
            java.lang.Object r5 = r9.next()     // Catch: org.json.JSONException -> L78
            android.taobao.windvane.jsbridge.api.WVContacts$h r5 = (android.taobao.windvane.jsbridge.api.WVContacts.C0379h) r5     // Catch: org.json.JSONException -> L78
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: org.json.JSONException -> L78
            r6.<init>()     // Catch: org.json.JSONException -> L78
            java.lang.String r7 = r5.f1020a     // Catch: org.json.JSONException -> L78
            r6.put(r1, r7)     // Catch: org.json.JSONException -> L78
            java.lang.String r5 = r5.f1021b     // Catch: org.json.JSONException -> L78
            r6.put(r0, r5)     // Catch: org.json.JSONException -> L78
            r4.put(r6)     // Catch: org.json.JSONException -> L78
            goto L59
        L78:
            r9 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "put contacts error, "
            r0.append(r1)
            java.lang.String r9 = r9.getMessage()
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            p235g0.AbstractC14671l.m51722d(r2, r9)
        L91:
            java.lang.String r9 = "contacts"
            r3.addData(r9, r4)
            r10.success(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.taobao.windvane.jsbridge.api.WVContacts.find(java.lang.String, android.taobao.windvane.jsbridge.WVCallBackContext):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0146 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.util.List<android.taobao.windvane.jsbridge.api.WVContacts.C0379h> getPhoneContacts(java.lang.String r12, java.lang.String r13, java.lang.String r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 336
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.taobao.windvane.jsbridge.api.WVContacts.getPhoneContacts(java.lang.String, java.lang.String, java.lang.String):java.util.List");
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        boolean zOptBoolean;
        if ("choose".equals(str)) {
            AbstractC3127a.m14571b(this.mContext, new String[]{"android.permission.READ_CONTACTS"}).m14582h(new RunnableC0373b(str2, wVCallBackContext)).m14581g(new RunnableC0372a(wVCallBackContext)).m14578d();
        } else if ("find".equals(str)) {
            AbstractC3127a.m14571b(this.mContext, new String[]{"android.permission.READ_CONTACTS"}).m14582h(new RunnableC0375d(str2, wVCallBackContext)).m14581g(new RunnableC0374c(wVCallBackContext)).m14578d();
        } else {
            if (!"authStatus".equals(str)) {
                return false;
            }
            try {
                zOptBoolean = new JSONObject(str2).optBoolean("autoAskAuth", true);
            } catch (JSONException unused) {
                AbstractC14671l.m51722d("WVContacts", "authStatus when parse params to JSON error, params=" + str2);
                zOptBoolean = true;
            }
            if (!zOptBoolean) {
                authStatus(wVCallBackContext);
                C13871d.m49175c().m49178d(3014);
                return true;
            }
            AbstractC3127a.m14571b(this.mContext, new String[]{"android.permission.READ_CONTACTS"}).m14582h(new RunnableC0377f(wVCallBackContext)).m14581g(new RunnableC0376e(wVCallBackContext)).m14578d();
        }
        C13871d.m49175c().m49178d(3014);
        return true;
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public void onActivityResult(int i11, int i12, Intent intent) throws Throwable {
        Uri data;
        if (i11 != 4003 || this.mCallback == null) {
            return;
        }
        if (i12 == -1) {
            if (intent == null || (data = intent.getData()) == null) {
                AbstractC14671l.m51739u("WVContacts", "contact data is null");
                return;
            }
            String lastPathSegment = data.getLastPathSegment();
            if (!TextUtils.isEmpty(lastPathSegment)) {
                List<C0379h> phoneContacts = getPhoneContacts(lastPathSegment, null, null);
                if (phoneContacts == null || phoneContacts.isEmpty()) {
                    AbstractC14671l.m51739u("WVContacts", "contact result is empty");
                    this.mCallback.error(new WVResult());
                    return;
                }
                C0379h c0379h = phoneContacts.get(0);
                if (!TextUtils.isEmpty(c0379h.f1021b)) {
                    WVResult wVResult = new WVResult();
                    wVResult.addData("name", c0379h.f1020a);
                    wVResult.addData("phone", c0379h.f1021b);
                    this.mCallback.success(wVResult);
                    return;
                }
            }
        }
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51719a("WVContacts", "choose contact failed");
        }
        this.mCallback.error(new WVResult());
    }
}
