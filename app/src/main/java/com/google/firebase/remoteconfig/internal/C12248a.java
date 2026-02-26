package com.google.firebase.remoteconfig.internal;

import com.alibaba.wireless.security.SecExceptionCode;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.AbstractC12240b;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException;
import com.google.firebase.remoteconfig.InterfaceC12241c;
import com.google.firebase.remoteconfig.internal.C12248a;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import f50.C14432e;
import i10.AbstractC15274l;
import i10.InterfaceC15256c;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;

/* renamed from: com.google.firebase.remoteconfig.internal.a */
/* loaded from: classes.dex */
public class C12248a {

    /* renamed from: a */
    public final Set f36773a;

    /* renamed from: b */
    public final HttpURLConnection f36774b;

    /* renamed from: c */
    public final ConfigFetchHandler f36775c;

    /* renamed from: d */
    public final C14432e f36776d;

    /* renamed from: e */
    public final InterfaceC12241c f36777e;

    /* renamed from: f */
    public final ScheduledExecutorService f36778f;

    /* renamed from: g */
    public final Random f36779g = new Random();

    /* renamed from: h */
    public boolean f36780h = false;

    /* renamed from: com.google.firebase.remoteconfig.internal.a$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ int f36781a;

        /* renamed from: b */
        public final /* synthetic */ long f36782b;

