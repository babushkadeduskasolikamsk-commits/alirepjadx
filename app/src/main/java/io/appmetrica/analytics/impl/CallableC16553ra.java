package io.appmetrica.analytics.impl;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.util.concurrent.Callable;

/* renamed from: io.appmetrica.analytics.impl.ra */
/* loaded from: classes6.dex */
public final class CallableC16553ra implements Callable {

    /* renamed from: a */
    public final /* synthetic */ C16578sa f48470a;

    public CallableC16553ra(C16578sa c16578sa) {
        this.f48470a = c16578sa;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Uri uri = Uri.parse("content://com.huawei.appmarket.commondata/item/5");
        ContentResolver contentResolver = this.f48470a.f48553a.getContentResolver();
        C16578sa c16578sa = this.f48470a;
        c16578sa.f48554b = contentResolver.query(uri, null, null, new String[]{c16578sa.f48553a.getPackageName()}, null);
        Cursor cursor = this.f48470a.f48554b;
        if (cursor == null || !cursor.moveToFirst()) {
            return null;
        }
        String string = this.f48470a.f48554b.getString(0);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return new C15797Mf(string, this.f48470a.f48554b.getLong(1), this.f48470a.f48554b.getLong(2), EnumC15773Lf.f46457d);
    }
}
