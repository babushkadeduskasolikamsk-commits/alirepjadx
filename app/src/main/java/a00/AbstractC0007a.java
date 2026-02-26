package a00;

import android.accounts.Account;
import android.content.Intent;
import android.os.Bundle;
import d00.AbstractC13910m;
import java.util.ArrayList;

/* renamed from: a00.a */
/* loaded from: classes5.dex */
public abstract class AbstractC0007a {
    /* renamed from: a */
    public static Intent m4a(Account account, ArrayList arrayList, String[] strArr, boolean z11, String str, String str2, String[] strArr2, Bundle bundle) {
        Intent intent = new Intent();
        AbstractC13910m.m49325b(true, "We only support hostedDomain filter for account chip styled account picker");
        intent.setAction("com.google.android.gms.common.account.CHOOSE_ACCOUNT");
        intent.setPackage("com.google.android.gms");
        intent.putExtra("allowableAccounts", arrayList);
        intent.putExtra("allowableAccountTypes", strArr);
        intent.putExtra("addAccountOptions", bundle);
        intent.putExtra("selectedAccount", account);
        intent.putExtra("alwaysPromptForAccount", z11);
        intent.putExtra("descriptionTextOverride", str);
        intent.putExtra("authTokenType", str2);
        intent.putExtra("addAccountRequiredFeatures", strArr2);
        intent.putExtra("setGmsCoreAccount", false);
        intent.putExtra("overrideTheme", 0);
        intent.putExtra("overrideCustomTheme", 0);
        intent.putExtra("hostedDomainFilter", (String) null);
        return intent;
    }
}
