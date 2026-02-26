package com.aliexpress.aer.change.data.repositories;

import java.util.List;
import kotlin.collections.CollectionsKt;
import p221fl.C14507a;
import p741xd.AbstractC22973c;
import uk.InterfaceC22260e;

/* renamed from: com.aliexpress.aer.change.data.repositories.c */
/* loaded from: classes4.dex */
public final class C4636c implements InterfaceC22260e {
    @Override // uk.InterfaceC22260e
    public List execute() {
        return CollectionsKt.listOf((Object[]) new C14507a[]{new C14507a(AbstractC22973c.f68215s, "^(?=.*\\d).{0,}$"), new C14507a(AbstractC22973c.f68213q, "^(?=.{2,}$)(?=.*?[a-z])(?=.*?[A-Z]).*$"), new C14507a(AbstractC22973c.f68212p, "^[A-Za-zА-Яа-я0-9\\s\\W|_]{8,20}$")});
    }
}
