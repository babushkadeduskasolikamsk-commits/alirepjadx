package ru.mail.libverify.p576k;

import ag0.InterfaceC0230n;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import java.util.Locale;
import ru.mail.libverify.p576k.C21148k;
import ru.mail.verify.core.utils.Gsonable;

/* renamed from: ru.mail.libverify.k.b */
/* loaded from: classes6.dex */
public class C21147b implements Gsonable, InterfaceC0230n {
    final C21148k.b confirmAction;
    final C21148k.c deliveryMethod;
    final String pushApplicationId;
    final String pushSessionId;
    final String routeType;
    final List<C21148k.d> statusData;
    final long statusTimestamp;

    public C21147b(@NonNull List<C21148k.d> list, @NonNull String str, @Nullable String str2, long j11, @NonNull C21148k.c cVar, @NonNull C21148k.b bVar, @Nullable String str3) {
        this.pushSessionId = str;
        this.statusData = list;
        this.pushApplicationId = str2;
        this.statusTimestamp = j11;
        this.deliveryMethod = cVar;
        this.confirmAction = bVar;
        this.routeType = str3;
    }

    @Override // ag0.InterfaceC0230n
    public final String getId() {
        return String.format(Locale.US, "push_status_%s_%s_%s_%s_%s", this.pushSessionId, this.statusData, this.pushApplicationId, this.deliveryMethod, this.confirmAction);
    }

    private C21147b() {
        this.pushSessionId = null;
        this.statusData = null;
        this.pushApplicationId = null;
        this.statusTimestamp = 0L;
        this.deliveryMethod = null;
        this.confirmAction = null;
        this.routeType = null;
    }
}
