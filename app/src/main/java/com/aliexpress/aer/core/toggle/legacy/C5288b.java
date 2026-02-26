package com.aliexpress.aer.core.toggle.legacy;

import com.aliexpress.aer.core.toggle.legacy.ForceFlag;

/* renamed from: com.aliexpress.aer.core.toggle.legacy.b */
/* loaded from: classes.dex */
public final class C5288b extends ForceFlag {

    /* renamed from: c */
    public boolean f18281c;

    /* renamed from: d */
    public final String f18282d;

    /* renamed from: e */
    public ForceFlag.State f18283e;

    public C5288b(boolean z11) {
        super("");
        this.f18281c = z11;
        this.f18282d = "This is stub!";
        this.f18283e = ForceFlag.State.DONT_FORCED;
    }

    @Override // com.aliexpress.aer.core.toggle.legacy.ForceFlag, p188ei.InterfaceC14259b
    /* renamed from: a */
    public boolean mo21493a() {
        return this.f18281c;
    }

    @Override // com.aliexpress.aer.core.toggle.legacy.ForceFlag
    /* renamed from: b */
    public ForceFlag.State mo21494b() {
        return this.f18283e;
    }

    @Override // com.aliexpress.aer.core.toggle.legacy.ForceFlag, p188ei.InterfaceC14259b
    public String getName() {
        return this.f18282d;
    }

    @Override // com.aliexpress.aer.core.toggle.legacy.ForceFlag
    public String toString() {
        return "not defined";
    }
}
