package ch0;

import android.database.Cursor;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.os.Message;
import hh0.AbstractC15131a;
import ih0.InterfaceC15398a;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;
import kotlin.jvm.internal.LongCompanionObject;
import ru.mail.libverify.api.VerificationApi;
import ru.mail.libverify.p568c.InterfaceC21117b;
import ru.mail.libverify.p584q0.AbstractC21235e;
import ru.mail.libverify.p584q0.EnumC21234a;
import uf0.C22234m;
import uf0.InterfaceC22226e;
import ug0.InterfaceC22243d;

/* renamed from: ch0.e */
/* loaded from: classes6.dex */
public final class C3696e implements InterfaceC22243d, InterfaceC22226e {

    /* renamed from: a */
    public final HashSet f12608a = new HashSet();

    /* renamed from: b */
    public final InterfaceC21117b f12609b;

    /* renamed from: c */
    public final C3693b f12610c;

    /* renamed from: d */
    public final InterfaceC15398a f12611d;

    /* renamed from: e */
    public final C22234m f12612e;

    /* renamed from: f */
    public TreeMap f12613f;

    /* renamed from: g */
    public HashMap f12614g;

    /* renamed from: h */
    public SQLiteStatement f12615h;

    /* renamed from: i */
    public SQLiteStatement f12616i;

    /* renamed from: j */
    public SQLiteStatement f12617j;

    /* renamed from: k */
    public SQLiteStatement f12618k;

    /* renamed from: l */
    public SQLiteStatement f12619l;

    /* renamed from: m */
    public SQLiteStatement f12620m;

    /* renamed from: n */
    public SQLiteStatement f12621n;

    /* renamed from: ch0.e$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f12622a;

        static {
            int[] iArr = new int[EnumC21234a.values().length];
            f12622a = iArr;
            try {
                iArr[EnumC21234a.SMS_STORAGE_QUERY_SMS_DIALOGS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12622a[EnumC21234a.SMS_STORAGE_QUERY_SMS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12622a[EnumC21234a.SMS_STORAGE_REMOVE_SMS_DIALOG_ID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12622a[EnumC21234a.SMS_STORAGE_REMOVE_SMS_DIALOG_NAME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f12622a[EnumC21234a.SMS_STORAGE_REMOVE_SMS_ID.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f12622a[EnumC21234a.SMS_STORAGE_REMOVE_SMS_NAME.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f12622a[EnumC21234a.SMS_STORAGE_INSERT_SMS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f12622a[EnumC21234a.SMS_STORAGE_CLEAR.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f12622a[EnumC21234a.VERIFY_API_RESET.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f12622a[EnumC21234a.API_RESET.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f12622a[EnumC21234a.API_SHUTDOWN.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public C3696e(InterfaceC21117b interfaceC21117b, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f12609b = interfaceC21117b;
        this.f12611d = interfaceC21117b.mo67724b();
        this.f12612e = new C22234m("libverify_storage_worker", this, uncaughtExceptionHandler);
        this.f12610c = new C3693b(interfaceC21117b.mo67727e().getContext());
    }

    @Override // uf0.InterfaceC22226e
    /* renamed from: a */
    public final void mo711a() {
        this.f12611d.mo53462b(Arrays.asList(EnumC21234a.API_RESET, EnumC21234a.API_SHUTDOWN, EnumC21234a.VERIFY_API_RESET), this);
    }

