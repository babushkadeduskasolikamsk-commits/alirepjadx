package eg0;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.util.C1606a;
import com.adjust.sdk.Constants;
import hh0.AbstractC15131a;
import java.io.File;
import java.io.IOException;
import java.util.Locale;
import p315j$.util.concurrent.ConcurrentHashMap;
import rg0.InterfaceC20816a;
import ru.mail.libverify.p582o0.AbstractC21222f;
import ru.mail.libverify.p582o0.AbstractC21229m;
import ru.mail.verify.core.utils.json.JsonParseException;
import vg0.AbstractC22499a;

/* renamed from: eg0.j */
/* loaded from: classes6.dex */
public abstract class AbstractC14250j implements InterfaceC20816a {

    /* renamed from: a */
    public final File f42075a;

    /* renamed from: c */
    public volatile ConcurrentHashMap f42077c;

    /* renamed from: b */
    public final ConcurrentHashMap f42076b = new ConcurrentHashMap();

    /* renamed from: d */
    public boolean f42078d = false;

    public AbstractC14250j(Context context) {
        this.f42075a = new File(AbstractC21229m.m68285o(context), "VERIFY_SETTINGS");
    }

    @Override // rg0.InterfaceC20816a
    /* renamed from: a */
    public final synchronized InterfaceC20816a mo50317a(String str, long j11) {
        this.f42076b.put(str, Long.valueOf(j11));
        return mo50320d(str, Long.toString(j11));
    }

    @Override // rg0.InterfaceC20816a
    /* renamed from: b */
    public final synchronized InterfaceC20816a mo50318b(String str, int i11) {
        this.f42076b.put(str, Integer.valueOf(i11));
        return mo50320d(str, Integer.toString(i11));
    }

    @Override // rg0.InterfaceC20816a
    /* renamed from: c */
    public final Integer mo50319c(String str, Integer num) throws NumberFormatException {
        Object obj = this.f42076b.get(str);
        if (obj != null) {
            return (Integer) obj;
        }
        m50322g();
        String str2 = (String) this.f42077c.get(str);
        if (str2 != null) {
            try {
                int i11 = Integer.parseInt(str2);
                this.f42076b.put(str, Integer.valueOf(i11));
                return Integer.valueOf(i11);
            } catch (NumberFormatException unused) {
            }
        }
        return num;
    }

    @Override // rg0.InterfaceC20816a
    public synchronized void commit() {
        AbstractC15131a.m52863l("SecureSettings", "commit (%s)", Boolean.valueOf(this.f42078d));
        if (this.f42078d) {
            try {
                AbstractC15131a.m52861j("SecureSettings", "initialize file write");
                long jNanoTime = System.nanoTime();
                AbstractC21229m.m68279i(this.f42075a, AbstractC22499a.m71810q(this.f42077c));
                AbstractC15131a.m52863l("SecureSettings", "file write competed (%d ms)", Long.valueOf((System.nanoTime() - jNanoTime) / 1000000));
            } catch (IOException e11) {
                e = e11;
                AbstractC15131a.m52858g("SecureSettings", "Failed to write settings file", e);
            } catch (JsonParseException e12) {
                e = e12;
                AbstractC15131a.m52858g("SecureSettings", "Failed to write settings file", e);
            } catch (Exception e13) {
                AbstractC21222f.m68250c("SecureSettings", "Failed to write settings file", e13);
                this.f42077c = null;
            }
            this.f42078d = false;
        }
    }

    @Override // rg0.InterfaceC20816a
    /* renamed from: d */
    public final synchronized InterfaceC20816a mo50320d(String str, String str2) {
        if (str2 == null) {
            try {
                Locale locale = Locale.US;
                String str3 = "Null value is not allowed[key = " + str + "]";
                AbstractC21222f.m68250c("SecureSettings", str3, new IllegalArgumentException(str3));
                str2 = "";
            } catch (Throwable th2) {
                throw th2;
            }
        }
        m50322g();
        this.f42078d = (!TextUtils.equals(str2, (CharSequence) this.f42077c.put(str, str2))) | this.f42078d;
        return this;
    }

    @Override // rg0.InterfaceC20816a
    /* renamed from: e */
    public final Long mo50321e(String str, Long l11) throws NumberFormatException {
        Object obj = this.f42076b.get(str);
        if (obj != null) {
            return (Long) obj;
        }
        m50322g();
        String str2 = (String) this.f42077c.get(str);
        if (str2 != null) {
            try {
                long j11 = Long.parseLong(str2);
                this.f42076b.put(str, Long.valueOf(j11));
                return Long.valueOf(j11);
            } catch (NumberFormatException unused) {
            }
        }
        return l11;
    }

    /* renamed from: g */
    public final void m50322g() {
        if (this.f42077c == null) {
            synchronized (this) {
                if (this.f42077c == null) {
                    if (this.f42075a.exists()) {
                        try {
                            m50323h();
                            if (this.f42077c == null) {
                                this.f42077c = new ConcurrentHashMap();
                            }
                        } catch (IOException e11) {
                            e = e11;
                            AbstractC15131a.m52858g("SecureSettings", "Failed to read settings file", e);
                            this.f42077c = new ConcurrentHashMap();
                        } catch (JsonParseException e12) {
                            e = e12;
                            AbstractC15131a.m52858g("SecureSettings", "Failed to read settings file", e);
                            this.f42077c = new ConcurrentHashMap();
                        } catch (Exception e13) {
                            AbstractC21222f.m68250c("SecureSettings", "Failed to read settings file", e13);
                            this.f42077c = new ConcurrentHashMap();
                        }
                    } else {
                        this.f42077c = new ConcurrentHashMap();
                    }
                }
            }
        }
    }

    @Override // rg0.InterfaceC20816a
    public final String getValue(String str) {
        m50322g();
        return (String) this.f42077c.get(str);
    }

    /* renamed from: h */
    public final void m50323h() {
        AbstractC15131a.m52861j("SecureSettings", "initialize file read");
        String str = new String(new C1606a(this.f42075a).m7148d(), Constants.ENCODING);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f42077c = new ConcurrentHashMap(AbstractC22499a.m71807n(str, String.class));
    }

    @Override // rg0.InterfaceC20816a
    public final synchronized InterfaceC20816a removeValue(String str) {
        m50322g();
        this.f42076b.remove(str);
        this.f42078d = (this.f42077c.remove(str) != null) | this.f42078d;
        return this;
    }
}
