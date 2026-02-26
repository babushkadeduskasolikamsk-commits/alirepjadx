package ru.mail.libverify.p568c;

import ag0.AbstractC0224h;
import android.net.Network;
import bg0.C3395p;
import hh0.AbstractC15131a;
import java.util.TreeSet;
import kotlin.collections.SetsKt;
import pf0.C20181f;
import ru.mail.libverify.api.VerifyRoute;
import ru.mail.libverify.p569e.EnumC21125b;
import ru.mail.libverify.p576k.C21149q;
import ru.mail.libverify.p579m.C21163j;
import ru.mail.libverify.p579m.InterfaceC21160g;
import ru.mail.libverify.p588t.InterfaceC21267y;

/* renamed from: ru.mail.libverify.c.d */
/* loaded from: classes6.dex */
public final class C21119d {

    /* renamed from: a */
    public final C20181f f62761a;

    /* renamed from: b */
    public final C3395p f62762b;

    /* renamed from: c */
    public final TreeSet f62763c;

    /* renamed from: ru.mail.libverify.c.d$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f62764a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f62765b;

        static {
            int[] iArr = new int[EnumC21125b.values().length];
            try {
                iArr[EnumC21125b.MANUAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC21125b.RESEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC21125b.VKLOGIN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f62764a = iArr;
            int[] iArr2 = new int[VerifyRoute.values().length];
            try {
                iArr2[VerifyRoute.SMS.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[VerifyRoute.PUSH.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[VerifyRoute.CALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[VerifyRoute.CALLUI.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[VerifyRoute.CALLIN.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[VerifyRoute.VKCLogin.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            f62765b = iArr2;
        }
    }

    public C21119d(C20181f c20181f, C3395p c3395p) {
        TreeSet treeSetSortedSetOf;
        this.f62761a = c20181f;
        this.f62762b = c3395p;
        if (c3395p == null) {
            treeSetSortedSetOf = SetsKt.sortedSetOf(C21149q.b.SMS, C21149q.b.PUSH);
        } else {
            treeSetSortedSetOf = SetsKt.sortedSetOf(new C21149q.b[0]);
            if (c3395p.m15228h()) {
                treeSetSortedSetOf.add(C21149q.b.SMS);
            }
            if (c3395p.m15227g()) {
                treeSetSortedSetOf.add(C21149q.b.PUSH);
            }
        }
        this.f62763c = treeSetSortedSetOf;
    }

    /* renamed from: a */
    public final C21119d m67760a() {
        C3395p c3395p = this.f62762b;
        if (c3395p != null && c3395p.m15222b()) {
            this.f62763c.add(C21149q.b.CALLIN);
        }
        return this;
    }

    /* renamed from: b */
    public final C21119d m67761b(InterfaceC21160g interfaceC21160g, String str) {
        C3395p c3395p = this.f62762b;
        if ((c3395p == null || c3395p.m15221a()) && ((C21163j) interfaceC21160g).m68052j(str)) {
            this.f62763c.add(C21149q.b.CALL);
        }
        return this;
    }

    /* renamed from: c */
    public final C21119d m67762c(InterfaceC21267y interfaceC21267y) {
        Boolean boolM15223c;
        if (interfaceC21267y.isCallUiFeatureEnable()) {
            this.f62763c.add(C21149q.b.CALLUI);
        }
        C3395p c3395p = this.f62762b;
        if (c3395p != null && (boolM15223c = c3395p.m15223c()) != null) {
            if (boolM15223c.booleanValue()) {
                this.f62763c.add(C21149q.b.CALLUI);
                return this;
            }
            this.f62763c.remove(C21149q.b.CALLUI);
        }
        return this;
    }

    /* renamed from: d */
    public final C21119d m67763d() {
        C3395p c3395p = this.f62762b;
        if (c3395p != null && c3395p.m15225e()) {
            this.f62763c.add(C21149q.b.MESSENGER);
        }
        return this;
    }

