package com.alibaba.p065ut.abtest.internal.bucketing.model;

import android.text.TextUtils;
import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;
import p740xc.C22961a;

/* loaded from: classes4.dex */
public class ExperimentTrack implements Serializable {
    private static final long serialVersionUID = -4060896856005218741L;

    @JSONField(name = "global")
    private boolean appScope;

    @JSONField(name = "eventIds")
    private int[] eventIds;

    @JSONField(serialize = false)
    private long groupId;

    @JSONField(name = "pageNames")
    private String[] pageNames;

    @JSONField(serialize = false)
    private C22961a trackId;

    public static class PatternMatcher {
        private boolean ignoreBegin;
        private boolean ignoreEnd;
        private String pattern;

        public PatternMatcher(String str) {
            this.pattern = str;
            if (TextUtils.isEmpty(str)) {
                this.ignoreBegin = false;
                this.ignoreEnd = false;
                return;
            }
            if (this.pattern.startsWith("%")) {
                this.pattern = this.pattern.substring(1);
                this.ignoreBegin = true;
            }
            if (this.pattern.endsWith("%")) {
                String str2 = this.pattern;
                this.pattern = str2.substring(0, str2.length() - 1);
                this.ignoreEnd = true;
            }
        }

        public boolean match(String str) {
            String str2 = this.pattern;
            if (str2 == null || str == null) {
                return false;
            }
            boolean z11 = this.ignoreBegin;
            return (z11 && this.ignoreEnd) ? str.contains(str2) : z11 ? str.endsWith(str2) : this.ignoreEnd ? str.startsWith(str2) : str.equals(str2);
        }
    }

    public int[] getEventIds() {
        return this.eventIds;
    }

    public long getGroupId() {
        return this.groupId;
    }

    public String[] getPageNames() {
        return this.pageNames;
    }

    public C22961a getTrackId() {
        return this.trackId;
    }

    public boolean isAppScope() {
        return this.appScope;
    }

    public void setAppScope(boolean z11) {
        this.appScope = z11;
    }

    public void setEventIds(int[] iArr) {
        this.eventIds = iArr;
    }

    public void setGroupId(long j11) {
        this.groupId = j11;
    }

    public void setPageNames(String[] strArr) {
        this.pageNames = strArr;
    }

    public void setTrackId(C22961a c22961a) {
        this.trackId = c22961a;
    }
}
