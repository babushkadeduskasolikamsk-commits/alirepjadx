package com.p129ut.mini;

import com.alibaba.analytics.AnalyticsMgr;
import com.alibaba.analytics.core.model.LogField;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import com.p129ut.mini.UTConstants;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.android.agoo.message.MessageService;
import p326j9.AbstractC17461k;
import p326j9.AbstractC17463m;
import p326j9.AbstractC17472v;

/* loaded from: classes5.dex */
public class UTHitBuilders {

    /* loaded from: classes.dex */
    public static class UTCustomHitBuilder extends UTHitBuilder {
        public UTCustomHitBuilder(String str) {
            if (!AbstractC17472v.m57098f(str)) {
                super.setProperty(UTHitBuilder.FIELD_ARG1, str);
            }
            super.setProperty(UTHitBuilder.FIELD_EVENT_ID, "19999");
            super.setProperty(UTHitBuilder.FIELD_ARG3, "0");
            super.setProperty("_priority", MessageService.MSG_ACCS_READY_REPORT);
        }

        @Override // com.ut.mini.UTHitBuilders.UTHitBuilder
        public Map<String, String> build() {
            Map<String, String> mapBuild = super.build();
            if (mapBuild == null) {
                return mapBuild;
            }
            LogField logField = LogField.PAGE;
            String str = mapBuild.get(logField.toString());
            LogField logField2 = LogField.ARG1;
            String str2 = mapBuild.get(logField2.toString());
            if (str2 == null) {
                return mapBuild;
            }
            mapBuild.remove(logField2.toString());
            mapBuild.remove(logField.toString());
            Map<String, String> mapM57069c = AbstractC17463m.m57069c(mapBuild);
            mapM57069c.put(logField2.toString(), str2);
            mapM57069c.put(logField.toString(), str);
            return mapM57069c;
        }

        public UTCustomHitBuilder setDurationOnEvent(long j11) {
            if (j11 < 0) {
                j11 = 0;
            }
            super.setProperty(UTHitBuilder.FIELD_ARG3, "" + j11);
            return this;
        }

        public UTCustomHitBuilder setEventPage(String str) {
            if (!AbstractC17472v.m57098f(str)) {
                super.setProperty(UTHitBuilder.FIELD_PAGE, str);
            }
            return this;
        }
    }

    /* loaded from: classes.dex */
    public static class UTHitBuilder {
        public static final String FIELD_ARG1 = "_field_arg1";
        public static final String FIELD_ARG2 = "_field_arg2";
        public static final String FIELD_ARG3 = "_field_arg3";
        public static final String FIELD_ARGS = "_field_args";
        public static final String FIELD_EVENT_ID = "_field_event_id";
        public static final String FIELD_PAGE = "_field_page";
        private Map<String, String> mHitMap;

        public UTHitBuilder() {
            HashMap map = new HashMap(64);
            this.mHitMap = map;
            if (map.containsKey(FIELD_PAGE)) {
                return;
            }
            this.mHitMap.put(FIELD_PAGE, "UT");
        }

        private static boolean _checkIlleagleProperty(Map<String, String> map) {
            if (map != null) {
                if (map.containsKey(null)) {
                    map.remove(null);
                }
                if (map.containsKey("")) {
                    map.remove("");
                }
                if (map.containsKey(LogField.PAGE.toString())) {
                    AbstractC17461k.m57052i("checkIlleagleProperty", "IlleaglePropertyKey(PAGE) is setted when you call the method setProperty or setProperties ,please use another key to replace it!");
                    return false;
                }
                if (map.containsKey(LogField.EVENTID.toString())) {
                    AbstractC17461k.m57052i("checkIlleagleProperty", "IlleaglePropertyKey(EVENTID) is setted when you call the method setProperty or setProperties ,please use another key to replace it!");
                    return false;
                }
                if (map.containsKey(LogField.ARG1.toString())) {
                    AbstractC17461k.m57052i("checkIlleagleProperty", "IlleaglePropertyKey(ARG1) is setted when you call the method setProperty or setProperties ,please use another key to replace it!");
                    return false;
                }
                if (map.containsKey(LogField.ARG2.toString())) {
                    AbstractC17461k.m57052i("checkIlleagleProperty", "IlleaglePropertyKey(ARG2) is setted when you call the method setProperty or setProperties ,please use another key to replace it!");
                    return false;
                }
                if (map.containsKey(LogField.ARG3.toString())) {
                    AbstractC17461k.m57052i("checkIlleagleProperty", "IlleaglePropertyKey(ARG3) is setted when you call the method setProperty or setProperties ,please use another key to replace it!");
                    return false;
                }
            }
            return true;
        }

        private static void _dropAllIllegalFields(Map<String, String> map) {
            if (map != null) {
                map.remove(LogField.PAGE.toString());
                map.remove(LogField.EVENTID.toString());
                map.remove(LogField.ARG1.toString());
                map.remove(LogField.ARG2.toString());
                map.remove(LogField.ARG3.toString());
                map.remove(LogField.ARGS.toString());
            }
        }

