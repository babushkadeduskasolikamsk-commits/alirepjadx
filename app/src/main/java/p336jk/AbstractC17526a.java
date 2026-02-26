package p336jk;

import com.aliexpress.aer.login.tools.AbstractC5773e;
import com.aliexpress.aer.login.tools.AbstractC5775f;
import com.aliexpress.aer.login.tools.data.models.LoginConfig;
import com.aliexpress.aer.login.tools.data.models.LoginConfigResponse;
import com.aliexpress.aer.login.tools.mask.PhoneMask;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: jk.a */
/* loaded from: classes4.dex */
public abstract class AbstractC17526a {
    /* renamed from: a */
    public static final LoginConfig m57260a(LoginConfigResponse.Result result) {
        List listEmptyList;
        String strM23276c;
        Intrinsics.checkNotNullParameter(result, "<this>");
        List listM23271b = AbstractC5773e.m23271b(AbstractC5773e.m23270a(result.getSnsConfig()));
        List listM23271b2 = AbstractC5773e.m23271b(AbstractC5773e.m23270a(result.getGlobalSnsConfig()));
        String accessRecoverySupportUrl = result.getAccessRecoverySupportUrl();
        String str = accessRecoverySupportUrl == null ? "" : accessRecoverySupportUrl;
        List countries = result.getCountries();
        if (countries != null) {
            List<LoginConfigResponse.Result.CountryInfo> list = countries;
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (LoginConfigResponse.Result.CountryInfo countryInfo : list) {
                String phoneCode = countryInfo.getPhoneCode();
                if (phoneCode == null || (strM23276c = AbstractC5775f.m23276c(phoneCode)) == null) {
                    strM23276c = "";
                }
                String phoneMask = countryInfo.getPhoneMask();
                if (phoneMask == null) {
                    phoneMask = "";
                }
                listEmptyList.add(new PhoneMask(strM23276c, phoneMask));
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        List supportedEmailDomains = result.getSupportedEmailDomains();
        if (supportedEmailDomains == null) {
            supportedEmailDomains = LoginConfig.INSTANCE.m23210a();
        }
        return new LoginConfig(listEmptyList, listM23271b, listM23271b2, str, supportedEmailDomains);
    }
}
