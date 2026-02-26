package ru.mail.auth.sdk;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import ef0.AbstractC14231a;
import ef0.AbstractC14235e;
import java.io.Serializable;

/* loaded from: classes6.dex */
public class OAuthParams implements Serializable {
    private static final String MAIL_APP_BUNDLE_OAUTH_EXTRA = "ru.mail.auth.mailru-auth-android.extra_params";
    private static final long serialVersionUID = -2733518595880403901L;
    private final String mAuthUrl;
    private final String mClientId;
    private final boolean mIsUseCodeChallenge;
    private final String mRedirectUrl;
    private final String mScope;

    public OAuthParams(Context context) {
        this(context.getString(AbstractC14235e.f42053e), context.getString(AbstractC14235e.f42051c), context.getString(AbstractC14235e.f42052d), context.getString(AbstractC14235e.f42049a), context.getResources().getBoolean(AbstractC14231a.f42044a));
    }

    @Nullable
    public static OAuthParams getFromBundle(@Nullable Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        Serializable serializable = bundle.getSerializable(MAIL_APP_BUNDLE_OAUTH_EXTRA);
        if (serializable instanceof OAuthParams) {
            return (OAuthParams) serializable;
        }
        return null;
    }

    public static OAuthParams newInstance(String str, String str2, String str3, String str4, boolean z11) {
        return new OAuthParams(str, str2, str3, str4, z11);
    }

    public String getAuthUrl() {
        return this.mAuthUrl;
    }

    public String getClientId() {
        return this.mClientId;
    }

    public String getRedirectUrl() {
        return this.mRedirectUrl;
    }

    public String getScope() {
        return this.mScope;
    }

    public boolean isUseCodeChallenge() {
        return this.mIsUseCodeChallenge;
    }

    public void writeToBundle(Bundle bundle) {
        bundle.putSerializable(MAIL_APP_BUNDLE_OAUTH_EXTRA, this);
    }

    private OAuthParams(String str, String str2, String str3, String str4, boolean z11) {
        this.mRedirectUrl = str2;
        this.mScope = str3;
        this.mClientId = str4;
        this.mAuthUrl = str;
        this.mIsUseCodeChallenge = z11;
    }
}
