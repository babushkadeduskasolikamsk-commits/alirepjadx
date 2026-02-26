package ru.mail.libverify.api;

import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.mail.libverify.api.VerificationApi;
import ru.mail.libverify.p579m.C21169p;
import ru.mail.verify.core.utils.Gsonable;

/* renamed from: ru.mail.libverify.api.k */
/* loaded from: classes6.dex */
public final class C21076k implements Gsonable {

    @Nullable
    private final List<C21169p> items;

    @NotNull
    private final VerificationApi.AccountCheckResult status;

    @JvmOverloads
    public C21076k(@Nullable List<C21169p> list) {
        this(list, null, 2, 0 == true ? 1 : 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21076k)) {
            return false;
        }
        C21076k c21076k = (C21076k) obj;
        return Intrinsics.areEqual(this.items, c21076k.items) && this.status == c21076k.status;
    }

    public final int hashCode() {
        List<C21169p> list = this.items;
        return this.status.hashCode() + ((list == null ? 0 : list.hashCode()) * 31);
    }

    public final String toString() {
        return "";
    }

    @JvmOverloads
    public C21076k(@Nullable List<C21169p> list, @NotNull VerificationApi.AccountCheckResult accountCheckResult) {
        this.items = list;
        this.status = accountCheckResult;
    }

    public /* synthetic */ C21076k(List list, VerificationApi.AccountCheckResult accountCheckResult, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i11 & 2) != 0 ? VerificationApi.AccountCheckResult.OK : accountCheckResult);
    }

    public C21076k(@NotNull VerificationApi.AccountCheckResult accountCheckResult) {
        this(null, accountCheckResult);
    }

    public C21076k() {
        this(null, VerificationApi.AccountCheckResult.OK);
    }
}
