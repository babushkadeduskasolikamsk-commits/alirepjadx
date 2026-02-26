package com.taobao.orange.candidate;

import android.os.RemoteException;
import android.text.TextUtils;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import com.taobao.orange.aidl.OrangeCandidateCompareStub;
import com.taobao.orange.aidl.ParcelableCandidateCompare;
import com.taobao.orange.util.OLog;
import com.taobao.orange.util.OrangeUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes5.dex */
public class UnitAnalyze {
    private static final Pattern BASE_FORMAT;
    private static final String CANDIDATE_HASH_BUCKET = "did_hash";
    private static final Map<String, OPERATOR> OPERATOR_SYMBOL_MAP = new HashMap();
    private static final String TAG = "UnitAnalyze";
    public String key;
    private OPERATOR opr;
    private String val;

    /* renamed from: com.taobao.orange.candidate.UnitAnalyze$1 */
    public static /* synthetic */ class C129181 {
        static final /* synthetic */ int[] $SwitchMap$com$taobao$orange$candidate$UnitAnalyze$OPERATOR;

        static {
            int[] iArr = new int[OPERATOR.values().length];
            $SwitchMap$com$taobao$orange$candidate$UnitAnalyze$OPERATOR = iArr;
            try {
                iArr[OPERATOR.EQUALS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$taobao$orange$candidate$UnitAnalyze$OPERATOR[OPERATOR.NOT_EQUALS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$taobao$orange$candidate$UnitAnalyze$OPERATOR[OPERATOR.GREATER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$taobao$orange$candidate$UnitAnalyze$OPERATOR[OPERATOR.GREATER_EQUALS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$taobao$orange$candidate$UnitAnalyze$OPERATOR[OPERATOR.LESS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$taobao$orange$candidate$UnitAnalyze$OPERATOR[OPERATOR.LESS_EQUALS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$taobao$orange$candidate$UnitAnalyze$OPERATOR[OPERATOR.FUZZY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$taobao$orange$candidate$UnitAnalyze$OPERATOR[OPERATOR.NOT_FUZZY.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public enum OPERATOR {
        EQUALS("="),
        GREATER_EQUALS(">="),
        LESS_EQUALS("<="),
        GREATER(">"),
        LESS("<"),
        NOT_EQUALS("!="),
        FUZZY("~="),
        NOT_FUZZY("!~");

        private String symbol;

        OPERATOR(String str) {
            this.symbol = str;
        }

        public String getSymbol() {
            return this.symbol;
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        for (OPERATOR operator : OPERATOR.values()) {
            OPERATOR_SYMBOL_MAP.put(operator.getSymbol(), operator);
            arrayList.add(operator.getSymbol());
        }
        BASE_FORMAT = Pattern.compile(String.format("^\\s*(\\w+)\\s*(%s)\\s*(.+)\\s*$", OrangeUtils.formatOperateSymbols(arrayList)));
    }

    private UnitAnalyze(String str) {
        Matcher matcher = BASE_FORMAT.matcher(str);
        if (!matcher.find()) {
            throw new IllegalArgumentException(String.format("fail parse candidate:%s", str));
        }
        this.key = matcher.group(1);
        this.opr = OPERATOR_SYMBOL_MAP.get(matcher.group(2));
        this.val = matcher.group(3);
        if (this.key.equals("did_hash") && this.opr != OPERATOR.EQUALS) {
            throw new IllegalArgumentException(String.format("invalid hash candidate:%s", str));
        }
    }

    public static UnitAnalyze complie(String str) {
        return new UnitAnalyze(str);
    }

    public boolean match(String str, ParcelableCandidateCompare parcelableCandidateCompare) throws RemoteException {
        boolean zEquals;
        if (TextUtils.isEmpty(str)) {
            if (OLog.isPrintLog(1)) {
                OLog.m46630d(TAG, "match no clientVal", ExperimentGroupDO.COLUMN_KEY, this.key);
            }
            return false;
        }
        if (parcelableCandidateCompare == null) {
            if (OLog.isPrintLog(1)) {
                OLog.m46630d(TAG, "match no compare", ExperimentGroupDO.COLUMN_KEY, this.key);
            }
            return false;
        }
        if (OLog.isPrintLog(0)) {
            OLog.m46634v(TAG, "match start", ExperimentGroupDO.COLUMN_KEY, this.key, "clientVal", str, "opr", this.opr.getSymbol(), "serverVal", this.val, "compare", parcelableCandidateCompare instanceof OrangeCandidateCompareStub ? ((OrangeCandidateCompareStub) parcelableCandidateCompare).getName() : null);
        }
        switch (C129181.$SwitchMap$com$taobao$orange$candidate$UnitAnalyze$OPERATOR[this.opr.ordinal()]) {
            case 1:
                zEquals = parcelableCandidateCompare.equals(str, this.val);
                break;
            case 2:
                zEquals = parcelableCandidateCompare.equalsNot(str, this.val);
                break;
            case 3:
                zEquals = parcelableCandidateCompare.greater(str, this.val);
                break;
            case 4:
                zEquals = parcelableCandidateCompare.greaterEquals(str, this.val);
                break;
            case 5:
                zEquals = parcelableCandidateCompare.less(str, this.val);
                break;
            case 6:
                zEquals = parcelableCandidateCompare.lessEquals(str, this.val);
                break;
            case 7:
                zEquals = parcelableCandidateCompare.fuzzy(str, this.val);
                break;
            case 8:
                zEquals = parcelableCandidateCompare.fuzzyNot(str, this.val);
                break;
            default:
                zEquals = false;
                break;
        }
        if (!zEquals && OLog.isPrintLog(1)) {
            OLog.m46630d(TAG, "match fail", ExperimentGroupDO.COLUMN_KEY, this.key);
        }
        return zEquals;
    }

    public String toString() {
        return String.format("%s%s%s", this.key, this.opr.getSymbol(), this.val);
    }
}
