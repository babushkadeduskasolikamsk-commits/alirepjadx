package ru.mail.libverify.p571g;

import androidx.annotation.Nullable;
import dg0.C14037b;
import dg0.C14041f;
import p315j$.util.Objects;
import ru.mail.libverify.api.VerificationApi;
import ru.mail.libverify.p576k.C21149q;
import ru.mail.libverify.p577l.C21151o;
import ru.mail.verify.core.utils.Gsonable;

/* renamed from: ru.mail.libverify.g.a */
/* loaded from: classes6.dex */
public class C21127a implements Gsonable {
    private C14037b call_info;
    private a callin_info;
    private b callui_info;
    private int confirm_required;
    private C21151o delayed_verify_response;
    private c do_attempt;
    private C14041f message;
    private d messenger_info;
    private e mobileid;
    private f notification_info;
    private Long push_id;
    private C21149q.b route_type;
    private String session_id;
    private h sms_info;
    private g type;
    private Long valid_until;

    /* renamed from: ru.mail.libverify.g.a$a */
    public static final class a implements Gsonable {
        private Integer fallback_timeout;
        private String phone;
        private Integer total_fallback_timeout;
        private int disable_direct_call = 0;
        private int ivr = 0;

        /* renamed from: a */
        public final Integer m67907a() {
            return this.fallback_timeout;
        }

        /* renamed from: b */
        public final String m67908b() {
            return this.phone;
        }

        /* renamed from: c */
        public final Integer m67909c() {
            return this.total_fallback_timeout;
        }

        /* renamed from: d */
        public final boolean m67910d() {
            return this.disable_direct_call == 1;
        }

        /* renamed from: e */
        public final boolean m67911e() {
            return this.ivr == 1;
        }
    }

    /* renamed from: ru.mail.libverify.g.a$b */
    public static final class b implements Gsonable {
        private String description;
        private String description_optional;
        private Integer fallback_timeout;
        private String fragment_start;

        /* renamed from: a */
        public final String m67912a() {
            return this.description;
        }

        /* renamed from: b */
        public final String m67913b() {
            return this.description_optional;
        }

        /* renamed from: c */
        public final Integer m67914c() {
            return this.fallback_timeout;
        }

        /* renamed from: d */
        public final String m67915d() {
            return this.fragment_start;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Objects.equals(this.fallback_timeout, bVar.fallback_timeout) && Objects.equals(this.fragment_start, bVar.fragment_start) && Objects.equals(this.description, bVar.description) && Objects.equals(this.description_optional, bVar.description_optional);
        }

        public final int hashCode() {
            return Objects.hash(this.fallback_timeout, this.fragment_start, this.description, this.description_optional);
        }
    }

    /* renamed from: ru.mail.libverify.g.a$c */
    public static final class c implements Gsonable {
        private String code;

        @Nullable
        private VerificationApi.VerificationSource code_source;

        /* renamed from: a */
        public final String m67916a() {
            return this.code;
        }

        /* renamed from: b */
        public final VerificationApi.VerificationSource m67917b() {
            return this.code_source;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof c) {
                return Objects.equals(this.code, ((c) obj).code);
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(this.code);
        }

        public final String toString() {
            return "DoAttempt{code='" + this.code + "', code_source='" + this.code_source + "'}";
        }
    }

    /* renamed from: ru.mail.libverify.g.a$d */
    public static final class d implements Gsonable {
        private String description;
        private int fallback_timeout;

        /* renamed from: id */
        private String f62807id;
        private String name;

        /* renamed from: a */
        public final String m67918a() {
            return this.description;
        }

        /* renamed from: b */
        public final int m67919b() {
            return this.fallback_timeout;
        }

        /* renamed from: c */
        public final String m67920c() {
            return this.f62807id;
        }

        /* renamed from: d */
        public final String m67921d() {
            return this.name;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Integer.valueOf(this.fallback_timeout).equals(Integer.valueOf(dVar.fallback_timeout)) && Objects.equals(this.name, dVar.name) && Objects.equals(this.f62807id, dVar.f62807id) && Objects.equals(this.description, dVar.description);
        }

        public final int hashCode() {
            return Objects.hash(Integer.valueOf(this.fallback_timeout), this.name, this.f62807id, this.description);
        }
    }

    /* renamed from: ru.mail.libverify.g.a$e */
    public static final class e implements Gsonable {
        private Integer fallback_timeout = null;
        private int max_redirects;
        private String url;

        /* renamed from: a */
        public final int m67922a() {
            Integer num = this.fallback_timeout;
            if (num == null) {
                return 5000;
            }
            return num.intValue();
        }

