package com.google.firebase.remoteconfig.internal;

import android.text.format.DateUtils;
import com.alibaba.wireless.security.SecExceptionCode;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigFetchThrottledException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException;
import com.google.firebase.remoteconfig.internal.C12251d;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import f50.C14432e;
import i10.AbstractC15274l;
import i10.InterfaceC15256c;
import i10.InterfaceC15268i;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import k40.InterfaceC17676b;
import l40.AbstractC18862k;
import l40.InterfaceC18858g;
import n00.InterfaceC19272f;
import p30.InterfaceC20048a;

/* loaded from: classes.dex */
public class ConfigFetchHandler {

    /* renamed from: j */
    public static final long f36750j = TimeUnit.HOURS.toSeconds(12);

    /* renamed from: k */
    public static final int[] f36751k = {2, 4, 8, 16, 32, 64, 128, 256};

    /* renamed from: a */
    public final InterfaceC18858g f36752a;

    /* renamed from: b */
    public final InterfaceC17676b f36753b;

    /* renamed from: c */
    public final Executor f36754c;

    /* renamed from: d */
    public final InterfaceC19272f f36755d;

    /* renamed from: e */
    public final Random f36756e;

    /* renamed from: f */
    public final C14432e f36757f;

    /* renamed from: g */
    public final ConfigFetchHttpClient f36758g;

    /* renamed from: h */
    public final C12251d f36759h;

    /* renamed from: i */
    public final Map f36760i;

    public static class FetchResponse {

        /* renamed from: a */
        public final Date f36761a;

        /* renamed from: b */
        public final int f36762b;

        /* renamed from: c */
        public final C12249b f36763c;

        /* renamed from: d */
        public final String f36764d;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes5.dex */
        public @interface Status {
        }

        public FetchResponse(Date date, int i11, C12249b c12249b, String str) {
            this.f36761a = date;
            this.f36762b = i11;
            this.f36763c = c12249b;
            this.f36764d = str;
        }

        /* renamed from: a */
        public static FetchResponse m44167a(Date date, C12249b c12249b) {
            return new FetchResponse(date, 1, c12249b, null);
        }

        /* renamed from: b */
        public static FetchResponse m44168b(C12249b c12249b, String str) {
            return new FetchResponse(c12249b.m44205h(), 0, c12249b, str);
        }

        /* renamed from: c */
        public static FetchResponse m44169c(Date date) {
            return new FetchResponse(date, 2, null, null);
        }

        /* renamed from: d */
        public C12249b m44170d() {
            return this.f36763c;
        }

        /* renamed from: e */
        public String m44171e() {
            return this.f36764d;
        }

        /* renamed from: f */
        public int m44172f() {
            return this.f36762b;
        }
    }

    public enum FetchType {
        BASE("BASE"),
        REALTIME("REALTIME");

        private final String value;

        FetchType(String str) {
            this.value = str;
        }

        public String getValue() {
            return this.value;
        }
    }

    public ConfigFetchHandler(InterfaceC18858g interfaceC18858g, InterfaceC17676b interfaceC17676b, Executor executor, InterfaceC19272f interfaceC19272f, Random random, C14432e c14432e, ConfigFetchHttpClient configFetchHttpClient, C12251d c12251d, Map map) {
        this.f36752a = interfaceC18858g;
        this.f36753b = interfaceC17676b;
        this.f36754c = executor;
        this.f36755d = interfaceC19272f;
        this.f36756e = random;
        this.f36757f = c14432e;
        this.f36758g = configFetchHttpClient;
        this.f36759h = c12251d;
        this.f36760i = map;
    }

