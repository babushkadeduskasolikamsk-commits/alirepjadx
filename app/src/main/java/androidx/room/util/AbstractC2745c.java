package androidx.room.util;

import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p032b4.AbstractC3282a;
import p032b4.InterfaceC3283b;
import p032b4.InterfaceC3286e;

/* renamed from: androidx.room.util.c */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC2745c {
    /* renamed from: a */
    public static final void m13026a(InterfaceC3283b connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        InterfaceC3286e interfaceC3286eMo12822b2 = connection.mo12822b2("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (interfaceC3286eMo12822b2.mo12806X1()) {
            try {
                listCreateListBuilder.add(interfaceC3286eMo12822b2.mo12810y1(0));
            } finally {
            }
        }
        Unit unit = Unit.INSTANCE;
        AutoCloseableKt.closeFinally(interfaceC3286eMo12822b2, null);
        for (String str : CollectionsKt.build(listCreateListBuilder)) {
            if (StringsKt.startsWith$default(str, "room_fts_content_sync_", false, 2, (Object) null)) {
                AbstractC3282a.m14926a(connection, "DROP TRIGGER IF EXISTS " + str);
            }
        }
    }
}
