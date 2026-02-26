package hm;

import cf.C3675a;
import com.aliexpress.aer.core.localization.tools.C4886a;
import com.aliexpress.module.share.service.ShareConstants;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import p645ue.AbstractC22210a;

/* renamed from: hm.b */
/* loaded from: classes4.dex */
public final class C15181b implements InterfaceC15180a {

    /* renamed from: a */
    public final String f44874a;

    public C15181b() {
        String language;
        try {
            language = C4886a.m20336i(C4886a.m20334a()).getLanguage();
        } catch (Exception unused) {
            language = "en";
        }
        this.f44874a = language;
    }

    @Override // hm.InterfaceC15180a
    /* renamed from: a */
    public void mo52969a(String title, boolean z11) {
        Intrinsics.checkNotNullParameter(title, "title");
        C3675a c3675aM15901a = C3675a.f12542e.m15901a("Button-" + (z11 ? "On" : "Off"), "screen", z11 ? "1" : "2", MapsKt.mapOf(TuplesKt.m57998to("ae_object_type", "button"), TuplesKt.m57998to("ae_button_type", "click"), TuplesKt.m57998to("ae_click_behavior", m52970b(TuplesKt.m57998to("language", this.f44874a), TuplesKt.m57998to(ShareConstants.SHARE_TITLE, title)))));
        if (c3675aM15901a != null) {
            AbstractC22210a.m70841a(c3675aM15901a);
        }
    }

    /* renamed from: b */
    public final String m52970b(Pair... pairArr) {
        if (pairArr.length == 0) {
            String string = new JSONObject().toString();
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = new JSONObject(MapsKt.toMap(pairArr)).toString();
        Intrinsics.checkNotNull(string2);
        return string2;
    }
}
