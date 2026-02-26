package io.appmetrica.analytics.internal;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.impl.AbstractC15603Ei;
import io.appmetrica.analytics.impl.AbstractC15640G5;
import io.appmetrica.analytics.impl.C15549Ce;
import io.appmetrica.analytics.impl.C15574De;
import io.appmetrica.analytics.impl.C15665H5;
import io.appmetrica.analytics.impl.C15857P3;
import io.appmetrica.analytics.impl.C15881Q3;
import io.appmetrica.analytics.impl.C16054X9;
import java.util.concurrent.CountDownLatch;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public class PreloadInfoContentProvider extends ContentProvider {

    /* renamed from: a */
    private boolean f48948a = false;

    /* renamed from: b */
    private final UriMatcher f48949b = new UriMatcher(-1);

    /* renamed from: a */
    private void m55642a(C15665H5 c15665h5, ContentValues contentValues) {
        Context context = getContext();
        Context applicationContext = context == null ? null : context.getApplicationContext();
        if (applicationContext != null) {
            try {
                Object objInvoke = c15665h5.f46188a.invoke(contentValues);
                if (objInvoke != null) {
                    c15665h5.f46190c.m54426b(applicationContext);
                    if (((Boolean) c15665h5.f46189b.invoke(objInvoke)).booleanValue()) {
                        Pattern pattern = AbstractC15603Ei.f46066a;
                        String.format("Successfully saved " + c15665h5.f46191d, new Object[0]);
                        return;
                    }
                    Pattern pattern2 = AbstractC15603Ei.f46066a;
                    String.format("Did not save " + c15665h5.f46191d + " because data is already present", new Object[0]);
                }
            } catch (Throwable th2) {
                Pattern pattern3 = AbstractC15603Ei.f46066a;
                Log.e("AppMetrica-Attribution", String.format("Unexpected error occurred", new Object[0]), th2);
            }
        }
    }

    @Override // android.content.ContentProvider
    public int delete(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        Pattern pattern = AbstractC15603Ei.f46066a;
        String.format("Deleting is not supported", new Object[0]);
        return -1;
    }

    public synchronized void disable() {
        this.f48948a = true;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public String getType(@NonNull Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Uri insert(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        synchronized (this) {
            try {
                if (this.f48948a) {
                    return null;
                }
                if (contentValues != null) {
                    int iMatch = this.f48949b.match(uri);
                    if (iMatch == 1) {
                        m55642a(new C15665H5(new C15549Ce(), new C15574De(), C16054X9.f47078d, "preload info"), contentValues);
                    } else if (iMatch != 2) {
                        Pattern pattern = AbstractC15603Ei.f46066a;
                        String.format("Bad content provider uri.", new Object[0]);
                    } else {
                        m55642a(new C15665H5(new C15857P3(), new C15881Q3(), C16054X9.f47078d, "clids"), contentValues);
                    }
                }
                CountDownLatch countDownLatch = AbstractC15640G5.f46140a;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        Context context = getContext();
        Context applicationContext = context == null ? null : context.getApplicationContext();
        String str = (applicationContext != null ? applicationContext.getPackageName() : "") + ".appmetrica.preloadinfo.retail";
        this.f48949b.addURI(str, "preloadinfo", 1);
        this.f48949b.addURI(str, "clids", 2);
        AbstractC15640G5.f46140a = new CountDownLatch(1);
        AbstractC15640G5.f46141b = this;
        return true;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Cursor query(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        Pattern pattern = AbstractC15603Ei.f46066a;
        String.format("Query is not supported", new Object[0]);
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        Pattern pattern = AbstractC15603Ei.f46066a;
        String.format("Updating is not supported", new Object[0]);
        return -1;
    }
}
