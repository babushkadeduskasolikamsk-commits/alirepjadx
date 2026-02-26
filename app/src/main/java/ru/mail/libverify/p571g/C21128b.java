package ru.mail.libverify.p571g;

import android.text.TextUtils;
import java.util.Set;
import p005a1.AbstractC0051k;
import p315j$.util.Objects;
import ru.mail.libverify.p576k.C21148k;
import ru.mail.verify.core.utils.Gsonable;

/* renamed from: ru.mail.libverify.g.b */
/* loaded from: classes6.dex */
public class C21128b implements Gsonable {
    private Long hold_timeout;
    private a message;
    private String sender;
    private long server_timestamp = 0;
    private long timestamp = 0;
    private C21148k.c deliveryMethod = C21148k.c.UNKNOWN;

    /* renamed from: ru.mail.libverify.g.b$a */
    public static class a implements Gsonable {
        private String application_id;
        private int comm_push;
        private C23824a controls;
        private Set<b> delivery_flags;
        private String from;
        private String imei;
        private String imsi;
        private String phone;
        private String public_text;
        private String push_token_id;
        private long requester_id;
        private String requester_package_name;
        private String session_id;
        private String shortcut_name;
        private String src_application_logo;
        private String text;
        private c type;
        private String verification_url;
        private String verify_code;

        /* renamed from: ru.mail.libverify.g.b$a$a, reason: collision with other inner class name */
        public static class C23824a implements Gsonable {
            private C23825a confirm;
            private b description;

            /* renamed from: ru.mail.libverify.g.b$a$a$a, reason: collision with other inner class name */
            public static class C23825a implements Gsonable {
                private int enableTimeoutSec;
                private String text;

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj != null && getClass() == obj.getClass()) {
                        C23825a c23825a = (C23825a) obj;
                        if (this.enableTimeoutSec != c23825a.enableTimeoutSec) {
                            return false;
                        }
                        String str = this.text;
                        String str2 = c23825a.text;
                        if (str != null) {
                            return str.equals(str2);
                        }
                        if (str2 == null) {
                            return true;
                        }
                    }
                    return false;
                }

                public final int hashCode() {
                    String str = this.text;
                    return ((str != null ? str.hashCode() : 0) * 31) + this.enableTimeoutSec;
                }
            }

