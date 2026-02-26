package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.p305io.GZIPCompressor;
import io.appmetrica.analytics.networktasks.internal.DefaultNetworkResponseHandler;
import io.appmetrica.analytics.networktasks.internal.FullUrlFormer;
import io.appmetrica.analytics.networktasks.internal.RequestBodyEncrypter;
import io.appmetrica.analytics.networktasks.internal.RequestDataHolder;
import io.appmetrica.analytics.networktasks.internal.ResponseDataHolder;
import io.appmetrica.analytics.networktasks.internal.RetryPolicyConfig;
import io.appmetrica.analytics.networktasks.internal.SendingDataTaskHelper;
import io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask;
import io.appmetrica.analytics.protobuf.nano.CodedOutputByteBufferNano;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import javax.net.ssl.SSLSocketFactory;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.Wg */
/* loaded from: classes6.dex */
public final class C16037Wg implements UnderlyingNetworkTask {

    /* renamed from: a */
    public final C16348j5 f47028a;

    /* renamed from: b */
    public final LinkedHashMap f47029b;

    /* renamed from: c */
    public C16425m7 f47030c;

    /* renamed from: d */
    public C16302h9 f47031d;

    /* renamed from: e */
    public final C15764L6 f47032e;

    /* renamed from: f */
    public List f47033f;

    /* renamed from: g */
    public int f47034g;

    /* renamed from: h */
    public int f47035h;

    /* renamed from: i */
    public C16013Vg f47036i;

    /* renamed from: j */
    public final C16746z3 f47037j;

    /* renamed from: k */
    public final C16408lf f47038k;

    /* renamed from: l */
    public final C16741yn f47039l;

    /* renamed from: m */
    public final InterfaceC15744Ka f47040m;

    /* renamed from: n */
    public final C15526Bg f47041n;

    /* renamed from: o */
    public final FullUrlFormer f47042o;

    /* renamed from: p */
    public final C16454nb f47043p;

    /* renamed from: q */
    public final RequestDataHolder f47044q;

    /* renamed from: r */
    public final ResponseDataHolder f47045r;

    /* renamed from: s */
    public final SendingDataTaskHelper f47046s;

    /* renamed from: t */
    public int f47047t;

    public C16037Wg(@NonNull C16348j5 c16348j5, @NonNull C15526Bg c15526Bg, @NonNull C16454nb c16454nb, @NonNull FullUrlFormer<C15798Mg> fullUrlFormer, @NonNull RequestDataHolder requestDataHolder, @NonNull ResponseDataHolder responseDataHolder, @NonNull RequestBodyEncrypter requestBodyEncrypter) {
        this(c16348j5, c15526Bg, c16454nb, fullUrlFormer, requestDataHolder, responseDataHolder, c16348j5.m54995h(), c16348j5.m55002o(), c16348j5.m55008u(), requestBodyEncrypter);
    }

