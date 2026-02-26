package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import io.appmetrica.analytics.coreapi.internal.executors.InterruptionSafeThread;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: io.appmetrica.analytics.impl.K6 */
/* loaded from: classes6.dex */
public final class C15740K6 extends InterruptionSafeThread {

    /* renamed from: a */
    public final C16348j5 f46381a;

    /* renamed from: b */
    public final /* synthetic */ C15764L6 f46382b;

    public C15740K6(C15764L6 c15764l6, C16348j5 c16348j5) {
        this.f46382b = c15764l6;
        this.f46381a = c16348j5;
    }

    /* renamed from: a */
    public final synchronized void m53942a(ArrayList arrayList) {
        try {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ContentValues contentValues = (ContentValues) it.next();
                this.f46382b.getClass();
                Integer asInteger = contentValues.getAsInteger("type");
                asInteger.intValue();
                arrayList2.add(asInteger);
            }
            Iterator it2 = this.f46382b.f46439j.iterator();
            while (it2.hasNext()) {
                ((InterfaceC15838O8) it2.next()).mo53727a(arrayList2);
            }
            this.f46381a.f47968q.m55206b();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        while (isRunning()) {
            try {
                synchronized (this) {
                    try {
                        if (C15764L6.m53970a(this.f46382b)) {
                            wait();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (Throwable unused) {
                stopRunning();
            }
            synchronized (this.f46382b.f46434e) {
                arrayList = new ArrayList(this.f46382b.f46435f);
                this.f46382b.f46435f.clear();
            }
            C15764L6 c15764l6 = this.f46382b;
            c15764l6.getClass();
            if (!arrayList.isEmpty()) {
                c15764l6.f46431b.lock();
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    SQLiteDatabase writableDatabase = c15764l6.f46432c.getWritableDatabase();
                    if (writableDatabase != null) {
                        try {
                            writableDatabase.beginTransaction();
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                ContentValues contentValues = (ContentValues) it.next();
                                writableDatabase.insertOrThrow("events", null, contentValues);
                                c15764l6.f46438i.incrementAndGet();
                                c15764l6.m53979a(contentValues, "Event saved to db");
                            }
                            writableDatabase.setTransactionSuccessful();
                            c15764l6.f46438i.get();
                        } catch (Throwable unused2) {
                            sQLiteDatabase = writableDatabase;
                            if (sQLiteDatabase != null) {
                                sQLiteDatabase.endTransaction();
                            }
                            c15764l6.f46431b.unlock();
                            m53942a(arrayList);
                        }
                    }
                    if (writableDatabase != null) {
                        try {
                            writableDatabase.endTransaction();
                        } catch (Throwable unused3) {
                        }
                    }
                } catch (Throwable unused4) {
                }
                c15764l6.f46431b.unlock();
            }
            m53942a(arrayList);
        }
    }
}
