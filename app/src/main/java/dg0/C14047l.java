package dg0;

import java.util.Set;
import ru.mail.verify.core.utils.Gsonable;

/* renamed from: dg0.l */
/* loaded from: classes6.dex */
public class C14047l implements Gsonable {
    private int depth;
    private int max_sms;
    private String[] sms_templates;
    private Set<String> source_numbers;
    private long timeshift_max;
    private long timeshift_min;
    private long timestamp;

    /* renamed from: a */
    public final int m49671a() {
        return this.depth;
    }

    /* renamed from: b */
    public final void m49672b(long j11) {
        this.timestamp = j11;
    }

    /* renamed from: c */
    public final int m49673c() {
        return this.max_sms;
    }

    /* renamed from: d */
    public final String[] m49674d() {
        return this.sms_templates;
    }

    /* renamed from: e */
    public final Set m49675e() {
        return this.source_numbers;
    }

    /* renamed from: f */
    public final long m49676f() {
        return this.timeshift_max * 1000;
    }

    /* renamed from: g */
    public final long m49677g() {
        return this.timeshift_min * 1000;
    }
}