    /* renamed from: e */
    public final C21119d m67764e() {
        C3395p c3395p = this.f62762b;
        if (c3395p == null || c3395p.m15226f()) {
            Network network = (Network) AbstractC0224h.m721a().get();
            AbstractC15131a.m52855d("VerifyChecksBuilder", "Result of cellular request: %s", network);
            if (network != null) {
                this.f62763c.add(C21149q.b.MOBILEID);
            }
        }
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0053  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final ru.mail.libverify.p576k.C21149q.b[] m67765f() {
        /*
            r5 = this;
            pf0.f r0 = r5.f62761a
            r1 = 0
            if (r0 != 0) goto L6
            goto L53
        L6:
            ru.mail.libverify.e.b r2 = r0.m64652e()
            int[] r3 = ru.mail.libverify.p568c.C21119d.a.f62764a
            int r2 = r2.ordinal()
            r2 = r3[r2]
            r3 = 1
            if (r2 == r3) goto L55
            r4 = 2
            if (r2 == r4) goto L53
            r4 = 3
            if (r2 == r4) goto L4c
            ru.mail.libverify.api.VerifyRoute r2 = r0.m64654g()
            if (r2 == 0) goto L53
            ru.mail.libverify.api.VerifyRoute r0 = r0.m64654g()
            int[] r2 = ru.mail.libverify.p568c.C21119d.a.f62765b
            int r0 = r0.ordinal()
            r0 = r2[r0]
            switch(r0) {
                case 1: goto L45;
                case 2: goto L42;
                case 3: goto L3f;
                case 4: goto L3c;
                case 5: goto L39;
                case 6: goto L36;
                default: goto L30;
            }
        L30:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L36:
            ru.mail.libverify.k.q$b r0 = ru.mail.libverify.p576k.C21149q.b.VKC
            goto L47
        L39:
            ru.mail.libverify.k.q$b r0 = ru.mail.libverify.p576k.C21149q.b.CALLIN
            goto L47
        L3c:
            ru.mail.libverify.k.q$b r0 = ru.mail.libverify.p576k.C21149q.b.CALLUI
            goto L47
        L3f:
            ru.mail.libverify.k.q$b r0 = ru.mail.libverify.p576k.C21149q.b.CALL
            goto L47
        L42:
            ru.mail.libverify.k.q$b r0 = ru.mail.libverify.p576k.C21149q.b.PUSH
            goto L47
        L45:
            ru.mail.libverify.k.q$b r0 = ru.mail.libverify.p576k.C21149q.b.SMS
        L47:
            ru.mail.libverify.k.q$b[] r2 = new ru.mail.libverify.p576k.C21149q.b[r3]
            r2[r1] = r0
            goto L85
        L4c:
            ru.mail.libverify.k.q$b[] r2 = new ru.mail.libverify.p576k.C21149q.b[r3]
            ru.mail.libverify.k.q$b r0 = ru.mail.libverify.p576k.C21149q.b.VKC
            r2[r1] = r0
            goto L85
        L53:
            r2 = 0
            goto L85
        L55:
            ru.mail.libverify.api.VerifyRoute r2 = r0.m64654g()
            if (r2 == 0) goto L93
            ru.mail.libverify.api.VerifyRoute r0 = r0.m64654g()
            int[] r2 = ru.mail.libverify.p568c.C21119d.a.f62765b
            int r0 = r0.ordinal()
            r0 = r2[r0]
            switch(r0) {
                case 1: goto L7f;
                case 2: goto L7c;
                case 3: goto L79;
                case 4: goto L76;
                case 5: goto L73;
                case 6: goto L70;
                default: goto L6a;
            }
        L6a:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L70:
            ru.mail.libverify.k.q$b r0 = ru.mail.libverify.p576k.C21149q.b.VKC
            goto L81
        L73:
            ru.mail.libverify.k.q$b r0 = ru.mail.libverify.p576k.C21149q.b.CALLIN
            goto L81
        L76:
            ru.mail.libverify.k.q$b r0 = ru.mail.libverify.p576k.C21149q.b.CALLUI
            goto L81
        L79:
            ru.mail.libverify.k.q$b r0 = ru.mail.libverify.p576k.C21149q.b.CALL
            goto L81
        L7c:
            ru.mail.libverify.k.q$b r0 = ru.mail.libverify.p576k.C21149q.b.PUSH
            goto L81
        L7f:
            ru.mail.libverify.k.q$b r0 = ru.mail.libverify.p576k.C21149q.b.SMS
        L81:
            ru.mail.libverify.k.q$b[] r2 = new ru.mail.libverify.p576k.C21149q.b[r3]
            r2[r1] = r0
        L85:
            if (r2 != 0) goto L92
            java.util.TreeSet r0 = r5.f62763c
            ru.mail.libverify.k.q$b[] r1 = new ru.mail.libverify.p576k.C21149q.b[r1]
            java.lang.Object[] r0 = r0.toArray(r1)
            ru.mail.libverify.k.q$b[] r0 = (ru.mail.libverify.p576k.C21149q.b[]) r0
            return r0
        L92:
            return r2
        L93:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Route must not be null."
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mail.libverify.p568c.C21119d.m67765f():ru.mail.libverify.k.q$b[]");
    }
}
