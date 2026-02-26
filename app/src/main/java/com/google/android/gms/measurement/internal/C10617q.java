package com.google.android.gms.measurement.internal;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import com.google.android.gms.internal.measurement.C9369j6;
import com.google.android.gms.internal.measurement.C9386k6;
import com.taobao.tao.log.TLogConstant;
import com.taobao.wireless.security.sdk.indiekit.IndieKitDefine;
import d00.AbstractC13910m;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.q */
/* loaded from: classes.dex */
public final class C10617q {

    /* renamed from: a */
    public final String f32056a;

    /* renamed from: b */
    public long f32057b;

    /* renamed from: c */
    public final /* synthetic */ C10649s f32058c;

    public C10617q(C10649s c10649s, String str) {
        Objects.requireNonNull(c10649s);
        this.f32058c = c10649s;
        AbstractC13910m.m49329f(str);
        this.f32056a = str;
        this.f32057b = -1L;
    }

    /* renamed from: a */
    public final List m37460a() {
        List arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = this.f32058c.m37549w0().query("raw_events", new String[]{"rowid", "name", IndieKitDefine.SG_KEY_INDIE_KIT_TIMESTAMP, "metadata_fingerprint", "data", TLogConstant.CHANNEL_MODLE}, "app_id = ? and rowid > ?", new String[]{this.f32056a, String.valueOf(this.f32057b)}, null, null, "rowid", "1000");
                if (cursorQuery.moveToFirst()) {
                    do {
                        long j11 = cursorQuery.getLong(0);
                        long j12 = cursorQuery.getLong(3);
                        boolean z11 = cursorQuery.getLong(5) == 1;
                        byte[] blob = cursorQuery.getBlob(4);
                        if (j11 > this.f32057b) {
                            this.f32057b = j11;
                        }
                        try {
                            C9369j6 c9369j6 = (C9369j6) C10552le.m37219W(C9386k6.m35084M(), blob);
                            String string = cursorQuery.getString(1);
                            if (string == null) {
                                string = "";
                            }
                            c9369j6.m35046G(string);
                            c9369j6.m35049J(cursorQuery.getLong(2));
                            arrayList.add(new C10601p(j11, j12, z11, (C9386k6) c9369j6.m35209r()));
                        } catch (IOException e11) {
                            this.f32058c.f31753a.mo36887a().m37580o().m37558c("Data loss. Failed to merge raw event. appId", C10687u5.m37575x(this.f32056a), e11);
                        }
                    } while (cursorQuery.moveToNext());
                } else {
                    arrayList = Collections.EMPTY_LIST;
                }
            } catch (SQLiteException e12) {
                this.f32058c.f31753a.mo36887a().m37580o().m37558c("Data loss. Error querying raw events batch. appId", C10687u5.m37575x(this.f32056a), e12);
            }
            return arrayList;
        } finally {
            if (0 != 0) {
                cursorQuery.close();
            }
        }
    }

    public C10617q(C10649s c10649s, String str, long j11) {
        Objects.requireNonNull(c10649s);
        this.f32058c = c10649s;
        AbstractC13910m.m49329f(str);
        this.f32056a = str;
        this.f32057b = c10649s.m37532f0("select rowid from raw_events where app_id = ? and timestamp < ? order by rowid desc limit 1", new String[]{str, String.valueOf(j11)}, -1L);
    }
}
