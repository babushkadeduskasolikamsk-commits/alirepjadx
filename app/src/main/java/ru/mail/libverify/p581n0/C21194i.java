package ru.mail.libverify.p581n0;

import androidx.paging.AbstractC2394o;
import ru.mail.verify.core.utils.Gsonable;

/* renamed from: ru.mail.libverify.n0.i */
/* loaded from: classes6.dex */
public final class C21194i implements Gsonable {
    private final boolean viewPush;

    public C21194i(boolean z11) {
        this.viewPush = z11;
    }

    /* renamed from: a */
    public final boolean m68192a() {
        return this.viewPush;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C21194i) && this.viewPush == ((C21194i) obj).viewPush;
    }

    public final int hashCode() {
        return AbstractC2394o.m11299a(this.viewPush);
    }

    public final String toString() {
        return "";
    }

    public C21194i() {
        this(false);
    }
}
