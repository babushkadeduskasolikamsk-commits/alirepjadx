package com.google.android.gms.internal.measurement;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.RemoteException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.google.android.gms.internal.measurement.d8 */
/* loaded from: classes5.dex */
public final class C9270d8 implements InterfaceC9219a8 {

    /* renamed from: a */
    public final AtomicBoolean f28984a = new AtomicBoolean();

    /* renamed from: b */
    public HashMap f28985b = null;

    /* renamed from: c */
    public final HashMap f28986c = new HashMap(16, 1.0f);

    /* renamed from: d */
    public final HashMap f28987d = new HashMap(16, 1.0f);

    /* renamed from: e */
    public final HashMap f28988e = new HashMap(16, 1.0f);

    /* renamed from: f */
    public final HashMap f28989f = new HashMap(16, 1.0f);

    /* renamed from: g */
    public Object f28990g = null;

    /* renamed from: h */
    public boolean f28991h = false;

    /* renamed from: i */
    public final String[] f28992i = new String[0];

    @Override // com.google.android.gms.internal.measurement.InterfaceC9219a8
    /* renamed from: a */
    public final String mo34725a(ContentResolver contentResolver, String str, String str2) throws zzjk {
        String string;
        if (contentResolver == null) {
            throw new IllegalStateException("ContentResolver needed with GservicesDelegateSupplier.init()");
        }
        synchronized (this) {
            try {
                String str3 = null;
                if (this.f28985b == null) {
                    this.f28984a.set(false);
                    this.f28985b = new HashMap(16, 1.0f);
                    this.f28990g = new Object();
                    contentResolver.registerContentObserver(AbstractC9637z7.f29483a, true, new C9253c8(this, null));
                } else if (this.f28984a.getAndSet(false)) {
                    this.f28985b.clear();
                    this.f28986c.clear();
                    this.f28987d.clear();
                    this.f28988e.clear();
                    this.f28989f.clear();
                    this.f28990g = new Object();
                    this.f28991h = false;
                }
                Object obj = this.f28990g;
                if (this.f28985b.containsKey(str)) {
                    String str4 = (String) this.f28985b.get(str);
                    if (str4 != null) {
                        str3 = str4;
                    }
                    return str3;
                }
                try {
                    Uri uri = AbstractC9637z7.f29483a;
                    ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
                    try {
                        if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                            throw new zzjk("Unable to acquire ContentProviderClient");
                        }
                        try {
                            Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uri, null, null, new String[]{str}, null);
                            try {
                                if (cursorQuery == null) {
                                    throw new zzjk("ContentProvider query returned null cursor");
                                }
                                if (cursorQuery.moveToFirst()) {
                                    string = cursorQuery.getString(1);
                                    cursorQuery.close();
                                    contentProviderClientAcquireUnstableContentProviderClient.release();
                                } else {
                                    cursorQuery.close();
                                    contentProviderClientAcquireUnstableContentProviderClient.release();
                                    string = null;
                                }
                                if (string != null && string.equals(null)) {
                                    string = null;
                                }
                                synchronized (this) {
                                    try {
                                        if (obj == this.f28990g) {
                                            this.f28985b.put(str, string);
                                        }
                                    } finally {
                                    }
                                }
                                if (string != null) {
                                    return string;
                                }
                                return null;
                            } finally {
                            }
                        } catch (RemoteException e11) {
                            throw new zzjk("ContentProvider query failed", e11);
                        }
                    } catch (Throwable th2) {
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        throw th2;
                    }
                } catch (zzjk unused) {
                    return null;
                }
            } finally {
            }
        }
    }

    /* renamed from: b */
    public final /* synthetic */ AtomicBoolean m34869b() {
        return this.f28984a;
    }
}
