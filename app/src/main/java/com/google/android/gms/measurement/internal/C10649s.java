package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import androidx.camera.core.impl.AbstractC1030f2;
import com.aliexpress.aer.webview.data.pojo.Headers;
import com.google.android.gms.internal.measurement.C9377je;
import com.google.android.gms.internal.measurement.C9386k6;
import com.google.android.gms.internal.measurement.C9393kd;
import com.google.android.gms.internal.measurement.C9505r6;
import com.google.android.gms.internal.measurement.C9556u6;
import com.google.android.gms.internal.measurement.C9572v6;
import com.google.android.gms.internal.measurement.C9588w6;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import com.taobao.tao.log.TLogConstant;
import d00.AbstractC13910m;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.android.agoo.common.Config;

/* renamed from: com.google.android.gms.measurement.internal.s */
/* loaded from: classes.dex */
public final class C10649s extends AbstractC10647rd {

    /* renamed from: f */
    public static final String[] f32125f = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};

    /* renamed from: g */
    public static final String[] f32126g = {"associated_row_id", "ALTER TABLE upload_queue ADD COLUMN associated_row_id INTEGER;", "last_upload_timestamp", "ALTER TABLE upload_queue ADD COLUMN last_upload_timestamp INTEGER;"};

    /* renamed from: h */
    public static final String[] f32127h = {Headers.HEADER_KEY_ORIGIN, "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};

    /* renamed from: i */
    public static final String[] f32128i = {Config.PROPERTY_APP_VERSION, "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;", "e_tag", "ALTER TABLE apps ADD COLUMN e_tag TEXT;", "session_stitching_token", "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;", "sgtm_upload_enabled", "ALTER TABLE apps ADD COLUMN sgtm_upload_enabled INTEGER;", "target_os_version", "ALTER TABLE apps ADD COLUMN target_os_version INTEGER;", "session_stitching_token_hash", "ALTER TABLE apps ADD COLUMN session_stitching_token_hash INTEGER;", "ad_services_version", "ALTER TABLE apps ADD COLUMN ad_services_version INTEGER;", "unmatched_first_open_without_ad_id", "ALTER TABLE apps ADD COLUMN unmatched_first_open_without_ad_id INTEGER;", "npa_metadata_value", "ALTER TABLE apps ADD COLUMN npa_metadata_value INTEGER;", "attribution_eligibility_status", "ALTER TABLE apps ADD COLUMN attribution_eligibility_status INTEGER;", "sgtm_preview_key", "ALTER TABLE apps ADD COLUMN sgtm_preview_key TEXT;", "dma_consent_state", "ALTER TABLE apps ADD COLUMN dma_consent_state INTEGER;", "daily_realtime_dcu_count", "ALTER TABLE apps ADD COLUMN daily_realtime_dcu_count INTEGER;", "bundle_delivery_index", "ALTER TABLE apps ADD COLUMN bundle_delivery_index INTEGER;", "serialized_npa_metadata", "ALTER TABLE apps ADD COLUMN serialized_npa_metadata TEXT;", "unmatched_pfo", "ALTER TABLE apps ADD COLUMN unmatched_pfo INTEGER;", "unmatched_uwa", "ALTER TABLE apps ADD COLUMN unmatched_uwa INTEGER;", "ad_campaign_info", "ALTER TABLE apps ADD COLUMN ad_campaign_info BLOB;", "daily_registered_triggers_count", "ALTER TABLE apps ADD COLUMN daily_registered_triggers_count INTEGER;", "client_upload_eligibility", "ALTER TABLE apps ADD COLUMN client_upload_eligibility INTEGER;", "gmp_version_for_remote_config", "ALTER TABLE apps ADD COLUMN gmp_version_for_remote_config INTEGER;"};

    /* renamed from: j */
    public static final String[] f32129j = {TLogConstant.CHANNEL_MODLE, "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};

    /* renamed from: k */
    public static final String[] f32130k = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};

    /* renamed from: l */
    public static final String[] f32131l = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* renamed from: m */
    public static final String[] f32132m = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* renamed from: n */
    public static final String[] f32133n = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};

    /* renamed from: o */
    public static final String[] f32134o = {"consent_source", "ALTER TABLE consent_settings ADD COLUMN consent_source INTEGER;", "dma_consent_settings", "ALTER TABLE consent_settings ADD COLUMN dma_consent_settings TEXT;", "storage_consent_at_bundling", "ALTER TABLE consent_settings ADD COLUMN storage_consent_at_bundling TEXT;"};

    /* renamed from: p */
    public static final String[] f32135p = {"idempotent", "CREATE INDEX IF NOT EXISTS trigger_uris_index ON trigger_uris (app_id);"};

    /* renamed from: d */
    public final C10633r f32136d;

    /* renamed from: e */
    public final C10519jd f32137e;

    public C10649s(C10472ge c10472ge) {
        super(c10472ge);
        this.f32137e = new C10519jd(this.f31753a.mo36891e());
        this.f31753a.m36904w();
        this.f32136d = new C10633r(this, this.f31753a.mo36890d(), "google_app_measurement.db");
    }

    /* renamed from: V */
    public static final String m37473V(List list) {
        return list.isEmpty() ? "" : String.format(" AND (upload_type IN (%s))", TextUtils.join(AVFSCacheConstants.COMMA_SEP, list));
    }

    /* renamed from: s0 */
    public static final void m37484s0(ContentValues contentValues, String str, Object obj) {
        AbstractC13910m.m49329f("value");
        AbstractC13910m.m49335l(obj);
        if (obj instanceof String) {
            contentValues.put("value", (String) obj);
        } else if (obj instanceof Long) {
            contentValues.put("value", (Long) obj);
        } else {
            if (!(obj instanceof Double)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            contentValues.put("value", (Double) obj);
        }
    }

    /* renamed from: A */
    public final long m37485A() {
        return m37511N("select max(timestamp) from raw_events", null, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x005b  */
    /* renamed from: A0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m37486A0(java.lang.String r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 225
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10649s.m37486A0(java.lang.String):void");
    }

    /* renamed from: B */
    public final boolean m37487B() {
        return m37509M("select count(1) > 0 from raw_events", null) != 0;
    }

    /* renamed from: B0 */
    public final void m37488B0(String str, String str2) {
        AbstractC13910m.m49329f(str);
        AbstractC13910m.m49329f(str2);
        mo36698h();
        m37471j();
        try {
            m37549w0().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e11) {
            C10433e7 c10433e7 = this.f31753a;
            c10433e7.mo36887a().m37580o().m37559d("Error deleting user property. appId", C10687u5.m37575x(str), c10433e7.m36875D().m37263c(str2), e11);
        }
    }

    /* renamed from: C */
    public final boolean m37489C(String str, String str2) {
        return m37509M("select count(1) from raw_events where app_id = ? and name = ?", new String[]{str, str2}) > 0;
    }

    /* renamed from: C0 */
    public final boolean m37490C0(C10584ne c10584ne) {
        AbstractC13910m.m49335l(c10584ne);
        mo36698h();
        m37471j();
        String str = c10584ne.f31992a;
        String str2 = c10584ne.f31994c;
        if (m37492D0(str, str2) == null) {
            if (C10616pe.m37403r0(str2)) {
                if (m37509M("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{str}) >= this.f31753a.m36904w().m37140F(str, AbstractC10734x4.f32364W, 25, 100)) {
                    return false;
                }
            } else if (!"_npa".equals(str2)) {
                long jM37509M = m37509M("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{str, c10584ne.f31993b});
                this.f31753a.m36904w();
                if (jM37509M >= 25) {
                    return false;
                }
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(CommonUrlParts.APP_ID, str);
        contentValues.put(Headers.HEADER_KEY_ORIGIN, c10584ne.f31993b);
        contentValues.put("name", str2);
        contentValues.put("set_timestamp", Long.valueOf(c10584ne.f31995d));
        m37484s0(contentValues, "value", c10584ne.f31996e);
        try {
            if (m37549w0().insertWithOnConflict("user_attributes", null, contentValues, 5) != -1) {
                return true;
            }
            this.f31753a.mo36887a().m37580o().m37557b("Failed to insert/update user property (got -1). appId", C10687u5.m37575x(str));
            return true;
        } catch (SQLiteException e11) {
            this.f31753a.mo36887a().m37580o().m37558c("Error storing user property. appId", C10687u5.m37575x(c10584ne.f31992a), e11);
            return true;
        }
    }

    /* renamed from: D */
    public final boolean m37491D() {
        return m37509M("select count(1) > 0 from raw_events where realtime = 1", null) != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[SYNTHETIC] */
    /* renamed from: D0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.measurement.internal.C10584ne m37492D0(java.lang.String r11, java.lang.String r12) {
        /*
            r10 = this;
            d00.AbstractC13910m.m49329f(r11)
            d00.AbstractC13910m.m49329f(r12)
            r10.mo36698h()
            r10.m37471j()
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r10.m37549w0()     // Catch: java.lang.Throwable -> L76 android.database.sqlite.SQLiteException -> L79
            java.lang.String r3 = "user_attributes"
            java.lang.String r0 = "set_timestamp"
            java.lang.String r4 = "value"
            java.lang.String r5 = "origin"
            java.lang.String[] r4 = new java.lang.String[]{r0, r4, r5}     // Catch: java.lang.Throwable -> L76 android.database.sqlite.SQLiteException -> L79
            java.lang.String r5 = "app_id=? and name=?"
            java.lang.String[] r6 = new java.lang.String[]{r11, r12}     // Catch: java.lang.Throwable -> L76 android.database.sqlite.SQLiteException -> L79
            r8 = 0
            r9 = 0
            r7 = 0
            android.database.Cursor r2 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L76 android.database.sqlite.SQLiteException -> L79
            boolean r0 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L70
            if (r0 != 0) goto L32
            goto L99
        L32:
            r0 = 0
            long r7 = r2.getLong(r0)     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L70
            r0 = 1
            java.lang.Object r9 = r10.m37550x(r2, r0)     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L70
            if (r9 != 0) goto L40
            goto L99
        L40:
            r0 = 2
            java.lang.String r5 = r2.getString(r0)     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L70
            com.google.android.gms.measurement.internal.ne r3 = new com.google.android.gms.measurement.internal.ne     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L70
            r4 = r11
            r6 = r12
            r3.<init>(r4, r5, r6, r7, r9)     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L69
            boolean r11 = r2.moveToNext()     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L69
            if (r11 == 0) goto L6c
            com.google.android.gms.measurement.internal.e7 r11 = r10.f31753a     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L69
            com.google.android.gms.measurement.internal.u5 r11 = r11.mo36887a()     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L69
            com.google.android.gms.measurement.internal.s5 r11 = r11.m37580o()     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L69
            java.lang.String r12 = "Got multiple records for user property, expected one. appId"
            java.lang.Object r0 = com.google.android.gms.measurement.internal.C10687u5.m37575x(r4)     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L69
            r11.m37557b(r12, r0)     // Catch: java.lang.Throwable -> L66 android.database.sqlite.SQLiteException -> L69
            goto L6c
        L66:
            r0 = move-exception
            r11 = r0
            goto L74
        L69:
            r0 = move-exception
        L6a:
            r11 = r0
            goto L7e
        L6c:
            r2.close()
            return r3
        L70:
            r0 = move-exception
            r4 = r11
            r6 = r12
            goto L6a
        L74:
            r1 = r2
            goto L9f
        L76:
            r0 = move-exception
            r11 = r0
            goto L9f
        L79:
            r0 = move-exception
            r4 = r11
            r6 = r12
            r11 = r0
            r2 = r1
        L7e:
            com.google.android.gms.measurement.internal.e7 r12 = r10.f31753a     // Catch: java.lang.Throwable -> L66
            com.google.android.gms.measurement.internal.u5 r0 = r12.mo36887a()     // Catch: java.lang.Throwable -> L66
            com.google.android.gms.measurement.internal.s5 r0 = r0.m37580o()     // Catch: java.lang.Throwable -> L66
            java.lang.String r3 = "Error querying user property. appId"
            java.lang.Object r4 = com.google.android.gms.measurement.internal.C10687u5.m37575x(r4)     // Catch: java.lang.Throwable -> L66
            com.google.android.gms.measurement.internal.n5 r12 = r12.m36875D()     // Catch: java.lang.Throwable -> L66
            java.lang.String r12 = r12.m37263c(r6)     // Catch: java.lang.Throwable -> L66
            r0.m37559d(r3, r4, r12, r11)     // Catch: java.lang.Throwable -> L66
        L99:
            if (r2 == 0) goto L9e
            r2.close()
        L9e:
            return r1
        L9f:
            if (r1 == 0) goto La4
            r1.close()
        La4:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10649s.m37492D0(java.lang.String, java.lang.String):com.google.android.gms.measurement.internal.ne");
    }

    /* renamed from: E */
    public final void m37493E(List list) {
        AbstractC13910m.m49335l(list);
        mo36698h();
        m37471j();
        StringBuilder sb2 = new StringBuilder("rowid in (");
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (i11 != 0) {
                sb2.append(",");
            }
            sb2.append(((Long) list.get(i11)).longValue());
        }
        sb2.append(")");
        int iDelete = m37549w0().delete("raw_events", sb2.toString(), null);
        if (iDelete != list.size()) {
            this.f31753a.mo36887a().m37580o().m37558c("Deleted fewer rows from raw events table than expected", Integer.valueOf(iDelete), Integer.valueOf(list.size()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x009f  */
    /* renamed from: E0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List m37494E0(java.lang.String r13) {
        /*
            r12 = this;
            d00.AbstractC13910m.m49329f(r13)
            r12.mo36698h()
            r12.m37471j()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.String r9 = "1000"
            r10 = 0
            android.database.sqlite.SQLiteDatabase r1 = r12.m37549w0()     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteException -> L85
            java.lang.String r2 = "user_attributes"
            java.lang.String r3 = "name"
            java.lang.String r4 = "origin"
            java.lang.String r5 = "set_timestamp"
            java.lang.String r6 = "value"
            java.lang.String[] r3 = new java.lang.String[]{r3, r4, r5, r6}     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteException -> L85
            java.lang.String r4 = "app_id=?"
            java.lang.String[] r5 = new java.lang.String[]{r13}     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteException -> L85
            java.lang.String r8 = "rowid"
            com.google.android.gms.measurement.internal.e7 r11 = r12.f31753a     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteException -> L85
            r11.m36904w()     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteException -> L85
            r6 = 0
            r7 = 0
            android.database.Cursor r10 = r1.query(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteException -> L85
            boolean r1 = r10.moveToFirst()     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteException -> L4f
            if (r1 == 0) goto L9d
        L3c:
            r1 = 0
            java.lang.String r5 = r10.getString(r1)     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteException -> L4f
            r1 = 1
            java.lang.String r1 = r10.getString(r1)     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteException -> L4f
            if (r1 != 0) goto L4a
            java.lang.String r1 = ""
        L4a:
            r4 = r1
            goto L52
        L4c:
            r0 = move-exception
            r13 = r0
            goto La3
        L4f:
            r0 = move-exception
            r3 = r13
            goto L88
        L52:
            r1 = 2
            long r6 = r10.getLong(r1)     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteException -> L4f
            r1 = 3
            java.lang.Object r8 = r12.m37550x(r10, r1)     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteException -> L4f
            if (r8 != 0) goto L71
            com.google.android.gms.measurement.internal.u5 r1 = r11.mo36887a()     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteException -> L4f
            com.google.android.gms.measurement.internal.s5 r1 = r1.m37580o()     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteException -> L4f
            java.lang.String r2 = "Read invalid user property value, ignoring it. appId"
            java.lang.Object r3 = com.google.android.gms.measurement.internal.C10687u5.m37575x(r13)     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteException -> L4f
            r1.m37557b(r2, r3)     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteException -> L4f
            r3 = r13
            goto L7a
        L71:
            com.google.android.gms.measurement.internal.ne r2 = new com.google.android.gms.measurement.internal.ne     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteException -> L4f
            r3 = r13
            r2.<init>(r3, r4, r5, r6, r8)     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteException -> L83
            r0.add(r2)     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteException -> L83
        L7a:
            boolean r13 = r10.moveToNext()     // Catch: java.lang.Throwable -> L4c android.database.sqlite.SQLiteException -> L83
            if (r13 != 0) goto L81
            goto L9d
        L81:
            r13 = r3
            goto L3c
        L83:
            r0 = move-exception
            goto L88
        L85:
            r0 = move-exception
            r3 = r13
            r13 = r0
        L88:
            com.google.android.gms.measurement.internal.e7 r13 = r12.f31753a     // Catch: java.lang.Throwable -> L4c
            com.google.android.gms.measurement.internal.u5 r13 = r13.mo36887a()     // Catch: java.lang.Throwable -> L4c
            com.google.android.gms.measurement.internal.s5 r13 = r13.m37580o()     // Catch: java.lang.Throwable -> L4c
            java.lang.String r1 = "Error querying user properties. appId"
            java.lang.Object r2 = com.google.android.gms.measurement.internal.C10687u5.m37575x(r3)     // Catch: java.lang.Throwable -> L4c
            r13.m37558c(r1, r2, r0)     // Catch: java.lang.Throwable -> L4c
            java.util.List r0 = java.util.Collections.EMPTY_LIST     // Catch: java.lang.Throwable -> L4c
        L9d:
            if (r10 == 0) goto La2
            r10.close()
        La2:
            return r0
        La3:
            if (r10 == 0) goto La8
            r10.close()
        La8:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10649s.m37494E0(java.lang.String):java.util.List");
    }

    /* renamed from: F */
    public final void m37495F(String str) throws SQLException {
        try {
            m37549w0().execSQL("delete from raw_events_metadata where app_id=? and metadata_fingerprint not in (select distinct metadata_fingerprint from raw_events where app_id=?)", new String[]{str, str});
        } catch (SQLiteException e11) {
            this.f31753a.mo36887a().m37580o().m37558c("Failed to remove unused event metadata. appId", C10687u5.m37575x(str), e11);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00b6, code lost:
    
        r0 = r8.mo36887a().m37580o();
        r8.m36904w();
        r0.m37557b("Read more than the max allowed user properties, ignoring excess", 1000);
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0141  */
    /* renamed from: F0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List m37496F0(java.lang.String r23, java.lang.String r24, java.lang.String r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 325
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10649s.m37496F0(java.lang.String, java.lang.String, java.lang.String):java.util.List");
    }

    /* renamed from: G */
    public final long m37497G(String str) {
        AbstractC13910m.m49329f(str);
        return m37511N("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    /* renamed from: G0 */
    public final boolean m37498G0(zzah zzahVar) {
        AbstractC13910m.m49335l(zzahVar);
        mo36698h();
        m37471j();
        String str = zzahVar.f32539a;
        AbstractC13910m.m49335l(str);
        if (m37492D0(str, zzahVar.f32541c.f32569b) == null) {
            long jM37509M = m37509M("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str});
            this.f31753a.m36904w();
            if (jM37509M >= 1000) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(CommonUrlParts.APP_ID, str);
        contentValues.put(Headers.HEADER_KEY_ORIGIN, zzahVar.f32540b);
        contentValues.put("name", zzahVar.f32541c.f32569b);
        m37484s0(contentValues, "value", AbstractC13910m.m49335l(zzahVar.f32541c.m37712i()));
        contentValues.put("active", Boolean.valueOf(zzahVar.f32543e));
        contentValues.put("trigger_event_name", zzahVar.f32544f);
        contentValues.put("trigger_timeout", Long.valueOf(zzahVar.f32546h));
        C10433e7 c10433e7 = this.f31753a;
        contentValues.put("timed_out_event", c10433e7.m36874C().m37421T(zzahVar.f32545g));
        contentValues.put("creation_timestamp", Long.valueOf(zzahVar.f32542d));
        contentValues.put("triggered_event", c10433e7.m36874C().m37421T(zzahVar.f32547i));
        contentValues.put("triggered_timestamp", Long.valueOf(zzahVar.f32541c.f32570c));
        contentValues.put("time_to_live", Long.valueOf(zzahVar.f32548j));
        contentValues.put("expired_event", c10433e7.m36874C().m37421T(zzahVar.f32549k));
        try {
            if (m37549w0().insertWithOnConflict("conditional_properties", null, contentValues, 5) != -1) {
                return true;
            }
            c10433e7.mo36887a().m37580o().m37557b("Failed to insert/update conditional user property (got -1)", C10687u5.m37575x(str));
            return true;
        } catch (SQLiteException e11) {
            this.f31753a.mo36887a().m37580o().m37558c("Error storing conditional user property", C10687u5.m37575x(str), e11);
            return true;
        }
    }

    /* renamed from: H */
    public final boolean m37499H(String str, Long l11, long j11, C9386k6 c9386k6) {
        mo36698h();
        m37471j();
        AbstractC13910m.m49335l(c9386k6);
        AbstractC13910m.m49329f(str);
        AbstractC13910m.m49335l(l11);
        C10433e7 c10433e7 = this.f31753a;
        byte[] bArrM35036b = c9386k6.m35036b();
        c10433e7.mo36887a().m37588w().m37558c("Saving complex main event, appId, data size", c10433e7.m36875D().m37261a(str), Integer.valueOf(bArrM35036b.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put(CommonUrlParts.APP_ID, str);
        contentValues.put("event_id", l11);
        contentValues.put("children_to_process", Long.valueOf(j11));
        contentValues.put("main_event", bArrM35036b);
        try {
            if (m37549w0().insertWithOnConflict("main_event_params", null, contentValues, 5) != -1) {
                return true;
            }
            c10433e7.mo36887a().m37580o().m37557b("Failed to insert complex main event (got -1). appId", C10687u5.m37575x(str));
            return false;
        } catch (SQLiteException e11) {
            this.f31753a.mo36887a().m37580o().m37558c("Error storing complex main event. appId", C10687u5.m37575x(str), e11);
            return false;
        }
    }

    /* JADX WARN: Not initialized variable reg: 9, insn: 0x00f6: MOVE (r8 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]) (LINE:247), block:B:29:0x00f6 */
    /* JADX WARN: Removed duplicated region for block: B:36:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0121  */
    /* renamed from: H0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.measurement.internal.zzah m37500H0(java.lang.String r26, java.lang.String r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 293
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10649s.m37500H0(java.lang.String, java.lang.String):com.google.android.gms.measurement.internal.zzah");
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x006a: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]) (LINE:107), block:B:19:0x006a */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0087  */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.os.Bundle m37501I(java.lang.String r6) throws java.lang.Throwable {
        /*
            r5 = this;
            r5.mo36698h()
            r5.m37471j()
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r5.m37549w0()     // Catch: java.lang.Throwable -> L6c android.database.sqlite.SQLiteException -> L6e
            java.lang.String r2 = "select parameters from default_event_params where app_id=?"
            java.lang.String[] r3 = new java.lang.String[]{r6}     // Catch: java.lang.Throwable -> L6c android.database.sqlite.SQLiteException -> L6e
            android.database.Cursor r1 = r1.rawQuery(r2, r3)     // Catch: java.lang.Throwable -> L6c android.database.sqlite.SQLiteException -> L6e
            boolean r2 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d
            if (r2 != 0) goto L2f
            com.google.android.gms.measurement.internal.e7 r6 = r5.f31753a     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d
            com.google.android.gms.measurement.internal.u5 r6 = r6.mo36887a()     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d
            com.google.android.gms.measurement.internal.s5 r6 = r6.m37588w()     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d
            java.lang.String r2 = "Default event parameters not found"
            r6.m37556a(r2)     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d
            goto L7f
        L2b:
            r6 = move-exception
            goto L6a
        L2d:
            r6 = move-exception
            goto L70
        L2f:
            r2 = 0
            byte[] r2 = r1.getBlob(r2)     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d
            com.google.android.gms.internal.measurement.j6 r3 = com.google.android.gms.internal.measurement.C9386k6.m35084M()     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d java.io.IOException -> L55
            com.google.android.gms.internal.measurement.kb r2 = com.google.android.gms.measurement.internal.C10552le.m37219W(r3, r2)     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d java.io.IOException -> L55
            com.google.android.gms.internal.measurement.j6 r2 = (com.google.android.gms.internal.measurement.C9369j6) r2     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d java.io.IOException -> L55
            com.google.android.gms.internal.measurement.oa r2 = r2.m35209r()     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d java.io.IOException -> L55
            com.google.android.gms.internal.measurement.k6 r2 = (com.google.android.gms.internal.measurement.C9386k6) r2     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d java.io.IOException -> L55
            com.google.android.gms.measurement.internal.ge r6 = r5.f31991b     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d
            r6.m36993K0()     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d
            java.util.List r6 = r2.m35087C()     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d
            android.os.Bundle r6 = com.google.android.gms.measurement.internal.C10552le.m37224q(r6)     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d
            r1.close()
            return r6
        L55:
            r2 = move-exception
            com.google.android.gms.measurement.internal.e7 r3 = r5.f31753a     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d
            com.google.android.gms.measurement.internal.u5 r3 = r3.mo36887a()     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d
            com.google.android.gms.measurement.internal.s5 r3 = r3.m37580o()     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d
            java.lang.String r4 = "Failed to retrieve default event parameters. appId"
            java.lang.Object r6 = com.google.android.gms.measurement.internal.C10687u5.m37575x(r6)     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d
            r3.m37558c(r4, r6, r2)     // Catch: java.lang.Throwable -> L2b android.database.sqlite.SQLiteException -> L2d
            goto L7f
        L6a:
            r0 = r1
            goto L85
        L6c:
            r6 = move-exception
            goto L85
        L6e:
            r6 = move-exception
            r1 = r0
        L70:
            com.google.android.gms.measurement.internal.e7 r2 = r5.f31753a     // Catch: java.lang.Throwable -> L2b
            com.google.android.gms.measurement.internal.u5 r2 = r2.mo36887a()     // Catch: java.lang.Throwable -> L2b
            com.google.android.gms.measurement.internal.s5 r2 = r2.m37580o()     // Catch: java.lang.Throwable -> L2b
            java.lang.String r3 = "Error selecting default event parameters"
            r2.m37557b(r3, r6)     // Catch: java.lang.Throwable -> L2b
        L7f:
            if (r1 == 0) goto L84
            r1.close()
        L84:
            return r0
        L85:
            if (r0 == 0) goto L8a
            r0.close()
        L8a:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10649s.m37501I(java.lang.String):android.os.Bundle");
    }

    /* renamed from: I0 */
    public final int m37502I0(String str, String str2) {
        AbstractC13910m.m49329f(str);
        AbstractC13910m.m49329f(str2);
        mo36698h();
        m37471j();
        try {
            return m37549w0().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e11) {
            C10433e7 c10433e7 = this.f31753a;
            c10433e7.mo36887a().m37580o().m37559d("Error deleting conditional property", C10687u5.m37575x(str), c10433e7.m36875D().m37263c(str2), e11);
            return 0;
        }
    }

    /* renamed from: J */
    public final boolean m37503J(String str, long j11) {
        try {
            if (m37511N("select count(*) from raw_events where app_id=? and timestamp >= ? and name not like '!_%' escape '!' limit 1;", new String[]{str, String.valueOf(j11)}, 0L) > 0) {
                return false;
            }
            return m37511N("select count(*) from raw_events where app_id=? and timestamp >= ? and name like '!_%' escape '!' limit 1;", new String[]{str, String.valueOf(j11)}, 0L) > 0;
        } catch (SQLiteException e11) {
            this.f31753a.mo36887a().m37580o().m37557b("Error checking backfill conditions", e11);
            return false;
        }
    }

    /* renamed from: J0 */
    public final List m37504J0(String str, String str2, String str3) {
        AbstractC13910m.m49329f(str);
        mo36698h();
        m37471j();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb2 = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb2.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(String.valueOf(str3).concat("*"));
            sb2.append(" and name glob ?");
        }
        return m37506K0(sb2.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x011e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02a7 A[Catch: SQLiteException -> 0x02c0, TRY_LEAVE, TryCatch #4 {SQLiteException -> 0x02c0, blocks: (B:94:0x028c, B:96:0x02a7), top: B:108:0x028c }] */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m37505K(java.lang.String r25, java.lang.Long r26, java.lang.String r27, android.os.Bundle r28) {
        /*
            Method dump skipped, instructions count: 738
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10649s.m37505K(java.lang.String, java.lang.Long, java.lang.String, android.os.Bundle):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0056, code lost:
    
        r2 = r12.mo36887a().m37580o();
        r12.m36904w();
        r2.m37557b("Read more than the max allowed conditional properties, ignoring extra", 1000);
     */
    /* renamed from: K0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List m37506K0(java.lang.String r29, java.lang.String[] r30) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10649s.m37506K0(java.lang.String, java.lang.String[]):java.util.List");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0066  */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v9, types: [android.database.Cursor] */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.measurement.internal.C10546l8 m37507L(java.lang.String r5) {
        /*
            r4 = this;
            d00.AbstractC13910m.m49335l(r5)
            r4.mo36698h()
            r4.m37471j()
            java.lang.String[] r5 = new java.lang.String[]{r5}
            java.lang.String r0 = "select consent_state, consent_source from consent_settings where app_id=? limit 1;"
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r4.m37549w0()     // Catch: java.lang.Throwable -> L46 android.database.sqlite.SQLiteException -> L49
            android.database.Cursor r5 = r2.rawQuery(r0, r5)     // Catch: java.lang.Throwable -> L46 android.database.sqlite.SQLiteException -> L49
            boolean r0 = r5.moveToFirst()     // Catch: java.lang.Throwable -> L31 android.database.sqlite.SQLiteException -> L33
            if (r0 != 0) goto L35
            com.google.android.gms.measurement.internal.e7 r0 = r4.f31753a     // Catch: java.lang.Throwable -> L31 android.database.sqlite.SQLiteException -> L33
            com.google.android.gms.measurement.internal.u5 r0 = r0.mo36887a()     // Catch: java.lang.Throwable -> L31 android.database.sqlite.SQLiteException -> L33
            com.google.android.gms.measurement.internal.s5 r0 = r0.m37588w()     // Catch: java.lang.Throwable -> L31 android.database.sqlite.SQLiteException -> L33
            java.lang.String r2 = "No data found"
            r0.m37556a(r2)     // Catch: java.lang.Throwable -> L31 android.database.sqlite.SQLiteException -> L33
        L2d:
            r5.close()
            goto L5e
        L31:
            r0 = move-exception
            goto L44
        L33:
            r0 = move-exception
            goto L4c
        L35:
            r0 = 0
            java.lang.String r0 = r5.getString(r0)     // Catch: java.lang.Throwable -> L31 android.database.sqlite.SQLiteException -> L33
            r2 = 1
            int r2 = r5.getInt(r2)     // Catch: java.lang.Throwable -> L31 android.database.sqlite.SQLiteException -> L33
            com.google.android.gms.measurement.internal.l8 r1 = com.google.android.gms.measurement.internal.C10546l8.m37191f(r0, r2)     // Catch: java.lang.Throwable -> L31 android.database.sqlite.SQLiteException -> L33
            goto L2d
        L44:
            r1 = r5
            goto L64
        L46:
            r5 = move-exception
            r0 = r5
            goto L64
        L49:
            r5 = move-exception
            r0 = r5
            r5 = r1
        L4c:
            com.google.android.gms.measurement.internal.e7 r2 = r4.f31753a     // Catch: java.lang.Throwable -> L31
            com.google.android.gms.measurement.internal.u5 r2 = r2.mo36887a()     // Catch: java.lang.Throwable -> L31
            com.google.android.gms.measurement.internal.s5 r2 = r2.m37580o()     // Catch: java.lang.Throwable -> L31
            java.lang.String r3 = "Error querying database."
            r2.m37557b(r3, r0)     // Catch: java.lang.Throwable -> L31
            if (r5 == 0) goto L5e
            goto L2d
        L5e:
            if (r1 != 0) goto L63
            com.google.android.gms.measurement.internal.l8 r5 = com.google.android.gms.measurement.internal.C10546l8.f31906c
            return r5
        L63:
            return r1
        L64:
            if (r1 == 0) goto L69
            r1.close()
        L69:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10649s.m37507L(java.lang.String):com.google.android.gms.measurement.internal.l8");
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0306  */
    /* renamed from: L0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.measurement.internal.C10384b6 m37508L0(java.lang.String r52) {
        /*
            Method dump skipped, instructions count: 778
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10649s.m37508L0(java.lang.String):com.google.android.gms.measurement.internal.b6");
    }

    /* renamed from: M */
    public final long m37509M(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = m37549w0().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    throw new SQLiteException("Database returned empty set");
                }
                long j11 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j11;
            } catch (SQLiteException e11) {
                this.f31753a.mo36887a().m37580o().m37558c("Database error", str, e11);
                throw e11;
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                cursor.close();
            }
            throw th2;
        }
    }

    /* renamed from: M0 */
    public final void m37510M0(C10384b6 c10384b6, boolean z11, boolean z12) {
        AbstractC13910m.m49335l(c10384b6);
        mo36698h();
        m37471j();
        String strM36811o0 = c10384b6.m36811o0();
        AbstractC13910m.m49335l(strM36811o0);
        ContentValues contentValues = new ContentValues();
        contentValues.put(CommonUrlParts.APP_ID, strM36811o0);
        if (z11) {
            contentValues.put("app_instance_id", (String) null);
        } else if (this.f31991b.m37019g(strM36811o0).m37203o(zzjj.ANALYTICS_STORAGE)) {
            contentValues.put("app_instance_id", c10384b6.m36813p0());
        }
        contentValues.put("gmp_app_id", c10384b6.m36817r0());
        C10472ge c10472ge = this.f31991b;
        if (c10472ge.m37019g(strM36811o0).m37203o(zzjj.AD_STORAGE)) {
            contentValues.put("resettable_device_id_hash", c10384b6.m36825v0());
        }
        contentValues.put("last_bundle_index", Long.valueOf(c10384b6.m36794g()));
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(c10384b6.m36833z0()));
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(c10384b6.m36747B0()));
        contentValues.put(Config.PROPERTY_APP_VERSION, c10384b6.m36751D0());
        contentValues.put("app_store", c10384b6.m36759H0());
        contentValues.put("gmp_version", Long.valueOf(c10384b6.m36763J0()));
        contentValues.put("dev_cert_hash", Long.valueOf(c10384b6.m36767L0()));
        contentValues.put("measurement_enabled", Boolean.valueOf(c10384b6.m36788d()));
        contentValues.put("day", Long.valueOf(c10384b6.m36808n()));
        contentValues.put("daily_public_events_count", Long.valueOf(c10384b6.m36812p()));
        contentValues.put("daily_events_count", Long.valueOf(c10384b6.m36816r()));
        contentValues.put("daily_conversions_count", Long.valueOf(c10384b6.m36820t()));
        contentValues.put("config_fetched_time", Long.valueOf(c10384b6.m36796h()));
        contentValues.put("failed_config_fetch_time", Long.valueOf(c10384b6.m36800j()));
        contentValues.put("app_version_int", Long.valueOf(c10384b6.m36755F0()));
        contentValues.put("firebase_instance_id", c10384b6.m36829x0());
        contentValues.put("daily_error_events_count", Long.valueOf(c10384b6.m36828x()));
        contentValues.put("daily_realtime_events_count", Long.valueOf(c10384b6.m36824v()));
        contentValues.put("health_monitor_sample", c10384b6.m36832z());
        contentValues.put("android_id", (Long) 0L);
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(c10384b6.m36771P()));
        contentValues.put("dynamite_version", Long.valueOf(c10384b6.m36784b()));
        if (c10472ge.m37019g(strM36811o0).m37203o(zzjj.ANALYTICS_STORAGE)) {
            contentValues.put("session_stitching_token", c10384b6.m36821t0());
        }
        contentValues.put("sgtm_upload_enabled", Boolean.valueOf(c10384b6.m36777V()));
        contentValues.put("target_os_version", Long.valueOf(c10384b6.m36779X()));
        contentValues.put("session_stitching_token_hash", Long.valueOf(c10384b6.m36781Z()));
        C9377je.m35061a();
        C10433e7 c10433e7 = this.f31753a;
        if (c10433e7.m36904w().m37142H(strM36811o0, AbstractC10734x4.f32353Q0)) {
            contentValues.put("ad_services_version", Integer.valueOf(c10384b6.m36785b0()));
            contentValues.put("attribution_eligibility_status", Long.valueOf(c10384b6.m36801j0()));
        }
        contentValues.put("unmatched_first_open_without_ad_id", Boolean.valueOf(c10384b6.m36789d0()));
        contentValues.put("npa_metadata_value", c10384b6.m36773R());
        contentValues.put("bundle_delivery_index", Long.valueOf(c10384b6.m36756G()));
        contentValues.put("sgtm_preview_key", c10384b6.m36805l0());
        contentValues.put("dma_consent_state", Integer.valueOf(c10384b6.m36746B()));
        contentValues.put("daily_realtime_dcu_count", Integer.valueOf(c10384b6.m36750D()));
        contentValues.put("serialized_npa_metadata", c10384b6.m36760I());
        contentValues.put("client_upload_eligibility", Integer.valueOf(c10384b6.m36768M()));
        List listM36775T = c10384b6.m36775T();
        if (listM36775T != null) {
            if (listM36775T.isEmpty()) {
                c10433e7.mo36887a().m37583r().m37557b("Safelisted events should not be an empty list. appId", strM36811o0);
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", listM36775T));
            }
        }
        C9393kd.m35123a();
        if (c10433e7.m36904w().m37142H(null, AbstractC10734x4.f32343L0) && !contentValues.containsKey("safelisted_events")) {
            contentValues.put("safelisted_events", (String) null);
        }
        contentValues.put("unmatched_pfo", c10384b6.m36793f0());
        contentValues.put("unmatched_uwa", c10384b6.m36797h0());
        contentValues.put("ad_campaign_info", c10384b6.m36764K());
        try {
            SQLiteDatabase sQLiteDatabaseM37549w0 = m37549w0();
            if (sQLiteDatabaseM37549w0.update("apps", contentValues, "app_id = ?", new String[]{strM36811o0}) == 0 && sQLiteDatabaseM37549w0.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                c10433e7.mo36887a().m37580o().m37557b("Failed to insert/update app (got -1). appId", C10687u5.m37575x(strM36811o0));
            }
        } catch (SQLiteException e11) {
            this.f31753a.mo36887a().m37580o().m37558c("Error storing app. appId", C10687u5.m37575x(strM36811o0), e11);
        }
    }

    /* renamed from: N */
    public final long m37511N(String str, String[] strArr, long j11) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = m37549w0().rawQuery(str, strArr);
                if (cursorRawQuery.moveToFirst()) {
                    j11 = cursorRawQuery.getLong(0);
                }
                cursorRawQuery.close();
                return j11;
            } catch (SQLiteException e11) {
                this.f31753a.mo36887a().m37580o().m37558c("Database error", str, e11);
                throw e11;
            }
        } catch (Throwable th2) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th2;
        }
    }

    /* renamed from: N0 */
    public final C10585o m37512N0(long j11, String str, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17) {
        return m37514O0(j11, str, 1L, false, false, z13, false, z15, z16, z17);
    }

    /* renamed from: O */
    public final String m37513O(String str, String[] strArr, String str2) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = m37549w0().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return "";
                }
                String string = cursorRawQuery.getString(0);
                cursorRawQuery.close();
                return string;
            } catch (SQLiteException e11) {
                this.f31753a.mo36887a().m37580o().m37558c("Database error", str, e11);
                throw e11;
            }
        } catch (Throwable th2) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th2;
        }
    }

    /* renamed from: O0 */
    public final C10585o m37514O0(long j11, String str, long j12, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17) {
        AbstractC13910m.m49329f(str);
        mo36698h();
        m37471j();
        String[] strArr = {str};
        C10585o c10585o = new C10585o();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseM37549w0 = m37549w0();
                cursorQuery = sQLiteDatabaseM37549w0.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count", "daily_realtime_dcu_count", "daily_registered_triggers_count"}, "app_id=?", new String[]{str}, null, null, null);
                if (cursorQuery.moveToFirst()) {
                    if (cursorQuery.getLong(0) == j11) {
                        c10585o.f31998b = cursorQuery.getLong(1);
                        c10585o.f31997a = cursorQuery.getLong(2);
                        c10585o.f31999c = cursorQuery.getLong(3);
                        c10585o.f32000d = cursorQuery.getLong(4);
                        c10585o.f32001e = cursorQuery.getLong(5);
                        c10585o.f32002f = cursorQuery.getLong(6);
                        c10585o.f32003g = cursorQuery.getLong(7);
                    }
                    if (z11) {
                        c10585o.f31998b += j12;
                    }
                    if (z12) {
                        c10585o.f31997a += j12;
                    }
                    if (z13) {
                        c10585o.f31999c += j12;
                    }
                    if (z14) {
                        c10585o.f32000d += j12;
                    }
                    if (z15) {
                        c10585o.f32001e += j12;
                    }
                    if (z16) {
                        c10585o.f32002f += j12;
                    }
                    if (z17) {
                        c10585o.f32003g += j12;
                    }
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("day", Long.valueOf(j11));
                    contentValues.put("daily_public_events_count", Long.valueOf(c10585o.f31997a));
                    contentValues.put("daily_events_count", Long.valueOf(c10585o.f31998b));
                    contentValues.put("daily_conversions_count", Long.valueOf(c10585o.f31999c));
                    contentValues.put("daily_error_events_count", Long.valueOf(c10585o.f32000d));
                    contentValues.put("daily_realtime_events_count", Long.valueOf(c10585o.f32001e));
                    contentValues.put("daily_realtime_dcu_count", Long.valueOf(c10585o.f32002f));
                    contentValues.put("daily_registered_triggers_count", Long.valueOf(c10585o.f32003g));
                    sQLiteDatabaseM37549w0.update("apps", contentValues, "app_id=?", strArr);
                } else {
                    this.f31753a.mo36887a().m37583r().m37557b("Not updating daily counts, app is not known. appId", C10687u5.m37575x(str));
                }
            } catch (SQLiteException e11) {
                this.f31753a.mo36887a().m37580o().m37558c("Error updating daily counts. appId", C10687u5.m37575x(str), e11);
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return c10585o;
        } finally {
        }
    }

    /* renamed from: P */
    public final void m37515P(String str, String str2, ContentValues contentValues) {
        try {
            SQLiteDatabase sQLiteDatabaseM37549w0 = m37549w0();
            if (contentValues.getAsString(CommonUrlParts.APP_ID) == null) {
                this.f31753a.mo36887a().m37582q().m37557b("Value of the primary key is not set.", C10687u5.m37575x(CommonUrlParts.APP_ID));
                return;
            }
            StringBuilder sb2 = new StringBuilder(10);
            sb2.append(CommonUrlParts.APP_ID);
            sb2.append(" = ?");
            if (sQLiteDatabaseM37549w0.update("consent_settings", contentValues, sb2.toString(), new String[]{r2}) == 0 && sQLiteDatabaseM37549w0.insertWithOnConflict("consent_settings", null, contentValues, 5) == -1) {
                this.f31753a.mo36887a().m37580o().m37558c("Failed to insert/update table (got -1). key", C10687u5.m37575x("consent_settings"), C10687u5.m37575x(CommonUrlParts.APP_ID));
            }
        } catch (SQLiteException e11) {
            this.f31753a.mo36887a().m37580o().m37559d("Error storing into table. key", C10687u5.m37575x("consent_settings"), C10687u5.m37575x(CommonUrlParts.APP_ID), e11);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[SYNTHETIC] */
    /* renamed from: P0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.measurement.internal.C10569n m37516P0(java.lang.String r11) {
        /*
            r10 = this;
            d00.AbstractC13910m.m49329f(r11)
            r10.mo36698h()
            r10.m37471j()
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r10.m37549w0()     // Catch: java.lang.Throwable -> L6a android.database.sqlite.SQLiteException -> L6d
            java.lang.String r3 = "apps"
            java.lang.String r0 = "remote_config"
            java.lang.String r4 = "config_last_modified_time"
            java.lang.String r5 = "e_tag"
            java.lang.String[] r4 = new java.lang.String[]{r0, r4, r5}     // Catch: java.lang.Throwable -> L6a android.database.sqlite.SQLiteException -> L6d
            java.lang.String r5 = "app_id=?"
            java.lang.String[] r6 = new java.lang.String[]{r11}     // Catch: java.lang.Throwable -> L6a android.database.sqlite.SQLiteException -> L6d
            r8 = 0
            r9 = 0
            r7 = 0
            android.database.Cursor r2 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L6a android.database.sqlite.SQLiteException -> L6d
            boolean r0 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L57 android.database.sqlite.SQLiteException -> L5a
            if (r0 != 0) goto L2e
            goto L82
        L2e:
            r0 = 0
            byte[] r0 = r2.getBlob(r0)     // Catch: java.lang.Throwable -> L57 android.database.sqlite.SQLiteException -> L5a
            r3 = 1
            java.lang.String r3 = r2.getString(r3)     // Catch: java.lang.Throwable -> L57 android.database.sqlite.SQLiteException -> L5a
            r4 = 2
            java.lang.String r4 = r2.getString(r4)     // Catch: java.lang.Throwable -> L57 android.database.sqlite.SQLiteException -> L5a
            boolean r5 = r2.moveToNext()     // Catch: java.lang.Throwable -> L57 android.database.sqlite.SQLiteException -> L5a
            if (r5 == 0) goto L5c
            com.google.android.gms.measurement.internal.e7 r5 = r10.f31753a     // Catch: java.lang.Throwable -> L57 android.database.sqlite.SQLiteException -> L5a
            com.google.android.gms.measurement.internal.u5 r5 = r5.mo36887a()     // Catch: java.lang.Throwable -> L57 android.database.sqlite.SQLiteException -> L5a
            com.google.android.gms.measurement.internal.s5 r5 = r5.m37580o()     // Catch: java.lang.Throwable -> L57 android.database.sqlite.SQLiteException -> L5a
            java.lang.String r6 = "Got multiple records for app config, expected one. appId"
            java.lang.Object r7 = com.google.android.gms.measurement.internal.C10687u5.m37575x(r11)     // Catch: java.lang.Throwable -> L57 android.database.sqlite.SQLiteException -> L5a
            r5.m37557b(r6, r7)     // Catch: java.lang.Throwable -> L57 android.database.sqlite.SQLiteException -> L5a
            goto L5c
        L57:
            r0 = move-exception
            r11 = r0
            goto L68
        L5a:
            r0 = move-exception
            goto L6f
        L5c:
            if (r0 != 0) goto L5f
            goto L82
        L5f:
            com.google.android.gms.measurement.internal.n r5 = new com.google.android.gms.measurement.internal.n     // Catch: java.lang.Throwable -> L57 android.database.sqlite.SQLiteException -> L5a
            r5.<init>(r0, r3, r4)     // Catch: java.lang.Throwable -> L57 android.database.sqlite.SQLiteException -> L5a
            r2.close()
            return r5
        L68:
            r1 = r2
            goto L88
        L6a:
            r0 = move-exception
            r11 = r0
            goto L88
        L6d:
            r0 = move-exception
            r2 = r1
        L6f:
            com.google.android.gms.measurement.internal.e7 r3 = r10.f31753a     // Catch: java.lang.Throwable -> L57
            com.google.android.gms.measurement.internal.u5 r3 = r3.mo36887a()     // Catch: java.lang.Throwable -> L57
            com.google.android.gms.measurement.internal.s5 r3 = r3.m37580o()     // Catch: java.lang.Throwable -> L57
            java.lang.String r4 = "Error querying remote config. appId"
            java.lang.Object r11 = com.google.android.gms.measurement.internal.C10687u5.m37575x(r11)     // Catch: java.lang.Throwable -> L57
            r3.m37558c(r4, r11, r0)     // Catch: java.lang.Throwable -> L57
        L82:
            if (r2 == 0) goto L87
            r2.close()
        L87:
            return r1
        L88:
            if (r1 == 0) goto L8d
            r1.close()
        L8d:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10649s.m37516P0(java.lang.String):com.google.android.gms.measurement.internal.n");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x012f  */
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.measurement.internal.C10362a0 m37517Q(java.lang.String r30, java.lang.String r31, java.lang.String r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 307
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10649s.m37517Q(java.lang.String, java.lang.String, java.lang.String):com.google.android.gms.measurement.internal.a0");
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0045  */
    /* renamed from: Q0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m37518Q0(com.google.android.gms.internal.measurement.C9588w6 r9, boolean r10) {
        /*
            r8 = this;
            r8.mo36698h()
            r8.m37471j()
            d00.AbstractC13910m.m49335l(r9)
            java.lang.String r0 = r9.m35957C()
            d00.AbstractC13910m.m49329f(r0)
            boolean r0 = r9.m36092u2()
            d00.AbstractC13910m.m49339p(r0)
            r8.m37544u()
            com.google.android.gms.measurement.internal.e7 r0 = r8.f31753a
            n00.f r1 = r0.mo36891e()
            long r1 = r1.currentTimeMillis()
            long r3 = r9.m36095v2()
            r0.m36904w()
            long r5 = com.google.android.gms.measurement.internal.C10521k.m37133q()
            long r5 = r1 - r5
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 < 0) goto L45
            long r3 = r9.m36095v2()
            r0.m36904w()
            long r5 = com.google.android.gms.measurement.internal.C10521k.m37133q()
            long r5 = r5 + r1
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 <= 0) goto L66
        L45:
            com.google.android.gms.measurement.internal.u5 r0 = r0.mo36887a()
            com.google.android.gms.measurement.internal.s5 r0 = r0.m37583r()
            java.lang.String r3 = r9.m35957C()
            java.lang.Object r3 = com.google.android.gms.measurement.internal.C10687u5.m37575x(r3)
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            long r4 = r9.m36095v2()
            java.lang.Long r2 = java.lang.Long.valueOf(r4)
            java.lang.String r4 = "Storing bundle outside of the max uploading time span. appId, now, timestamp"
            r0.m37559d(r4, r3, r1, r2)
        L66:
            byte[] r0 = r9.m35036b()
            r1 = 0
            com.google.android.gms.measurement.internal.ge r2 = r8.f31991b     // Catch: java.io.IOException -> L108
            com.google.android.gms.measurement.internal.le r2 = r2.m36993K0()     // Catch: java.io.IOException -> L108
            byte[] r0 = r2.m37244V(r0)     // Catch: java.io.IOException -> L108
            com.google.android.gms.measurement.internal.e7 r2 = r8.f31753a
            com.google.android.gms.measurement.internal.u5 r3 = r2.mo36887a()
            com.google.android.gms.measurement.internal.s5 r3 = r3.m37588w()
            int r4 = r0.length
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.String r5 = "Saving bundle, size"
            r3.m37557b(r5, r4)
            android.content.ContentValues r3 = new android.content.ContentValues
            r3.<init>()
            java.lang.String r4 = r9.m35957C()
            java.lang.String r5 = "app_id"
            r3.put(r5, r4)
            long r4 = r9.m36095v2()
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            java.lang.String r5 = "bundle_end_timestamp"
            r3.put(r5, r4)
            java.lang.String r4 = "data"
            r3.put(r4, r0)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.String r0 = "has_realtime"
            r3.put(r0, r10)
            boolean r10 = r9.m35966E0()
            if (r10 == 0) goto Lc5
            int r10 = r9.m35970F0()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.String r0 = "retry_count"
            r3.put(r0, r10)
        Lc5:
            android.database.sqlite.SQLiteDatabase r10 = r8.m37549w0()     // Catch: android.database.sqlite.SQLiteException -> Lec
            java.lang.String r0 = "queue"
            r4 = 0
            long r3 = r10.insert(r0, r4, r3)     // Catch: android.database.sqlite.SQLiteException -> Lec
            r5 = -1
            int r10 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r10 != 0) goto Lee
            com.google.android.gms.measurement.internal.u5 r10 = r2.mo36887a()     // Catch: android.database.sqlite.SQLiteException -> Lec
            com.google.android.gms.measurement.internal.s5 r10 = r10.m37580o()     // Catch: android.database.sqlite.SQLiteException -> Lec
            java.lang.String r0 = "Failed to insert bundle (got -1). appId"
            java.lang.String r2 = r9.m35957C()     // Catch: android.database.sqlite.SQLiteException -> Lec
            java.lang.Object r2 = com.google.android.gms.measurement.internal.C10687u5.m37575x(r2)     // Catch: android.database.sqlite.SQLiteException -> Lec
            r10.m37557b(r0, r2)     // Catch: android.database.sqlite.SQLiteException -> Lec
            return r1
        Lec:
            r10 = move-exception
            goto Lf0
        Lee:
            r9 = 1
            return r9
        Lf0:
            com.google.android.gms.measurement.internal.e7 r0 = r8.f31753a
            com.google.android.gms.measurement.internal.u5 r0 = r0.mo36887a()
            com.google.android.gms.measurement.internal.s5 r0 = r0.m37580o()
            java.lang.String r9 = r9.m35957C()
            java.lang.Object r9 = com.google.android.gms.measurement.internal.C10687u5.m37575x(r9)
            java.lang.String r2 = "Error storing bundle. appId"
            r0.m37558c(r2, r9, r10)
            return r1
        L108:
            r10 = move-exception
            com.google.android.gms.measurement.internal.e7 r0 = r8.f31753a
            com.google.android.gms.measurement.internal.u5 r0 = r0.mo36887a()
            com.google.android.gms.measurement.internal.s5 r0 = r0.m37580o()
            java.lang.String r9 = r9.m35957C()
            java.lang.Object r9 = com.google.android.gms.measurement.internal.C10687u5.m37575x(r9)
            java.lang.String r2 = "Data loss. Failed to serialize bundle. appId"
            r0.m37558c(r2, r9, r10)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10649s.m37518Q0(com.google.android.gms.internal.measurement.w6, boolean):boolean");
    }

    /* renamed from: R */
    public final void m37519R(String str, C10362a0 c10362a0) {
        AbstractC13910m.m49335l(c10362a0);
        mo36698h();
        m37471j();
        ContentValues contentValues = new ContentValues();
        String str2 = c10362a0.f31396a;
        contentValues.put(CommonUrlParts.APP_ID, str2);
        contentValues.put("name", c10362a0.f31397b);
        contentValues.put("lifetime_count", Long.valueOf(c10362a0.f31398c));
        contentValues.put("current_bundle_count", Long.valueOf(c10362a0.f31399d));
        contentValues.put("last_fire_timestamp", Long.valueOf(c10362a0.f31401f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(c10362a0.f31402g));
        contentValues.put("last_bundled_day", c10362a0.f31403h);
        contentValues.put("last_sampled_complex_event_id", c10362a0.f31404i);
        contentValues.put("last_sampling_rate", c10362a0.f31405j);
        contentValues.put("current_session_count", Long.valueOf(c10362a0.f31400e));
        Boolean bool = c10362a0.f31406k;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (m37549w0().insertWithOnConflict(str, null, contentValues, 5) == -1) {
                this.f31753a.mo36887a().m37580o().m37557b("Failed to insert/update event aggregates (got -1). appId", C10687u5.m37575x(str2));
            }
        } catch (SQLiteException e11) {
            this.f31753a.mo36887a().m37580o().m37558c("Error storing event aggregates. appId", C10687u5.m37575x(c10362a0.f31396a), e11);
        }
    }

    /* renamed from: S */
    public final void m37520S(String str, String str2) {
        AbstractC13910m.m49329f(str2);
        mo36698h();
        m37471j();
        try {
            m37549w0().delete(str, "app_id=?", new String[]{str2});
        } catch (SQLiteException e11) {
            this.f31753a.mo36887a().m37580o().m37558c("Error deleting snapshot. appId", C10687u5.m37575x(str2), e11);
        }
    }

    /* renamed from: T */
    public final C10520je m37521T(String str, long j11, byte[] bArr, String str2, String str3, int i11, int i12, long j12, long j13, long j14) {
        if (TextUtils.isEmpty(str2)) {
            this.f31753a.mo36887a().m37587v().m37556a("Upload uri is null or empty. Destination is unknown. Dropping batch. ");
            return null;
        }
        try {
            C9505r6 c9505r6 = (C9505r6) C10552le.m37219W(C9556u6.m35620J(), bArr);
            zzlr zzlrVarZzb = zzlr.zzb(i11);
            if (zzlrVarZzb != zzlr.GOOGLE_SIGNAL && zzlrVarZzb != zzlr.GOOGLE_SIGNAL_PENDING && i12 > 0) {
                ArrayList arrayList = new ArrayList();
                Iterator it = c9505r6.m35528v().iterator();
                while (it.hasNext()) {
                    C9572v6 c9572v6 = (C9572v6) ((C9588w6) it.next()).m35342p();
                    c9572v6.m35751D0(i12);
                    arrayList.add((C9588w6) c9572v6.m35209r());
                }
                c9505r6.m35524B();
                c9505r6.m35523A(arrayList);
            }
            HashMap map = new HashMap();
            if (str3 != null) {
                String[] strArrSplit = str3.split("\r\n");
                int length = strArrSplit.length;
                int i13 = 0;
                while (true) {
                    if (i13 >= length) {
                        break;
                    }
                    String str4 = strArrSplit[i13];
                    if (str4.isEmpty()) {
                        break;
                    }
                    String[] strArrSplit2 = str4.split("=", 2);
                    if (strArrSplit2.length != 2) {
                        this.f31753a.mo36887a().m37580o().m37557b("Invalid upload header: ", str4);
                        break;
                    }
                    map.put(strArrSplit2[0], strArrSplit2[1]);
                    i13++;
                }
            }
            C10504ie c10504ie = new C10504ie();
            c10504ie.m37109b(j11);
            c10504ie.m37110c((C9556u6) c9505r6.m35209r());
            c10504ie.m37111d(str2);
            c10504ie.m37112e(map);
            c10504ie.m37113f(zzlrVarZzb);
            c10504ie.m37114g(j12);
            c10504ie.m37115h(j13);
            c10504ie.m37116i(j14);
            c10504ie.m37117j(i12);
            return c10504ie.m37108a();
        } catch (IOException e11) {
            this.f31753a.mo36887a().m37580o().m37558c("Failed to queued MeasurementBatch from upload_queue. appId", str, e11);
            return null;
        }
    }

    /* renamed from: U */
    public final String m37522U() {
        C10433e7 c10433e7 = this.f31753a;
        long jCurrentTimeMillis = c10433e7.mo36891e().currentTimeMillis();
        Locale locale = Locale.US;
        zzlr zzlrVar = zzlr.GOOGLE_SIGNAL;
        Integer numValueOf = Integer.valueOf(zzlrVar.zza());
        Long lValueOf = Long.valueOf(jCurrentTimeMillis);
        c10433e7.m36904w();
        Long l11 = (Long) AbstractC10734x4.f32358T.m37656b(null);
        l11.longValue();
        String str = String.format(locale, "(upload_type = %d AND ABS(creation_timestamp - %d) > %d)", numValueOf, lValueOf, l11);
        Integer numValueOf2 = Integer.valueOf(zzlrVar.zza());
        c10433e7.m36904w();
        String str2 = String.format(locale, "(upload_type != %d AND ABS(creation_timestamp - %d) > %d)", numValueOf2, lValueOf, Long.valueOf(C10521k.m37133q()));
        StringBuilder sb2 = new StringBuilder(str.length() + 5 + str2.length() + 1);
        sb2.append("(");
        sb2.append(str);
        sb2.append(" OR ");
        sb2.append(str2);
        sb2.append(")");
        return sb2.toString();
    }

    /* renamed from: W */
    public final boolean m37523W(String str, zzog zzogVar) {
        mo36698h();
        m37471j();
        AbstractC13910m.m49335l(zzogVar);
        AbstractC13910m.m49329f(str);
        C10433e7 c10433e7 = this.f31753a;
        long jCurrentTimeMillis = c10433e7.mo36891e().currentTimeMillis();
        C10718w4 c10718w4 = AbstractC10734x4.f32428w0;
        long jLongValue = jCurrentTimeMillis - ((Long) c10718w4.m37656b(null)).longValue();
        long j11 = zzogVar.f32557b;
        if (j11 < jLongValue || j11 > ((Long) c10718w4.m37656b(null)).longValue() + jCurrentTimeMillis) {
            c10433e7.mo36887a().m37583r().m37559d("Storing trigger URI outside of the max retention time span. appId, now, timestamp", C10687u5.m37575x(str), Long.valueOf(jCurrentTimeMillis), Long.valueOf(j11));
        }
        c10433e7.mo36887a().m37588w().m37556a("Saving trigger URI");
        ContentValues contentValues = new ContentValues();
        contentValues.put(CommonUrlParts.APP_ID, str);
        contentValues.put("trigger_uri", zzogVar.f32556a);
        contentValues.put("source", Integer.valueOf(zzogVar.f32558c));
        contentValues.put("timestamp_millis", Long.valueOf(j11));
        try {
            if (m37549w0().insert("trigger_uris", null, contentValues) != -1) {
                return true;
            }
            c10433e7.mo36887a().m37580o().m37557b("Failed to insert trigger URI (got -1). appId", C10687u5.m37575x(str));
            return false;
        } catch (SQLiteException e11) {
            this.f31753a.mo36887a().m37580o().m37558c("Error storing trigger URI. appId", C10687u5.m37575x(str), e11);
            return false;
        }
    }

    /* renamed from: X */
    public final void m37524X(String str, C10546l8 c10546l8) {
        AbstractC13910m.m49335l(str);
        AbstractC13910m.m49335l(c10546l8);
        mo36698h();
        m37471j();
        ContentValues contentValues = new ContentValues();
        contentValues.put(CommonUrlParts.APP_ID, str);
        contentValues.put("consent_state", c10546l8.m37201l());
        contentValues.put("consent_source", Integer.valueOf(c10546l8.m37198b()));
        m37515P("consent_settings", CommonUrlParts.APP_ID, contentValues);
    }

    /* renamed from: Y */
    public final C10713w m37525Y(String str) {
        AbstractC13910m.m49335l(str);
        mo36698h();
        m37471j();
        return C10713w.m37644g(m37513O("select dma_consent_settings from consent_settings where app_id=? limit 1;", new String[]{str}, ""));
    }

    /* renamed from: Z */
    public final void m37526Z(String str, C10713w c10713w) {
        AbstractC13910m.m49335l(str);
        AbstractC13910m.m49335l(c10713w);
        mo36698h();
        m37471j();
        C10546l8 c10546l8M37507L = m37507L(str);
        C10546l8 c10546l8 = C10546l8.f31906c;
        if (c10546l8M37507L == c10546l8) {
            m37524X(str, c10546l8);
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(CommonUrlParts.APP_ID, str);
        contentValues.put("dma_consent_settings", c10713w.m37650e());
        m37515P("consent_settings", CommonUrlParts.APP_ID, contentValues);
    }

    /* renamed from: a0 */
    public final void m37527a0(String str, C10546l8 c10546l8) {
        AbstractC13910m.m49335l(str);
        AbstractC13910m.m49335l(c10546l8);
        mo36698h();
        m37471j();
        m37524X(str, m37507L(str));
        ContentValues contentValues = new ContentValues();
        contentValues.put(CommonUrlParts.APP_ID, str);
        contentValues.put("storage_consent_at_bundling", c10546l8.m37201l());
        m37515P("consent_settings", CommonUrlParts.APP_ID, contentValues);
    }

    /* renamed from: b0 */
    public final C10546l8 m37528b0(String str) {
        AbstractC13910m.m49335l(str);
        mo36698h();
        m37471j();
        return C10546l8.m37191f(m37513O("select storage_consent_at_bundling from consent_settings where app_id=? limit 1;", new String[]{str}, ""), 100);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x031c, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x031d, code lost:
    
        r12.put("filter_id", r0);
        r21 = r3;
        r12.put("property_name", r7.m34847E());
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x032f, code lost:
    
        if (r7.m34851I() == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0331, code lost:
    
        r0 = java.lang.Boolean.valueOf(r7.m34852J());
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x033a, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x033b, code lost:
    
        r12.put("session_scoped", r0);
        r12.put("data", r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x034d, code lost:
    
        if (m37549w0().insertWithOnConflict("property_filters", null, r12, 5) != (-1)) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x034f, code lost:
    
        r22.f31753a.mo36887a().m37580o().m37557b("Failed to insert property filter (got -1). appId", com.google.android.gms.measurement.internal.C10687u5.m37575x(r23));
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0363, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0365, code lost:
    
        r0 = r19;
        r3 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x036b, code lost:
    
        r22.f31753a.mo36887a().m37580o().m37558c("Error storing property filter. appId", com.google.android.gms.measurement.internal.C10687u5.m37575x(r23), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x037e, code lost:
    
        m37471j();
        mo36698h();
        d00.AbstractC13910m.m49329f(r23);
        r0 = m37549w0();
        r0.delete("property_filters", "app_id=? and audience_id=?", new java.lang.String[]{r23, java.lang.String.valueOf(r10)});
        r0.delete("event_filters", "app_id=? and audience_id=?", new java.lang.String[]{r23, java.lang.String.valueOf(r10)});
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x03a1, code lost:
    
        r7 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0494, code lost:
    
        r20.endTransaction();
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0497, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0176, code lost:
    
        r11 = r0.m35590E().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0182, code lost:
    
        if (r11.hasNext() == false) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x018e, code lost:
    
        if (((com.google.android.gms.internal.measurement.C9266d4) r11.next()).m34845C() != false) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0190, code lost:
    
        r22.f31753a.mo36887a().m37583r().m37558c("Property filter with no ID. Audience definition ignored. appId, audienceId", com.google.android.gms.measurement.internal.C10687u5.m37575x(r23), java.lang.Integer.valueOf(r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01a9, code lost:
    
        r11 = r0.m35593H().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01b1, code lost:
    
        r12 = r11.hasNext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x01b5, code lost:
    
        r19 = r0;
        r0 = io.appmetrica.analytics.networktasks.internal.CommonUrlParts.APP_ID;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01c3, code lost:
    
        if (r12 == false) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01c5, code lost:
    
        r12 = (com.google.android.gms.internal.measurement.C9569v3) r11.next();
        m37471j();
        mo36698h();
        d00.AbstractC13910m.m49329f(r23);
        d00.AbstractC13910m.m49335l(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01df, code lost:
    
        if (r12.m35724E().isEmpty() == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01e1, code lost:
    
        r0 = r22.f31753a.mo36887a().m37583r();
        r11 = com.google.android.gms.measurement.internal.C10687u5.m37575x(r23);
        r13 = java.lang.Integer.valueOf(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01f9, code lost:
    
        if (r12.m35722C() == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01fb, code lost:
    
        r16 = java.lang.Integer.valueOf(r12.m35723D());
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0206, code lost:
    
        r16 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0208, code lost:
    
        r0.m37559d("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", r11, r13, java.lang.String.valueOf(r16));
        r20 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0213, code lost:
    
        r3 = r12.m35036b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0217, code lost:
    
        r20 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0219, code lost:
    
        r7 = new android.content.ContentValues();
        r7.put(io.appmetrica.analytics.networktasks.internal.CommonUrlParts.APP_ID, r23);
        r7.put("audience_id", java.lang.Integer.valueOf(r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x022c, code lost:
    
        if (r12.m35722C() == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x022e, code lost:
    
        r0 = java.lang.Integer.valueOf(r12.m35723D());
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0237, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x023a, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x023b, code lost:
    
        r7.put("filter_id", r0);
        r7.put("event_name", r12.m35724E());
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x024b, code lost:
    
        if (r12.m35732M() == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x024d, code lost:
    
        r0 = java.lang.Boolean.valueOf(r12.m35733N());
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0256, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0257, code lost:
    
        r7.put("session_scoped", r0);
        r7.put("data", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0269, code lost:
    
        if (m37549w0().insertWithOnConflict("event_filters", null, r7, 5) != (-1)) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x026b, code lost:
    
        r22.f31753a.mo36887a().m37580o().m37557b("Failed to insert event filter (got -1). appId", com.google.android.gms.measurement.internal.C10687u5.m37575x(r23));
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x027e, code lost:
    
        r0 = r19;
        r7 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0286, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0287, code lost:
    
        r22.f31753a.mo36887a().m37580o().m37558c("Error storing event filter. appId", com.google.android.gms.measurement.internal.C10687u5.m37575x(r23), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x029c, code lost:
    
        r20 = r7;
        r3 = r19.m35590E().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x02aa, code lost:
    
        if (r3.hasNext() == false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x02ac, code lost:
    
        r7 = (com.google.android.gms.internal.measurement.C9266d4) r3.next();
        m37471j();
        mo36698h();
        d00.AbstractC13910m.m49329f(r23);
        d00.AbstractC13910m.m49335l(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x02c6, code lost:
    
        if (r7.m34847E().isEmpty() == false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x02c8, code lost:
    
        r0 = r22.f31753a.mo36887a().m37583r();
        r9 = com.google.android.gms.measurement.internal.C10687u5.m37575x(r23);
        r11 = java.lang.Integer.valueOf(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x02e0, code lost:
    
        if (r7.m34845C() == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x02e2, code lost:
    
        r16 = java.lang.Integer.valueOf(r7.m34846D());
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x02ed, code lost:
    
        r16 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x02ef, code lost:
    
        r0.m37559d("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", r9, r11, java.lang.String.valueOf(r16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x02f8, code lost:
    
        r11 = r7.m35036b();
        r12 = new android.content.ContentValues();
        r12.put(r0, r23);
        r19 = r0;
        r12.put("audience_id", java.lang.Integer.valueOf(r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0311, code lost:
    
        if (r7.m34845C() == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0313, code lost:
    
        r0 = java.lang.Integer.valueOf(r7.m34846D());
     */
    /* renamed from: c0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m37529c0(java.lang.String r23, java.util.List r24) {
        /*
            Method dump skipped, instructions count: 1176
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10649s.m37529c0(java.lang.String, java.util.List):void");
    }

    /* renamed from: d0 */
    public final C10362a0 m37530d0(String str, C9386k6 c9386k6, String str2) throws Throwable {
        C10362a0 c10362a0M37517Q = m37517Q("events", str, c9386k6.m35090F());
        if (c10362a0M37517Q == null) {
            C10433e7 c10433e7 = this.f31753a;
            c10433e7.mo36887a().m37583r().m37558c("Event aggregate wasn't created during raw event logging. appId, event", C10687u5.m37575x(str), c10433e7.m36875D().m37261a(str2));
            return new C10362a0(str, c9386k6.m35090F(), 1L, 1L, 1L, c9386k6.m35092H(), 0L, null, null, null, null);
        }
        long j11 = c10362a0M37517Q.f31400e + 1;
        long j12 = c10362a0M37517Q.f31399d + 1;
        return new C10362a0(c10362a0M37517Q.f31396a, c10362a0M37517Q.f31397b, c10362a0M37517Q.f31398c + 1, j12, j11, c10362a0M37517Q.f31401f, c10362a0M37517Q.f31402g, c10362a0M37517Q.f31403h, c10362a0M37517Q.f31404i, c10362a0M37517Q.f31405j, c10362a0M37517Q.f31406k);
    }

    /* renamed from: e0 */
    public final boolean m37531e0() {
        C10433e7 c10433e7 = this.f31753a;
        Context contextMo36890d = c10433e7.mo36890d();
        c10433e7.m36904w();
        return contextMo36890d.getDatabasePath("google_app_measurement.db").exists();
    }

    /* renamed from: f0 */
    public final /* synthetic */ long m37532f0(String str, String[] strArr, long j11) {
        return m37511N("select rowid from raw_events where app_id = ? and timestamp < ? order by rowid desc limit 1", strArr, -1L);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC10647rd
    /* renamed from: l */
    public final boolean mo36860l() {
        return false;
    }

    /* renamed from: m */
    public final long m37533m(String str, C9556u6 c9556u6, String str2, Map map, zzlr zzlrVar, Long l11) {
        int iDelete;
        mo36698h();
        m37471j();
        AbstractC13910m.m49335l(c9556u6);
        AbstractC13910m.m49329f(str);
        mo36698h();
        m37471j();
        if (m37531e0()) {
            C10472ge c10472ge = this.f31991b;
            long jM36933a = c10472ge.m36995L0().f32086f.m36933a();
            C10433e7 c10433e7 = this.f31753a;
            long jElapsedRealtime = c10433e7.mo36891e().elapsedRealtime();
            long jAbs = Math.abs(jElapsedRealtime - jM36933a);
            c10433e7.m36904w();
            if (jAbs > C10521k.m37134r()) {
                c10472ge.m36995L0().f32086f.m36934b(jElapsedRealtime);
                mo36698h();
                m37471j();
                if (m37531e0() && (iDelete = m37549w0().delete("upload_queue", m37522U(), new String[0])) > 0) {
                    c10433e7.mo36887a().m37588w().m37557b("Deleted stale MeasurementBatch rows from upload_queue. rowsDeleted", Integer.valueOf(iDelete));
                }
                AbstractC13910m.m49329f(str);
                mo36698h();
                m37471j();
                try {
                    int iM37139E = c10433e7.m36904w().m37139E(str, AbstractC10734x4.f32320A);
                    if (iM37139E > 0) {
                        m37549w0().delete("upload_queue", "rowid in (SELECT rowid FROM upload_queue WHERE app_id=? ORDER BY rowid DESC LIMIT -1 OFFSET ?)", new String[]{str, String.valueOf(iM37139E)});
                    }
                } catch (SQLiteException e11) {
                    this.f31753a.mo36887a().m37580o().m37558c("Error deleting over the limit queued batches. appId", C10687u5.m37575x(str), e11);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            String str3 = (String) entry.getKey();
            String str4 = (String) entry.getValue();
            StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str4).length());
            sb2.append(str3);
            sb2.append("=");
            sb2.append(str4);
            arrayList.add(sb2.toString());
        }
        byte[] bArrM35036b = c9556u6.m35036b();
        ContentValues contentValues = new ContentValues();
        contentValues.put(CommonUrlParts.APP_ID, str);
        contentValues.put("measurement_batch", bArrM35036b);
        contentValues.put("upload_uri", str2);
        contentValues.put("upload_headers", AbstractC1030f2.m4094a("\r\n", arrayList));
        contentValues.put("upload_type", Integer.valueOf(zzlrVar.zza()));
        C10433e7 c10433e72 = this.f31753a;
        contentValues.put("creation_timestamp", Long.valueOf(c10433e72.mo36891e().currentTimeMillis()));
        contentValues.put("retry_count", (Integer) 0);
        if (l11 != null) {
            contentValues.put("associated_row_id", l11);
        }
        try {
            long jInsert = m37549w0().insert("upload_queue", null, contentValues);
            if (jInsert != -1) {
                return jInsert;
            }
            c10433e72.mo36887a().m37580o().m37557b("Failed to insert MeasurementBatch (got -1) to upload_queue. appId", str);
            return -1L;
        } catch (SQLiteException e12) {
            this.f31753a.mo36887a().m37580o().m37558c("Error storing MeasurementBatch to upload_queue. appId", str, e12);
            return -1L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b5  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.measurement.internal.C10520je m37534n(long r19) throws java.lang.Throwable {
        /*
            r18 = this;
            r18.mo36698h()
            r18.m37471j()
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r18.m37549w0()     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            java.lang.String r3 = "upload_queue"
            java.lang.String r4 = "rowId"
            java.lang.String r5 = "app_id"
            java.lang.String r6 = "measurement_batch"
            java.lang.String r7 = "upload_uri"
            java.lang.String r8 = "upload_headers"
            java.lang.String r9 = "upload_type"
            java.lang.String r10 = "retry_count"
            java.lang.String r11 = "creation_timestamp"
            java.lang.String r12 = "associated_row_id"
            java.lang.String r13 = "last_upload_timestamp"
            java.lang.String[] r4 = new java.lang.String[]{r4, r5, r6, r7, r8, r9, r10, r11, r12, r13}     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            java.lang.String r5 = "rowId=?"
            java.lang.String r0 = java.lang.String.valueOf(r19)     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            java.lang.String[] r6 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            java.lang.String r10 = "1"
            r7 = 0
            r8 = 0
            r9 = 0
            android.database.Cursor r2 = r2.query(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            boolean r0 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L84 android.database.sqlite.SQLiteException -> L86
            if (r0 != 0) goto L42
            r3 = r18
            goto Lab
        L42:
            r0 = 1
            java.lang.String r0 = r2.getString(r0)     // Catch: java.lang.Throwable -> L84 android.database.sqlite.SQLiteException -> L86
            java.lang.Object r0 = d00.AbstractC13910m.m49335l(r0)     // Catch: java.lang.Throwable -> L84 android.database.sqlite.SQLiteException -> L86
            r4 = r0
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L84 android.database.sqlite.SQLiteException -> L86
            r0 = 2
            byte[] r7 = r2.getBlob(r0)     // Catch: java.lang.Throwable -> L84 android.database.sqlite.SQLiteException -> L86
            r0 = 3
            java.lang.String r8 = r2.getString(r0)     // Catch: java.lang.Throwable -> L84 android.database.sqlite.SQLiteException -> L86
            r0 = 4
            java.lang.String r9 = r2.getString(r0)     // Catch: java.lang.Throwable -> L84 android.database.sqlite.SQLiteException -> L86
            r0 = 5
            int r10 = r2.getInt(r0)     // Catch: java.lang.Throwable -> L84 android.database.sqlite.SQLiteException -> L86
            r0 = 6
            int r11 = r2.getInt(r0)     // Catch: java.lang.Throwable -> L84 android.database.sqlite.SQLiteException -> L86
            r0 = 7
            long r12 = r2.getLong(r0)     // Catch: java.lang.Throwable -> L84 android.database.sqlite.SQLiteException -> L86
            r0 = 8
            long r14 = r2.getLong(r0)     // Catch: java.lang.Throwable -> L84 android.database.sqlite.SQLiteException -> L86
            r0 = 9
            long r16 = r2.getLong(r0)     // Catch: java.lang.Throwable -> L84 android.database.sqlite.SQLiteException -> L86
            r3 = r18
            r5 = r19
            com.google.android.gms.measurement.internal.je r0 = r3.m37521T(r4, r5, r7, r8, r9, r10, r11, r12, r14, r16)     // Catch: java.lang.Throwable -> L84 android.database.sqlite.SQLiteException -> L86
            r2.close()
            return r0
        L84:
            r0 = move-exception
            goto L88
        L86:
            r0 = move-exception
            goto L8c
        L88:
            r3 = r18
        L8a:
            r1 = r2
            goto Lb3
        L8c:
            r3 = r18
            goto L98
        L8f:
            r0 = move-exception
            goto L93
        L91:
            r0 = move-exception
            goto L96
        L93:
            r3 = r18
            goto Lb3
        L96:
            r2 = r1
            goto L8c
        L98:
            com.google.android.gms.measurement.internal.e7 r4 = r3.f31753a     // Catch: java.lang.Throwable -> Lb1
            com.google.android.gms.measurement.internal.u5 r4 = r4.mo36887a()     // Catch: java.lang.Throwable -> Lb1
            com.google.android.gms.measurement.internal.s5 r4 = r4.m37580o()     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r5 = "Error to querying MeasurementBatch from upload_queue. rowId"
            java.lang.Long r6 = java.lang.Long.valueOf(r19)     // Catch: java.lang.Throwable -> Lb1
            r4.m37558c(r5, r6, r0)     // Catch: java.lang.Throwable -> Lb1
        Lab:
            if (r2 == 0) goto Lb0
            r2.close()
        Lb0:
            return r1
        Lb1:
            r0 = move-exception
            goto L8a
        Lb3:
            if (r1 == 0) goto Lb8
            r1.close()
        Lb8:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10649s.m37534n(long):com.google.android.gms.measurement.internal.je");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00e1  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List m37535o(java.lang.String r19, com.google.android.gms.measurement.internal.zzon r20, int r21) {
        /*
            r18 = this;
            d00.AbstractC13910m.m49329f(r19)
            r18.mo36698h()
            r18.m37471j()
            java.lang.String r0 = " AND NOT "
            java.lang.String r1 = "app_id=?"
            r2 = 0
            android.database.sqlite.SQLiteDatabase r3 = r18.m37549w0()     // Catch: java.lang.Throwable -> Lb9 android.database.sqlite.SQLiteException -> Lbb
            java.lang.String r4 = "upload_queue"
            java.lang.String r5 = "rowId"
            java.lang.String r6 = "app_id"
            java.lang.String r7 = "measurement_batch"
            java.lang.String r8 = "upload_uri"
            java.lang.String r9 = "upload_headers"
            java.lang.String r10 = "upload_type"
            java.lang.String r11 = "retry_count"
            java.lang.String r12 = "creation_timestamp"
            java.lang.String r13 = "associated_row_id"
            java.lang.String r14 = "last_upload_timestamp"
            java.lang.String[] r5 = new java.lang.String[]{r5, r6, r7, r8, r9, r10, r11, r12, r13, r14}     // Catch: java.lang.Throwable -> Lb9 android.database.sqlite.SQLiteException -> Lbb
            r6 = r20
            java.util.List r6 = r6.f32566a     // Catch: java.lang.Throwable -> Lb9 android.database.sqlite.SQLiteException -> Lbb
            java.lang.String r6 = m37473V(r6)     // Catch: java.lang.Throwable -> Lb9 android.database.sqlite.SQLiteException -> Lbb
            java.lang.String r7 = r18.m37522U()     // Catch: java.lang.Throwable -> Lb9 android.database.sqlite.SQLiteException -> Lbb
            java.lang.String r8 = java.lang.String.valueOf(r6)     // Catch: java.lang.Throwable -> Lb9 android.database.sqlite.SQLiteException -> Lbb
            int r8 = r8.length()     // Catch: java.lang.Throwable -> Lb9 android.database.sqlite.SQLiteException -> Lbb
            int r8 = r8 + 17
            int r9 = r7.length()     // Catch: java.lang.Throwable -> Lb9 android.database.sqlite.SQLiteException -> Lbb
            int r8 = r8 + r9
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb9 android.database.sqlite.SQLiteException -> Lbb
            r9.<init>(r8)     // Catch: java.lang.Throwable -> Lb9 android.database.sqlite.SQLiteException -> Lbb
            r9.append(r1)     // Catch: java.lang.Throwable -> Lb9 android.database.sqlite.SQLiteException -> Lbb
            r9.append(r6)     // Catch: java.lang.Throwable -> Lb9 android.database.sqlite.SQLiteException -> Lbb
            r9.append(r0)     // Catch: java.lang.Throwable -> Lb9 android.database.sqlite.SQLiteException -> Lbb
            r9.append(r7)     // Catch: java.lang.Throwable -> Lb9 android.database.sqlite.SQLiteException -> Lbb
            java.lang.String r6 = r9.toString()     // Catch: java.lang.Throwable -> Lb9 android.database.sqlite.SQLiteException -> Lbb
            java.lang.String[] r7 = new java.lang.String[]{r19}     // Catch: java.lang.Throwable -> Lb9 android.database.sqlite.SQLiteException -> Lbb
            java.lang.String r10 = "creation_timestamp ASC"
            if (r21 <= 0) goto L6a
            java.lang.String r0 = java.lang.String.valueOf(r21)     // Catch: java.lang.Throwable -> Lb9 android.database.sqlite.SQLiteException -> Lbb
            r11 = r0
            goto L6b
        L6a:
            r11 = r2
        L6b:
            r8 = 0
            r9 = 0
            android.database.Cursor r2 = r3.query(r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> Lb9 android.database.sqlite.SQLiteException -> Lbb
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lb9 android.database.sqlite.SQLiteException -> Lbb
            r0.<init>()     // Catch: java.lang.Throwable -> Lb9 android.database.sqlite.SQLiteException -> Lbb
        L76:
            boolean r1 = r2.moveToNext()     // Catch: java.lang.Throwable -> Lb9 android.database.sqlite.SQLiteException -> Lbb
            if (r1 == 0) goto Lbd
            r1 = 0
            long r5 = r2.getLong(r1)     // Catch: java.lang.Throwable -> Lb9 android.database.sqlite.SQLiteException -> Lbb
            r1 = 2
            byte[] r7 = r2.getBlob(r1)     // Catch: java.lang.Throwable -> Lb9 android.database.sqlite.SQLiteException -> Lbb
            r1 = 3
            java.lang.String r8 = r2.getString(r1)     // Catch: java.lang.Throwable -> Lb9 android.database.sqlite.SQLiteException -> Lbb
            r1 = 4
            java.lang.String r9 = r2.getString(r1)     // Catch: java.lang.Throwable -> Lb9 android.database.sqlite.SQLiteException -> Lbb
            r1 = 5
            int r10 = r2.getInt(r1)     // Catch: java.lang.Throwable -> Lb9 android.database.sqlite.SQLiteException -> Lbb
            r1 = 6
            int r11 = r2.getInt(r1)     // Catch: java.lang.Throwable -> Lb9 android.database.sqlite.SQLiteException -> Lbb
            r1 = 7
            long r12 = r2.getLong(r1)     // Catch: java.lang.Throwable -> Lb9 android.database.sqlite.SQLiteException -> Lbb
            r1 = 8
            long r14 = r2.getLong(r1)     // Catch: java.lang.Throwable -> Lb9 android.database.sqlite.SQLiteException -> Lbb
            r1 = 9
            long r16 = r2.getLong(r1)     // Catch: java.lang.Throwable -> Lb9 android.database.sqlite.SQLiteException -> Lbb
            r3 = r18
            r4 = r19
            com.google.android.gms.measurement.internal.je r1 = r3.m37521T(r4, r5, r7, r8, r9, r10, r11, r12, r14, r16)     // Catch: java.lang.Throwable -> Lb9 android.database.sqlite.SQLiteException -> Lbb
            if (r1 == 0) goto L76
            r0.add(r1)     // Catch: java.lang.Throwable -> Lb9 android.database.sqlite.SQLiteException -> Lbb
            goto L76
        Lb9:
            r0 = move-exception
            goto Lc0
        Lbb:
            r0 = move-exception
            goto Lc3
        Lbd:
            r3 = r18
            goto Ld8
        Lc0:
            r3 = r18
            goto Ldf
        Lc3:
            r3 = r18
            com.google.android.gms.measurement.internal.e7 r1 = r3.f31753a     // Catch: java.lang.Throwable -> Lde
            com.google.android.gms.measurement.internal.u5 r1 = r1.mo36887a()     // Catch: java.lang.Throwable -> Lde
            com.google.android.gms.measurement.internal.s5 r1 = r1.m37580o()     // Catch: java.lang.Throwable -> Lde
            java.lang.String r4 = "Error to querying MeasurementBatch from upload_queue. appId"
            r5 = r19
            r1.m37558c(r4, r5, r0)     // Catch: java.lang.Throwable -> Lde
            java.util.List r0 = java.util.Collections.EMPTY_LIST     // Catch: java.lang.Throwable -> Lde
        Ld8:
            if (r2 == 0) goto Ldd
            r2.close()
        Ldd:
            return r0
        Lde:
            r0 = move-exception
        Ldf:
            if (r2 == 0) goto Le4
            r2.close()
        Le4:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10649s.m37535o(java.lang.String, com.google.android.gms.measurement.internal.zzon, int):java.util.List");
    }

    /* renamed from: p */
    public final boolean m37536p(String str) {
        zzlr[] zzlrVarArr = {zzlr.GOOGLE_SIGNAL};
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(zzlrVarArr[0].zza()));
        String strM37473V = m37473V(arrayList);
        String strM37522U = m37522U();
        StringBuilder sb2 = new StringBuilder(String.valueOf(strM37473V).length() + 61 + strM37522U.length());
        sb2.append("SELECT COUNT(1) > 0 FROM upload_queue WHERE app_id=?");
        sb2.append(strM37473V);
        sb2.append(" AND NOT ");
        sb2.append(strM37522U);
        return m37509M(sb2.toString(), new String[]{str}) != 0;
    }

    /* renamed from: q */
    public final void m37537q(Long l11) {
        mo36698h();
        m37471j();
        AbstractC13910m.m49335l(l11);
        try {
            if (m37549w0().delete("upload_queue", "rowid=?", new String[]{l11.toString()}) != 1) {
                this.f31753a.mo36887a().m37583r().m37556a("Deleted fewer rows from upload_queue than expected");
            }
        } catch (SQLiteException e11) {
            this.f31753a.mo36887a().m37580o().m37557b("Failed to delete a MeasurementBatch in a upload_queue table", e11);
            throw e11;
        }
    }

    /* renamed from: q0 */
    public final /* synthetic */ C10519jd m37538q0() {
        return this.f32137e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String m37539r() throws java.lang.Throwable {
        /*
            r6 = this;
            android.database.sqlite.SQLiteDatabase r0 = r6.m37549w0()
            r1 = 0
            java.lang.String r2 = "select app_id from queue order by has_realtime desc, rowid asc limit 1;"
            android.database.Cursor r0 = r0.rawQuery(r2, r1)     // Catch: java.lang.Throwable -> L22 android.database.sqlite.SQLiteException -> L24
            boolean r2 = r0.moveToFirst()     // Catch: java.lang.Throwable -> L1a android.database.sqlite.SQLiteException -> L1c
            if (r2 == 0) goto L36
            r2 = 0
            java.lang.String r1 = r0.getString(r2)     // Catch: java.lang.Throwable -> L1a android.database.sqlite.SQLiteException -> L1c
            r0.close()
            return r1
        L1a:
            r1 = move-exception
            goto L1e
        L1c:
            r2 = move-exception
            goto L27
        L1e:
            r5 = r1
            r1 = r0
            r0 = r5
            goto L3c
        L22:
            r0 = move-exception
            goto L3c
        L24:
            r0 = move-exception
            r2 = r0
            r0 = r1
        L27:
            com.google.android.gms.measurement.internal.e7 r3 = r6.f31753a     // Catch: java.lang.Throwable -> L1a
            com.google.android.gms.measurement.internal.u5 r3 = r3.mo36887a()     // Catch: java.lang.Throwable -> L1a
            com.google.android.gms.measurement.internal.s5 r3 = r3.m37580o()     // Catch: java.lang.Throwable -> L1a
            java.lang.String r4 = "Database error getting next bundle app id"
            r3.m37557b(r4, r2)     // Catch: java.lang.Throwable -> L1a
        L36:
            if (r0 == 0) goto L3b
            r0.close()
        L3b:
            return r1
        L3c:
            if (r1 == 0) goto L41
            r1.close()
        L41:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10649s.m37539r():java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e9 A[Catch: all -> 0x0078, SQLiteException -> 0x007b, TryCatch #3 {all -> 0x0078, blocks: (B:3:0x0016, B:8:0x002a, B:14:0x0048, B:15:0x0064, B:18:0x006c, B:19:0x0070, B:40:0x00c8, B:42:0x00e9, B:43:0x00fe, B:44:0x0102, B:45:0x0112, B:47:0x0118, B:48:0x012b, B:50:0x0137, B:53:0x014b, B:55:0x0168, B:56:0x0171, B:57:0x017b, B:62:0x01ab, B:61:0x0198, B:65:0x01b2, B:52:0x0144, B:67:0x01c7, B:71:0x01dd, B:11:0x003c, B:29:0x0087, B:31:0x008d, B:35:0x009c, B:38:0x00c0, B:32:0x0092), top: B:83:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00fe A[Catch: all -> 0x0078, SQLiteException -> 0x007b, TRY_LEAVE, TryCatch #3 {all -> 0x0078, blocks: (B:3:0x0016, B:8:0x002a, B:14:0x0048, B:15:0x0064, B:18:0x006c, B:19:0x0070, B:40:0x00c8, B:42:0x00e9, B:43:0x00fe, B:44:0x0102, B:45:0x0112, B:47:0x0118, B:48:0x012b, B:50:0x0137, B:53:0x014b, B:55:0x0168, B:56:0x0171, B:57:0x017b, B:62:0x01ab, B:61:0x0198, B:65:0x01b2, B:52:0x0144, B:67:0x01c7, B:71:0x01dd, B:11:0x003c, B:29:0x0087, B:31:0x008d, B:35:0x009c, B:38:0x00c0, B:32:0x0092), top: B:83:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01f2 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* renamed from: r0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m37540r0(java.lang.String r19, long r20, long r22, com.google.android.gms.measurement.internal.C10408ce r24) {
        /*
            Method dump skipped, instructions count: 508
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10649s.m37540r0(java.lang.String, long, long, com.google.android.gms.measurement.internal.ce):void");
    }

    /* renamed from: s */
    public final boolean m37541s() {
        return m37509M("select count(1) > 0 from queue where has_realtime = 1", null) != 0;
    }

    /* renamed from: t */
    public final void m37542t(long j11) {
        mo36698h();
        m37471j();
        try {
            if (m37549w0().delete("queue", "rowid=?", new String[]{String.valueOf(j11)}) == 1) {
            } else {
                throw new SQLiteException("Deleted fewer rows from queue than expected");
            }
        } catch (SQLiteException e11) {
            this.f31753a.mo36887a().m37580o().m37557b("Failed to delete a bundle in a queue table", e11);
            throw e11;
        }
    }

    /* renamed from: t0 */
    public final void m37543t0() {
        m37471j();
        m37549w0().beginTransaction();
    }

    /* renamed from: u */
    public final void m37544u() {
        mo36698h();
        m37471j();
        if (m37531e0()) {
            C10472ge c10472ge = this.f31991b;
            long jM36933a = c10472ge.m36995L0().f32085e.m36933a();
            C10433e7 c10433e7 = this.f31753a;
            long jElapsedRealtime = c10433e7.mo36891e().elapsedRealtime();
            long jAbs = Math.abs(jElapsedRealtime - jM36933a);
            c10433e7.m36904w();
            if (jAbs > C10521k.m37134r()) {
                c10472ge.m36995L0().f32085e.m36934b(jElapsedRealtime);
                mo36698h();
                m37471j();
                if (m37531e0()) {
                    SQLiteDatabase sQLiteDatabaseM37549w0 = m37549w0();
                    String strValueOf = String.valueOf(c10433e7.mo36891e().currentTimeMillis());
                    c10433e7.m36904w();
                    int iDelete = sQLiteDatabaseM37549w0.delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{strValueOf, String.valueOf(C10521k.m37133q())});
                    if (iDelete > 0) {
                        c10433e7.mo36887a().m37588w().m37557b("Deleted stale rows. rowsDeleted", Integer.valueOf(iDelete));
                    }
                }
            }
        }
    }

    /* renamed from: u0 */
    public final void m37545u0() {
        m37471j();
        m37549w0().setTransactionSuccessful();
    }

    /* renamed from: v */
    public final void m37546v(List list) throws SQLException {
        mo36698h();
        m37471j();
        AbstractC13910m.m49335l(list);
        AbstractC13910m.m49337n(list.size());
        if (m37531e0()) {
            String strJoin = TextUtils.join(",", list);
            StringBuilder sb2 = new StringBuilder(String.valueOf(strJoin).length() + 2);
            sb2.append("(");
            sb2.append(strJoin);
            sb2.append(")");
            String string = sb2.toString();
            StringBuilder sb3 = new StringBuilder(string.length() + 80);
            sb3.append("SELECT COUNT(1) FROM queue WHERE rowid IN ");
            sb3.append(string);
            sb3.append(" AND retry_count =  2147483647 LIMIT 1");
            if (m37509M(sb3.toString(), null) > 0) {
                this.f31753a.mo36887a().m37583r().m37556a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase sQLiteDatabaseM37549w0 = m37549w0();
                StringBuilder sb4 = new StringBuilder(string.length() + 127);
                sb4.append("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN ");
                sb4.append(string);
                sb4.append(" AND (retry_count IS NULL OR retry_count < 2147483647)");
                sQLiteDatabaseM37549w0.execSQL(sb4.toString());
            } catch (SQLiteException e11) {
                this.f31753a.mo36887a().m37580o().m37557b("Error incrementing retry count. error", e11);
            }
        }
    }

    /* renamed from: v0 */
    public final void m37547v0() {
        m37471j();
        m37549w0().endTransaction();
    }

    /* renamed from: w */
    public final void m37548w(Long l11) throws SQLException {
        mo36698h();
        m37471j();
        AbstractC13910m.m49335l(l11);
        if (m37531e0()) {
            StringBuilder sb2 = new StringBuilder(l11.toString().length() + 86);
            sb2.append("SELECT COUNT(1) FROM upload_queue WHERE rowid = ");
            sb2.append(l11);
            sb2.append(" AND retry_count =  2147483647 LIMIT 1");
            if (m37509M(sb2.toString(), null) > 0) {
                this.f31753a.mo36887a().m37583r().m37556a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase sQLiteDatabaseM37549w0 = m37549w0();
                long jCurrentTimeMillis = this.f31753a.mo36891e().currentTimeMillis();
                StringBuilder sb3 = new StringBuilder(String.valueOf(jCurrentTimeMillis).length() + 60);
                sb3.append(" SET retry_count = retry_count + 1, last_upload_timestamp = ");
                sb3.append(jCurrentTimeMillis);
                String string = sb3.toString();
                StringBuilder sb4 = new StringBuilder(string.length() + 34 + l11.toString().length() + 29);
                sb4.append("UPDATE upload_queue");
                sb4.append(string);
                sb4.append(" WHERE rowid = ");
                sb4.append(l11);
                sb4.append(" AND retry_count < 2147483647");
                sQLiteDatabaseM37549w0.execSQL(sb4.toString());
            } catch (SQLiteException e11) {
                this.f31753a.mo36887a().m37580o().m37557b("Error incrementing retry count. error", e11);
            }
        }
    }

    /* renamed from: w0 */
    public final SQLiteDatabase m37549w0() {
        mo36698h();
        try {
            return this.f32136d.getWritableDatabase();
        } catch (SQLiteException e11) {
            this.f31753a.mo36887a().m37583r().m37557b("Error opening database", e11);
            throw e11;
        }
    }

    /* renamed from: x */
    public final Object m37550x(Cursor cursor, int i11) {
        int type = cursor.getType(i11);
        if (type == 0) {
            this.f31753a.mo36887a().m37580o().m37556a("Loaded invalid null value from database");
            return null;
        }
        if (type == 1) {
            return Long.valueOf(cursor.getLong(i11));
        }
        if (type == 2) {
            return Double.valueOf(cursor.getDouble(i11));
        }
        if (type == 3) {
            return cursor.getString(i11);
        }
        if (type != 4) {
            this.f31753a.mo36887a().m37580o().m37557b("Loaded invalid unknown value type, ignoring it", Integer.valueOf(type));
            return null;
        }
        this.f31753a.mo36887a().m37580o().m37556a("Loaded invalid blob type value, ignoring it");
        return null;
    }

    /* renamed from: x0 */
    public final C10362a0 m37551x0(String str, String str2) {
        return m37517Q("events", str, str2);
    }

    /* renamed from: y */
    public final long m37552y() {
        return m37511N("select max(bundle_end_timestamp) from queue", null, 0L);
    }

    /* renamed from: y0 */
    public final void m37553y0(C10362a0 c10362a0) {
        m37519R("events", c10362a0);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x009b A[Catch: all -> 0x0074, SQLiteException -> 0x00af, TryCatch #1 {all -> 0x0074, blocks: (B:3:0x001b, B:6:0x0041, B:8:0x0060, B:15:0x007a, B:17:0x009b, B:20:0x00b1, B:23:0x00b7), top: B:29:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b1 A[Catch: all -> 0x0074, SQLiteException -> 0x00af, TRY_LEAVE, TryCatch #1 {all -> 0x0074, blocks: (B:3:0x001b, B:6:0x0041, B:8:0x0060, B:15:0x007a, B:17:0x009b, B:20:0x00b1, B:23:0x00b7), top: B:29:0x001b }] */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long m37554z(java.lang.String r14, java.lang.String r15) {
        /*
            r13 = this;
            d00.AbstractC13910m.m49329f(r14)
            java.lang.String r1 = "first_open_count"
            d00.AbstractC13910m.m49329f(r1)
            r13.mo36698h()
            r13.m37471j()
            android.database.sqlite.SQLiteDatabase r2 = r13.m37549w0()
            r2.beginTransaction()
            java.lang.String r0 = " from app2 where app_id=?"
            java.lang.String r3 = "select "
            r4 = 0
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteException -> L77
            r7 = 48
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteException -> L77
            r6.append(r3)     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteException -> L77
            r6.append(r1)     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteException -> L77
            r6.append(r0)     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteException -> L77
            java.lang.String r0 = r6.toString()     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteException -> L77
            java.lang.String[] r3 = new java.lang.String[]{r14}     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteException -> L77
            r6 = -1
            long r8 = r13.m37511N(r0, r3, r6)     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteException -> L77
            java.lang.String r0 = "app2"
            java.lang.String r3 = "app_id"
            int r10 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r10 != 0) goto L7a
            android.content.ContentValues r8 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteException -> L77
            r8.<init>()     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteException -> L77
            r8.put(r3, r14)     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteException -> L77
            r9 = 0
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteException -> L77
            r8.put(r1, r9)     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteException -> L77
            java.lang.String r10 = "previous_install_count"
            r8.put(r10, r9)     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteException -> L77
            r9 = 0
            r10 = 5
            long r8 = r2.insertWithOnConflict(r0, r9, r8, r10)     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteException -> L77
            int r10 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r10 != 0) goto L79
            com.google.android.gms.measurement.internal.e7 r0 = r13.f31753a     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteException -> L77
            com.google.android.gms.measurement.internal.u5 r0 = r0.mo36887a()     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteException -> L77
            com.google.android.gms.measurement.internal.s5 r0 = r0.m37580o()     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteException -> L77
            java.lang.String r3 = "Failed to insert column (got -1). appId"
            java.lang.Object r8 = com.google.android.gms.measurement.internal.C10687u5.m37575x(r14)     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteException -> L77
            r0.m37558c(r3, r8, r1)     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteException -> L77
            goto Lcb
        L74:
            r0 = move-exception
            r14 = r0
            goto Lcf
        L77:
            r0 = move-exception
            goto Lb7
        L79:
            r8 = r4
        L7a:
            android.content.ContentValues r10 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteException -> Laf
            r10.<init>()     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteException -> Laf
            r10.put(r3, r14)     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteException -> Laf
            r11 = 1
            long r11 = r11 + r8
            java.lang.Long r3 = java.lang.Long.valueOf(r11)     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteException -> Laf
            r10.put(r1, r3)     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteException -> Laf
            java.lang.String r3 = "app_id = ?"
            java.lang.String[] r11 = new java.lang.String[]{r14}     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteException -> Laf
            int r0 = r2.update(r0, r10, r3, r11)     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteException -> Laf
            long r10 = (long) r0     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteException -> Laf
            int r0 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r0 != 0) goto Lb1
            com.google.android.gms.measurement.internal.e7 r0 = r13.f31753a     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteException -> Laf
            com.google.android.gms.measurement.internal.u5 r0 = r0.mo36887a()     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteException -> Laf
            com.google.android.gms.measurement.internal.s5 r0 = r0.m37580o()     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteException -> Laf
            java.lang.String r3 = "Failed to update column (got 0). appId"
            java.lang.Object r4 = com.google.android.gms.measurement.internal.C10687u5.m37575x(r14)     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteException -> Laf
            r0.m37558c(r3, r4, r1)     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteException -> Laf
            goto Lcb
        Laf:
            r0 = move-exception
            goto Lb6
        Lb1:
            r2.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L74 android.database.sqlite.SQLiteException -> Laf
            r6 = r8
            goto Lcb
        Lb6:
            r4 = r8
        Lb7:
            com.google.android.gms.measurement.internal.e7 r3 = r13.f31753a     // Catch: java.lang.Throwable -> L74
            com.google.android.gms.measurement.internal.u5 r3 = r3.mo36887a()     // Catch: java.lang.Throwable -> L74
            com.google.android.gms.measurement.internal.s5 r3 = r3.m37580o()     // Catch: java.lang.Throwable -> L74
            java.lang.String r6 = "Error inserting column. appId"
            java.lang.Object r14 = com.google.android.gms.measurement.internal.C10687u5.m37575x(r14)     // Catch: java.lang.Throwable -> L74
            r3.m37559d(r6, r14, r1, r0)     // Catch: java.lang.Throwable -> L74
            r6 = r4
        Lcb:
            r2.endTransaction()
            return r6
        Lcf:
            r2.endTransaction()
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C10649s.m37554z(java.lang.String, java.lang.String):long");
    }

    /* renamed from: z0 */
    public final void m37555z0(String str) {
        C10362a0 c10362a0M37517Q;
        m37520S("events_snapshot", str);
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = m37549w0().query("events", (String[]) Collections.singletonList("name").toArray(new String[0]), "app_id=?", new String[]{str}, null, null, null);
                if (cursorQuery.moveToFirst()) {
                    do {
                        String string = cursorQuery.getString(0);
                        if (string != null && (c10362a0M37517Q = m37517Q("events", str, string)) != null) {
                            m37519R("events_snapshot", c10362a0M37517Q);
                        }
                    } while (cursorQuery.moveToNext());
                }
            } catch (SQLiteException e11) {
                this.f31753a.mo36887a().m37580o().m37558c("Error creating snapshot. appId", C10687u5.m37575x(str), e11);
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } finally {
        }
    }
}
