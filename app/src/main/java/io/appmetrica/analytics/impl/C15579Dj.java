package io.appmetrica.analytics.impl;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter;
import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import org.jetbrains.annotations.NotNull;

/* renamed from: io.appmetrica.analytics.impl.Dj */
/* loaded from: classes6.dex */
public final class C15579Dj {

    /* renamed from: a */
    public final C16691wn f46024a;

    /* renamed from: b */
    public final String f46025b = "startup_state";

    /* renamed from: c */
    public final AESEncrypter f46026c;

    public C15579Dj(@NotNull C16691wn c16691wn) {
        this.f46024a = c16691wn;
        C16116a c16116a = new C16116a(C16278ga.m54855h().m54861e());
        this.f46026c = new AESEncrypter(AESEncrypter.DEFAULT_ALGORITHM, c16116a.m54543b(), c16116a.m54542a());
    }

    /* renamed from: a */
    public final void m53748a(@NotNull Context context) {
        SQLiteDatabase readableDatabase = C16099Z6.m54513a(context).m54524h().getReadableDatabase();
        if (readableDatabase != null) {
            try {
                C16504pb c16504pbM53747a = m53747a(readableDatabase);
                C16614tl c16614tl = new C16614tl(new C15539C4(new C15489A4()));
                if (c16504pbM53747a != null) {
                    m53746a(this.f46024a, c16614tl, c16504pbM53747a);
                    c16614tl.f48642p = c16504pbM53747a.f48352c;
                    c16614tl.f48644r = c16504pbM53747a.f48351b;
                }
                C16639ul c16639ul = new C16639ul(c16614tl);
                AbstractC16190cm abstractC16190cmM54643a = C16165bm.m54643a(C16639ul.class);
                abstractC16190cmM54643a.mo54359a(context, abstractC16190cmM54643a.mo54361d(context)).save(c16639ul);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m53746a(C16691wn c16691wn, C16614tl c16614tl, C16504pb c16504pb) {
        String strOptStringOrNull;
        synchronized (c16691wn) {
            strOptStringOrNull = JsonUtils.optStringOrNull(c16691wn.f48834a.m55623a(), "device_id");
        }
        if (TextUtils.isEmpty(strOptStringOrNull)) {
            if (!TextUtils.isEmpty(c16504pb.f48353d)) {
                c16691wn.m55554a(c16504pb.f48353d);
            }
            if (!TextUtils.isEmpty(c16504pb.f48354e)) {
                c16691wn.m55556b(c16504pb.f48354e);
            }
            if (TextUtils.isEmpty(c16504pb.f48350a)) {
                return;
            }
            c16614tl.f48627a = c16504pb.f48350a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0047 A[Catch: all -> 0x004c, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x004c, blocks: (B:5:0x001b, B:7:0x0022, B:9:0x0028, B:13:0x0047), top: B:21:0x001b }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final io.appmetrica.analytics.impl.C16504pb m53747a(android.database.sqlite.SQLiteDatabase r11) {
        /*
            r10 = this;
            java.lang.String r0 = "value"
            r1 = 0
            java.lang.String r3 = "binary_data"
            java.lang.String[] r4 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> L4b
            java.lang.String r5 = "data_key = ?"
            java.lang.String r2 = r10.f46025b     // Catch: java.lang.Throwable -> L4b
            java.lang.String[] r6 = new java.lang.String[]{r2}     // Catch: java.lang.Throwable -> L4b
            r8 = 0
            r9 = 0
            r7 = 0
            r2 = r11
            android.database.Cursor r11 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L4b
            if (r11 == 0) goto L45
            int r2 = r11.getCount()     // Catch: java.lang.Throwable -> L4c
            r3 = 1
            if (r2 != r3) goto L45
            boolean r2 = r11.moveToFirst()     // Catch: java.lang.Throwable -> L4c
            if (r2 == 0) goto L45
            int r0 = r11.getColumnIndexOrThrow(r0)     // Catch: java.lang.Throwable -> L4c
            byte[] r0 = r11.getBlob(r0)     // Catch: java.lang.Throwable -> L4c
            io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter r2 = r10.f46026c     // Catch: java.lang.Throwable -> L4c
            byte[] r0 = r2.decrypt(r0)     // Catch: java.lang.Throwable -> L4c
            io.appmetrica.analytics.impl.pb r2 = new io.appmetrica.analytics.impl.pb     // Catch: java.lang.Throwable -> L4c
            r2.<init>()     // Catch: java.lang.Throwable -> L4c
            io.appmetrica.analytics.protobuf.nano.MessageNano r0 = io.appmetrica.analytics.protobuf.nano.MessageNano.mergeFrom(r2, r0)     // Catch: java.lang.Throwable -> L4c
            io.appmetrica.analytics.impl.pb r0 = (io.appmetrica.analytics.impl.C16504pb) r0     // Catch: java.lang.Throwable -> L4c
            io.appmetrica.analytics.coreutils.internal.p305io.CloseableUtilsKt.closeSafely(r11)
            return r0
        L45:
            if (r11 == 0) goto L4c
            r11.getCount()     // Catch: java.lang.Throwable -> L4c
            goto L4c
        L4b:
            r11 = r1
        L4c:
            io.appmetrica.analytics.coreutils.internal.p305io.CloseableUtilsKt.closeSafely(r11)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C15579Dj.m53747a(android.database.sqlite.SQLiteDatabase):io.appmetrica.analytics.impl.pb");
    }
}
