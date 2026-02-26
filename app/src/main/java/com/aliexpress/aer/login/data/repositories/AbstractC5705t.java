package com.aliexpress.aer.login.data.repositories;

import com.aliexpress.aer.login.data.models.CreateAccountLayoutResponse;
import com.aliexpress.aer.login.data.models.EmailLoginLayoutResponse;
import com.aliexpress.aer.login.data.models.ForgotPasswordLayoutResponse;
import com.aliexpress.aer.login.data.models.LoginLayoutResponse;
import com.aliexpress.aer.login.data.models.OfferRegistrationLayoutResponse;
import com.aliexpress.aer.login.data.models.ReloginLayoutResponse;

/* renamed from: com.aliexpress.aer.login.data.repositories.t */
/* loaded from: classes4.dex */
public abstract class AbstractC5705t {
    /* renamed from: a */
    public static final C5674c0 m23000a(CreateAccountLayoutResponse.Result result) {
        String title;
        String placeholder;
        String ctaButton;
        String snsTitle;
        String secondaryButton;
        String helpButton;
        String termsAgreement;
        String termsAgreementDetail;
        String invalidCredentialsError;
        String emptyInputError;
        if (result == null || (title = result.getTitle()) == null) {
            title = "";
        }
        if (result == null || (placeholder = result.getPlaceholder()) == null) {
            placeholder = "";
        }
        if (result == null || (ctaButton = result.getCtaButton()) == null) {
            ctaButton = "";
        }
        if (result == null || (snsTitle = result.getSnsTitle()) == null) {
            snsTitle = "";
        }
        if (result == null || (secondaryButton = result.getSecondaryButton()) == null) {
            secondaryButton = "";
        }
        if (result == null || (helpButton = result.getHelpButton()) == null) {
            helpButton = "";
        }
        if (result == null || (termsAgreement = result.getTermsAgreement()) == null) {
            termsAgreement = "";
        }
        if (result == null || (termsAgreementDetail = result.getTermsAgreementDetail()) == null) {
            termsAgreementDetail = "";
        }
        return new C5674c0(title, "", placeholder, ctaButton, snsTitle, secondaryButton, helpButton, termsAgreement, termsAgreementDetail, null, null, null, null, (result == null || (emptyInputError = result.getEmptyInputError()) == null) ? "" : emptyInputError, (result == null || (invalidCredentialsError = result.getInvalidCredentialsError()) == null) ? "" : invalidCredentialsError, null, 40448, null);
    }

    /* renamed from: b */
    public static final C5674c0 m23001b(EmailLoginLayoutResponse.Result result) {
        String title;
        String subtitle;
        String placeholder;
        String ctaButton;
        String secondaryButton;
        String invalidCredentialsError;
        String emptyInputError;
        if (result == null || (title = result.getTitle()) == null) {
            title = "";
        }
        if (result == null || (subtitle = result.getSubtitle()) == null) {
            subtitle = "";
        }
        if (result == null || (placeholder = result.getPlaceholder()) == null) {
            placeholder = "";
        }
        if (result == null || (ctaButton = result.getCtaButton()) == null) {
            ctaButton = "";
        }
        if (result == null || (secondaryButton = result.getSecondaryButton()) == null) {
            secondaryButton = "";
        }
        return new C5674c0(title, subtitle, placeholder, ctaButton, null, secondaryButton, null, null, null, null, null, null, null, (result == null || (emptyInputError = result.getEmptyInputError()) == null) ? "" : emptyInputError, (result == null || (invalidCredentialsError = result.getInvalidCredentialsError()) == null) ? "" : invalidCredentialsError, null, 40912, null);
    }

    /* renamed from: c */
    public static final C5674c0 m23002c(ForgotPasswordLayoutResponse.Result result) {
        String title;
        String subtitle;
        String placeholder;
        String ctaButton;
        String secondaryButton;
        String invalidCredentialsError;
        String emptyInputError;
        if (result == null || (title = result.getTitle()) == null) {
            title = "";
        }
        if (result == null || (subtitle = result.getSubtitle()) == null) {
            subtitle = "";
        }
        if (result == null || (placeholder = result.getPlaceholder()) == null) {
            placeholder = "";
        }
        if (result == null || (ctaButton = result.getCtaButton()) == null) {
            ctaButton = "";
        }
        if (result == null || (secondaryButton = result.getSecondaryButton()) == null) {
            secondaryButton = "";
        }
        return new C5674c0(title, subtitle, placeholder, ctaButton, null, secondaryButton, null, null, null, null, null, null, null, (result == null || (emptyInputError = result.getEmptyInputError()) == null) ? "" : emptyInputError, (result == null || (invalidCredentialsError = result.getInvalidCredentialsError()) == null) ? "" : invalidCredentialsError, null, 40912, null);
    }

