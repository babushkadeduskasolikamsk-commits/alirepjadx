package ru.mail.libverify.p577l;

import dg0.C14038c;
import dg0.C14046k;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import p315j$.util.Objects;
import ru.mail.libverify.p576k.C21149q;

/* renamed from: ru.mail.libverify.l.o */
/* loaded from: classes6.dex */
public class C21151o extends C14038c {
    private Map<String, String> app_endpoints;
    private String[] call_fragment_template;
    private String[] call_template;
    private C21149q.b[] checks;
    private int code_length;
    private a code_type;
    private C21150f fetcher_info;
    private String ivr_timeout_sec;
    private String modified_phone_number;
    private String push_template;
    private C14046k safety_net_v3;
    private String session_id;
    private String session_id_hash;
    private String sms_template;
    private Set<String> supported_ivr_languages;
    private String token;
    private int token_expiration_time;
    private String verification_url;
    private String verify_code;
    private Integer wait_for_route;

    /* renamed from: ru.mail.libverify.l.o$a */
    public enum a {
        NUMERIC,
        ALPHANUMERIC
    }

    /* renamed from: A */
    public final String m68008A() {
        return this.sms_template;
    }

    /* renamed from: B */
    public final Set m68009B() {
        return this.supported_ivr_languages;
    }

    /* renamed from: C */
    public final String m68010C() {
        return this.token;
    }

    /* renamed from: D */
    public final int m68011D() {
        return this.token_expiration_time;
    }

    /* renamed from: E */
    public final String m68012E() {
        return this.verification_url;
    }

    /* renamed from: F */
    public final Integer m68013F() {
        return this.wait_for_route;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21151o)) {
            return false;
        }
        C21151o c21151o = (C21151o) obj;
        return this.token_expiration_time == c21151o.token_expiration_time && this.code_length == c21151o.code_length && Objects.equals(this.verification_url, c21151o.verification_url) && Arrays.equals(this.call_template, c21151o.call_template) && Arrays.equals(this.call_fragment_template, c21151o.call_fragment_template) && Objects.equals(this.ivr_timeout_sec, c21151o.ivr_timeout_sec) && Objects.equals(this.modified_phone_number, c21151o.modified_phone_number) && Objects.equals(this.session_id, c21151o.session_id) && Objects.equals(this.session_id_hash, c21151o.session_id_hash) && Objects.equals(this.sms_template, c21151o.sms_template) && Objects.equals(this.app_endpoints, c21151o.app_endpoints) && Objects.equals(this.supported_ivr_languages, c21151o.supported_ivr_languages) && Objects.equals(this.verify_code, c21151o.verify_code) && this.code_type == c21151o.code_type && Objects.equals(this.token, c21151o.token) && Objects.equals(this.wait_for_route, c21151o.wait_for_route) && Objects.equals(this.checks, c21151o.checks) && Objects.equals(this.fetcher_info, c21151o.fetcher_info);
    }

    public final int hashCode() {
        return (((Objects.hash(this.verification_url, this.ivr_timeout_sec, this.modified_phone_number, this.session_id, this.session_id_hash, this.sms_template, this.app_endpoints, this.supported_ivr_languages, this.verify_code, Integer.valueOf(this.token_expiration_time), Integer.valueOf(this.code_length), this.code_type, this.token, this.wait_for_route, this.checks, this.fetcher_info) * 31) + Arrays.hashCode(this.call_template)) * 31) + Arrays.hashCode(this.call_fragment_template);
    }

    /* renamed from: k */
    public final void m68014k(int i11) {
        this.token_expiration_time = i11;
    }

    /* renamed from: l */
    public final void m68015l(String str) {
        this.token = str;
    }

    /* renamed from: m */
    public final void m68016m(Map map) {
        this.app_endpoints = map;
    }

    /* renamed from: n */
    public final Map m68017n() {
        return this.app_endpoints;
    }

    /* renamed from: o */
    public final String[] m68018o() {
        return this.call_fragment_template;
    }

    /* renamed from: p */
    public final String[] m68019p() {
        return this.call_template;
    }

    /* renamed from: q */
    public final C21149q.b[] m68020q() {
        return this.checks;
    }

    /* renamed from: r */
    public final int m68021r() {
        return this.code_length;
    }

    /* renamed from: s */
    public final a m68022s() {
        return this.code_type;
    }

    /* renamed from: t */
    public final C21150f m68023t() {
        return this.fetcher_info;
    }

    /* renamed from: u */
    public final String m68024u() {
        return this.session_id_hash;
    }

    /* renamed from: v */
    public final String m68025v() {
        return this.ivr_timeout_sec;
    }

    /* renamed from: w */
    public final String m68026w() {
        return this.modified_phone_number;
    }

    /* renamed from: x */
    public final String m68027x() {
        return this.push_template;
    }

    /* renamed from: y */
    public final C14046k m68028y() {
        return this.safety_net_v3;
    }

    /* renamed from: z */
    public final String m68029z() {
        return this.session_id;
    }
}
