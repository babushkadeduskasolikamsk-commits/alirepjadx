package com.twitter.sdk.android.core.services;

import retrofit2.InterfaceC20781b;
import retrofit2.http.GET;

/* loaded from: classes5.dex */
public interface ConfigurationService {
    @GET("/1.1/help/configuration.json")
    InterfaceC20781b<Object> configuration();
}