    /* renamed from: d */
    public static final C5674c0 m23003d(LoginLayoutResponse.Result result) {
        String title;
        String placeholder;
        String ctaButton;
        String snsTitle;
        String secondaryButton;
        String helpButton;
        String termsAgreement;
        String termsAgreementDetail;
        String invalidCredentialsError;
        String emptyInputError;
        if (result == null || (title = result.getTitle()) == null) {
            title = "";
        }
        if (result == null || (placeholder = result.getPlaceholder()) == null) {
            placeholder = "";
        }
        if (result == null || (ctaButton = result.getCtaButton()) == null) {
            ctaButton = "";
        }
        if (result == null || (snsTitle = result.getSnsTitle()) == null) {
            snsTitle = "";
        }
        if (result == null || (secondaryButton = result.getSecondaryButton()) == null) {
            secondaryButton = "";
        }
        if (result == null || (helpButton = result.getHelpButton()) == null) {
            helpButton = "";
        }
        if (result == null || (termsAgreement = result.getTermsAgreement()) == null) {
            termsAgreement = "";
        }
        if (result == null || (termsAgreementDetail = result.getTermsAgreementDetail()) == null) {
            termsAgreementDetail = "";
        }
        return new C5674c0(title, "", placeholder, ctaButton, snsTitle, secondaryButton, helpButton, termsAgreement, termsAgreementDetail, null, null, null, null, (result == null || (emptyInputError = result.getEmptyInputError()) == null) ? "" : emptyInputError, (result == null || (invalidCredentialsError = result.getInvalidCredentialsError()) == null) ? "" : invalidCredentialsError, null, 40448, null);
    }

    /* renamed from: e */
    public static final C5674c0 m23004e(OfferRegistrationLayoutResponse.Result result) {
        String title;
        String subtitle;
        String ctaButton;
        String iconUrl;
        String secondaryButton;
        if (result == null || (title = result.getTitle()) == null) {
            title = "";
        }
        if (result == null || (subtitle = result.getSubtitle()) == null) {
            subtitle = "";
        }
        if (result == null || (ctaButton = result.getCtaButton()) == null) {
            ctaButton = "";
        }
        return new C5674c0(title, subtitle, null, ctaButton, null, (result == null || (secondaryButton = result.getSecondaryButton()) == null) ? "" : secondaryButton, null, null, null, null, null, null, null, null, null, (result == null || (iconUrl = result.getIconUrl()) == null) ? "" : iconUrl, 32724, null);
    }

    /* renamed from: f */
    public static final C5674c0 m23005f(ReloginLayoutResponse.Result result) {
        String title;
        String subtitle;
        String placeholder;
        String ctaButton;
        String invalidCredentialsError;
        String emptyInputError;
        String createAccount;
        String changeAccount;
        String snsHint;
        String forgotPassword;
        if (result == null || (title = result.getTitle()) == null) {
            title = "";
        }
        if (result == null || (subtitle = result.getSubtitle()) == null) {
            subtitle = "";
        }
        if (result == null || (placeholder = result.getPlaceholder()) == null) {
            placeholder = "";
        }
        if (result == null || (ctaButton = result.getCtaButton()) == null) {
            ctaButton = "";
        }
        return new C5674c0(title, subtitle, placeholder, ctaButton, null, null, null, null, null, (result == null || (forgotPassword = result.getForgotPassword()) == null) ? "" : forgotPassword, (result == null || (snsHint = result.getSnsHint()) == null) ? "" : snsHint, (result == null || (changeAccount = result.getChangeAccount()) == null) ? "" : changeAccount, (result == null || (createAccount = result.getCreateAccount()) == null) ? "" : createAccount, (result == null || (emptyInputError = result.getEmptyInputError()) == null) ? "" : emptyInputError, (result == null || (invalidCredentialsError = result.getInvalidCredentialsError()) == null) ? "" : invalidCredentialsError, null, 33264, null);
    }
}
