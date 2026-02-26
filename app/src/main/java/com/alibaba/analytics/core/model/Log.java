package com.alibaba.analytics.core.model;

import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.alibaba.analytics.core.p060db.annotation.Column;
import com.alibaba.analytics.core.p060db.annotation.Ingore;
import com.alibaba.analytics.core.p060db.annotation.TableName;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Map;
import p037b9.AbstractC3331b;
import p182e9.AbstractC14188c;
import p182e9.C14190e;
import p182e9.C14192g;
import p326j9.AbstractC17451b;
import p326j9.AbstractC17468r;

@TableName("log")
/* loaded from: classes4.dex */
public class Log extends AbstractC3331b {

    @Ingore
    public static final String DEFAULT_PRIORITY = "3";

    @Ingore
    private static final int EVENTID_INTERVAL = 800000;

    @Ingore
    public static final String FIELD_NAME_PRIORITY = "priority";

    @Ingore
    public static final String FIELD_NAME_TIME = "time";

    @Ingore
    private static final String TAG = "UTLog";

    @Column("_index")
    public String _index;

    @Ingore
    private String arg1;

    @Ingore
    private String arg2;

    @Ingore
    private String arg3;

    @Ingore
    private Map<String, String> args;

    @Column("content")
    private String content;

    @Column("eventId")
    public String eventId;

    @Ingore
    private String page;

    @Column(FIELD_NAME_PRIORITY)
    public String priority;

    @Column("streamId")
    public String streamId;

    @Column("time")
    public String time;

    @Ingore
    private int topicId;

    public Log() {
        this.priority = "3";
        this.time = null;
        this._index = "";
        this.topicId = 0;
    }

    @Deprecated
    private String addEventIdInterval(String str) {
        return "";
    }

    private String buildStreamId(List<String> list) {
        if (list == null) {
            return "";
        }
        if (list.size() == 1) {
            return list.get(0);
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (i11 >= 0) {
                sb2.append(",");
            }
            sb2.append(list.get(i11));
        }
        return sb2.toString();
    }

    private String createIndex() {
        String str = C14192g.m50190a().m50191b() + "";
        String strSubstring = TextUtils.isEmpty(str) ? "" : str.length() >= 2 ? str.substring(str.length() - 2, str.length()) : str;
        return "2202".equalsIgnoreCase(this.eventId) ? String.format("%s%06d,2202_%06d", strSubstring, Long.valueOf(C14192g.m50190a().m50192c()), Long.valueOf(C14192g.m50190a().m50193d())) : String.format("%s%06d", strSubstring, Long.valueOf(C14192g.m50190a().m50192c()));
    }

    public void buildLogContent() {
        if (TextUtils.isEmpty(this.time)) {
            this.time = String.valueOf(System.currentTimeMillis());
        }
        setContent(AbstractC14188c.m50170a(this.page, this.eventId, this.arg1, this.arg2, this.arg3, this.args, this._index, this.time));
    }

    @Deprecated
    public String getCipherContent() {
        return this.content;
    }

    public String getContent() {
        try {
            byte[] bArrM56998a = AbstractC17451b.m56998a(this.content.getBytes(Constants.ENCODING), 2);
            if (bArrM56998a != null) {
                return new String(AbstractC17468r.m57084c(bArrM56998a));
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    @Deprecated
    public String getPlus80WLogContent() {
        return "";
    }

    public int getTopicId() {
        return this.topicId;
    }

    @Deprecated
    public void setCipherContent(String str) {
        this.content = str;
    }

    public void setContent(String str) {
        if (str != null) {
            try {
                this.content = new String(AbstractC17451b.m57000c(AbstractC17468r.m57084c(str.getBytes()), 2), Constants.ENCODING);
            } catch (UnsupportedEncodingException e11) {
                e11.printStackTrace();
            }
        }
    }

    public void setTopicId(int i11) {
        this.topicId = i11;
    }

    public String toString() {
        return "Log [eventId=" + this.eventId + ", index=" + this._index + "]";
    }

    public Log(String str, List<String> list, String str2, Map<String, String> map) {
        this.time = null;
        this._index = "";
        this.topicId = 0;
        this.priority = str;
        this.streamId = buildStreamId(list);
        this.eventId = str2;
        this.time = String.valueOf(System.currentTimeMillis());
        this._index = createIndex();
        map.put(LogField.RESERVE3.toString(), this._index);
        setContent(AbstractC14188c.m50171b(map));
    }

    public Log(String str, String str2, String str3, String str4, String str5, Map<String, String> map) {
        this.priority = "3";
        this.time = null;
        this._index = "";
        this.topicId = 0;
        this.eventId = str2;
        this.page = str;
        this.arg1 = str3;
        this.arg2 = str4;
        this.arg3 = str5;
        this.args = map;
        this.time = String.valueOf(System.currentTimeMillis());
        this._index = createIndex();
        this.priority = C14190e.m50184c().m50186d(str2);
        buildLogContent();
    }
}
