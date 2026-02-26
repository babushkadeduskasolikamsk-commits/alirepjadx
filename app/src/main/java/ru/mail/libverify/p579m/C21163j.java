package ru.mail.libverify.p579m;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.os.Build;
import android.os.Bundle;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import hh0.AbstractC15131a;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ru.mail.libverify.p568c.InterfaceC21117b;
import ru.mail.libverify.p579m.C21163j;
import ru.mail.libverify.p579m.InterfaceC21160g;
import ru.mail.libverify.p580n.C21176b;
import ru.mail.libverify.p582o0.AbstractC21229m;
import ug0.HandlerC22240a;

/* renamed from: ru.mail.libverify.m.j */
/* loaded from: classes6.dex */
public final class C21163j implements InterfaceC21160g {

    /* renamed from: c */
    public static final HashMap f62890c = new HashMap();

    /* renamed from: a */
    public final InterfaceC21117b f62891a;

    /* renamed from: b */
    public final C21176b f62892b;

    /* renamed from: ru.mail.libverify.m.j$a */
    public static abstract class a {

        /* renamed from: ru.mail.libverify.m.j$a$a, reason: collision with other inner class name */
        public static final class C23826a extends a {

            /* renamed from: a */
            public static final C23826a f62893a = new C23826a();

            public C23826a() {
                super(0);
            }
        }

        /* renamed from: ru.mail.libverify.m.j$a$b */
        public static final class b extends a {

            /* renamed from: a */
            public final InterfaceC21160g.c f62894a;

            public b(InterfaceC21160g.c cVar) {
                super(0);
                this.f62894a = cVar;
            }

            /* renamed from: a */
            public final InterfaceC21160g.c m68056a() {
                return this.f62894a;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof b) && Intrinsics.areEqual(this.f62894a, ((b) obj).f62894a);
            }

            public final int hashCode() {
                return this.f62894a.hashCode();
            }

            public final String toString() {
                return "";
            }
        }

