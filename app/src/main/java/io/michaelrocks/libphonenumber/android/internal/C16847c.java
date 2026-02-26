package io.michaelrocks.libphonenumber.android.internal;

import io.michaelrocks.libphonenumber.android.Phonemetadata$PhoneNumberDesc;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: io.michaelrocks.libphonenumber.android.internal.c */
/* loaded from: classes6.dex */
public final class C16847c implements InterfaceC16846b {

    /* renamed from: a */
    public final RegexCache f49246a = new RegexCache(100);

    /* renamed from: b */
    public static InterfaceC16846b m55780b() {
        return new C16847c();
    }

    /* renamed from: c */
    public static boolean m55781c(CharSequence charSequence, Pattern pattern, boolean z11) {
        Matcher matcher = pattern.matcher(charSequence);
        if (!matcher.lookingAt()) {
            return false;
        }
        if (matcher.matches()) {
            return true;
        }
        return z11;
    }

    @Override // io.michaelrocks.libphonenumber.android.internal.InterfaceC16846b
    /* renamed from: a */
    public boolean mo55779a(CharSequence charSequence, Phonemetadata$PhoneNumberDesc phonemetadata$PhoneNumberDesc, boolean z11) {
        String nationalNumberPattern = phonemetadata$PhoneNumberDesc.getNationalNumberPattern();
        if (nationalNumberPattern.length() == 0) {
            return false;
        }
        return m55781c(charSequence, this.f49246a.m55773a(nationalNumberPattern), z11);
    }
}
