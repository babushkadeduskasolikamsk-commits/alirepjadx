package com.twitter.sdk.android.core.services;

import com.twitter.sdk.android.core.services.params.Geocode;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import retrofit2.InterfaceC20781b;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes5.dex */
public interface SearchService {
    @GET("/1.1/search/tweets.json?tweet_mode=extended&include_cards=true&cards_platform=TwitterKit-13")
    InterfaceC20781b<Object> tweets(@Query("q") String str, @Query(encoded = true, value = "geocode") Geocode geocode, @Query("lang") String str2, @Query(CommonUrlParts.LOCALE) String str3, @Query("result_type") String str4, @Query("count") Integer num, @Query("until") String str5, @Query("since_id") Long l11, @Query("max_id") Long l12, @Query("include_entities") Boolean bool);
}
