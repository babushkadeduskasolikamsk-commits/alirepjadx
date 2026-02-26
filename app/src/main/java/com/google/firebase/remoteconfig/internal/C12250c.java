package com.google.firebase.remoteconfig.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import com.google.android.gms.tasks.Task;
import com.google.firebase.C12096f;
import com.google.firebase.remoteconfig.AbstractC12240b;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.InterfaceC12241c;
import com.google.firebase.remoteconfig.internal.C12250c;
import com.taobao.accs.common.Constants;
import com.taobao.orange.OConstant;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import f50.C14432e;
import i10.AbstractC15274l;
import i10.InterfaceC15256c;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import l40.AbstractC18862k;
import l40.InterfaceC18858g;
import n00.AbstractC19267a;
import n00.AbstractC19277k;
import n00.C19275i;
import n00.InterfaceC19272f;
import org.json.JSONObject;

/* renamed from: com.google.firebase.remoteconfig.internal.c */
/* loaded from: classes.dex */
public class C12250c {

    /* renamed from: t */
    public static final int[] f36798t = {2, 4, 8, 16, 32, 64, 128, 256};

    /* renamed from: u */
    public static final Pattern f36799u = Pattern.compile("^[^:]+:([0-9]+):(android|ios|web):([0-9a-f]+)");

    /* renamed from: a */
    public final Set f36800a;

    /* renamed from: c */
    public int f36802c;

    /* renamed from: f */
    public HttpURLConnection f36805f;

    /* renamed from: g */
    public C12248a f36806g;

    /* renamed from: i */
    public final ScheduledExecutorService f36808i;

    /* renamed from: j */
    public final ConfigFetchHandler f36809j;

    /* renamed from: k */
    public final C12096f f36810k;

    /* renamed from: l */
    public final InterfaceC18858g f36811l;

    /* renamed from: m */
    public C14432e f36812m;

    /* renamed from: n */
    public final Context f36813n;

    /* renamed from: o */
    public final String f36814o;

    /* renamed from: r */
    public final C12251d f36817r;

    /* renamed from: h */
    public final int f36807h = 8;

    /* renamed from: b */
    public boolean f36801b = false;

    /* renamed from: p */
    public final Random f36815p = new Random();

    /* renamed from: q */
    public final InterfaceC19272f f36816q = C19275i.m61918b();

    /* renamed from: d */
    public boolean f36803d = false;

    /* renamed from: e */
    public boolean f36804e = false;

    /* renamed from: s */
    public final Object f36818s = new Object();

    /* renamed from: com.google.firebase.remoteconfig.internal.c$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C12250c.this.m44225e();
        }
    }

    /* renamed from: com.google.firebase.remoteconfig.internal.c$b */
    public class b implements InterfaceC12241c {
        public b() {
        }

        @Override // com.google.firebase.remoteconfig.InterfaceC12241c
        /* renamed from: a */
        public void mo44138a(AbstractC12240b abstractC12240b) {
        }

        @Override // com.google.firebase.remoteconfig.InterfaceC12241c
        /* renamed from: b */
        public void mo44139b(FirebaseRemoteConfigException firebaseRemoteConfigException) {
            C12250c.this.m44232l();
            C12250c.this.m44240u(firebaseRemoteConfigException);
        }
    }

