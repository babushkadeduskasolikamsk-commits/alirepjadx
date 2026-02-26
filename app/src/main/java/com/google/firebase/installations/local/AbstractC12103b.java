package com.google.firebase.installations.local;

import com.google.firebase.installations.local.C12102a;
import com.google.firebase.installations.local.PersistedInstallation;

/* renamed from: com.google.firebase.installations.local.b */
/* loaded from: classes.dex */
public abstract class AbstractC12103b {

    /* renamed from: a */
    public static AbstractC12103b f36504a = m43570a().mo43562a();

    /* renamed from: com.google.firebase.installations.local.b$a */
    public static abstract class a {
        /* renamed from: a */
        public abstract AbstractC12103b mo43562a();

        /* renamed from: b */
        public abstract a mo43563b(String str);

        /* renamed from: c */
        public abstract a mo43564c(long j11);

        /* renamed from: d */
        public abstract a mo43565d(String str);

        /* renamed from: e */
        public abstract a mo43566e(String str);

        /* renamed from: f */
        public abstract a mo43567f(String str);

        /* renamed from: g */
        public abstract a mo43568g(PersistedInstallation.RegistrationStatus registrationStatus);

        /* renamed from: h */
        public abstract a mo43569h(long j11);
    }

    /* renamed from: a */
    public static a m43570a() {
        return new C12102a.b().mo43569h(0L).mo43568g(PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION).mo43564c(0L);
    }

    /* renamed from: b */
    public abstract String mo43554b();

    /* renamed from: c */
    public abstract long mo43555c();

    /* renamed from: d */
    public abstract String mo43556d();

    /* renamed from: e */
    public abstract String mo43557e();

    /* renamed from: f */
    public abstract String mo43558f();

    /* renamed from: g */
    public abstract PersistedInstallation.RegistrationStatus mo43559g();

    /* renamed from: h */
    public abstract long mo43560h();

    /* renamed from: i */
    public boolean m43571i() {
        return mo43559g() == PersistedInstallation.RegistrationStatus.REGISTER_ERROR;
    }

    /* renamed from: j */
    public boolean m43572j() {
        return mo43559g() == PersistedInstallation.RegistrationStatus.NOT_GENERATED || mo43559g() == PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION;
    }

    /* renamed from: k */
    public boolean m43573k() {
        return mo43559g() == PersistedInstallation.RegistrationStatus.REGISTERED;
    }

    /* renamed from: l */
    public boolean m43574l() {
        return mo43559g() == PersistedInstallation.RegistrationStatus.UNREGISTERED;
    }

    /* renamed from: m */
    public boolean m43575m() {
        return mo43559g() == PersistedInstallation.RegistrationStatus.ATTEMPT_MIGRATION;
    }

    /* renamed from: n */
    public abstract a mo43561n();

    /* renamed from: o */
    public AbstractC12103b m43576o(String str, long j11, long j12) {
        return mo43561n().mo43563b(str).mo43564c(j11).mo43569h(j12).mo43562a();
    }

    /* renamed from: p */
    public AbstractC12103b m43577p() {
        return mo43561n().mo43563b(null).mo43562a();
    }

    /* renamed from: q */
    public AbstractC12103b m43578q(String str) {
        return mo43561n().mo43566e(str).mo43568g(PersistedInstallation.RegistrationStatus.REGISTER_ERROR).mo43562a();
    }

    /* renamed from: r */
    public AbstractC12103b m43579r() {
        return mo43561n().mo43568g(PersistedInstallation.RegistrationStatus.NOT_GENERATED).mo43562a();
    }

    /* renamed from: s */
    public AbstractC12103b m43580s(String str, String str2, long j11, String str3, long j12) {
        return mo43561n().mo43565d(str).mo43568g(PersistedInstallation.RegistrationStatus.REGISTERED).mo43563b(str3).mo43567f(str2).mo43564c(j12).mo43569h(j11).mo43562a();
    }

    /* renamed from: t */
    public AbstractC12103b m43581t(String str) {
        return mo43561n().mo43565d(str).mo43568g(PersistedInstallation.RegistrationStatus.UNREGISTERED).mo43562a();
    }
}
