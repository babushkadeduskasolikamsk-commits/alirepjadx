package dg0;

import ru.mail.libverify.p577l.C21150f;

/* renamed from: dg0.m */
/* loaded from: classes6.dex */
public class C14048m extends C14038c {
    private Integer add_shortcut;
    private Integer background_verify;
    private Integer broadcast_on_demand;

    /* renamed from: d */
    public transient boolean f41581d = false;
    private C21150f fetcher_info;
    private Integer run_single_fetcher;
    private C14046k safety_net_v3;
    private Integer send_call_stats;
    private Integer sms_check;
    private Integer sms_find;
    private C14047l sms_info;
    private Integer track_update;
    private Integer update_alarms;
    private long update_settings_timeout;
    private Integer write_history;

    /* renamed from: k */
    public final Boolean m49678k() {
        Integer num = this.sms_find;
        if (num == null) {
            return null;
        }
        return Boolean.valueOf(num.intValue() == 1);
    }

    /* renamed from: l */
    public final Boolean m49679l() {
        Integer num = this.add_shortcut;
        if (num == null) {
            return null;
        }
        return Boolean.valueOf(num.intValue() == 1);
    }

    /* renamed from: m */
    public final Boolean m49680m() {
        Integer num = this.background_verify;
        if (num == null) {
            return null;
        }
        return Boolean.valueOf(num.intValue() == 1);
    }

    /* renamed from: n */
    public final Boolean m49681n() {
        Integer num = this.broadcast_on_demand;
        if (num == null) {
            return null;
        }
        return Boolean.valueOf(num.intValue() == 1);
    }

    /* renamed from: o */
    public final C14046k m49682o() {
        return this.safety_net_v3;
    }

    /* renamed from: p */
    public final C21150f m49683p() {
        return this.fetcher_info;
    }

    /* renamed from: q */
    public final C14047l m49684q() {
        return this.sms_info;
    }

    /* renamed from: r */
    public final long m49685r() {
        return this.update_settings_timeout;
    }

    /* renamed from: s */
    public final boolean m49686s() {
        return this.f41581d;
    }

    /* renamed from: t */
    public final Boolean m49687t() {
        Integer num = this.sms_check;
        if (num == null) {
            return null;
        }
        return Boolean.valueOf(num.intValue() == 1);
    }

    /* renamed from: u */
    public final Boolean m49688u() {
        Integer num = this.send_call_stats;
        if (num == null) {
            return null;
        }
        return Boolean.valueOf(num.intValue() == 1);
    }

    /* renamed from: v */
    public final void m49689v() {
        this.f41581d = true;
    }

    /* renamed from: w */
    public final Boolean m49690w() {
        Integer num = this.run_single_fetcher;
        if (num == null) {
            return null;
        }
        return Boolean.valueOf(num.intValue() == 1);
    }

    /* renamed from: x */
    public final Boolean m49691x() {
        Integer num = this.track_update;
        if (num == null) {
            return null;
        }
        return Boolean.valueOf(num.intValue() == 1);
    }

    /* renamed from: y */
    public final Boolean m49692y() {
        Integer num = this.update_alarms;
        if (num == null) {
            return null;
        }
        return Boolean.valueOf(num.intValue() == 1);
    }

    /* renamed from: z */
    public final Boolean m49693z() {
        Integer num = this.write_history;
        if (num == null) {
            return null;
        }
        return Boolean.valueOf(num.intValue() == 1);
    }
}