        public a(int i11) {
        }
    }

    /* renamed from: ru.mail.libverify.m.j$b */
    public final class b extends BroadcastReceiver {

        /* renamed from: a */
        public final a f62895a;

        /* renamed from: b */
        public InterfaceC21160g.a f62896b;

        public b(a aVar) {
            this.f62895a = aVar;
        }

        /* renamed from: c */
        public static final void m68059c(String str, String str2, b bVar, C21163j c21163j) {
            AbstractC15131a.m52863l("PhoneCallInterceptor", "onCallStateChanged state %s number %s", str, str2);
            if (bVar.f62896b == null || TextUtils.isEmpty(str2) || !bVar.f62896b.mo67475a(str2)) {
                return;
            }
            C21163j.m68047l(c21163j);
        }

        /* renamed from: e */
        public static final void m68060e(b bVar, String str) {
            InterfaceC21160g.a aVar = bVar.f62896b;
            if (aVar != null) {
                if (str == null) {
                    str = "";
                }
                aVar.mo67475a(str);
            }
        }

        /* renamed from: d */
        public final void m68061d(InterfaceC21160g.a aVar) {
            this.f62896b = aVar;
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            final String string;
            Bundle extras;
            final String string2;
            Bundle extras2 = intent.getExtras();
            if (extras2 == null || (string = extras2.getString("state")) == null) {
                return;
            }
            a aVar = this.f62895a;
            if (Intrinsics.areEqual(aVar, a.C23826a.f62893a)) {
                if (!Intrinsics.areEqual(string, TelephonyManager.EXTRA_STATE_RINGING) || (extras = intent.getExtras()) == null || (string2 = extras.getString("incoming_number")) == null) {
                    return;
                }
                HandlerC22240a handlerC22240aMo67723a = C21163j.this.f62891a.mo67723a();
                final C21163j c21163j = C21163j.this;
                handlerC22240aMo67723a.post(new Runnable() { // from class: ru.mail.libverify.m.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        C21163j.b.m68059c(string, string2, this, c21163j);
                    }
                });
                return;
            }
            if ((aVar instanceof a.b) && Intrinsics.areEqual(string, TelephonyManager.EXTRA_STATE_OFFHOOK)) {
                Bundle extras3 = intent.getExtras();
                final String string3 = extras3 != null ? extras3.getString("incoming_number") : null;
                AbstractC15131a.m52861j("PhoneCallInterceptor", "onCallStateChanged state " + string + " number " + string3);
                if (((a.b) this.f62895a).m68056a().mo67486a(string3)) {
                    C21163j.this.f62891a.mo67723a().post(new Runnable() { // from class: ru.mail.libverify.m.l
                        @Override // java.lang.Runnable
                        public final void run() {
                            C21163j.b.m68060e(this.f62902a, string3);
                        }
                    });
                }
            }
        }
    }

    public C21163j(InterfaceC21117b interfaceC21117b, C21176b c21176b) {
        this.f62891a = interfaceC21117b;
        this.f62892b = c21176b;
    }

    /* renamed from: g */
    public static final void m68045g(InterfaceC21160g.b bVar, List list) {
        bVar.mo67733a(list);
    }

    /* renamed from: i */
    public static final void m68046i(C21163j c21163j, final InterfaceC21160g.b bVar) {
        AbstractC15131a.m52861j("PhoneCallInterceptor", "last calls search started");
        final ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            if (!AbstractC21229m.m68283m(c21163j.f62891a.mo67727e().getContext(), "android.permission.READ_CALL_LOG")) {
                AbstractC15131a.m52855d("PhoneCallInterceptor", "can't read calls without %s permission", "android.permission.READ_CALL_LOG");
                AbstractC15131a.m52855d("PhoneCallInterceptor", "found %s calls", Arrays.toString(arrayList.toArray(new String[0])));
                c21163j.f62891a.mo67723a().post(new Runnable() { // from class: ru.mail.libverify.m.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        C21163j.m68045g(bVar, arrayList);
                    }
                });
                return;
            }
            bVar.getClass();
            Cursor cursorM68048c = c21163j.m68048c();
            if (cursorM68048c == null) {
                AbstractC15131a.m52855d("PhoneCallInterceptor", "found %s calls", Arrays.toString(arrayList.toArray(new String[0])));
                c21163j.f62891a.mo67723a().post(new Runnable() { // from class: ru.mail.libverify.m.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        C21163j.m68045g(bVar, arrayList);
                    }
                });
                return;
            }
            long jMo67732a = bVar.mo67732a();
            int columnIndex = cursorM68048c.getColumnIndex("number");
            int columnIndex2 = cursorM68048c.getColumnIndex("date");
            if (cursorM68048c.moveToFirst()) {
                do {
                    long j11 = cursorM68048c.getLong(columnIndex2) - jMo67732a;
                    if (j11 >= 0) {
                        if (j11 > 30000) {
                            cursorM68048c.close();
                            AbstractC15131a.m52855d("PhoneCallInterceptor", "found %s calls", Arrays.toString(arrayList.toArray(new String[0])));
                            c21163j.f62891a.mo67723a().post(new Runnable() { // from class: ru.mail.libverify.m.i
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C21163j.m68045g(bVar, arrayList);
                                }
                            });
                            return;
                        } else {
                            arrayList.add(cursorM68048c.getString(columnIndex));
                            if (arrayList.size() > 5) {
                                cursorM68048c.close();
                                AbstractC15131a.m52855d("PhoneCallInterceptor", "found %s calls", Arrays.toString(arrayList.toArray(new String[0])));
                                c21163j.f62891a.mo67723a().post(new Runnable() { // from class: ru.mail.libverify.m.i
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C21163j.m68045g(bVar, arrayList);
                                    }
                                });
                                return;
                            }
                        }
                    }
                } while (cursorM68048c.moveToNext());
            }
            cursorM68048c.close();
            AbstractC15131a.m52855d("PhoneCallInterceptor", "found %s calls", Arrays.toString(arrayList.toArray(new String[0])));
            c21163j.f62891a.mo67723a().post(new Runnable() { // from class: ru.mail.libverify.m.i
                @Override // java.lang.Runnable
                public final void run() {
                    C21163j.m68045g(bVar, arrayList);
                }
            });
        } catch (Throwable th2) {
            try {
                AbstractC15131a.m52858g("PhoneCallInterceptor", "can't read calls", th2);
                if (0 != 0) {
                    cursor.close();
                }
                AbstractC15131a.m52855d("PhoneCallInterceptor", "found %s calls", Arrays.toString(arrayList.toArray(new String[0])));
                c21163j.f62891a.mo67723a().post(new Runnable() { // from class: ru.mail.libverify.m.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        C21163j.m68045g(bVar, arrayList);
                    }
                });
            } catch (Throwable th3) {
                if (0 != 0) {
                    cursor.close();
                }
                AbstractC15131a.m52855d("PhoneCallInterceptor", "found %s calls", Arrays.toString(arrayList.toArray(new String[0])));
                c21163j.f62891a.mo67723a().post(new Runnable() { // from class: ru.mail.libverify.m.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        C21163j.m68045g(bVar, arrayList);
                    }
                });
                throw th3;
            }
        }
    }

    /* renamed from: l */
    public static final void m68047l(C21163j c21163j) {
        TelephonyManager telephonyManager = (TelephonyManager) c21163j.f62891a.mo67727e().getContext().getSystemService("phone");
        try {
            if (!AbstractC21229m.m68283m(c21163j.f62891a.mo67727e().getContext(), "android.permission.CALL_PHONE")) {
                AbstractC15131a.m52855d("PhoneCallInterceptor", "can't reject call without %s permission", "android.permission.CALL_PHONE");
                return;
            }
            Method declaredMethod = TelephonyManager.class.getDeclaredMethod("getITelephony", null);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(telephonyManager, null);
            if (objInvoke == null) {
                return;
            }
            Class<?> cls = Class.forName("com.android.internal.telephony.ITelephony");
            cls.getDeclaredMethod("endCall", null).invoke(objInvoke, null);
            cls.getDeclaredMethod("silenceRinger", null).invoke(objInvoke, null);
            cls.getDeclaredMethod("cancelMissedCallsNotification", null).invoke(objInvoke, null);
        } catch (Throwable th2) {
            AbstractC15131a.m52854c("PhoneCallInterceptor", "can't reject call", th2);
        }
    }

    /* renamed from: c */
    public final Cursor m68048c() {
        if (Build.VERSION.SDK_INT < 26) {
            return this.f62891a.mo67727e().getContext().getContentResolver().query(AbstractC21154a.f62875c, null, null, null, "date DESC LIMIT 5");
        }
        Bundle bundle = new Bundle();
        bundle.putInt("android:query-arg-limit", 5);
        bundle.putInt("android:query-arg-sort-direction", 1);
        bundle.putStringArray("android:query-arg-sort-columns", new String[]{"date"});
        return this.f62891a.mo67727e().getContext().getContentResolver().query(AbstractC21154a.f62875c, null, bundle, null);
    }

    /* renamed from: e */
    public final void m68049e(InterfaceC21160g.a aVar) {
        if (!AbstractC21229m.m68283m(this.f62891a.mo67727e().getContext(), "android.permission.READ_PHONE_STATE")) {
            AbstractC15131a.m52855d("PhoneCallInterceptor", "can't register call listener without %s permission", "android.permission.READ_PHONE_STATE");
            return;
        }
        try {
            HashMap map = f62890c;
            if (map.containsKey(aVar)) {
                AbstractC15131a.m52857f("PhoneCallInterceptor", "callback has been already registered");
                return;
            }
            AbstractC15131a.m52861j("PhoneCallInterceptor", "callback registered");
            b bVar = new b(a.C23826a.f62893a);
            bVar.m68061d(aVar);
            map.put(aVar, bVar);
            Context context = this.f62891a.mo67727e().getContext();
            IntentFilter intentFilter = new IntentFilter("android.intent.action.PHONE_STATE");
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(bVar, intentFilter, 4);
            } else {
                context.registerReceiver(bVar, intentFilter);
            }
        } catch (Throwable th2) {
            AbstractC15131a.m52858g("PhoneCallInterceptor", "failed to subscribe for a call state", th2);
        }
    }

    /* renamed from: f */
    public final void m68050f(final InterfaceC21160g.b bVar) {
        this.f62891a.mo67726d().submit(new Runnable() { // from class: ru.mail.libverify.m.h
            @Override // java.lang.Runnable
            public final void run() {
                C21163j.m68046i(this.f62886a, bVar);
            }
        });
    }

    /* renamed from: h */
    public final void m68051h(InterfaceC21160g.c cVar, InterfaceC21160g.a aVar) {
        if (m68054m("")) {
            HashMap map = f62890c;
            if (map.containsKey(aVar)) {
                AbstractC15131a.m52857f("PhoneCallInterceptor", "callback has been already registered");
                return;
            }
            b bVar = new b(new a.b(cVar));
            bVar.m68061d(aVar);
            map.put(aVar, bVar);
            Context context = this.f62891a.mo67727e().getContext();
            IntentFilter intentFilter = new IntentFilter("android.intent.action.PHONE_STATE");
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(bVar, intentFilter, 4);
            } else {
                context.registerReceiver(bVar, intentFilter);
            }
            AbstractC15131a.m52853b("PhoneCallInterceptor", "Outgoing call callback registered!");
        }
    }

    /* renamed from: j */
    public final boolean m68052j(String str) {
        if (str == null) {
            return false;
        }
        return m68054m(str);
    }

    /* renamed from: k */
    public final void m68053k(InterfaceC21160g.a aVar) {
        if (!AbstractC21229m.m68283m(this.f62891a.mo67727e().getContext(), "android.permission.READ_PHONE_STATE")) {
            AbstractC15131a.m52855d("PhoneCallInterceptor", "can't register call listener without %s permission", "android.permission.READ_PHONE_STATE");
            return;
        }
        try {
            AbstractC15131a.m52861j("PhoneCallInterceptor", "callback unregistered");
            b bVar = (b) f62890c.remove(aVar);
            if (bVar == null) {
                return;
            }
            bVar.m68061d(null);
            this.f62891a.mo67727e().getContext().unregisterReceiver(bVar);
        } catch (Throwable th2) {
            AbstractC15131a.m52858g("PhoneCallInterceptor", "failed to subscribe for a call state", th2);
        }
    }

    /* renamed from: m */
    public final boolean m68054m(String str) {
        AbstractC15131a.m52861j("PhoneCallInterceptor", "check phone is able to intercept calls");
        boolean z11 = Build.VERSION.SDK_INT < 28;
        boolean zM68283m = AbstractC21229m.m68283m(this.f62891a.mo67727e().getContext(), "android.permission.READ_CALL_LOG");
        if (!AbstractC21229m.m68283m(this.f62891a.mo67727e().getContext(), "android.permission.READ_PHONE_STATE") || (!z11 && !zM68283m)) {
            AbstractC15131a.m52855d("PhoneCallInterceptor", "can't intercept calls to %s (%s)", str, "no permission");
            this.f62892b.m68142r(C21176b.a.NO_CALL_PERMISSION);
            return false;
        }
        if (this.f62891a.mo67727e().getSimCardData().m69094o()) {
            return true;
        }
        AbstractC15131a.m52855d("PhoneCallInterceptor", "can't intercept calls to %s (%s)", str, "no ready sim");
        this.f62892b.m68142r(C21176b.a.NO_READY_SIM);
        return false;
    }

    /* renamed from: n */
    public final void m68055n(InterfaceC21160g.a aVar) {
        AbstractC15131a.m52861j("PhoneCallInterceptor", "callback unregistered");
        b bVar = (b) f62890c.remove(aVar);
        if (bVar == null) {
            return;
        }
        bVar.m68061d(null);
        this.f62891a.mo67727e().getContext().unregisterReceiver(bVar);
    }
}