        /* renamed from: b */
        public final void m67923b(int i11) {
            this.max_redirects = i11;
        }

        /* renamed from: c */
        public final void m67924c(String str) {
            this.url = str;
        }

        /* renamed from: d */
        public final int m67925d() {
            return this.max_redirects;
        }

        /* renamed from: e */
        public final String m67926e() {
            return this.url;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof e) {
                return Objects.equals(this.url, ((e) obj).url);
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(this.url);
        }

        public final String toString() {
            return "MobileId{url='" + this.url + "'}";
        }
    }

    /* renamed from: ru.mail.libverify.g.a$f */
    public static final class f implements Gsonable {
        private a action = a.UNKNOWN;
        private String session_id;

        /* renamed from: ru.mail.libverify.g.a$f$a */
        public enum a {
            COMPLETED,
            UNKNOWN
        }

        /* renamed from: a */
        public final a m67927a() {
            return this.action;
        }

        /* renamed from: b */
        public final String m67928b() {
            return this.session_id;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof f) && this.action == ((f) obj).action;
        }

        public final int hashCode() {
            return Objects.hash(this.action);
        }

        public final String toString() {
            return "NotificationInfo{, action=" + this.action + '}';
        }
    }

    /* renamed from: ru.mail.libverify.g.a$g */
    public enum g {
        MOBILEID,
        DO_ATTEMPT,
        ROUTE_INFO,
        UNKNOWN
    }

    /* renamed from: ru.mail.libverify.g.a$h */
    public static final class h implements Gsonable {
        private Integer fallback_timeout;

        /* renamed from: a */
        public final Integer m67929a() {
            return this.fallback_timeout;
        }
    }

    /* renamed from: a */
    public final a m67891a() {
        return this.callin_info;
    }

    /* renamed from: b */
    public final C14037b m67892b() {
        return this.call_info;
    }

    /* renamed from: c */
    public final b m67893c() {
        return this.callui_info;
    }

    /* renamed from: d */
    public final C21151o m67894d() {
        return this.delayed_verify_response;
    }

    /* renamed from: e */
    public final c m67895e() {
        return this.do_attempt;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21127a)) {
            return false;
        }
        C21127a c21127a = (C21127a) obj;
        return this.confirm_required == c21127a.confirm_required && Objects.equals(this.call_info, c21127a.call_info) && Objects.equals(this.notification_info, c21127a.notification_info) && Objects.equals(this.delayed_verify_response, c21127a.delayed_verify_response) && this.route_type == c21127a.route_type && Objects.equals(this.session_id, c21127a.session_id) && Objects.equals(this.callui_info, c21127a.callui_info) && Objects.equals(this.mobileid, c21127a.mobileid) && Objects.equals(this.do_attempt, c21127a.do_attempt) && Objects.equals(this.message, c21127a.message) && Objects.equals(this.messenger_info, c21127a.messenger_info) && this.type == c21127a.type;
    }

    /* renamed from: f */
    public final String m67896f() {
        return this.session_id;
    }

    /* renamed from: g */
    public final C14041f m67897g() {
        return this.message;
    }

    /* renamed from: h */
    public final d m67898h() {
        return this.messenger_info;
    }

    public final int hashCode() {
        return Objects.hash(this.call_info, this.notification_info, this.delayed_verify_response, Integer.valueOf(this.confirm_required), this.route_type, this.session_id, this.callui_info, this.mobileid, this.do_attempt, this.message, this.type, this.messenger_info);
    }

    /* renamed from: i */
    public final e m67899i() {
        return this.mobileid;
    }

    /* renamed from: j */
    public final f m67900j() {
        return this.notification_info;
    }

    /* renamed from: k */
    public final Long m67901k() {
        return this.push_id;
    }

    /* renamed from: l */
    public final C21149q.b m67902l() {
        return this.route_type;
    }

    /* renamed from: m */
    public final h m67903m() {
        return this.sms_info;
    }

    /* renamed from: n */
    public final g m67904n() {
        return this.type;
    }

    /* renamed from: o */
    public final Long m67905o() {
        return this.valid_until;
    }

    /* renamed from: p */
    public final boolean m67906p() {
        return this.confirm_required == 1;
    }

    public final String toString() {
        return "ServerInfo{, type=" + this.type + ", call_info=" + this.call_info + ", notification_info=" + this.notification_info + ", messenger_info =" + this.messenger_info + ", confirm_required=" + this.confirm_required + ", delayed_verify_response=" + this.delayed_verify_response + ", session_id=" + this.session_id + ", route_type=" + this.route_type + '}';
    }
}