    /* renamed from: a */
    public static /* synthetic */ Task m44143a(ConfigFetchHandler configFetchHandler, Task task, Task task2, Date date, Map map, Task task3) {
        configFetchHandler.getClass();
        return !task.mo37733q() ? AbstractC15274l.m53185d(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation ID for fetch.", task.mo37728l())) : !task2.mo37733q() ? AbstractC15274l.m53185d(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation auth token for fetch.", task2.mo37728l())) : configFetchHandler.m44154l((String) task.mo37729m(), ((AbstractC18862k) task2.mo37729m()).mo60579b(), date, map);
    }

    /* renamed from: c */
    public static /* synthetic */ Task m44145c(ConfigFetchHandler configFetchHandler, Date date, Task task) {
        configFetchHandler.m44166x(task, date);
        return task;
    }

    /* renamed from: f */
    public final boolean m44148f(long j11, Date date) {
        Date dateM44252g = this.f36759h.m44252g();
        if (dateM44252g.equals(C12251d.f36821f)) {
            return false;
        }
        return date.before(new Date(dateM44252g.getTime() + TimeUnit.SECONDS.toMillis(j11)));
    }

    /* renamed from: g */
    public final FirebaseRemoteConfigServerException m44149g(FirebaseRemoteConfigServerException firebaseRemoteConfigServerException) throws FirebaseRemoteConfigClientException {
        String str;
        int httpStatusCode = firebaseRemoteConfigServerException.getHttpStatusCode();
        if (httpStatusCode == 401) {
            str = "The request did not have the required credentials. Please make sure your google-services.json is valid.";
        } else if (httpStatusCode == 403) {
            str = "The user is not authorized to access the project. Please make sure you are using the API key that corresponds to your Firebase project.";
        } else {
            if (httpStatusCode == 429) {
                throw new FirebaseRemoteConfigClientException("The throttled response from the server was not handled correctly by the FRC SDK.");
            }
            if (httpStatusCode != 500) {
                switch (httpStatusCode) {
                    case SecExceptionCode.SEC_ERROR_DYN_STORE_NO_MEMORY /* 502 */:
                    case SecExceptionCode.SEC_ERROR_DYN_STORE_GET_SYS_PROPERTIES_FAILED /* 503 */:
                    case SecExceptionCode.SEC_ERROR_DYN_STORE_GET_DATA_FILE_KEY_FAILED /* 504 */:
                        str = "The server is unavailable. Please try again later.";
                        break;
                    default:
                        str = "The server returned an unexpected error.";
                        break;
                }
            } else {
                str = "There was an internal server error.";
            }
        }
        return new FirebaseRemoteConfigServerException(firebaseRemoteConfigServerException.getHttpStatusCode(), "Fetch failed: " + str, firebaseRemoteConfigServerException);
    }

    /* renamed from: h */
    public final String m44150h(long j11) {
        return String.format("Fetch is throttled. Please wait before calling fetch again: %s", DateUtils.formatElapsedTime(TimeUnit.MILLISECONDS.toSeconds(j11)));
    }

    /* renamed from: i */
    public Task m44151i() {
        return m44152j(this.f36759h.m44254i());
    }

    /* renamed from: j */
    public Task m44152j(final long j11) {
        final HashMap map = new HashMap(this.f36760i);
        map.put("X-Firebase-RC-Fetch-Type", FetchType.BASE.getValue() + "/1");
        return this.f36757f.m50834e().mo37727k(this.f36754c, new InterfaceC15256c() { // from class: f50.f
            @Override // i10.InterfaceC15256c
            /* renamed from: a */
            public final Object mo34356a(Task task) {
                return this.f42705a.m44155m(task, j11, map);
            }
        });
    }

    /* renamed from: k */
    public final FetchResponse m44153k(String str, String str2, Date date, Map map) throws FirebaseRemoteConfigException {
        Date date2;
        try {
            date2 = date;
        } catch (FirebaseRemoteConfigServerException e11) {
            e = e11;
            date2 = date;
        }
        try {
            FetchResponse fetchResponseFetch = this.f36758g.fetch(this.f36758g.m44178d(), str, str2, m44161s(), this.f36759h.m44251f(), map, m44158p(), date2, this.f36759h.m44248c());
            if (fetchResponseFetch.m44170d() != null) {
                this.f36759h.m44260o(fetchResponseFetch.m44170d().m44208k());
            }
            if (fetchResponseFetch.m44171e() != null) {
                this.f36759h.m44259n(fetchResponseFetch.m44171e());
            }
            this.f36759h.m44256k();
            return fetchResponseFetch;
        } catch (FirebaseRemoteConfigServerException e12) {
            e = e12;
            FirebaseRemoteConfigServerException firebaseRemoteConfigServerException = e;
            C12251d.a aVarM44164v = m44164v(firebaseRemoteConfigServerException.getHttpStatusCode(), date2);
            if (m44163u(aVarM44164v, firebaseRemoteConfigServerException.getHttpStatusCode())) {
                throw new FirebaseRemoteConfigFetchThrottledException(aVarM44164v.m44265a().getTime());
            }
            throw m44149g(firebaseRemoteConfigServerException);
        }
    }

    /* renamed from: l */
    public final Task m44154l(String str, String str2, Date date, Map map) {
        try {
            final FetchResponse fetchResponseM44153k = m44153k(str, str2, date, map);
            return fetchResponseM44153k.m44172f() != 0 ? AbstractC15274l.m53186e(fetchResponseM44153k) : this.f36757f.m50837i(fetchResponseM44153k.m44170d()).mo37735s(this.f36754c, new InterfaceC15268i() { // from class: f50.j
                @Override // i10.InterfaceC15268i
                public final Task then(Object obj) {
                    return AbstractC15274l.m53186e(fetchResponseM44153k);
                }
            });
        } catch (FirebaseRemoteConfigException e11) {
            return AbstractC15274l.m53185d(e11);
        }
    }

    /* renamed from: m */
    public final Task m44155m(Task task, long j11, final Map map) {
        final ConfigFetchHandler configFetchHandler;
        Task taskMo37727k;
        final Date date = new Date(this.f36755d.currentTimeMillis());
        if (task.mo37733q() && m44148f(j11, date)) {
            return AbstractC15274l.m53186e(FetchResponse.m44169c(date));
        }
        Date dateM44157o = m44157o(date);
        if (dateM44157o != null) {
            taskMo37727k = AbstractC15274l.m53185d(new FirebaseRemoteConfigFetchThrottledException(m44150h(dateM44157o.getTime() - date.getTime()), dateM44157o.getTime()));
            configFetchHandler = this;
        } else {
            final Task id2 = this.f36752a.getId();
            final Task taskMo43530a = this.f36752a.mo43530a(false);
            configFetchHandler = this;
            taskMo37727k = AbstractC15274l.m53191j(id2, taskMo43530a).mo37727k(this.f36754c, new InterfaceC15256c() { // from class: f50.h
                @Override // i10.InterfaceC15256c
                /* renamed from: a */
                public final Object mo34356a(Task task2) {
                    return ConfigFetchHandler.m44143a(this.f42710a, id2, taskMo43530a, date, map, task2);
                }
            });
        }
        return taskMo37727k.mo37727k(configFetchHandler.f36754c, new InterfaceC15256c() { // from class: f50.i
            @Override // i10.InterfaceC15256c
            /* renamed from: a */
            public final Object mo34356a(Task task2) {
                return ConfigFetchHandler.m44145c(this.f42715a, date, task2);
            }
        });
    }

    /* renamed from: n */
    public Task m44156n(FetchType fetchType, int i11) {
        final HashMap map = new HashMap(this.f36760i);
        map.put("X-Firebase-RC-Fetch-Type", fetchType.getValue() + "/" + i11);
        return this.f36757f.m50834e().mo37727k(this.f36754c, new InterfaceC15256c() { // from class: f50.g
            @Override // i10.InterfaceC15256c
            /* renamed from: a */
            public final Object mo34356a(Task task) {
                return this.f42708a.m44155m(task, 0L, map);
            }
        });
    }

    /* renamed from: o */
    public final Date m44157o(Date date) {
        Date dateM44265a = this.f36759h.m44247b().m44265a();
        if (date.before(dateM44265a)) {
            return dateM44265a;
        }
        return null;
    }

    /* renamed from: p */
    public final Long m44158p() {
        InterfaceC20048a interfaceC20048a = (InterfaceC20048a) this.f36753b.get();
        if (interfaceC20048a == null) {
            return null;
        }
        return (Long) interfaceC20048a.mo64336d(true).get("_fot");
    }

    /* renamed from: q */
    public final long m44159q(int i11) {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        int[] iArr = f36751k;
        return (timeUnit.toMillis(iArr[Math.min(i11, iArr.length) - 1]) / 2) + this.f36756e.nextInt((int) r0);
    }

    /* renamed from: r */
    public long m44160r() {
        return this.f36759h.m44253h();
    }

    /* renamed from: s */
    public final Map m44161s() {
        HashMap map = new HashMap();
        InterfaceC20048a interfaceC20048a = (InterfaceC20048a) this.f36753b.get();
        if (interfaceC20048a != null) {
            for (Map.Entry entry : interfaceC20048a.mo64336d(false).entrySet()) {
                map.put((String) entry.getKey(), entry.getValue().toString());
            }
        }
        return map;
    }

    /* renamed from: t */
    public final boolean m44162t(int i11) {
        return i11 == 429 || i11 == 502 || i11 == 503 || i11 == 504;
    }

    /* renamed from: u */
    public final boolean m44163u(C12251d.a aVar, int i11) {
        return aVar.m44266b() > 1 || i11 == 429;
    }

    /* renamed from: v */
    public final C12251d.a m44164v(int i11, Date date) {
        if (m44162t(i11)) {
            m44165w(date);
        }
        return this.f36759h.m44247b();
    }

    /* renamed from: w */
    public final void m44165w(Date date) {
        int iM44266b = this.f36759h.m44247b().m44266b() + 1;
        this.f36759h.m44258m(iM44266b, new Date(date.getTime() + m44159q(iM44266b)));
    }

    /* renamed from: x */
    public final void m44166x(Task task, Date date) {
        if (task.mo37733q()) {
            this.f36759h.m44263r(date);
            return;
        }
        Exception excMo37728l = task.mo37728l();
        if (excMo37728l == null) {
            return;
        }
        if (excMo37728l instanceof FirebaseRemoteConfigFetchThrottledException) {
            this.f36759h.m44264s();
        } else {
            this.f36759h.m44262q();
        }
    }
}
