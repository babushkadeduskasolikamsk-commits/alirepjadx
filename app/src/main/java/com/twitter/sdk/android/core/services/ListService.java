package com.twitter.sdk.android.core.services;

import com.alibaba.p065ut.abtest.internal.database.ABDataObject;
import com.twitter.sdk.android.core.models.Tweet;
import java.util.List;
import retrofit2.InterfaceC20781b;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes5.dex */
public interface ListService {
    @GET("/1.1/lists/statuses.json?tweet_mode=extended&include_cards=true&cards_platform=TwitterKit-13")
    InterfaceC20781b<List<Tweet>> statuses(@Query("list_id") Long l11, @Query("slug") String str, @Query("owner_screen_name") String str2, @Query(ABDataObject.COLUMN_OWNER_ID) Long l12, @Query("since_id") Long l13, @Query("max_id") Long l14, @Query("count") Integer num, @Query("include_entities") Boolean bool, @Query("include_rts") Boolean bool2);
}
