package ru.mail.libverify.api;

import android.support.v4.media.AbstractC0272a;
import android.text.TextUtils;
import android.util.LruCache;
import bg0.C3389j;
import dg0.C14044i;
import hh0.AbstractC15131a;
import ih0.InterfaceC15398a;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.regex.Pattern;
import ru.mail.libverify.api.C21094q;
import ru.mail.libverify.api.VerificationApi;
import ru.mail.libverify.api.common.Status;
import ru.mail.libverify.p568c.InterfaceC21117b;
import ru.mail.libverify.p582o0.AbstractC21222f;
import ru.mail.libverify.p584q0.AbstractC21235e;
import ru.mail.libverify.p584q0.EnumC21234a;
import ru.mail.verify.core.utils.ServerException;

/* renamed from: ru.mail.libverify.api.b0 */
/* loaded from: classes6.dex */
public final class C21050b0 {

    /* renamed from: e */
    public static Pattern f62446e;

    /* renamed from: a */
    public final HashMap f62447a = new HashMap();

    /* renamed from: b */
    public final LruCache f62448b = new LruCache(50);

    /* renamed from: c */
    public final InterfaceC21117b f62449c;

    /* renamed from: d */
    public final InterfaceC15398a f62450d;

    /* renamed from: ru.mail.libverify.api.b0$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f62451a;

        static {
            int[] iArr = new int[Status.values().length];
            f62451a = iArr;
            try {
                iArr[Status.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f62451a[Status.UNSUPPORTED_NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f62451a[Status.INCORRECT_PHONE_NUMBER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f62451a[Status.PHONE_NUMBER_IN_BLACK_LIST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f62451a[Status.PHONE_NUMBER_TYPE_NOT_ALLOWED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f62451a[Status.NOT_ENOUGH_DATA.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f62451a[Status.RATELIMIT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: ru.mail.libverify.api.b0$b */
    public static class b {

        /* renamed from: h */
        public static final HashSet f62452h = new HashSet();

        /* renamed from: a */
        public final String f62453a;

        /* renamed from: b */
        public final String f62454b;

        /* renamed from: c */
        public final HashMap f62455c;

        /* renamed from: d */
        public final String f62456d;

        /* renamed from: e */
        public final String f62457e;

        /* renamed from: f */
        public final boolean f62458f;

        /* renamed from: g */
        public final String f62459g;

        public b(String str, String str2, String str3, boolean z11, VerificationApi.InterfaceC21037i interfaceC21037i) {
            HashMap map = new HashMap();
            this.f62455c = map;
            this.f62453a = str;
            this.f62454b = str2;
            this.f62458f = z11;
            map.put(interfaceC21037i, str3);
            this.f62456d = str3;
            if (C21050b0.f62446e == null) {
                C21050b0.f62446e = Pattern.compile("[^\\+0-9]");
            }
            String strReplaceAll = C21050b0.f62446e.matcher(str3).replaceAll("");
            this.f62457e = strReplaceAll;
            Locale locale = Locale.US;
            this.f62459g = strReplaceAll + "_" + str2;
            f62452h.add(str);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            return this.f62459g.equals(((b) obj).f62459g);
        }

        public final int hashCode() {
            return this.f62459g.hashCode();
        }
    }

    /* renamed from: ru.mail.libverify.api.b0$c */
    public static class c {

        /* renamed from: a */
        public final Future f62460a;

        /* renamed from: b */
        public final b f62461b;

        public c(b bVar, Future future) {
            this.f62461b = bVar;
            this.f62460a = future;
        }
    }

    public C21050b0(InterfaceC21117b interfaceC21117b) {
        this.f62449c = interfaceC21117b;
        this.f62450d = ((C21094q.h) interfaceC21117b).mo67724b();
    }

