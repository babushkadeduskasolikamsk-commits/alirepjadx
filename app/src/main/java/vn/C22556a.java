package vn;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: vn.a */
/* loaded from: classes.dex */
public final class C22556a {

    /* renamed from: a */
    public static final C22556a f67092a = new C22556a();

    /* renamed from: a */
    public static final InterfaceC22558c m71912a(Context context, String tableName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        return new C22559d(context, "appdata.db", tableName, 1, 0L);
    }
}