            /* renamed from: ru.mail.libverify.g.b$a$a$b */
            public static class b implements Gsonable {
                private String text;

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj != null && getClass() == obj.getClass()) {
                        String str = this.text;
                        String str2 = ((b) obj).text;
                        if (str != null) {
                            return str.equals(str2);
                        }
                        if (str2 == null) {
                            return true;
                        }
                    }
                    return false;
                }

                public final int hashCode() {
                    String str = this.text;
                    if (str != null) {
                        return str.hashCode();
                    }
                    return 0;
                }
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj != null && getClass() == obj.getClass()) {
                    C23824a c23824a = (C23824a) obj;
                    C23825a c23825a = this.confirm;
                    if (c23825a == null ? c23824a.confirm != null : !c23825a.equals(c23824a.confirm)) {
                        return false;
                    }
                    b bVar = this.description;
                    b bVar2 = c23824a.description;
                    if (bVar != null) {
                        return bVar.equals(bVar2);
                    }
                    if (bVar2 == null) {
                        return true;
                    }
                }
                return false;
            }

            public final int hashCode() {
                C23825a c23825a = this.confirm;
                int iHashCode = (c23825a != null ? c23825a.hashCode() : 0) * 31;
                b bVar = this.description;
                return iHashCode + (bVar != null ? bVar.hashCode() : 0);
            }
        }

        /* renamed from: ru.mail.libverify.g.b$a$b */
        public enum b {
            POPUP,
            IPC,
            SMS,
            UNKNOWN
        }

        /* renamed from: ru.mail.libverify.g.b$a$c */
        public enum c {
            MESSAGE,
            PING,
            PING_V2,
            VERIFIED,
            UNKNOWN
        }

        /* renamed from: d */
        public final String m67943d() {
            return this.application_id;
        }

        /* renamed from: e */
        public final String m67944e() {
            if (m67960u()) {
                return this.controls.confirm.text;
            }
            return null;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (this.requester_id == aVar.requester_id && Objects.equals(this.text, aVar.text) && Objects.equals(this.verify_code, aVar.verify_code) && Objects.equals(this.from, aVar.from) && Objects.equals(this.delivery_flags, aVar.delivery_flags) && this.type == aVar.type && Objects.equals(this.imsi, aVar.imsi) && Objects.equals(this.imei, aVar.imei) && Objects.equals(this.session_id, aVar.session_id) && Objects.equals(this.application_id, aVar.application_id) && Objects.equals(this.phone, aVar.phone) && Objects.equals(this.controls, aVar.controls) && Objects.equals(this.verification_url, aVar.verification_url) && Integer.valueOf(this.comm_push).equals(Integer.valueOf(aVar.comm_push))) {
                return Objects.equals(this.requester_package_name, aVar.requester_package_name);
            }
            return false;
        }

        /* renamed from: f */
        public final String m67945f() {
            C23824a.b bVar;
            C23824a c23824a = this.controls;
            if (c23824a == null || (bVar = c23824a.description) == null || TextUtils.isEmpty(bVar.text)) {
                return null;
            }
            return this.controls.description.text;
        }

        /* renamed from: g */
        public final Set m67946g() {
            return this.delivery_flags;
        }

        /* renamed from: h */
        public final String m67947h() {
            return this.from;
        }

        public final int hashCode() {
            String str = this.text;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.verify_code;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.from;
            int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            Set<b> set = this.delivery_flags;
            int iHashCode4 = (iHashCode3 + (set != null ? set.hashCode() : 0)) * 31;
            c cVar = this.type;
            int iHashCode5 = (iHashCode4 + (cVar != null ? cVar.hashCode() : 0)) * 31;
            String str4 = this.imsi;
            int iHashCode6 = (iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.imei;
            int iHashCode7 = (iHashCode6 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.session_id;
            int iHashCode8 = (iHashCode7 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.application_id;
            int iHashCode9 = (iHashCode8 + (str7 != null ? str7.hashCode() : 0)) * 31;
            String str8 = this.phone;
            int iHashCode10 = (iHashCode9 + (str8 != null ? str8.hashCode() : 0)) * 31;
            C23824a c23824a = this.controls;
            int iHashCode11 = (iHashCode10 + (c23824a != null ? c23824a.hashCode() : 0)) * 31;
            String str9 = this.verification_url;
            int iHashCode12 = (iHashCode11 + (str9 != null ? str9.hashCode() : 0)) * 31;
            String str10 = this.requester_package_name;
            return AbstractC0051k.m126a(this.requester_id) + ((iHashCode12 + (str10 != null ? str10.hashCode() : 0)) * 31);
        }

        /* renamed from: i */
        public final String m67948i() {
            return this.imei;
        }

        /* renamed from: j */
        public final String m67949j() {
            return this.imsi;
        }

        /* renamed from: k */
        public final String m67950k() {
            return this.phone;
        }

        /* renamed from: l */
        public final String m67951l() {
            return this.public_text;
        }

        /* renamed from: m */
        public final String m67952m() {
            return this.push_token_id;
        }

        /* renamed from: n */
        public final String m67953n() {
            return this.requester_package_name;
        }

        /* renamed from: o */
        public final String m67954o() {
            return this.session_id;
        }

        /* renamed from: p */
        public final String m67955p() {
            return this.shortcut_name;
        }

        /* renamed from: q */
        public final String m67956q() {
            return this.text;
        }

        /* renamed from: r */
        public final c m67957r() {
            return this.type;
        }

        /* renamed from: s */
        public final String m67958s() {
            return this.verification_url;
        }

        /* renamed from: t */
        public final String m67959t() {
            return this.verify_code;
        }

        public final String toString() {
            return "Message{text='" + this.text + "', from='" + this.from + "', session_id='" + this.session_id + "', requester_package_name=" + this.requester_package_name + ", requester_id='" + this.requester_id + "'}";
        }

        /* renamed from: u */
        public final boolean m67960u() {
            C23824a.C23825a c23825a;
            C23824a c23824a = this.controls;
            return (c23824a == null || (c23825a = c23824a.confirm) == null || TextUtils.isEmpty(c23825a.text)) ? false : true;
        }

        /* renamed from: v */
        public final boolean m67961v() {
            return this.comm_push == 1;
        }
    }

    /* renamed from: a */
    public final C21148k.c m67930a() {
        return this.deliveryMethod;
    }

    /* renamed from: b */
    public final void m67931b(long j11) {
        this.timestamp = j11;
    }

    /* renamed from: c */
    public final void m67932c(C21148k.c cVar) {
        this.deliveryMethod = cVar;
    }

    /* renamed from: d */
    public final Long m67933d() {
        return this.hold_timeout;
    }

    /* renamed from: e */
    public final String m67934e() {
        return this.message.from + Long.toString(this.message.requester_id);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            a aVar = this.message;
            a aVar2 = ((C21128b) obj).message;
            if (aVar != null) {
                return aVar.equals(aVar2);
            }
            if (aVar2 == null) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public final long m67935f() {
        return this.timestamp;
    }

    /* renamed from: g */
    public final a m67936g() {
        return this.message;
    }

    /* renamed from: h */
    public final String m67937h() {
        return this.sender;
    }

    public final int hashCode() {
        a aVar = this.message;
        if (aVar != null) {
            return aVar.hashCode();
        }
        return 0;
    }

    /* renamed from: i */
    public final long m67938i() {
        return this.server_timestamp;
    }

    /* renamed from: j */
    public final String m67939j() {
        a aVar = this.message;
        if (aVar == null) {
            return null;
        }
        return aVar.src_application_logo;
    }

    public final String toString() {
        return "ServerNotificationMessage{message=" + this.message + ", sender='" + this.sender + "', timestamp=" + this.timestamp + ", hold_timeout=" + this.hold_timeout + ", deliveryMethod=" + this.deliveryMethod + '}';
    }
}
