package com.twitter.sdk.android.core;

import retrofit2.C20800u;
import retrofit2.InterfaceC20781b;
import retrofit2.InterfaceC20783d;

/* renamed from: com.twitter.sdk.android.core.a */
/* loaded from: classes5.dex */
public abstract class AbstractC13014a implements InterfaceC20783d {
    @Override // retrofit2.InterfaceC20783d
    /* renamed from: a */
    public final void mo46662a(InterfaceC20781b interfaceC20781b, Throwable th2) {
        mo18894c(new TwitterException("Request Failure", th2));
    }

    @Override // retrofit2.InterfaceC20783d
    /* renamed from: b */
    public final void mo46663b(InterfaceC20781b interfaceC20781b, C20800u c20800u) {
        if (c20800u.m66604f()) {
            mo18895d(new C13049n(c20800u.m66600a(), c20800u));
        } else {
            mo18894c(new TwitterApiException(c20800u));
        }
    }

    /* renamed from: c */
    public abstract void mo18894c(TwitterException twitterException);

    /* renamed from: d */
    public abstract void mo18895d(C13049n c13049n);
}
