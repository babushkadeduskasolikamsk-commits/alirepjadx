package com.google.android.gms.internal.measurement;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.RemoteException;
import android.os.StrictMode;
import android.support.v4.media.AbstractC0272a;
import androidx.collection.C1377a;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import com.google.common.base.AbstractC11267o;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.measurement.i8 */
/* loaded from: classes5.dex */
public final class C9355i8 implements InterfaceC9422m8 {

    /* renamed from: h */
    public static final Map f29106h = new C1377a();

    /* renamed from: i */
    public static final String[] f29107i = {ExperimentGroupDO.COLUMN_KEY, "value"};

    /* renamed from: a */
    public final ContentResolver f29108a;

    /* renamed from: b */
    public final Uri f29109b;

    /* renamed from: c */
    public final Runnable f29110c;

    /* renamed from: d */
    public final ContentObserver f29111d;

    /* renamed from: f */
    public volatile Map f29113f;

    /* renamed from: e */
    public final Object f29112e = new Object();

    /* renamed from: g */
    public final List f29114g = new ArrayList();

    public C9355i8(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        AbstractC11267o.m40615p(contentResolver);
        AbstractC11267o.m40615p(uri);
        this.f29108a = contentResolver;
        this.f29109b = uri;
        this.f29110c = runnable;
        this.f29111d = new C9321g8(this, null);
    }

    /* renamed from: b */
    public static C9355i8 m35030b(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        C9355i8 c9355i8;
        synchronized (C9355i8.class) {
            Map map = f29106h;
            c9355i8 = (C9355i8) map.get(uri);
            if (c9355i8 == null) {
                try {
                    C9355i8 c9355i82 = new C9355i8(contentResolver, uri, runnable);
                    try {
                        contentResolver.registerContentObserver(uri, false, c9355i82.f29111d);
                        map.put(uri, c9355i82);
                    } catch (SecurityException unused) {
                    }
                    c9355i8 = c9355i82;
                } catch (SecurityException unused2) {
                }
            }
        }
        return c9355i8;
    }

    /* renamed from: e */
    public static synchronized void m35031e() {
        try {
            Map map = f29106h;
            for (C9355i8 c9355i8 : map.values()) {
                c9355i8.f29108a.unregisterContentObserver(c9355i8.f29111d);
            }
            map.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9422m8
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo34957a(String str) {
        return (String) m35032c().get(str);
    }

    /* renamed from: c */
    public final Map m35032c() {
        Map map;
        Map map2 = this.f29113f;
        if (map2 == null) {
            synchronized (this.f29112e) {
                map2 = this.f29113f;
                if (map2 == null) {
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        try {
                            map = (Map) AbstractC9405l8.m35145a(new InterfaceC9388k8() { // from class: com.google.android.gms.internal.measurement.h8
                                @Override // com.google.android.gms.internal.measurement.InterfaceC9388k8
                                public final /* synthetic */ Object zza() {
                                    return this.f29082a.m35034f();
                                }
                            });
                        } catch (SQLiteException | IllegalStateException | SecurityException unused) {
                            map = Collections.EMPTY_MAP;
                        }
                        this.f29113f = map;
                        map2 = map;
                    } finally {
                        StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    }
                }
            }
        }
        return map2 != null ? map2 : Collections.EMPTY_MAP;
    }

    /* renamed from: d */
    public final void m35033d() {
        synchronized (this.f29112e) {
            this.f29113f = null;
            this.f29110c.run();
        }
        synchronized (this) {
            try {
                Iterator it = this.f29114g.iterator();
                if (it.hasNext()) {
                    AbstractC0272a.m854a(it.next());
                    throw null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: f */
    public final /* synthetic */ Map m35034f() {
        ContentResolver contentResolver = this.f29108a;
        Uri uri = this.f29109b;
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
        try {
            if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                return Collections.EMPTY_MAP;
            }
            Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uri, f29107i, null, null, null);
            try {
                if (cursorQuery == null) {
                    return Collections.EMPTY_MAP;
                }
                int count = cursorQuery.getCount();
                if (count == 0) {
                    Map map = Collections.EMPTY_MAP;
                    cursorQuery.close();
                    return map;
                }
                Map c1377a = count <= 256 ? new C1377a(count) : new HashMap(count, 1.0f);
                while (cursorQuery.moveToNext()) {
                    c1377a.put(cursorQuery.getString(0), cursorQuery.getString(1));
                }
                if (cursorQuery.isAfterLast()) {
                    cursorQuery.close();
                    return c1377a;
                }
                Map map2 = Collections.EMPTY_MAP;
                cursorQuery.close();
                return map2;
            } finally {
            }
        } catch (RemoteException unused) {
            return Collections.EMPTY_MAP;
        } finally {
            contentProviderClientAcquireUnstableContentProviderClient.release();
        }
    }
}