    public C12250c(C12096f c12096f, InterfaceC18858g interfaceC18858g, ConfigFetchHandler configFetchHandler, C14432e c14432e, Context context, String str, Set set, C12251d c12251d, ScheduledExecutorService scheduledExecutorService) {
        this.f36800a = set;
        this.f36808i = scheduledExecutorService;
        this.f36802c = Math.max(8 - c12251d.m44255j().m44268b(), 1);
        this.f36810k = c12096f;
        this.f36809j = configFetchHandler;
        this.f36811l = interfaceC18858g;
        this.f36812m = c14432e;
        this.f36813n = context;
        this.f36814o = str;
        this.f36817r = c12251d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bc A[Catch: all -> 0x0044, TRY_LEAVE, TryCatch #2 {all -> 0x0044, blocks: (B:9:0x0030, B:42:0x00b8, B:44:0x00bc), top: B:83:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0177  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ com.google.android.gms.tasks.Task m44216a(com.google.firebase.remoteconfig.internal.C12250c r10, com.google.android.gms.tasks.Task r11, com.google.android.gms.tasks.Task r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 379
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.remoteconfig.internal.C12250c.m44216a(com.google.firebase.remoteconfig.internal.c, com.google.android.gms.tasks.Task, com.google.android.gms.tasks.Task):com.google.android.gms.tasks.Task");
    }

    /* renamed from: b */
    public static /* synthetic */ Task m44217b(C12250c c12250c, Task task, Task task2, Task task3) {
        c12250c.getClass();
        if (!task.mo37733q()) {
            return AbstractC15274l.m53185d(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation auth token for config update listener connection.", task.mo37728l()));
        }
        if (!task2.mo37733q()) {
            return AbstractC15274l.m53185d(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation ID for config update listener connection.", task2.mo37728l()));
        }
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) c12250c.m44236q().openConnection();
            c12250c.m44221A(httpURLConnection, (String) task2.mo37729m(), ((AbstractC18862k) task.mo37729m()).mo60579b());
            return AbstractC15274l.m53186e(httpURLConnection);
        } catch (IOException e11) {
            return AbstractC15274l.m53185d(new FirebaseRemoteConfigClientException("Failed to open HTTP stream connection", e11));
        }
    }

    /* renamed from: m */
    public static String m44220m(String str) {
        Matcher matcher = f36799u.matcher(str);
        if (matcher.matches()) {
            return matcher.group(1);
        }
        return null;
    }

    /* renamed from: A */
    public void m44221A(HttpURLConnection httpURLConnection, String str, String str2) throws IOException {
        httpURLConnection.setRequestMethod("POST");
        m44243x(httpURLConnection, str2);
        byte[] bytes = m44231k(str).toString().getBytes(OConstant.UTF_8);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
        bufferedOutputStream.write(bytes);
        bufferedOutputStream.flush();
        bufferedOutputStream.close();
    }

    /* renamed from: B */
    public synchronized C12248a m44222B(HttpURLConnection httpURLConnection) {
        return new C12248a(httpURLConnection, this.f36809j, this.f36812m, this.f36800a, new b(), this.f36808i);
    }

    /* renamed from: C */
    public void m44223C() {
        m44238s(0L);
    }

    /* renamed from: D */
    public final void m44224D(Date date) {
        int iM44268b = this.f36817r.m44255j().m44268b() + 1;
        this.f36817r.m44261p(iM44268b, new Date(date.getTime() + m44234o(iM44268b)));
    }

    /* renamed from: e */
    public void m44225e() {
        if (m44227g()) {
            if (new Date(this.f36816q.currentTimeMillis()).before(this.f36817r.m44255j().m44267a())) {
                m44242w();
            } else {
                final Task taskM44230j = m44230j();
                AbstractC15274l.m53191j(taskM44230j).mo37725i(this.f36808i, new InterfaceC15256c() { // from class: f50.n
                    @Override // i10.InterfaceC15256c
                    /* renamed from: a */
                    public final Object mo34356a(Task task) {
                        return C12250c.m44216a(this.f42740a, taskM44230j, task);
                    }
                });
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0019  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized boolean m44226f() {
        /*
            r1 = this;
            monitor-enter(r1)
            java.util.Set r0 = r1.f36800a     // Catch: java.lang.Throwable -> L17
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L19
            boolean r0 = r1.f36801b     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L19
            boolean r0 = r1.f36803d     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L19
            boolean r0 = r1.f36804e     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L19
            r0 = 1
            goto L1a
        L17:
            r0 = move-exception
            goto L1c
        L19:
            r0 = 0
        L1a:
            monitor-exit(r1)
            return r0
        L1c:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L17
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.remoteconfig.internal.C12250c.m44226f():boolean");
    }

    /* renamed from: g */
    public final synchronized boolean m44227g() {
        boolean zM44226f;
        zM44226f = m44226f();
        if (zM44226f) {
            m44244y(true);
        }
        return zM44226f;
    }

    /* renamed from: h */
    public final void m44228h(InputStream inputStream) throws IOException {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: i */
    public void m44229i(InputStream inputStream, InputStream inputStream2) throws IOException {
        HttpURLConnection httpURLConnection = this.f36805f;
        if (httpURLConnection != null && !this.f36804e) {
            httpURLConnection.disconnect();
        }
        m44228h(inputStream);
        m44228h(inputStream2);
    }

    /* renamed from: j */
    public Task m44230j() {
        final Task taskMo43530a = this.f36811l.mo43530a(false);
        final Task id2 = this.f36811l.getId();
        return AbstractC15274l.m53191j(taskMo43530a, id2).mo37727k(this.f36808i, new InterfaceC15256c() { // from class: f50.o
            @Override // i10.InterfaceC15256c
            /* renamed from: a */
            public final Object mo34356a(Task task) {
                return C12250c.m44217b(this.f42742a, taskMo43530a, id2, task);
            }
        });
    }

    /* renamed from: k */
    public final JSONObject m44231k(String str) {
        HashMap map = new HashMap();
        map.put("project", m44220m(this.f36810k.m43500p().m43628c()));
        map.put("namespace", this.f36814o);
        map.put("lastKnownVersionNumber", Long.toString(this.f36809j.m44160r()));
        map.put("appId", this.f36810k.m43500p().m43628c());
        map.put(Constants.KEY_SDK_VERSION, "22.1.2");
        map.put("appInstanceId", str);
        return new JSONObject(map);
    }

    /* renamed from: l */
    public final synchronized void m44232l() {
        this.f36803d = true;
    }

    /* renamed from: n */
    public final String m44233n() {
        try {
            Context context = this.f36813n;
            byte[] bArrM61898a = AbstractC19267a.m61898a(context, context.getPackageName());
            if (bArrM61898a != null) {
                return AbstractC19277k.m61928b(bArrM61898a, false);
            }
            Log.e("FirebaseRemoteConfig", "Could not get fingerprint hash for package: " + this.f36813n.getPackageName());
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            this.f36813n.getPackageName();
            return null;
        }
    }

    /* renamed from: o */
    public final long m44234o(int i11) {
        int length = f36798t.length;
        if (i11 >= length) {
            i11 = length;
        }
        return (TimeUnit.MINUTES.toMillis(r0[i11 - 1]) / 2) + this.f36815p.nextInt((int) r0);
    }

    /* renamed from: p */
    public final String m44235p(String str) {
        return String.format("https://firebaseremoteconfigrealtime.googleapis.com/v1/projects/%s/namespaces/%s:streamFetchInvalidations", m44220m(this.f36810k.m43500p().m43628c()), str);
    }

    /* renamed from: q */
    public final URL m44236q() {
        try {
            return new URL(m44235p(this.f36814o));
        } catch (MalformedURLException unused) {
            Log.e("FirebaseRemoteConfig", "URL is malformed");
            return null;
        }
    }

    /* renamed from: r */
    public final boolean m44237r(int i11) {
        return i11 == 408 || i11 == 429 || i11 == 502 || i11 == 503 || i11 == 504;
    }

    /* renamed from: s */
    public final synchronized void m44238s(long j11) {
        try {
            if (m44226f()) {
                int i11 = this.f36802c;
                if (i11 > 0) {
                    this.f36802c = i11 - 1;
                    this.f36808i.schedule(new a(), j11, TimeUnit.MILLISECONDS);
                } else if (!this.f36804e) {
                    m44240u(new FirebaseRemoteConfigClientException("Unable to connect to the server. Check your connection and try again.", FirebaseRemoteConfigException.Code.CONFIG_UPDATE_STREAM_ERROR));
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: t */
    public final String m44239t(InputStream inputStream) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb2.append(line);
            }
        } catch (IOException unused) {
            if (sb2.length() == 0) {
                return "Unable to connect to the server, access is forbidden. HTTP status code: 403";
            }
        }
        return sb2.toString();
    }

    /* renamed from: u */
    public final synchronized void m44240u(FirebaseRemoteConfigException firebaseRemoteConfigException) {
        Iterator it = this.f36800a.iterator();
        while (it.hasNext()) {
            ((InterfaceC12241c) it.next()).mo44139b(firebaseRemoteConfigException);
        }
    }

    /* renamed from: v */
    public final synchronized void m44241v() {
        this.f36802c = 8;
    }

    /* renamed from: w */
    public synchronized void m44242w() {
        m44238s(Math.max(0L, this.f36817r.m44255j().m44267a().getTime() - new Date(this.f36816q.currentTimeMillis()).getTime()));
    }

    /* renamed from: x */
    public final void m44243x(HttpURLConnection httpURLConnection, String str) {
        httpURLConnection.setRequestProperty("X-Goog-Firebase-Installations-Auth", str);
        httpURLConnection.setRequestProperty("X-Goog-Api-Key", this.f36810k.m43500p().m43627b());
        httpURLConnection.setRequestProperty("X-Android-Package", this.f36813n.getPackageName());
        httpURLConnection.setRequestProperty("X-Android-Cert", m44233n());
        httpURLConnection.setRequestProperty("X-Google-GFE-Can-Retry", "yes");
        httpURLConnection.setRequestProperty("X-Accept-Response-Streaming", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        httpURLConnection.setRequestProperty("Content-Type", MimeType.JSON);
        httpURLConnection.setRequestProperty("Accept", MimeType.JSON);
    }

    /* renamed from: y */
    public final synchronized void m44244y(boolean z11) {
        this.f36801b = z11;
    }

    /* renamed from: z */
    public void m44245z(boolean z11) {
        HttpURLConnection httpURLConnection;
        synchronized (this.f36818s) {
            try {
                this.f36804e = z11;
                C12248a c12248a = this.f36806g;
                if (c12248a != null) {
                    c12248a.m44196k(z11);
                }
                if (Build.VERSION.SDK_INT >= 26 && z11 && (httpURLConnection = this.f36805f) != null) {
                    httpURLConnection.disconnect();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
