package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;

/* renamed from: io.appmetrica.analytics.impl.te */
/* loaded from: classes6.dex */
public abstract class AbstractC16607te {

    /* renamed from: c */
    public static final String f48617c = "te";

    /* renamed from: a */
    public final InterfaceC15495Aa f48618a;

    /* renamed from: b */
    public final String f48619b;

    public AbstractC16607te(InterfaceC15495Aa interfaceC15495Aa) {
        this(interfaceC15495Aa, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final <T extends AbstractC16607te> T m55432a(String str, float f11) {
        synchronized (this) {
            this.f48618a.mo53632a(str, f11);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final <T extends AbstractC16607te> T m55439b(String str, String str2) {
        synchronized (this) {
            this.f48618a.mo53634a(str, str2);
        }
        return this;
    }

    /* renamed from: c */
    public final C16632ue m55443c(String str) {
        return new C16632ue(str, this.f48619b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public final <T extends AbstractC16607te> T m55444d(String str) {
        synchronized (this) {
            this.f48618a.remove(str);
        }
        return this;
    }

    public AbstractC16607te(InterfaceC15495Aa interfaceC15495Aa, String str) {
        this.f48618a = interfaceC15495Aa;
        this.f48619b = str;
    }

    @NonNull
    /* renamed from: c */
    public Set<String> mo55381c() {
        return this.f48618a.mo53636a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final <T extends AbstractC16607te> T m55434a(String str, String[] strArr) {
        String string;
        try {
            JSONArray jSONArray = new JSONArray();
            for (String str2 : strArr) {
                jSONArray.put(str2);
            }
            string = jSONArray.toString();
        } catch (Throwable unused) {
            string = null;
        }
        this.f48618a.mo53634a(str, string);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final <T extends AbstractC16607te> T m55438b(String str, long j11) {
        synchronized (this) {
            this.f48618a.mo53633a(str, j11);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    /* renamed from: b */
    public final <T extends AbstractC16607te> T m55437b(String str, int i11) {
        synchronized (this) {
            this.f48618a.mo53631a(i11, str);
        }
        return this;
    }

    /* renamed from: a */
    public final <T extends AbstractC16607te> T m55433a(String str, List<String> list) {
        return (T) m55434a(str, (String[]) list.toArray(new String[list.size()]));
    }

    /* renamed from: a */
    public final long m55431a(String str, long j11) {
        return this.f48618a.getLong(str, j11);
    }

    /* renamed from: a */
    public final int m55430a(@NonNull String str, int i11) {
        return this.f48618a.getInt(str, i11);
    }

    @Nullable
    /* renamed from: a */
    public final String m55435a(@NonNull String str, @Nullable String str2) {
        return this.f48618a.getString(str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final <T extends AbstractC16607te> T m55440b(String str, boolean z11) {
        synchronized (this) {
            this.f48618a.mo53635a(str, z11);
        }
        return this;
    }

    /* renamed from: a */
    public final boolean m55436a(String str, boolean z11) {
        return this.f48618a.getBoolean(str, z11);
    }

    /* renamed from: b */
    public final void m55441b() {
        synchronized (this) {
            this.f48618a.mo53638b();
        }
    }

    /* renamed from: b */
    public final boolean m55442b(@NonNull String str) {
        return this.f48618a.mo53637a(str);
    }
}