        private static void _translateFieldsName(Map<String, String> map) {
            if (map != null) {
                String strRemove = map.remove(FIELD_PAGE);
                if (strRemove != null) {
                    map.put(LogField.PAGE.toString(), strRemove);
                }
                String strRemove2 = map.remove(FIELD_ARG1);
                if (strRemove2 != null) {
                    map.put(LogField.ARG1.toString(), strRemove2);
                }
                String strRemove3 = map.remove(FIELD_ARG2);
                if (strRemove3 != null) {
                    map.put(LogField.ARG2.toString(), strRemove3);
                }
                String strRemove4 = map.remove(FIELD_ARG3);
                if (strRemove4 != null) {
                    map.put(LogField.ARG3.toString(), strRemove4);
                }
                String strRemove5 = map.remove(FIELD_ARGS);
                if (strRemove5 != null) {
                    map.put(LogField.ARGS.toString(), strRemove5);
                }
                String strRemove6 = map.remove(FIELD_EVENT_ID);
                if (strRemove6 != null) {
                    map.put(LogField.EVENTID.toString(), strRemove6);
                }
            }
        }

        public Map<String, String> build() {
            Map<String, String> map = this.mHitMap;
            map.put(UTConstants.PrivateLogFields.FLAG_BUILD_MAP_BY_UT, "yes");
            if (!_checkIlleagleProperty(map)) {
                return null;
            }
            _dropAllIllegalFields(map);
            _translateFieldsName(map);
            if (map.containsKey(LogField.EVENTID.toString())) {
                return map;
            }
            return null;
        }

        public String getProperty(String str) {
            if (str == null || !this.mHitMap.containsKey(str)) {
                return null;
            }
            return this.mHitMap.get(str);
        }

        public UTHitBuilder setProperties(Map<String, String> map) {
            Set<Map.Entry<String, String>> setEntrySet;
            if (map != null && (setEntrySet = map.entrySet()) != null) {
                for (Map.Entry<String, String> entry : setEntrySet) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (key == null || !(key instanceof String)) {
                        AbstractC17461k.m57063t("param aProperties key error", ExperimentGroupDO.COLUMN_KEY, key, "value", value);
                    } else if (value == null || !(value instanceof String)) {
                        AbstractC17461k.m57063t("param aProperties value error", ExperimentGroupDO.COLUMN_KEY + ((Object) key), "value", value);
                    } else {
                        setProperty(key, value);
                    }
                }
            }
            return this;
        }

        public UTHitBuilder setProperty(String str, String str2) {
            if (AbstractC17472v.m57098f(str) || str2 == null) {
                AbstractC17461k.m57052i("setProperty", "key is null or key is empty or value is null,please check it!");
                return this;
            }
            if (this.mHitMap.containsKey(str)) {
                this.mHitMap.remove(str);
            }
            this.mHitMap.put(str, str2);
            return this;
        }
    }

    /* loaded from: classes.dex */
    public static class UTPageHitBuilder extends UTHitBuilder {
        public UTPageHitBuilder(String str) {
            if (!AbstractC17472v.m57098f(str)) {
                super.setProperty(UTHitBuilder.FIELD_PAGE, str);
            }
            super.setProperty(UTHitBuilder.FIELD_EVENT_ID, "2001");
            super.setProperty(UTHitBuilder.FIELD_ARG3, "0");
        }

        public UTPageHitBuilder setDurationOnPage(long j11) {
            if (j11 < 0) {
                j11 = 0;
            }
            super.setProperty(UTHitBuilder.FIELD_ARG3, "" + j11);
            return this;
        }

        public UTPageHitBuilder setReferPage(String str) {
            if (!AbstractC17472v.m57098f(str)) {
                super.setProperty(UTHitBuilder.FIELD_ARG1, str);
            }
            return this;
        }
    }

    public static class UTControlHitBuilder extends UTHitBuilder {
        public UTControlHitBuilder(String str) {
            if (AbstractC17472v.m57098f(str)) {
                if (AnalyticsMgr.f14334q) {
                    throw new IllegalArgumentException("Control name can not be empty.");
                }
                AbstractC17461k.m57052i("Control name can not be empty.", new Object[0]);
                return;
            }
            String currentPageName = UTPageHitHelper.getInstance().getCurrentPageName();
            if (AbstractC17472v.m57098f(currentPageName)) {
                if (AnalyticsMgr.f14334q) {
                    throw new IllegalArgumentException("Please call in at PageAppear and PageDisAppear.");
                }
                AbstractC17461k.m57052i("Please call in at PageAppear and PageDisAppear.", new Object[0]);
                return;
            }
            super.setProperty(UTHitBuilder.FIELD_PAGE, currentPageName);
            super.setProperty(UTHitBuilder.FIELD_EVENT_ID, "2101");
            super.setProperty(UTHitBuilder.FIELD_ARG1, currentPageName + "_" + str);
        }

        public UTControlHitBuilder(String str, String str2) {
            if (AbstractC17472v.m57098f(str2)) {
                if (!AnalyticsMgr.f14334q) {
                    AbstractC17461k.m57052i("Control name can not be empty.", new Object[0]);
                    return;
                }
                throw new IllegalArgumentException("Control name can not be empty.");
            }
            if (AbstractC17472v.m57098f(str)) {
                if (!AnalyticsMgr.f14334q) {
                    AbstractC17461k.m57052i("Page name can not be empty.", new Object[0]);
                    return;
                }
                throw new IllegalArgumentException("Page name can not be empty.");
            }
            super.setProperty(UTHitBuilder.FIELD_PAGE, str);
            super.setProperty(UTHitBuilder.FIELD_EVENT_ID, "2101");
            super.setProperty(UTHitBuilder.FIELD_ARG1, str + "_" + str2);
        }
    }
}