    /* renamed from: h */
    public static void m67448h(b bVar, VerificationApi.PhoneCheckResult phoneCheckResult) {
        if (bVar.f62455c.isEmpty()) {
            return;
        }
        Iterator it = bVar.f62455c.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            AbstractC0272a.m854a(entry.getKey());
            throw null;
        }
    }

    /* renamed from: f */
    public final VerificationApi.PhoneCheckResult m67449f(C3389j c3389j, Future future, b bVar) {
        VerificationApi.PhoneCheckResult phoneCheckResultM67434f;
        VerificationApi.PhoneCheckResult phoneCheckResultM67432d;
        try {
            C14044i c14044i = (C14044i) future.get();
            switch (a.f62451a[c14044i.mo49643j().ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    phoneCheckResultM67432d = C21046a.m67432d(c14044i);
                    this.f62448b.put(bVar.f62459g, phoneCheckResultM67432d);
                    break;
                case 7:
                    phoneCheckResultM67432d = C21046a.m67434f();
                    break;
                default:
                    this.f62450d.mo53461a(AbstractC21235e.m68296b(EnumC21234a.VERIFY_API_HANDLE_REQUEST_FAILURE, c14044i));
                    phoneCheckResultM67432d = C21046a.m67434f();
                    break;
            }
            AbstractC15131a.m52863l("PhoneNumberChecker", "Check %s completed", bVar.f62456d);
            return phoneCheckResultM67432d;
        } catch (ExecutionException e11) {
            Throwable cause = e11.getCause();
            if (cause == null) {
                phoneCheckResultM67434f = C21046a.m67434f();
            } else {
                VerificationApi.PhoneCheckResult phoneCheckResultM67435g = cause instanceof ServerException ? C21046a.m67435g() : cause instanceof IOException ? C21046a.m67436h() : C21046a.m67434f();
                this.f62450d.mo53461a(AbstractC21235e.m68296b(EnumC21234a.VERIFY_API_HANDLE_SERVER_FAILURE, c3389j, cause));
                phoneCheckResultM67434f = phoneCheckResultM67435g;
            }
            AbstractC15131a.m52860i("PhoneNumberChecker", e11, "Check %s failed", bVar.f62456d);
            return phoneCheckResultM67434f;
        } catch (Throwable th2) {
            VerificationApi.PhoneCheckResult phoneCheckResultM67434f2 = C21046a.m67434f();
            AbstractC15131a.m52860i("PhoneNumberChecker", th2, "Check %s failed", bVar.f62456d);
            AbstractC21222f.m68248a("PhoneNumberChecker", th2, "Check failed", new Object[0]);
            return phoneCheckResultM67434f2;
        }
    }

    /* renamed from: g */
    public final void m67450g(String str, String str2, String str3, boolean z11, VerificationApi.InterfaceC21037i interfaceC21037i) {
        boolean z12 = false;
        AbstractC15131a.m52863l("PhoneNumberChecker", "Check %s %s %s", str, str2, str3);
        if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            VerificationApi.PhoneCheckResult phoneCheckResultM67434f = C21046a.m67434f();
            if (interfaceC21037i != null) {
                interfaceC21037i.m67411a(str3 == null ? "" : str3, phoneCheckResultM67434f);
                return;
            }
            return;
        }
        if (!b.f62452h.contains(str)) {
            this.f62450d.mo53461a(AbstractC21235e.m68295a(EnumC21234a.PHONE_NUMBER_CHECKER_NEW_CHECK_STARTED, null));
        }
        b bVar = new b(str, str2, str3, z11, interfaceC21037i);
        String str4 = bVar.f62457e;
        int length = (TextUtils.isEmpty(str4) || str4.charAt(0) != '+') ? str4.length() : str4.length() - 1;
        if (length < 4) {
            m67448h(bVar, C21046a.m67437i());
            return;
        }
        if (length > 20) {
            m67448h(bVar, C21046a.m67437i());
            return;
        }
        VerificationApi.PhoneCheckResult phoneCheckResult = (VerificationApi.PhoneCheckResult) this.f62448b.get(bVar.f62459g);
        if (phoneCheckResult != null && phoneCheckResult.mo67405c() == VerificationApi.FailReason.OK) {
            AbstractC15131a.m52863l("PhoneNumberChecker", "Check %s found in the cache", str3);
            m67448h(bVar, phoneCheckResult);
            if (phoneCheckResult.mo67403a()) {
                m67451i(bVar, true);
                return;
            }
            return;
        }
        AbstractC15131a.m52863l("PhoneNumberChecker", "Check %s not found in the cache", str3);
        String strSubstring = bVar.f62457e;
        while (true) {
            if (strSubstring.length() <= 5) {
                break;
            }
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
            LruCache lruCache = this.f62448b;
            Locale locale = Locale.US;
            VerificationApi.PhoneCheckResult phoneCheckResult2 = (VerificationApi.PhoneCheckResult) lruCache.get(strSubstring + "_" + str2);
            if (phoneCheckResult2 != null) {
                C21046a c21046aM67433e = C21046a.m67433e(phoneCheckResult2);
                if (c21046aM67433e != null) {
                    AbstractC15131a.m52863l("PhoneNumberChecker", "Check %s found reduced number in the cache", strSubstring);
                    this.f62448b.put(bVar.f62459g, c21046aM67433e);
                    m67448h(bVar, c21046aM67433e);
                    z12 = true;
                }
            }
        }
        m67451i(bVar, z12);
    }

    /* renamed from: i */
    public final void m67451i(b bVar, boolean z11) {
        if (!((C21094q.h) this.f62449c).mo67727e().getNetwork().mo52150c()) {
            if (z11) {
                return;
            }
            m67448h(bVar, C21046a.m67436h());
            return;
        }
        String str = bVar.f62454b;
        String str2 = bVar.f62453a;
        Locale locale = Locale.US;
        String str3 = str2 + "_" + str;
        c cVar = (c) this.f62447a.get(str3);
        if (cVar != null) {
            if (!cVar.f62460a.isCancelled() && cVar.f62461b.equals(bVar)) {
                AbstractC15131a.m52863l("PhoneNumberChecker", "Check %s requests joined", bVar.f62456d);
                cVar.f62461b.f62455c.putAll(bVar.f62455c);
                return;
            } else {
                AbstractC15131a.m52863l("PhoneNumberChecker", "Check %s cancel previous request", bVar.f62456d);
                cVar.f62460a.cancel(true);
                cVar.f62461b.f62455c.clear();
                this.f62447a.remove(str3);
            }
        }
        C3389j c3389j = new C3389j(((C21094q.h) this.f62449c).mo67727e(), bVar.f62457e, bVar.f62454b, bVar.f62453a, bVar.f62458f);
        AbstractC15131a.m52855d("PhoneNumberChecker", "Check %s start request", bVar.f62456d);
        this.f62447a.put(str3, new c(bVar, c3389j.mo747f(((C21094q.h) this.f62449c).mo67726d(), ((C21094q.h) this.f62449c).mo67723a(), new C21047a0(this, c3389j, bVar, str3))));
    }
}
