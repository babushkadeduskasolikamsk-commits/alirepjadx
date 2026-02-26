package com.google.android.gms.internal.measurement;

import android.content.Context;
import com.google.common.base.InterfaceC11271s;

/* renamed from: com.google.android.gms.internal.measurement.f8 */
/* loaded from: classes5.dex */
public final class C9304f8 extends AbstractC9638z8 {

    /* renamed from: a */
    public final Context f29044a;

    /* renamed from: b */
    public final InterfaceC11271s f29045b;

    public C9304f8(Context context, InterfaceC11271s interfaceC11271s) {
        this.f29044a = context;
        this.f29045b = interfaceC11271s;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9638z8
    /* renamed from: a */
    public final Context mo34934a() {
        return this.f29044a;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9638z8
    /* renamed from: b */
    public final InterfaceC11271s mo34935b() {
        return this.f29045b;
    }

    public final boolean equals(Object obj) {
        InterfaceC11271s interfaceC11271s;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC9638z8) {
            AbstractC9638z8 abstractC9638z8 = (AbstractC9638z8) obj;
            if (this.f29044a.equals(abstractC9638z8.mo34934a()) && ((interfaceC11271s = this.f29045b) != null ? interfaceC11271s.equals(abstractC9638z8.mo34935b()) : abstractC9638z8.mo34935b() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f29044a.hashCode() ^ 1000003;
        InterfaceC11271s interfaceC11271s = this.f29045b;
        return (iHashCode * 1000003) ^ (interfaceC11271s == null ? 0 : interfaceC11271s.hashCode());
    }

    public final String toString() {
        String string = this.f29044a.toString();
        int length = string.length();
        String strValueOf = String.valueOf(this.f29045b);
        StringBuilder sb2 = new StringBuilder(length + 45 + strValueOf.length() + 1);
        sb2.append("FlagsContext{context=");
        sb2.append(string);
        sb2.append(", hermeticFileOverrides=");
        sb2.append(strValueOf);
        sb2.append("}");
        return sb2.toString();
    }
}
