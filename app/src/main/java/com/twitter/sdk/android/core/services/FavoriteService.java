package com.twitter.sdk.android.core.services;

import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.twitter.sdk.android.core.models.Tweet;
import java.util.List;
import retrofit2.InterfaceC20781b;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes5.dex */
public interface FavoriteService {
    @FormUrlEncoded
    @POST("/1.1/favorites/create.json?tweet_mode=extended&include_cards=true&cards_platform=TwitterKit-13")
    InterfaceC20781b<Tweet> create(@Field("id") Long l11, @Field("include_entities") Boolean bool);

    @FormUrlEncoded
    @POST("/1.1/favorites/destroy.json?tweet_mode=extended&include_cards=true&cards_platform=TwitterKit-13")
    InterfaceC20781b<Tweet> destroy(@Field("id") Long l11, @Field("include_entities") Boolean bool);

    @GET("/1.1/favorites/list.json?tweet_mode=extended&include_cards=true&cards_platform=TwitterKit-13")
    InterfaceC20781b<List<Tweet>> list(@Query(InsAccessToken.USER_ID) Long l11, @Query("screen_name") String str, @Query("count") Integer num, @Query("since_id") String str2, @Query("max_id") String str3, @Query("include_entities") Boolean bool);
}