        public a(int i11, long j11) {
            this.f36781a = i11;
            this.f36782b = j11;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            C12248a.this.m44190d(this.f36781a, this.f36782b);
        }
    }

    public C12248a(HttpURLConnection httpURLConnection, ConfigFetchHandler configFetchHandler, C14432e c14432e, Set set, InterfaceC12241c interfaceC12241c, ScheduledExecutorService scheduledExecutorService) {
        this.f36774b = httpURLConnection;
        this.f36775c = configFetchHandler;
        this.f36776d = c14432e;
        this.f36773a = set;
        this.f36777e = interfaceC12241c;
        this.f36778f = scheduledExecutorService;
    }

    /* renamed from: a */
    public static /* synthetic */ Task m44186a(C12248a c12248a, Task task, Task task2, long j11, int i11, Task task3) throws JSONException {
        c12248a.getClass();
        if (!task.mo37733q()) {
            return AbstractC15274l.m53185d(new FirebaseRemoteConfigClientException("Failed to auto-fetch config update.", task.mo37728l()));
        }
        if (!task2.mo37733q()) {
            return AbstractC15274l.m53185d(new FirebaseRemoteConfigClientException("Failed to get activated config for auto-fetch", task2.mo37728l()));
        }
        ConfigFetchHandler.FetchResponse fetchResponse = (ConfigFetchHandler.FetchResponse) task.mo37729m();
        C12249b c12249bM44209a = (C12249b) task2.mo37729m();
        if (!m44187e(fetchResponse, j11).booleanValue()) {
            c12248a.m44188b(i11, j11);
            return AbstractC15274l.m53186e(null);
        }
        if (fetchResponse.m44170d() == null) {
            return AbstractC15274l.m53186e(null);
        }
        if (c12249bM44209a == null) {
            c12249bM44209a = C12249b.m44200l().m44209a();
        }
        Set setM44203f = c12249bM44209a.m44203f(fetchResponse.m44170d());
        if (setM44203f.isEmpty()) {
            return AbstractC15274l.m53186e(null);
        }
        c12248a.m44189c(AbstractC12240b.m44142a(setM44203f));
        return AbstractC15274l.m53186e(null);
    }

    /* renamed from: e */
    public static Boolean m44187e(ConfigFetchHandler.FetchResponse fetchResponse, long j11) {
        if (fetchResponse.m44170d() != null) {
            return Boolean.valueOf(fetchResponse.m44170d().m44208k() >= j11);
        }
        return Boolean.valueOf(fetchResponse.m44172f() == 1);
    }

    /* renamed from: b */
    public final void m44188b(int i11, long j11) {
        if (i11 == 0) {
            m44195j(new FirebaseRemoteConfigServerException("Unable to fetch the latest version of the template.", FirebaseRemoteConfigException.Code.CONFIG_UPDATE_NOT_FETCHED));
        } else {
            this.f36778f.schedule(new a(i11, j11), this.f36779g.nextInt(4), TimeUnit.SECONDS);
        }
    }

    /* renamed from: c */
    public final synchronized void m44189c(AbstractC12240b abstractC12240b) {
        Iterator it = this.f36773a.iterator();
        while (it.hasNext()) {
            ((InterfaceC12241c) it.next()).mo44138a(abstractC12240b);
        }
    }

    /* renamed from: d */
    public synchronized Task m44190d(int i11, final long j11) throws Throwable {
        final int i12 = i11 - 1;
        try {
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            final Task taskM44156n = this.f36775c.m44156n(ConfigFetchHandler.FetchType.REALTIME, 3 - i12);
            final Task taskM50834e = this.f36776d.m50834e();
            return AbstractC15274l.m53191j(taskM44156n, taskM50834e).mo37727k(this.f36778f, new InterfaceC15256c() { // from class: f50.a
                @Override // i10.InterfaceC15256c
                /* renamed from: a */
                public final Object mo34356a(Task task) {
                    return C12248a.m44186a(this.f42688a, taskM44156n, taskM50834e, j11, i12, task);
                }
            });
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003b, code lost:
    
        r4 = new org.json.JSONObject(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0044, code lost:
    
        if (r4.has("featureDisabled") == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004a, code lost:
    
        if (r4.getBoolean("featureDisabled") == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004c, code lost:
    
        r8.f36777e.mo44139b(new com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException("The server is temporarily unavailable. Try again in a few minutes.", com.google.firebase.remoteconfig.FirebaseRemoteConfigException.Code.CONFIG_UPDATE_UNAVAILABLE));
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0061, code lost:
    
        if (m44192g() == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0068, code lost:
    
        if (r4.has("latestTemplateVersionNumber") == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006a, code lost:
    
        r5 = r8.f36775c.m44160r();
        r3 = r4.getLong("latestTemplateVersionNumber");
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0076, code lost:
    
        if (r3 <= r5) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0078, code lost:
    
        m44188b(3, r3);
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m44191f(java.io.InputStream r9) throws org.json.JSONException, java.io.IOException {
        /*
            r8 = this;
            java.lang.String r0 = "latestTemplateVersionNumber"
            java.lang.String r1 = "featureDisabled"
            java.io.BufferedReader r2 = new java.io.BufferedReader
            java.io.InputStreamReader r3 = new java.io.InputStreamReader
            java.lang.String r4 = "utf-8"
            r3.<init>(r9, r4)
            r2.<init>(r3)
            java.lang.String r9 = ""
        L12:
            r3 = r9
        L13:
            java.lang.String r4 = r2.readLine()
            if (r4 == 0) goto L96
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r3)
            r5.append(r4)
            java.lang.String r3 = r5.toString()
            java.lang.String r5 = "}"
            boolean r4 = r4.contains(r5)
            if (r4 == 0) goto L13
            java.lang.String r3 = r8.m44194i(r3)
            boolean r4 = r3.isEmpty()
            if (r4 == 0) goto L3b
            goto L13
        L3b:
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: org.json.JSONException -> L5b
            r4.<init>(r3)     // Catch: org.json.JSONException -> L5b
            boolean r3 = r4.has(r1)     // Catch: org.json.JSONException -> L5b
            if (r3 == 0) goto L5d
            boolean r3 = r4.getBoolean(r1)     // Catch: org.json.JSONException -> L5b
            if (r3 == 0) goto L5d
            com.google.firebase.remoteconfig.c r3 = r8.f36777e     // Catch: org.json.JSONException -> L5b
            com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException r4 = new com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException     // Catch: org.json.JSONException -> L5b
            java.lang.String r5 = "The server is temporarily unavailable. Try again in a few minutes."
            com.google.firebase.remoteconfig.FirebaseRemoteConfigException$Code r6 = com.google.firebase.remoteconfig.FirebaseRemoteConfigException.Code.CONFIG_UPDATE_UNAVAILABLE     // Catch: org.json.JSONException -> L5b
            r4.<init>(r5, r6)     // Catch: org.json.JSONException -> L5b
            r3.mo44139b(r4)     // Catch: org.json.JSONException -> L5b
            goto L96
        L5b:
            r3 = move-exception
            goto L7d
        L5d:
            boolean r3 = r8.m44192g()     // Catch: org.json.JSONException -> L5b
            if (r3 == 0) goto L64
            goto L96
        L64:
            boolean r3 = r4.has(r0)     // Catch: org.json.JSONException -> L5b
            if (r3 == 0) goto L12
            com.google.firebase.remoteconfig.internal.ConfigFetchHandler r3 = r8.f36775c     // Catch: org.json.JSONException -> L5b
            long r5 = r3.m44160r()     // Catch: org.json.JSONException -> L5b
            long r3 = r4.getLong(r0)     // Catch: org.json.JSONException -> L5b
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 <= 0) goto L12
            r5 = 3
            r8.m44188b(r5, r3)     // Catch: org.json.JSONException -> L5b
            goto L12
        L7d:
            com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException r4 = new com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException
            java.lang.Throwable r5 = r3.getCause()
            com.google.firebase.remoteconfig.FirebaseRemoteConfigException$Code r6 = com.google.firebase.remoteconfig.FirebaseRemoteConfigException.Code.CONFIG_UPDATE_MESSAGE_INVALID
            java.lang.String r7 = "Unable to parse config update message."
            r4.<init>(r7, r5, r6)
            r8.m44195j(r4)
            java.lang.String r4 = "FirebaseRemoteConfig"
            java.lang.String r5 = "Unable to parse latest config update message."
            android.util.Log.e(r4, r5, r3)
            goto L12
        L96:
            r2.close()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.remoteconfig.internal.C12248a.m44191f(java.io.InputStream):void");
    }

    /* renamed from: g */
    public final synchronized boolean m44192g() {
        return this.f36773a.isEmpty();
    }

    /* renamed from: h */
    public void m44193h() throws IOException {
        HttpURLConnection httpURLConnection = this.f36774b;
        if (httpURLConnection == null) {
            return;
        }
        InputStream inputStream = null;
        try {
            try {
                inputStream = httpURLConnection.getInputStream();
                m44191f(inputStream);
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException unused) {
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (Throwable th2) {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th2;
            }
        } catch (IOException unused3) {
        }
    }

    /* renamed from: i */
    public final String m44194i(String str) {
        int iIndexOf = str.indexOf(SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE);
        int iLastIndexOf = str.lastIndexOf(SecExceptionCode.SEC_ERROR_INIT_PARSE_USER_CONFIG_ERROR);
        return (iIndexOf < 0 || iLastIndexOf < 0 || iIndexOf >= iLastIndexOf) ? "" : str.substring(iIndexOf, iLastIndexOf + 1);
    }

    /* renamed from: j */
    public final synchronized void m44195j(FirebaseRemoteConfigException firebaseRemoteConfigException) {
        Iterator it = this.f36773a.iterator();
        while (it.hasNext()) {
            ((InterfaceC12241c) it.next()).mo44139b(firebaseRemoteConfigException);
        }
    }

    /* renamed from: k */
    public void m44196k(boolean z11) {
        this.f36780h = z11;
    }
}
