package androidx.core.os;

import android.os.LocaleList;
import java.util.Locale;

/* renamed from: androidx.core.os.m */
/* loaded from: classes.dex */
public final class C1595m implements InterfaceC1593k {

    /* renamed from: a */
    public final LocaleList f6234a;

    public C1595m(Object obj) {
        this.f6234a = C1594l.m7096a(obj);
    }

    @Override // androidx.core.os.InterfaceC1593k
    /* renamed from: a */
    public String mo7094a() {
        return this.f6234a.toLanguageTags();
    }

    @Override // androidx.core.os.InterfaceC1593k
    /* renamed from: b */
    public Object mo7095b() {
        return this.f6234a;
    }

    public boolean equals(Object obj) {
        return this.f6234a.equals(((InterfaceC1593k) obj).mo7095b());
    }

    @Override // androidx.core.os.InterfaceC1593k
    public Locale get(int i11) {
        return this.f6234a.get(i11);
    }

    public int hashCode() {
        return this.f6234a.hashCode();
    }

    @Override // androidx.core.os.InterfaceC1593k
    public boolean isEmpty() {
        return this.f6234a.isEmpty();
    }

    @Override // androidx.core.os.InterfaceC1593k
    public int size() {
        return this.f6234a.size();
    }

    public String toString() {
        return this.f6234a.toString();
    }
}