    /* renamed from: c */
    public final int m15985c(long j11, Long l11, Integer num) {
        int i11 = 2;
        AbstractC15131a.m52863l("SmsStorage", "load sms items offset %s, count %s", l11, num);
        Cursor cursorRawQuery = this.f12610c.getReadableDatabase().rawQuery(C3693b.f12593i, new String[]{Long.toString(l11 == null ? LongCompanionObject.MAX_VALUE : l11.longValue()), Long.toString(j11), Integer.toString(num == null ? -1 : num.intValue())});
        try {
            if (cursorRawQuery.moveToFirst()) {
                while (true) {
                    long j12 = cursorRawQuery.getLong(0);
                    long j13 = cursorRawQuery.getLong(3);
                    long j14 = cursorRawQuery.getLong(1);
                    long j15 = cursorRawQuery.getLong(i11);
                    String string = cursorRawQuery.getString(4);
                    C3694c c3694cM15986d = m15986d(null, Long.valueOf(j13));
                    if (c3694cM15986d == null) {
                        Locale locale = Locale.US;
                        AbstractC15131a.m52857f("SmsStorage", "Found a reference to not existing dialog id " + j13);
                        throw new IllegalStateException("Found a reference to not existing dialog id");
                    }
                    C3695d c3695d = new C3695d(c3694cM15986d.getFrom(), string, j12, j14, j15);
                    c3695d.m15984d();
                    c3694cM15986d.m15976k(c3695d);
                    if (!cursorRawQuery.moveToNext()) {
                        break;
                    }
                    i11 = 2;
                }
            }
            cursorRawQuery.close();
            return cursorRawQuery.getCount();
        } catch (Throwable th2) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0094  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final ch0.C3694c m15986d(java.lang.String r20, java.lang.Long r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 364
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ch0.C3696e.m15986d(java.lang.String, java.lang.Long):ch0.c");
    }

    /* renamed from: e */
    public final void m15987e(SQLiteDatabase sQLiteDatabase, C3694c c3694c, VerificationApi.InterfaceC21042n interfaceC21042n, boolean z11) {
        if (this.f12617j == null) {
            this.f12617j = sQLiteDatabase.compileStatement(C3693b.f12586b);
        }
        SQLiteStatement sQLiteStatement = this.f12617j;
        C3695d c3695d = (C3695d) interfaceC21042n;
        sQLiteStatement.bindLong(1, c3695d.getTimestamp());
        sQLiteStatement.bindString(2, c3695d.getText());
        sQLiteStatement.bindLong(3, z11 ? 1L : 0L);
        sQLiteStatement.bindLong(4, c3694c.getId());
        if (sQLiteStatement.executeUpdateDelete() != 1) {
            AbstractC15131a.m52857f("SmsStorage", "Failed to update sms dialog " + c3694c.getFrom());
            throw new SQLiteConstraintException("Failed to update sms dialog");
        }
        c3694c.m15977l(c3695d.getText());
        c3694c.m15982q(c3695d.getTimestamp());
        if (z11) {
            c3694c.m15979n(true);
            AbstractC15131a.m52863l("SmsStorage", "dialog %s marked as unread", c3694c.getFrom());
        }
        AbstractC15131a.m52863l("SmsStorage", "dialog %s updated with last sms %s", c3694c.getFrom(), c3695d.getText());
    }

    /* renamed from: f */
    public final void m15988f(SQLiteDatabase sQLiteDatabase, HashMap map, String[] strArr, Long[] lArr, String[] strArr2, Long[] lArr2) throws Throwable {
        for (int i11 = 0; i11 < strArr.length; i11++) {
            C3694c c3694cM15986d = m15986d(strArr[i11], null);
            if (c3694cM15986d == null) {
                AbstractC15131a.m52857f("SmsStorage", "Failed to get dialog with name " + strArr[i11]);
                throw new IllegalStateException("Failed to get dialog with name");
            }
            if (this.f12616i == null) {
                this.f12616i = sQLiteDatabase.compileStatement(C3693b.f12589e);
            }
            SQLiteStatement sQLiteStatement = this.f12616i;
            sQLiteStatement.bindLong(1, lArr[i11].longValue());
            sQLiteStatement.bindString(4, strArr2[i11]);
            sQLiteStatement.bindLong(2, lArr2[i11].longValue());
            sQLiteStatement.bindLong(3, c3694cM15986d.getId());
            c3694cM15986d.m15976k(new C3695d(strArr[i11], strArr2[i11], sQLiteStatement.executeInsert(), lArr[i11].longValue(), lArr2[i11].longValue()));
            map.put(strArr[i11], c3694cM15986d);
        }
        AbstractC15131a.m52863l("SmsStorage", "%d sms inserted into %d dialogs", Integer.valueOf(strArr.length), Integer.valueOf(map.size()));
    }

    /* renamed from: g */
    public final void m15989g(C3694c c3694c) {
        if (c3694c.mo15971f()) {
            SQLiteDatabase writableDatabase = this.f12610c.getWritableDatabase();
            try {
                writableDatabase.beginTransaction();
                if (this.f12618k == null) {
                    this.f12618k = writableDatabase.compileStatement(C3693b.f12588d);
                }
                SQLiteStatement sQLiteStatement = this.f12618k;
                sQLiteStatement.bindLong(1, c3694c.getId());
                if (sQLiteStatement.executeUpdateDelete() != 1) {
                    AbstractC15131a.m52857f("SmsStorage", "Failed to update sms dialog " + c3694c.getFrom());
                    throw new SQLiteConstraintException("Failed to update sms dialog");
                }
                c3694c.m15979n(false);
                writableDatabase.setTransactionSuccessful();
                AbstractC15131a.m52863l("SmsStorage", "dialog %s marked as read", c3694c.getFrom());
                m15997o(c3694c);
                this.f12611d.mo53461a(AbstractC21235e.m68295a(EnumC21234a.SMS_STORAGE_SMS_DIALOG_REQUESTED, c3694c.getFrom()));
                writableDatabase.endTransaction();
            } catch (Throwable th2) {
                writableDatabase.endTransaction();
                throw th2;
            }
        }
    }

    /* renamed from: h */
    public final void m15990h(C3694c c3694c, long j11) {
        SQLiteDatabase writableDatabase = this.f12610c.getWritableDatabase();
        try {
            writableDatabase.beginTransaction();
            if (this.f12621n == null) {
                this.f12621n = writableDatabase.compileStatement(C3693b.f12591g);
            }
            SQLiteStatement sQLiteStatement = this.f12621n;
            sQLiteStatement.bindLong(1, j11);
            if (sQLiteStatement.executeUpdateDelete() != 1) {
                AbstractC15131a.m52857f("SmsStorage", "Failed to remove sms " + j11);
                throw new SQLiteConstraintException("Failed to remove sms");
            }
            AbstractC15131a.m52863l("SmsStorage", "sms %d removed from dialog %s", Long.valueOf(j11), c3694c.getFrom());
            c3694c.m15978m(j11);
            VerificationApi.InterfaceC21042n interfaceC21042nM15975j = c3694c.m15975j(true);
            if (interfaceC21042nM15975j != null) {
                m15987e(writableDatabase, c3694c, interfaceC21042nM15975j, false);
            } else {
                m15985c(c3694c.getId(), null, 50);
                VerificationApi.InterfaceC21042n interfaceC21042nM15975j2 = c3694c.m15975j(true);
                if (interfaceC21042nM15975j2 != null) {
                    m15987e(writableDatabase, c3694c, interfaceC21042nM15975j2, false);
                }
            }
            writableDatabase.setTransactionSuccessful();
            m15997o(c3694c);
            this.f12611d.mo53461a(AbstractC21235e.m68295a(EnumC21234a.SMS_STORAGE_SMS_REMOVED, c3694c.getFrom()));
            AbstractC15131a.m52863l("SmsStorage", "dialog %s updated after sms removal", c3694c.getFrom());
            writableDatabase.endTransaction();
        } catch (Throwable th2) {
            writableDatabase.endTransaction();
            throw th2;
        }
    }

    @Override // ug0.InterfaceC22243d
    public final boolean handleMessage(Message message) throws Throwable {
        switch (a.f12622a[AbstractC21235e.m68299e(message, "SmsStorage", AbstractC21235e.b.NORMAL).ordinal()]) {
            case 1:
                VerificationApi.InterfaceC21041m interfaceC21041m = (VerificationApi.InterfaceC21041m) AbstractC21235e.m68297c(message);
                try {
                    if (this.f12613f == null) {
                        m15986d(null, null);
                    }
                    ArrayList arrayList = new ArrayList(this.f12613f.size());
                    Iterator it = this.f12613f.values().iterator();
                    while (it.hasNext()) {
                        arrayList.add((VerificationApi.InterfaceC21040l) it.next());
                    }
                    Collections.sort(arrayList);
                    interfaceC21041m.mo67413a(arrayList);
                    this.f12611d.mo53461a(AbstractC21235e.m68295a(EnumC21234a.SMS_STORAGE_SMS_DIALOGS_REQUESTED, null));
                } catch (Exception e11) {
                    AbstractC15131a.m52858g("SmsStorage", "failed to query sms dialogs", e11);
                    interfaceC21041m.onError();
                }
                return true;
            case 2:
                String str = (String) AbstractC21235e.m68298d(message, 0);
                Long l11 = (Long) AbstractC21235e.m68298d(message, 1);
                Long l12 = (Long) AbstractC21235e.m68298d(message, 2);
                Integer num = (Integer) AbstractC21235e.m68298d(message, 3);
                VerificationApi.InterfaceC21043o interfaceC21043o = (VerificationApi.InterfaceC21043o) AbstractC21235e.m68298d(message, 4);
                try {
                    C3694c c3694cM15986d = m15986d(str, l11);
                    if (c3694cM15986d == null) {
                        interfaceC21043o.onError();
                    } else {
                        List listM15999q = m15999q(c3694cM15986d, l12, num);
                        m15989g(c3694cM15986d);
                        interfaceC21043o.mo67414a(listM15999q);
                    }
                } catch (Exception e12) {
                    if (str == null) {
                        str = l11;
                    }
                    AbstractC15131a.m52860i("SmsStorage", e12, "failed to query sms for dialog %s", str);
                    interfaceC21043o.onError();
                }
                return true;
            case 3:
                try {
                    C3694c c3694cM15986d2 = m15986d(null, (Long) AbstractC21235e.m68297c(message));
                    if (c3694cM15986d2 != null) {
                        m16003u(c3694cM15986d2);
                    }
                } catch (Exception e13) {
                    AbstractC15131a.m52860i("SmsStorage", e13, "failed to remove sms dialog %s", null);
                }
                return true;
            case 4:
                String str2 = (String) AbstractC21235e.m68297c(message);
                try {
                    C3694c c3694cM15986d3 = m15986d(str2, null);
                    if (c3694cM15986d3 != null) {
                        m16003u(c3694cM15986d3);
                    }
                } catch (Exception e14) {
                    AbstractC15131a.m52860i("SmsStorage", e14, "failed to remove sms dialog %s", str2);
                }
                return true;
            case 5:
                m16001s(null, (Long) AbstractC21235e.m68298d(message, 0), ((Long) AbstractC21235e.m68298d(message, 1)).longValue());
                return true;
            case 6:
                m16001s((String) AbstractC21235e.m68298d(message, 0), null, ((Long) AbstractC21235e.m68298d(message, 1)).longValue());
                return true;
            case 7:
                String[] strArr = (String[]) AbstractC21235e.m68301g(message, 0);
                String[] strArr2 = (String[]) AbstractC21235e.m68301g(message, 1);
                Long[] lArr = (Long[]) AbstractC21235e.m68301g(message, 2);
                Long[] lArr2 = (Long[]) AbstractC21235e.m68301g(message, 3);
                try {
                    if (strArr.length == 1) {
                        AbstractC15131a.m52863l("SmsStorage", "insert sms from %s text %s timestamp %d (%d)", strArr[0], strArr2[0], lArr[0], lArr2[0]);
                    } else {
                        AbstractC15131a.m52863l("SmsStorage", "insert sms %d sms", Integer.valueOf(strArr.length));
                    }
                    SQLiteDatabase writableDatabase = this.f12610c.getWritableDatabase();
                    HashMap map = new HashMap();
                    writableDatabase.beginTransaction();
                    try {
                        m15988f(writableDatabase, map, strArr, lArr, strArr2, lArr2);
                        if (!map.isEmpty()) {
                            for (C3694c c3694c : map.values()) {
                                VerificationApi.InterfaceC21042n interfaceC21042nM15975j = c3694c.m15975j(false);
                                if (interfaceC21042nM15975j != null) {
                                    m15987e(writableDatabase, c3694c, interfaceC21042nM15975j, true);
                                }
                            }
                        }
                        writableDatabase.setTransactionSuccessful();
                        m15995m(map);
                        Iterator it2 = map.values().iterator();
                        while (it2.hasNext()) {
                            this.f12611d.mo53461a(AbstractC21235e.m68295a(EnumC21234a.SMS_STORAGE_ADDED, ((VerificationApi.InterfaceC21040l) it2.next()).getFrom()));
                        }
                        if (strArr.length == 1) {
                            AbstractC15131a.m52863l("SmsStorage", "sms from %s text %s has been inserted", strArr[0], strArr2[0]);
                        } else {
                            AbstractC15131a.m52863l("SmsStorage", "sms inserted count %d", Integer.valueOf(strArr.length));
                        }
                        writableDatabase.endTransaction();
                    } finally {
                        writableDatabase.endTransaction();
                    }
                } catch (Throwable th2) {
                    AbstractC15131a.m52858g("SmsStorage", "Failed to insert sms", th2);
                }
                return true;
            case 8:
                HashMap map2 = this.f12614g;
                if (map2 != null) {
                    map2.clear();
                }
                TreeMap treeMap = this.f12613f;
                if (treeMap != null) {
                    treeMap.clear();
                }
                this.f12615h = null;
                this.f12616i = null;
                this.f12617j = null;
                this.f12618k = null;
                this.f12619l = null;
                this.f12620m = null;
                this.f12621n = null;
                this.f12610c.close();
                if (!this.f12609b.mo67727e().getContext().deleteDatabase("verifications.db")) {
                    AbstractC15131a.m52857f("SmsStorage", "failed to delete database");
                }
                m15997o(null);
                this.f12611d.mo53461a(AbstractC21235e.m68295a(EnumC21234a.SMS_STORAGE_CLEARED, null));
                AbstractC15131a.m52853b("SmsStorage", "database has been dropped successfully");
                return true;
            case 9:
            case 10:
                m16004v();
                return true;
            case 11:
                this.f12612e.m70868b();
                return true;
            default:
                throw new IllegalArgumentException("StorageMsgType is not implemented");
        }
    }

    /* renamed from: i */
    public final void m15991i(C3694c c3694c, Long l11, Integer num) {
        if (c3694c.m15980o()) {
            AbstractC15131a.m52863l("SmsStorage", "load items is not necessary for dialog %s", c3694c.getFrom());
        } else if (m15985c(c3694c.getId(), l11, num) == 0) {
            AbstractC15131a.m52863l("SmsStorage", "all items for dialog %s has been already loaded", c3694c.getFrom());
            c3694c.m15981p();
        }
    }

    /* renamed from: j */
    public final void m15992j(String str, Long l11, long j11) {
        if (str == null && l11 == null) {
            throw new IllegalArgumentException("Either from or dialogId must be not null");
        }
        if (str != null) {
            this.f12612e.m70867a().sendMessage(AbstractC21235e.m68296b(EnumC21234a.SMS_STORAGE_REMOVE_SMS_NAME, str, Long.valueOf(j11)));
        } else {
            this.f12612e.m70867a().sendMessage(AbstractC21235e.m68296b(EnumC21234a.SMS_STORAGE_REMOVE_SMS_ID, l11, Long.valueOf(j11)));
        }
    }

    /* renamed from: k */
    public final void m15993k(String str, Long l11, Long l12, Integer num, VerificationApi.InterfaceC21043o interfaceC21043o) {
        if (str == null && l11 == null) {
            throw new IllegalArgumentException("Either from or dialogId must be not null");
        }
        this.f12612e.m70867a().sendMessage(AbstractC21235e.m68296b(EnumC21234a.SMS_STORAGE_QUERY_SMS, str, l11, l12, num, interfaceC21043o));
    }

    /* renamed from: l */
    public final void m15994l(String str, String str2, long j11, long j12) {
        this.f12612e.m70867a().sendMessage(AbstractC21235e.m68296b(EnumC21234a.SMS_STORAGE_INSERT_SMS, new String[]{str}, new String[]{str2}, new Long[]{Long.valueOf(j11)}, new Long[]{Long.valueOf(j12)}));
    }

    /* renamed from: m */
    public final void m15995m(HashMap map) {
        if (map.isEmpty()) {
            return;
        }
        synchronized (this) {
            try {
                for (VerificationApi.InterfaceC21040l interfaceC21040l : map.values()) {
                    Iterator it = this.f12608a.iterator();
                    while (it.hasNext()) {
                        ((VerificationApi.InterfaceC21039k) it.next()).mo67412a(interfaceC21040l);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: n */
    public final synchronized void m15996n(VerificationApi.InterfaceC21039k interfaceC21039k) {
        this.f12608a.add(interfaceC21039k);
    }

    /* renamed from: o */
    public final void m15997o(VerificationApi.InterfaceC21040l interfaceC21040l) {
        synchronized (this) {
            try {
                Iterator it = this.f12608a.iterator();
                while (it.hasNext()) {
                    ((VerificationApi.InterfaceC21039k) it.next()).mo67412a(interfaceC21040l);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: p */
    public final void m15998p(VerificationApi.InterfaceC21041m interfaceC21041m) {
        this.f12612e.m70867a().sendMessage(AbstractC21235e.m68295a(EnumC21234a.SMS_STORAGE_QUERY_SMS_DIALOGS, interfaceC21041m));
    }

    /* renamed from: q */
    public final List m15999q(C3694c c3694c, Long l11, Integer num) {
        if (num == null) {
            m15991i(c3694c, null, null);
            return c3694c.m15967a();
        }
        if (l11 == null) {
            ArrayList arrayListM15968b = c3694c.m15968b(num.intValue());
            if (arrayListM15968b.size() != 0) {
                return arrayListM15968b;
            }
            m15991i(c3694c, null, num);
            return c3694c.m15968b(num.intValue());
        }
        C3695d c3695d = (C3695d) c3694c.m15974i(l11.longValue());
        if (c3695d == null) {
            m15991i(c3694c, l11, num);
            return c3694c.m15969c(l11.longValue(), num.intValue());
        }
        List listM15970e = c3694c.m15970e(c3695d, num.intValue());
        if (listM15970e.size() != 0) {
            return listM15970e;
        }
        m15991i(c3694c, Long.valueOf(c3695d.getId()), num);
        return c3694c.m15969c(c3695d.getId(), num.intValue());
    }

    /* renamed from: r */
    public final void m16000r(String str, Long l11) {
        if (str == null && l11 == null) {
            throw new IllegalArgumentException("Either from or dialogId must be not null");
        }
        if (str != null) {
            this.f12612e.m70867a().sendMessage(AbstractC21235e.m68295a(EnumC21234a.SMS_STORAGE_REMOVE_SMS_DIALOG_NAME, str));
        } else {
            this.f12612e.m70867a().sendMessage(AbstractC21235e.m68295a(EnumC21234a.SMS_STORAGE_REMOVE_SMS_DIALOG_ID, l11));
        }
    }

    /* renamed from: s */
    public final void m16001s(String str, Long l11, long j11) {
        try {
            C3694c c3694cM15986d = l11 == null ? m15986d(str, null) : m15986d(null, l11);
            if (c3694cM15986d == null) {
                return;
            }
            m15990h(c3694cM15986d, j11);
        } catch (Exception e11) {
            AbstractC15131a.m52860i("SmsStorage", e11, "failed to remove sms from dialog %d %d", l11, Long.valueOf(j11));
        }
    }

    /* renamed from: t */
    public final synchronized void m16002t(VerificationApi.InterfaceC21039k interfaceC21039k) {
        this.f12608a.remove(interfaceC21039k);
    }

    /* renamed from: u */
    public final void m16003u(VerificationApi.InterfaceC21040l interfaceC21040l) {
        SQLiteDatabase writableDatabase = this.f12610c.getWritableDatabase();
        try {
            writableDatabase.beginTransaction();
            if (this.f12619l == null) {
                this.f12619l = writableDatabase.compileStatement(C3693b.f12587c);
            }
            SQLiteStatement sQLiteStatement = this.f12619l;
            C3694c c3694c = (C3694c) interfaceC21040l;
            sQLiteStatement.bindLong(1, c3694c.getId());
            if (sQLiteStatement.executeUpdateDelete() != 1) {
                AbstractC15131a.m52857f("SmsStorage", "Failed to remove sms dialog " + c3694c.getFrom());
                throw new SQLiteConstraintException("Failed to remove sms dialog");
            }
            if (this.f12620m == null) {
                this.f12620m = writableDatabase.compileStatement(C3693b.f12590f);
            }
            SQLiteStatement sQLiteStatement2 = this.f12620m;
            sQLiteStatement2.bindLong(1, c3694c.getId());
            if (sQLiteStatement2.executeUpdateDelete() < 1) {
                AbstractC15131a.m52857f("SmsStorage", "Failed to remove sms for dialog " + c3694c.getFrom());
                throw new SQLiteConstraintException("Failed to remove sms for dialog");
            }
            writableDatabase.setTransactionSuccessful();
            this.f12613f.remove(Long.valueOf(c3694c.getId()));
            this.f12614g.remove(c3694c.getFrom());
            m15997o(interfaceC21040l);
            this.f12611d.mo53461a(AbstractC21235e.m68295a(EnumC21234a.SMS_STORAGE_SMS_DIALOG_REMOVED, c3694c.getFrom()));
            AbstractC15131a.m52863l("SmsStorage", "dialog %s has been removed", c3694c.getFrom());
            writableDatabase.endTransaction();
        } catch (Throwable th2) {
            writableDatabase.endTransaction();
            throw th2;
        }
    }

    /* renamed from: v */
    public final void m16004v() {
        this.f12612e.m70867a().sendMessage(AbstractC21235e.m68295a(EnumC21234a.SMS_STORAGE_CLEAR, null));
    }
}
