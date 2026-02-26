package bg0;

import ag0.InterfaceC0230n;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Locale;
import nf0.C19459b;
import ru.mail.libverify.p581n0.C21194i;
import ru.mail.libverify.p582o0.AbstractC21229m;
import ru.mail.verify.core.utils.Gsonable;

/* renamed from: bg0.l */
/* loaded from: classes6.dex */
public class C3391l implements Gsonable, InterfaceC0230n {
    public final String action;
    public final String appCheckParams;
    public final int blockTimeoutSec;
    public final String checkParams;
    public final String from;

    @Nullable
    public final ArrayList<C19459b> mobileIdRoutes;

    @Nullable
    public String phone;
    public final String policy;

    @Nullable
    public C21194i pushPermissions;
    public final String pushToken;
    public final String sessionId;
    public final String smsParams;

    private C3391l(@NonNull String str, @NonNull String str2, String str3, int i11, String str4, String str5, String str6, @Nullable String str7, @Nullable String str8) {
        this.phone = null;
        this.pushPermissions = null;
        this.action = str;
        this.policy = str2;
        this.from = str3;
        this.blockTimeoutSec = i11;
        this.checkParams = str4;
        this.smsParams = str5;
        this.appCheckParams = str6;
        this.pushToken = str7;
        this.mobileIdRoutes = null;
        this.sessionId = str8;
    }

    /* renamed from: a */
    public static C3391l m15207a(C3391l c3391l, ArrayList arrayList) {
        C19459b c19459b = (C19459b) arrayList.get(arrayList.size() - 1);
        if (c19459b != null) {
            arrayList.add(new C19459b(c19459b.m62395a(), -2));
        }
        return new C3391l((ArrayList<C19459b>) arrayList, c3391l.sessionId, c3391l.pushToken, "mobileid");
    }

    /* renamed from: b */
    public static C3391l m15208b(String str) {
        return new C3391l(null, null, str);
    }

    /* renamed from: c */
    public static C3391l m15209c(String str, int i11, String str2) {
        return new C3391l("block", null, str, i11, null, null, null, str2, null);
    }

    /* renamed from: d */
    public static C3391l m15210d(String str, String str2) {
        return new C3391l(str, null, str2);
    }

    /* renamed from: e */
    public static C3391l m15211e(String str, String str2, String str3) {
        return new C3391l(str, str2, str3, "callin_call");
    }

    /* renamed from: f */
    public static C3391l m15212f(String str, C21194i c21194i) {
        return new C3391l("check_settings_timer", (String) null, str, c21194i);
    }

    /* renamed from: g */
    public static C3391l m15213g(ArrayList arrayList, String str, String str2) {
        return new C3391l((ArrayList<C19459b>) arrayList, str, str2, "mobileid");
    }

    /* renamed from: h */
    public static C3391l m15214h(C21194i c21194i) {
        return new C3391l(c21194i);
    }

    /* renamed from: i */
    public static C3391l m15215i(String str, String str2) {
        return new C3391l(null, null, null, 0, null, null, str, str2, null);
    }

    /* renamed from: j */
    public static C3391l m15216j(String str, String str2, String str3) {
        return new C3391l(str, str2, str3, "callin_click");
    }

    /* renamed from: k */
    public static C3391l m15217k(String str, String str2) {
        return new C3391l("check", null, null, 0, str, null, null, str2, null);
    }

    /* renamed from: l */
    public static C3391l m15218l(String str, String str2, String str3) {
        return new C3391l("check", null, null, 0, str, str2, null, str3, null);
    }

    /* renamed from: m */
    public static C3391l m15219m(String str, String str2) {
        return new C3391l("report_spam", null, str, 0, null, null, null, str2, null);
    }

    /* renamed from: n */
    public static C3391l m15220n(String str, String str2) {
        return new C3391l("report_signout", str, str2);
    }

    @Override // ag0.InterfaceC0230n
    public final String getId() {
        Locale locale = Locale.US;
        String str = this.action;
        String str2 = this.from;
        int i11 = this.blockTimeoutSec;
        String str3 = this.checkParams;
        String str4 = this.smsParams;
        String str5 = this.policy;
        String str6 = this.appCheckParams;
        String strM68289s = str6 == null ? null : AbstractC21229m.m68289s(str6);
        String str7 = this.pushToken;
        ArrayList<C19459b> arrayList = this.mobileIdRoutes;
        return "update_" + str + "_" + str2 + "_" + i11 + "_" + str3 + "_" + str4 + "_" + str5 + "_" + strM68289s + "_" + str7 + "_" + (arrayList != null ? Integer.valueOf(arrayList.size()) : null) + "_" + this.sessionId;
    }

    private C3391l(@NonNull String str, @NonNull String str2, @Nullable String str3) {
        this.phone = null;
        this.pushPermissions = null;
        this.action = str;
        this.policy = str2;
        this.from = null;
        this.blockTimeoutSec = 0;
        this.checkParams = null;
        this.smsParams = null;
        this.appCheckParams = null;
        this.pushToken = str3;
        this.mobileIdRoutes = null;
        this.sessionId = null;
    }

    private C3391l(@NonNull String str, @NonNull String str2, @Nullable String str3, @Nullable C21194i c21194i) {
        this.phone = null;
        this.pushPermissions = null;
        this.action = str;
        this.policy = str2;
        this.from = null;
        this.blockTimeoutSec = 0;
        this.checkParams = null;
        this.smsParams = null;
        this.appCheckParams = null;
        this.pushToken = str3;
        this.mobileIdRoutes = null;
        this.sessionId = null;
    }

    private C3391l(@NonNull ArrayList<C19459b> arrayList, @NonNull String str, @Nullable String str2, @Nullable String str3) {
        this.phone = null;
        this.pushPermissions = null;
        this.action = str3;
        this.policy = null;
        this.from = null;
        this.blockTimeoutSec = 0;
        this.checkParams = null;
        this.smsParams = null;
        this.appCheckParams = null;
        this.pushToken = str2;
        this.mobileIdRoutes = arrayList;
        this.sessionId = str;
    }

    private C3391l(@NonNull String str, @NonNull String str2, @Nullable String str3, @Nullable String str4) {
        this.pushPermissions = null;
        this.action = str4;
        this.policy = null;
        this.from = null;
        this.blockTimeoutSec = 0;
        this.checkParams = null;
        this.smsParams = null;
        this.appCheckParams = null;
        this.pushToken = str3;
        this.mobileIdRoutes = null;
        this.sessionId = str2;
        this.phone = str;
    }

    private C3391l(@NonNull C21194i c21194i) {
        this.phone = null;
        this.action = null;
        this.policy = null;
        this.from = null;
        this.blockTimeoutSec = 0;
        this.checkParams = null;
        this.smsParams = null;
        this.appCheckParams = null;
        this.pushToken = null;
        this.mobileIdRoutes = null;
        this.sessionId = null;
        this.pushPermissions = c21194i;
    }

    private C3391l() {
        this.phone = null;
        this.pushPermissions = null;
        this.action = null;
        this.policy = null;
        this.from = null;
        this.blockTimeoutSec = 0;
        this.checkParams = null;
        this.smsParams = null;
        this.appCheckParams = null;
        this.pushToken = null;
        this.mobileIdRoutes = null;
        this.sessionId = null;
    }
}
