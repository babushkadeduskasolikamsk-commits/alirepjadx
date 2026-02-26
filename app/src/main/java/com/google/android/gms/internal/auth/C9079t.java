package com.google.android.gms.internal.auth;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.StrictMode;
import android.support.v4.media.AbstractC0272a;
import android.util.Log;
import androidx.collection.C1377a;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.auth.t */
/* loaded from: classes5.dex */
public final class C9079t implements InterfaceC9099x {

    /* renamed from: h */
    public static final Map f28732h = new C1377a();

    /* renamed from: i */
    public static final String[] f28733i = {ExperimentGroupDO.COLUMN_KEY, "value"};

    /* renamed from: a */
    public final ContentResolver f28734a;

    /* renamed from: b */
    public final Uri f28735b;

    /* renamed from: c */
    public final Runnable f28736c;

    /* renamed from: d */
    public final ContentObserver f28737d;

    /* renamed from: e */
    public final Object f28738e;

    /* renamed from: f */
    public volatile Map f28739f;

    /* renamed from: g */
    public final List f28740g;

    public C9079t(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        C9074s c9074s = new C9074s(this, null);
        this.f28737d = c9074s;
        this.f28738e = new Object();
        this.f28740g = new ArrayList();
        contentResolver.getClass();
        uri.getClass();
        this.f28734a = contentResolver;
        this.f28735b = uri;
        this.f28736c = runnable;
        contentResolver.registerContentObserver(uri, false, c9074s);
    }

    /* renamed from: b */
    public static C9079t m34561b(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        C9079t c9079t;
        synchronized (C9079t.class) {
            Map map = f28732h;
            c9079t = (C9079t) map.get(uri);
            if (c9079t == null) {
                try {
                    C9079t c9079t2 = new C9079t(contentResolver, uri, runnable);
                    try {
                        map.put(uri, c9079t2);
                    } catch (SecurityException unused) {
                    }
                    c9079t = c9079t2;
                } catch (SecurityException unused2) {
                }
            }
        }
        return c9079t;
    }

    /* renamed from: d */
    public static synchronized void m34562d() {
        try {
            for (C9079t c9079t : f28732h.values()) {
                c9079t.f28734a.unregisterContentObserver(c9079t.f28737d);
            }
            f28732h.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.auth.InterfaceC9099x
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo34363a(String str) {
        Map map;
        Map map2;
        Map map3 = this.f28739f;
        Map map4 = map3;
        if (map3 == null) {
            synchronized (this.f28738e) {
                Map map5 = this.f28739f;
                map = map5;
                if (map5 == null) {
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        try {
                            map2 = (Map) AbstractC9089v.m34585a(new InterfaceC9094w() { // from class: com.google.android.gms.internal.auth.r
                                @Override // com.google.android.gms.internal.auth.InterfaceC9094w
                                public final Object zza() {
                                    return this.f28713a.m34563c();
                                }
                            });
                        } catch (SQLiteException | IllegalStateException | SecurityException unused) {
                            Log.e("ConfigurationContentLdr", "PhenotypeFlag unable to load ContentProvider, using default values");
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            map2 = null;
                        }
                        this.f28739f = map2;
                        threadPolicyAllowThreadDiskReads = map2;
                        map = threadPolicyAllowThreadDiskReads;
                    } finally {
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    }
                }
            }
            map4 = map;
        }
        if (map4 == null) {
            map4 = Collections.EMPTY_MAP;
        }
        return (String) map4.get(str);
    }

    /* renamed from: c */
    public final /* synthetic */ Map m34563c() {
        Cursor cursorQuery = this.f28734a.query(this.f28735b, f28733i, null, null, null);
        if (cursorQuery == null) {
            return Collections.EMPTY_MAP;
        }
        try {
            int count = cursorQuery.getCount();
            if (count == 0) {
                return Collections.EMPTY_MAP;
            }
            Map c1377a = count <= 256 ? new C1377a(count) : new HashMap(count, 1.0f);
            while (cursorQuery.moveToNext()) {
                c1377a.put(cursorQuery.getString(0), cursorQuery.getString(1));
            }
            return c1377a;
        } finally {
            cursorQuery.close();
        }
    }

    /* renamed from: e */
    public final void m34564e() {
        synchronized (this.f28738e) {
            this.f28739f = null;
            AbstractC9060p0.m34475d();
        }
        synchronized (this) {
            try {
                Iterator it = this.f28740g.iterator();
                if (it.hasNext()) {
                    AbstractC0272a.m854a(it.next());
                    throw null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
