package com.taobao.orange.model;

import com.taobao.orange.util.OLog;
import com.taobao.orange.util.OrangeUtils;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes5.dex */
public class NameSpaceDO implements Serializable {
    public static final int HIGH_INIT = 0;
    public static final int HIGH_LAZY = 1;
    public static final String LEVEL_DEFAULT = "DEFAULT";
    public static final String LEVEL_HIGH = "HIGH";
    private static final String TAG = "NameSpaceDO";
    public static final String TYPE_CUSTOM = "CUSTOM";
    public static final String TYPE_STANDARD = "STANDARD";
    private static final long serialVersionUID = -4740785816043854483L;
    public List<CandidateDO> candidates;
    public transient CandidateDO curCandidateDO;
    public transient boolean hasChanged;
    public Integer highLazy = 0;
    public String loadLevel;
    public String md5;
    public String name;
    public String resourceId;
    public String type;
    public String version;

    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r16v3 */
    public boolean checkValid(ConfigDO configDO) {
        char c11;
        ?? r16;
        long j11 = 0;
        long j12 = configDO == null ? 0L : OrangeUtils.parseLong(configDO.getCurVersion());
        boolean z11 = (configDO == null || configDO.candidate == null) ? false : true;
        if (configDO != null && !z11) {
            j11 = OrangeUtils.parseLong(configDO.version);
        }
        long j13 = OrangeUtils.parseLong(this.version);
        List<CandidateDO> list = this.candidates;
        if (list != null && !list.isEmpty()) {
            if (OLog.isPrintLog(0)) {
                c11 = 2;
                OLog.m46634v(TAG, "checkCandidates start", "config", this.name, "candidates.size", Integer.valueOf(this.candidates.size()));
            } else {
                c11 = 2;
            }
            for (int i11 = 0; i11 < this.candidates.size(); i11++) {
                CandidateDO candidateDO = this.candidates.get(i11);
                if (OLog.isPrintLog(0)) {
                    Integer numValueOf = Integer.valueOf(i11);
                    r16 = 1;
                    Object[] objArr = new Object[3];
                    objArr[0] = "index";
                    objArr[1] = numValueOf;
                    objArr[c11] = candidateDO;
                    OLog.m46634v(TAG, "checkCandidate start", objArr);
                } else {
                    r16 = 1;
                }
                if (candidateDO.checkValid() && candidateDO.checkMatch(this.name)) {
                    if (z11 && OrangeUtils.parseLong(candidateDO.version) == j12) {
                        if (OLog.isPrintLog(r16)) {
                            OLog.m46630d(TAG, "checkCandidate match but no version update", new Object[0]);
                        }
                        return false;
                    }
                    if (OLog.isPrintLog(r16)) {
                        Long lValueOf = Long.valueOf(j12);
                        String str = candidateDO.version;
                        Object[] objArr2 = new Object[4];
                        objArr2[0] = "localV";
                        objArr2[r16] = lValueOf;
                        objArr2[c11] = "remoteV";
                        objArr2[3] = str;
                        OLog.m46630d(TAG, "checkCandidate match", objArr2);
                    }
                    this.curCandidateDO = candidateDO;
                    return r16;
                }
            }
            if (OLog.isPrintLog(1)) {
                OLog.m46630d(TAG, "checkCandidates finish", "not any match");
            }
        }
        boolean z12 = j13 > j11;
        if (!z12 && OLog.isPrintLog(1)) {
            OLog.m46630d(TAG, "checkValid", "no version update");
        }
        return z12;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            NameSpaceDO nameSpaceDO = (NameSpaceDO) obj;
            String str = this.loadLevel;
            if (str == null ? nameSpaceDO.loadLevel != null : !str.equals(nameSpaceDO.loadLevel)) {
                return false;
            }
            String str2 = this.md5;
            if (str2 == null ? nameSpaceDO.md5 != null : !str2.equals(nameSpaceDO.md5)) {
                return false;
            }
            String str3 = this.name;
            if (str3 == null ? nameSpaceDO.name != null : !str3.equals(nameSpaceDO.name)) {
                return false;
            }
            String str4 = this.resourceId;
            if (str4 == null ? nameSpaceDO.resourceId != null : !str4.equals(nameSpaceDO.resourceId)) {
                return false;
            }
            String str5 = this.version;
            if (str5 == null ? nameSpaceDO.version != null : !str5.equals(nameSpaceDO.version)) {
                return false;
            }
            List<CandidateDO> list = this.candidates;
            List<CandidateDO> list2 = nameSpaceDO.candidates;
            if (list != null) {
                return list.equals(list2);
            }
            if (list2 == null) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return String.format("NameSpaceDO{level:'%s', name:'%s', verison:'%s'}", this.loadLevel, this.name, this.version);
    }
}
