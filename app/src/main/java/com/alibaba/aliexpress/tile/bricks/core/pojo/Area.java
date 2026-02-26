package com.alibaba.aliexpress.tile.bricks.core.pojo;

import android.os.Parcelable;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONType;
import java.io.Serializable;

@JSONType(seeAlso = {Section.class, FloorV1.class, FloorV2.class}, typeKey = "type")
/* loaded from: classes4.dex */
public interface Area extends Parcelable, Serializable {
    public static final String FLOORV1_TYPE = "floorV1";
    public static final String FLOORV2_TYPE = "floorV2";
    public static final String SECTION_TYPE = "section";

    String getBizId();

    JSONObject getStyle();

    String getTemplateId();

    String getTraceId();

    Track getTrack();

    String getType();
}
