package p413m9;

import com.alibaba.analytics.core.selfmonitor.exception.ExceptionEventBuilder;
import com.alibaba.appmonitor.event.C4262e;
import com.alibaba.appmonitor.event.EventType;
import com.alibaba.mtl.appmonitor.Transaction;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import p326j9.AbstractC17461k;
import p489p9.C20107b;

/* renamed from: m9.e */
/* loaded from: classes4.dex */
public abstract class AbstractC19061e {
    /* renamed from: a */
    public static void m61148a(Transaction transaction) {
        if (transaction == null || transaction.f16225d == null) {
            return;
        }
        C4262e.m17964s().m17973i(transaction.f16226e, transaction.f16222a, transaction.f16223b, transaction.f16224c, DimensionValueSet.create().addValues(transaction.f16225d));
    }

    /* renamed from: b */
    public static void m61149b(Transaction transaction, String str) {
        try {
            if (AbstractC19057a.f55510c && transaction != null) {
                AbstractC17461k.m57049f("TransactionDelegate", "statEvent begin. module: ", transaction.f16223b, " monitorPoint: ", transaction.f16224c, " measureName: ", str);
                EventType eventType = EventType.STAT;
                if (eventType.isOpen()) {
                    if (AbstractC19057a.f55508a || C20107b.m64478h().m64484f(eventType, transaction.f16223b, transaction.f16224c)) {
                        C4262e.m17964s().m17970f(transaction.f16226e, transaction.f16222a, transaction.f16223b, transaction.f16224c, str);
                        m61148a(transaction);
                    }
                }
            }
        } catch (Throwable th2) {
            ExceptionEventBuilder.m17861a(ExceptionEventBuilder.ExceptionType.AP, th2);
        }
    }

    /* renamed from: c */
    public static void m61150c(Transaction transaction, String str) {
        try {
            if (AbstractC19057a.f55510c && transaction != null) {
                AbstractC17461k.m57049f("TransactionDelegate", "statEvent end. module: ", transaction.f16223b, " monitorPoint: ", transaction.f16224c, " measureName: ", str);
                EventType eventType = EventType.STAT;
                if (eventType.isOpen()) {
                    if (AbstractC19057a.f55508a || C20107b.m64478h().m64484f(eventType, transaction.f16223b, transaction.f16224c)) {
                        m61148a(transaction);
                        C4262e.m17964s().m17979o(transaction.f16226e, str, false);
                    }
                }
            }
        } catch (Throwable th2) {
            ExceptionEventBuilder.m17861a(ExceptionEventBuilder.ExceptionType.AP, th2);
        }
    }
}
