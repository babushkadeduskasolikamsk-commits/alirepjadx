package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.p305io.FileUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Locale;
import java.util.UUID;
import kotlin.text.StringsKt;

/* renamed from: io.appmetrica.analytics.impl.Vd */
/* loaded from: classes6.dex */
public final class C16010Vd {

    /* renamed from: a */
    public final Context f46969a;

    /* renamed from: b */
    public final C16466nn f46970b;

    /* renamed from: c */
    public final C16491on f46971c;

    public C16010Vd(Context context) {
        this(context, new C16466nn(), new C16491on());
    }

    /* renamed from: a */
    public final String m54349a(String str) {
        try {
            this.f46971c.getClass();
            if (!C16491on.m55212a(str)) {
                this.f46970b.getClass();
                str = StringsKt.replace$default(UUID.randomUUID().toString(), "-", "", false, 4, (Object) null).toLowerCase(Locale.US);
            }
            File fileFromSdkStorage = FileUtils.getFileFromSdkStorage(this.f46969a, "uuid.dat");
            if (fileFromSdkStorage != null && str != null) {
                AbstractC15545Ca.m53708a(str, new FileOutputStream(fileFromSdkStorage));
            }
            return str;
        } catch (Throwable unused) {
            return null;
        }
    }

    public C16010Vd(Context context, C16466nn c16466nn, C16491on c16491on) {
        this.f46969a = context;
        this.f46970b = c16466nn;
        this.f46971c = c16491on;
    }

    /* renamed from: a */
    public final void m54350a() {
        File fileFromAppStorage;
        File fileFromSdkStorage = FileUtils.getFileFromSdkStorage(this.f46969a, "uuid.dat");
        if (fileFromSdkStorage == null || fileFromSdkStorage.exists() || (fileFromAppStorage = FileUtils.getFileFromAppStorage(this.f46969a, "uuid.dat")) == null || !fileFromAppStorage.exists()) {
            return;
        }
        FileUtils.copyToNullable(fileFromAppStorage, fileFromSdkStorage);
    }
}
