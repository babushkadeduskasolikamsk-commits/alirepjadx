package androidx.work.impl;

import kotlin.jvm.internal.Intrinsics;
import p008a4.AbstractC0109b;
import p050c4.InterfaceC3594d;

/* renamed from: androidx.work.impl.g */
/* loaded from: classes.dex */
public final class C2958g extends AbstractC0109b {

    /* renamed from: c */
    public static final C2958g f10737c = new C2958g();

    public C2958g() {
        super(12, 13);
    }

    @Override // p008a4.AbstractC0109b
    /* renamed from: b */
    public void mo382b(InterfaceC3594d db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        db2.mo12945B("UPDATE workspec SET required_network_type = 0 WHERE required_network_type IS NULL ");
        db2.mo12945B("UPDATE workspec SET content_uri_triggers = x'' WHERE content_uri_triggers is NULL");
    }
}
