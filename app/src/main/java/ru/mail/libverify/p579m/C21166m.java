package ru.mail.libverify.p579m;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.collection.C1399m;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import hh0.AbstractC15131a;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.android.agoo.common.AgooConstants;
import ru.mail.libverify.p568c.InterfaceC21117b;
import ru.mail.libverify.p579m.InterfaceC21170q;
import ru.mail.libverify.p582o0.AbstractC21222f;
import ru.mail.libverify.p582o0.AbstractC21229m;
import ug0.HandlerC22240a;

/* renamed from: ru.mail.libverify.m.m */
/* loaded from: classes6.dex */
public final class C21166m implements InterfaceC21170q {

    /* renamed from: h */
    public static final Pattern f62904h = Pattern.compile(".*", 32);

    /* renamed from: i */
    public static final Pattern f62905i = Pattern.compile("content://sms/[0-9]+");

    /* renamed from: a */
    public LinkedHashMap f62906a = new LinkedHashMap();

    /* renamed from: b */
    public final ContentResolver f62907b;

    /* renamed from: c */
    public final InterfaceC21117b f62908c;

    /* renamed from: d */
    public long f62909d;

    /* renamed from: e */
    public String[] f62910e;

    /* renamed from: f */
    public String f62911f;

    /* renamed from: g */
    public C1399m f62912g;

    /* renamed from: ru.mail.libverify.m.m$a */
    public class a implements InterfaceC21158e {

        /* renamed from: a */
        public final /* synthetic */ d f62913a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC21170q.e f62914b;

        public a(d dVar, InterfaceC21170q.e eVar) {
            this.f62913a = dVar;
            this.f62914b = eVar;
        }

