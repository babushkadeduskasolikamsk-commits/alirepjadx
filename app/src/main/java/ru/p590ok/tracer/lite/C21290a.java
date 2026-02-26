package ru.p590ok.tracer.lite;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: ru.ok.tracer.lite.a */
/* loaded from: classes6.dex */
public final class C21290a {

    /* renamed from: b */
    public static final a f63196b = new a(null);

    /* renamed from: a */
    public final ConcurrentHashMap f63197a = new ConcurrentHashMap();

    /* renamed from: ru.ok.tracer.lite.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C21290a m68461a(TracerLite tracer) {
            Intrinsics.checkNotNullParameter(tracer, "tracer");
            return tracer.m68446k();
        }

        public a() {
        }
    }

    /* renamed from: a */
    public final List m68459a() {
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        synchronized (this.f63197a) {
            try {
                Iterator it = this.f63197a.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    listCreateListBuilder.add(((String) entry.getKey()) + '=' + ((String) entry.getValue()));
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return CollectionsKt.build(listCreateListBuilder);
    }

    /* renamed from: b */
    public final void m68460b(String rawKey, String str) {
        Intrinsics.checkNotNullParameter(rawKey, "rawKey");
        String strTake = StringsKt.take(rawKey, 31);
        String strTake2 = str != null ? StringsKt.take(str, 31) : null;
        synchronized (this.f63197a) {
            try {
                String str2 = (String) this.f63197a.remove(strTake);
                if (strTake2 != null) {
                    this.f63197a.put(strTake, strTake2);
                    if (str2 == null && this.f63197a.size() > 63) {
                        this.f63197a.entrySet().iterator().remove();
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