    /* renamed from: a */
    public final C16302h9 m54404a(C16013Vg c16013Vg, List list, C15798Mg c15798Mg) {
        C16302h9 c16302h9 = new C16302h9();
        C16101Z8 c16101z8 = new C16101Z8();
        c16101z8.f47235a = WrapUtils.getOrDefaultIfEmpty(this.f47030c.f48138b, c15798Mg.getUuid());
        c16101z8.f47236b = WrapUtils.getOrDefaultIfEmpty(this.f47030c.f48137a, c15798Mg.getDeviceId());
        this.f47034g = CodedOutputByteBufferNano.computeMessageSize(4, c16101z8) + this.f47034g;
        c16302h9.f47812b = c16101z8;
        C16615tm c16615tmM54880y = C16278ga.f47728C.m54880y();
        C15965Tg c15965Tg = new C15965Tg(this, c16302h9);
        synchronized (c16615tmM54880y) {
            c16615tmM54880y.f48653a.mo54376a(c15965Tg);
        }
        List list2 = c16013Vg.f46979a;
        c16302h9.f47811a = (C16227e9[]) list2.toArray(new C16227e9[list2.size()]);
        c16302h9.f47813c = m54399a(c16013Vg.f46981c);
        c16302h9.f47815e = (String[]) list.toArray(new String[list.size()]);
        this.f47034g = CodedOutputByteBufferNano.computeTagSize(8) + this.f47034g;
        return c16302h9;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    @NonNull
    public final String description() {
        return "ReportTask_" + this.f47028a.f47953b.f47413b;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    @NonNull
    public final FullUrlFormer<?> getFullUrlFormer() {
        return this.f47042o;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    @NonNull
    public final RequestDataHolder getRequestDataHolder() {
        return this.f47044q;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    @NonNull
    public final ResponseDataHolder getResponseDataHolder() {
        return this.f47045r;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    @Nullable
    public final RetryPolicyConfig getRetryPolicyConfig() {
        return ((C15798Mg) this.f47028a.f47963l.m55468a()).getRetryPolicyConfig();
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    @Nullable
    public final SSLSocketFactory getSslSocketFactory() {
        ((C15730Jk) C16278ga.f47728C.m54879x()).getClass();
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0051 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0052  */
    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onCreateTask() {
        /*
            Method dump skipped, instructions count: 305
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C16037Wg.onCreateTask():boolean");
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onPerformRequest() {
        this.f47046s.onPerformRequest();
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onPostRequestComplete(boolean z11) {
        if (z11) {
            m54405a(false);
        } else if (this.f47045r.getResponseCode() == 400) {
            m54405a(true);
        }
        if (z11 && this.f47038k.f46585b) {
            for (int i11 = 0; i11 < this.f47036i.f46979a.size(); i11++) {
                this.f47038k.m55091a((C16227e9) this.f47036i.f46979a.get(i11), "Event sent");
            }
        }
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final boolean onRequestComplete() {
        return this.f47046s.isResponseValid();
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onRequestError(@Nullable Throwable th2) {
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onShouldNotExecute() {
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onSuccessfulTaskFinished() {
        this.f47028a.f47968q.m55206b();
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onTaskAdded() {
        this.f47028a.f47968q.f48292c.set(false);
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onTaskFinished() {
        SQLiteDatabase writableDatabase;
        C15764L6 c15764l6 = this.f47028a.f47957f;
        c15764l6.getClass();
        try {
            c15764l6.f46431b.lock();
            if (c15764l6.f46438i.get() > ((C15798Mg) c15764l6.f46437h.f47963l.m55468a()).f46540w && (writableDatabase = c15764l6.f46432c.getWritableDatabase()) != null) {
                c15764l6.f46438i.addAndGet(-c15764l6.m53972a(writableDatabase));
            }
        } catch (Throwable unused) {
        }
        c15764l6.f46431b.unlock();
        this.f47028a.f47968q.f48292c.set(true);
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onTaskRemoved() {
        this.f47028a.f47968q.f48292c.set(true);
    }

    @Override // io.appmetrica.analytics.networktasks.internal.UnderlyingNetworkTask
    public final void onUnsuccessfulTaskFinished() {
    }

    public C16037Wg(C16348j5 c16348j5, C15526Bg c15526Bg, C16454nb c16454nb, FullUrlFormer fullUrlFormer, RequestDataHolder requestDataHolder, ResponseDataHolder responseDataHolder, C15764L6 c15764l6, C16408lf c16408lf, C16741yn c16741yn, RequestBodyEncrypter requestBodyEncrypter) {
        this(c16348j5, c16408lf, c15764l6, c15526Bg, c16741yn, c16454nb, new C16746z3(1024000, "event value in ReportTask", c16408lf), AbstractC16494p1.m55214a(), fullUrlFormer, requestDataHolder, responseDataHolder, requestBodyEncrypter);
    }

    public C16037Wg(C16348j5 c16348j5, C16408lf c16408lf, C15764L6 c15764l6, C15526Bg c15526Bg, C16741yn c16741yn, C16454nb c16454nb, C16746z3 c16746z3, C16437mj c16437mj, FullUrlFormer fullUrlFormer, RequestDataHolder requestDataHolder, ResponseDataHolder responseDataHolder, RequestBodyEncrypter requestBodyEncrypter) {
        this.f47029b = new LinkedHashMap();
        this.f47034g = 0;
        this.f47035h = -1;
        this.f47046s = new SendingDataTaskHelper(requestBodyEncrypter, new GZIPCompressor(), requestDataHolder, responseDataHolder, new DefaultNetworkResponseHandler());
        this.f47041n = c15526Bg;
        this.f47028a = c16348j5;
        this.f47032e = c15764l6;
        this.f47038k = c16408lf;
        this.f47037j = c16746z3;
        this.f47039l = c16741yn;
        this.f47043p = c16454nb;
        this.f47040m = c16437mj;
        this.f47044q = requestDataHolder;
        this.f47045r = responseDataHolder;
        this.f47042o = fullUrlFormer;
    }

    /* renamed from: a */
    public static C16029W8[] m54399a(JSONObject jSONObject) {
        int length = jSONObject.length();
        if (length <= 0) {
            return null;
        }
        C16029W8[] c16029w8Arr = new C16029W8[length];
        Iterator<String> itKeys = jSONObject.keys();
        int i11 = 0;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                C16029W8 c16029w8 = new C16029W8();
                c16029w8.f47013a = next;
                c16029w8.f47014b = jSONObject.getString(next);
                c16029w8Arr[i11] = c16029w8;
            } catch (Throwable unused) {
            }
            i11++;
        }
        return c16029w8Arr;
    }

    /* renamed from: a */
    public final void m54405a(boolean z11) {
        boolean z12;
        C16741yn c16741yn = this.f47039l;
        int i11 = this.f47047t;
        synchronized (c16741yn) {
            C16766zn c16766zn = c16741yn.f48915a;
            c16766zn.m55624a(c16766zn.m55623a().put("report_request_id", i11));
        }
        C16227e9[] c16227e9Arr = this.f47031d.f47811a;
        int i12 = 0;
        while (i12 < c16227e9Arr.length) {
            try {
                C16227e9 c16227e9 = c16227e9Arr[i12];
                long jLongValue = ((Long) this.f47033f.get(i12)).longValue();
                EnumC16163bk enumC16163bk = (EnumC16163bk) AbstractC16383kf.f48053b.get(c16227e9.f47601b.f47527c);
                if (enumC16163bk == null) {
                    enumC16163bk = EnumC16163bk.FOREGROUND;
                }
                z12 = z11;
                try {
                    this.f47032e.m53976a(jLongValue, enumC16163bk.f47403a, c16227e9.f47602c.length, z12);
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                z12 = z11;
            }
            i12++;
            z11 = z12;
        }
        C15764L6 c15764l6 = this.f47032e;
        long jM54449a = this.f47028a.f47962k.m54449a();
        c15764l6.f46431b.lock();
        try {
            if (AbstractC15540C5.f45958a.booleanValue()) {
                c15764l6.m53982c();
            }
            SQLiteDatabase writableDatabase = c15764l6.f46432c.getWritableDatabase();
            if (writableDatabase != null) {
                writableDatabase.delete("sessions", AbstractC15490A5.f45872c, new String[]{String.valueOf(jM54449a)});
            }
        } catch (Throwable unused3) {
        }
        c15764l6.f46431b.unlock();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00e0 A[LOOP:1: B:42:0x00da->B:44:0x00e0, LOOP_END] */
    @androidx.annotation.NonNull
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final io.appmetrica.analytics.impl.C16013Vg m54403a(@androidx.annotation.NonNull io.appmetrica.analytics.impl.C15798Mg r17) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C16037Wg.m54403a(io.appmetrica.analytics.impl.Mg):io.appmetrica.analytics.impl.Vg");
    }

    /* renamed from: a */
    public static C16193d0 m54398a(ContentValues contentValues) {
        C16250f7 model = new C16275g7(null, 1, null).toModel(contentValues);
        return new C16193d0((String) WrapUtils.getOrDefault(model.f47659g.f47571g, ""), ((Long) WrapUtils.getOrDefault(model.f47659g.f47572h, 0L)).longValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0066 A[Catch: all -> 0x0096, TryCatch #1 {all -> 0x0096, blocks: (B:8:0x0026, B:9:0x002c, B:11:0x0033, B:26:0x0066, B:28:0x006c, B:37:0x008e, B:44:0x00a3, B:46:0x00b2, B:53:0x00be, B:52:0x00bd, B:49:0x00b8, B:54:0x00c4, B:57:0x00d6, B:60:0x00dd, B:41:0x009b, B:63:0x00e5, B:24:0x0060, B:64:0x00ea, B:66:0x00f0), top: B:80:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00e5 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final io.appmetrica.analytics.impl.C15989Ug m54402a(long r17, io.appmetrica.analytics.impl.C16202d9 r19, io.appmetrica.analytics.impl.C15798Mg r20, java.util.ArrayList r21, int r22) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C16037Wg.m54402a(long, io.appmetrica.analytics.impl.d9, io.appmetrica.analytics.impl.Mg, java.util.ArrayList, int):io.appmetrica.analytics.impl.Ug");
    }

    /* renamed from: a */
    public final Cursor m54400a() {
        SQLiteDatabase readableDatabase;
        C15764L6 c15764l6 = this.f47032e;
        LinkedHashMap linkedHashMap = this.f47029b;
        c15764l6.f46430a.lock();
        try {
            readableDatabase = c15764l6.f46432c.getReadableDatabase();
        } catch (Throwable unused) {
        }
        Cursor cursorQuery = readableDatabase != null ? readableDatabase.query("sessions", null, C15764L6.m53969a(linkedHashMap), C15764L6.m53971a(new String[]{Long.toString(0L)}, linkedHashMap), null, null, "id ASC", null) : null;
        c15764l6.f46430a.unlock();
        return cursorQuery;
    }

    /* renamed from: a */
    public final Cursor m54401a(long j11, EnumC16163bk enumC16163bk) {
        SQLiteDatabase readableDatabase;
        C15764L6 c15764l6 = this.f47032e;
        c15764l6.f46430a.lock();
        try {
            readableDatabase = c15764l6.f46432c.getReadableDatabase();
        } catch (Throwable unused) {
        }
        Cursor cursorQuery = readableDatabase != null ? readableDatabase.query("events", null, "session_id = ? AND session_type = ?", new String[]{Long.toString(j11), Integer.toString(enumC16163bk.f47403a)}, null, null, "number_in_session ASC", null) : null;
        c15764l6.f46430a.unlock();
        return cursorQuery;
    }
}