        @Override // ru.mail.libverify.p579m.InterfaceC21158e
        /* renamed from: a */
        public final void mo68038a() {
            synchronized (C21166m.this) {
                try {
                    List list = (List) C21166m.this.f62906a.get(this.f62913a);
                    list.remove(this.f62914b);
                    if (list.isEmpty()) {
                        C21166m.this.f62906a.remove(this.f62913a);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: ru.mail.libverify.m.m$b */
    public static class b extends C1399m {

        /* renamed from: e */
        public final int f62916e = 128;

        @Override // androidx.collection.C1399m
        /* renamed from: m */
        public final void mo5566m(long j11, Object obj) {
            if (m5569p() == this.f62916e && m5562f(j11) == null) {
                m5568o(0);
            }
            super.mo5566m(j11, obj);
        }

        @Override // androidx.collection.C1399m
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("{");
            for (int i11 = 0; i11 < m5569p(); i11++) {
                if (i11 > 0) {
                    sb2.append(AVFSCacheConstants.COMMA_SEP);
                }
                sb2.append(m5565l(i11) + StringUtils.PROCESS_POSTFIX_DELIMITER + m5570q(i11));
            }
            sb2.append('}');
            return sb2.toString();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* renamed from: ru.mail.libverify.m.m$c */
    public static class c {
        private static final /* synthetic */ c[] $VALUES;
        public static final c DRAFT;
        public static final c FAILED;
        public static final c INBOX;
        public static final c OUTBOX;
        public static final c QUEUED;
        public static final c SENT;
        public static final c UNKNOWN;
        private static final SparseArray<c> values;
        private final int mCode;

        /* renamed from: ru.mail.libverify.m.m$c$a */
        public enum a extends c {
            @Override // ru.mail.libverify.p579m.C21166m.c
            /* renamed from: a */
            public final void mo68081a(C21166m c21166m, C21155b c21155b) {
                AbstractC15131a.m52863l("SmsManager", ">>> onReceived(%s)", c21155b);
                Iterator it = c21166m.m68074m(c21155b).iterator();
                while (it.hasNext()) {
                    ((InterfaceC21170q.e) it.next()).mo67496c(c21155b);
                }
            }

            private a() {
                super("INBOX", 0, 1);
            }
        }

        /* renamed from: ru.mail.libverify.m.m$c$b */
        public enum b extends c {
            @Override // ru.mail.libverify.p579m.C21166m.c
            /* renamed from: a */
            public final void mo68081a(C21166m c21166m, C21155b c21155b) {
                AbstractC15131a.m52863l("SmsManager", ">>> onSent(%s)", c21155b);
                Iterator it = c21166m.m68074m(c21155b).iterator();
                while (it.hasNext()) {
                    ((InterfaceC21170q.e) it.next()).mo68084a(c21155b);
                }
            }

            private b() {
                super("SENT", 1, 2);
            }
        }

        /* renamed from: ru.mail.libverify.m.m$c$c, reason: collision with other inner class name */
        public enum C23827c extends c {
            @Override // ru.mail.libverify.p579m.C21166m.c
            /* renamed from: a */
            public final void mo68081a(C21166m c21166m, C21155b c21155b) {
                AbstractC15131a.m52863l("SmsManager", ">>> onSending(%s)", c21155b);
                Iterator it = c21166m.m68074m(c21155b).iterator();
                while (it.hasNext()) {
                    ((InterfaceC21170q.e) it.next()).mo68086d(c21155b);
                }
            }

            private C23827c() {
                super("OUTBOX", 3, 4);
            }
        }

        /* renamed from: ru.mail.libverify.m.m$c$d */
        public enum d extends c {
            @Override // ru.mail.libverify.p579m.C21166m.c
            /* renamed from: a */
            public final void mo68081a(C21166m c21166m, C21155b c21155b) {
                AbstractC15131a.m52863l("SmsManager", ">>> onSendingFailed(%s)", c21155b);
                Iterator it = c21166m.m68074m(c21155b).iterator();
                while (it.hasNext()) {
                    ((InterfaceC21170q.e) it.next()).mo68085b(c21155b);
                }
            }

            private d() {
                super("FAILED", 4, 5);
            }
        }

        /* renamed from: ru.mail.libverify.m.m$c$e */
        public class e extends SparseArray {
            public e() {
                for (c cVar : c.values()) {
                    put(cVar.mCode, cVar);
                }
            }
        }

        static {
            a aVar = new a();
            INBOX = aVar;
            b bVar = new b();
            SENT = bVar;
            c cVar = new c("DRAFT", 2, 3);
            DRAFT = cVar;
            C23827c c23827c = new C23827c();
            OUTBOX = c23827c;
            d dVar = new d();
            FAILED = dVar;
            c cVar2 = new c("QUEUED", 5, 6);
            QUEUED = cVar2;
            c cVar3 = new c("UNKNOWN", 6, -1);
            UNKNOWN = cVar3;
            $VALUES = new c[]{aVar, bVar, cVar, c23827c, dVar, cVar2, cVar3};
            values = new e();
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }

        private c(String str, int i11, int i12) {
            this.mCode = i12;
        }

        /* renamed from: a */
        public void mo68081a(C21166m c21166m, C21155b c21155b) {
            AbstractC15131a.m52863l("SmsManager", ">>> Unprocessable message type: %s", c21155b.m68036d());
        }

        /* renamed from: a */
        public static c m68080a(int i11) {
            c cVar = values.get(i11);
            return cVar == null ? UNKNOWN : cVar;
        }
    }

    /* renamed from: ru.mail.libverify.m.m$d */
    public static class d {

        /* renamed from: a */
        public final Pattern f62917a;

        /* renamed from: b */
        public final Pattern f62918b;

        /* renamed from: c */
        public final String f62919c;

        /* renamed from: d */
        public final String f62920d;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            return this.f62920d.equals(dVar.f62920d) && this.f62919c.equals(dVar.f62919c);
        }

        public final int hashCode() {
            return this.f62920d.hashCode() + (this.f62919c.hashCode() * 31);
        }

        public d(Pattern pattern, Pattern pattern2) {
            this.f62918b = pattern;
            this.f62917a = pattern2;
            this.f62919c = pattern2.pattern();
            this.f62920d = pattern.pattern();
        }
    }

    /* renamed from: ru.mail.libverify.m.m$e */
    public class e extends ContentObserver {
        public e(HandlerC22240a handlerC22240a) {
            super(handlerC22240a);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z11) {
            onChange(z11, null);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z11, Uri uri) {
            C21166m c21166m = C21166m.this;
            c21166m.getClass();
            AbstractC15131a.m52863l("SmsManager", "Got some message folder change: uri=%s", uri);
            c21166m.f62908c.mo67723a().post(new RunnableC21173t(c21166m, uri));
        }
    }

    public C21166m(InterfaceC21117b interfaceC21117b) {
        String[] strArr = {"_id", "type", "address", AgooConstants.MESSAGE_BODY};
        this.f62910e = strArr;
        this.f62911f = "_id ASC";
        this.f62912g = new b();
        this.f62908c = interfaceC21117b;
        ContentResolver contentResolver = interfaceC21117b.mo67727e().getContext().getContentResolver();
        this.f62907b = contentResolver;
        if (!AbstractC21229m.m68283m(interfaceC21117b.mo67727e().getContext(), "android.permission.READ_SMS")) {
            AbstractC15131a.m52859h("SmsManager", "can't init SmsManager without %s", "android.permission.READ_SMS");
            return;
        }
        m68078q();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = contentResolver.query(AbstractC21154a.f62873a, strArr, null, null, "_id DESC LIMIT 128");
            } catch (Exception e11) {
                AbstractC15131a.m52858g("SmsManager", "prefillKnownMessages error", e11);
                if (cursorQuery != null) {
                }
            }
            try {
                if (cursorQuery == null) {
                    if (cursorQuery != null) {
                    }
                    this.f62907b.registerContentObserver(AbstractC21154a.f62873a, true, new e(this.f62908c.mo67723a()));
                    return;
                } else {
                    C21159f c21159f = new C21159f(cursorQuery);
                    while (c21159f.m68041c()) {
                        C21155b c21155bM68039a = c21159f.m68039a();
                        this.f62912g.mo5566m(c21155bM68039a.m68033a(), c21155bM68039a.m68036d());
                    }
                }
                this.f62907b.registerContentObserver(AbstractC21154a.f62873a, true, new e(this.f62908c.mo67723a()));
                return;
            } catch (Exception e12) {
                AbstractC15131a.m52858g("SmsManager", "start error", e12);
                return;
            }
            cursorQuery.close();
        } catch (Throwable th2) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th2;
        }
    }

    /* renamed from: m */
    public final ArrayList m68074m(C21155b c21155b) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(c21155b.m68034b()) || TextUtils.isEmpty(c21155b.m68035c())) {
            return arrayList;
        }
        synchronized (this) {
            try {
                for (Map.Entry entry : this.f62906a.entrySet()) {
                    d dVar = (d) entry.getKey();
                    if (dVar.f62918b.matcher(c21155b.m68034b()).matches() && dVar.f62917a.matcher(c21155b.m68035c()).matches()) {
                        arrayList.addAll((Collection) entry.getValue());
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return arrayList;
    }

    /* renamed from: n */
    public final InterfaceC21158e m68075n(Pattern pattern, Pattern pattern2, InterfaceC21170q.e eVar) {
        d dVar = new d(pattern, pattern2);
        synchronized (this) {
            try {
                List arrayList = (List) this.f62906a.get(dVar);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.f62906a.put(dVar, arrayList);
                }
                arrayList.add(eVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return new a(dVar, eVar);
    }

    /* renamed from: o */
    public final C21167n m68076o() {
        return new C21167n(new InterfaceC21168o() { // from class: ru.mail.libverify.m.r
            @Override // ru.mail.libverify.p579m.InterfaceC21168o
            /* renamed from: a */
            public final InterfaceC21158e mo68087a(Pattern pattern, Pattern pattern2, InterfaceC21170q.e eVar) {
                return this.f62927a.m68075n(pattern, pattern2, eVar);
            }
        });
    }

    /* renamed from: p */
    public final void m68077p(Uri uri) throws NumberFormatException {
        String string = uri.toString();
        try {
            this.f62912g.m5567n(Long.parseLong(string.substring(string.lastIndexOf(47) + 1)));
        } catch (IndexOutOfBoundsException e11) {
            AbstractC21222f.m68250c("SmsManager", "untrackMessage", e11);
        } catch (NumberFormatException e12) {
            AbstractC21222f.m68250c("SmsManager", "untrackMessage", new Exception(uri.toString(), e12));
        }
    }

    /* renamed from: q */
    public final void m68078q() {
        long j11;
        Cursor cursorQuery;
        try {
            cursorQuery = this.f62907b.query(AbstractC21154a.f62873a, new String[]{"_id"}, null, null, "_id DESC LIMIT 1");
        } catch (Exception e11) {
            AbstractC15131a.m52858g("SmsManager", "obtainLastSmsId error", e11);
        }
        if (cursorQuery != null) {
            try {
                if (cursorQuery.moveToFirst()) {
                    j11 = cursorQuery.getLong(cursorQuery.getColumnIndex("_id"));
                    cursorQuery.close();
                    this.f62909d = j11;
                }
            } finally {
                cursorQuery.close();
            }
        }
        if (cursorQuery != null) {
        }
        j11 = -1;
        this.f62909d = j11;
    }
}
