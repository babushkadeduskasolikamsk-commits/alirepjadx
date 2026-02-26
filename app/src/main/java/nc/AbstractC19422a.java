package nc;

import android.net.Uri;
import android.support.v4.media.AbstractC0272a;
import android.text.TextUtils;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.p065ut.abtest.UTABTest;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentRoutingType;
import com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentCognation;
import com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentCognationPO;
import com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentCognationType;
import com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentGroup;
import com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentGroupPO;
import com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentTrack;
import com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentTrackPO;
import com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentType;
import com.alibaba.p065ut.abtest.internal.track.ExperimentServerTrackPO;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p296ic.AbstractC15357d;
import p551rc.AbstractC20727c;
import p551rc.AbstractC20728d;
import p551rc.AbstractC20739o;
import p740xc.AbstractC22967g;

/* renamed from: nc.a */
/* loaded from: classes4.dex */
public abstract class AbstractC19422a {

    /* renamed from: nc.a$a */
    public static class a extends TypeReference {
    }

    /* renamed from: a */
    public static ExperimentCognation m62275a(ExperimentCognationPO experimentCognationPO, ExperimentGroup experimentGroup) {
        ExperimentCognation experimentCognation = new ExperimentCognation();
        experimentCognation.setId(experimentCognationPO.f16330id);
        experimentCognation.setCode(experimentCognationPO.code);
        experimentCognation.setFeatureCondition(experimentCognationPO.featureCondition);
        experimentCognation.setRatioRange(experimentCognationPO.ratioRange);
        experimentCognation.setRoutingFactor(experimentCognationPO.routingFactor);
        int i11 = experimentCognationPO.routingType;
        if (i11 == 2) {
            experimentCognation.setRoutingType(ExperimentRoutingType.UserId);
        } else if (i11 == 1) {
            experimentCognation.setRoutingType(ExperimentRoutingType.Utdid);
        } else {
            experimentCognation.setRoutingType(ExperimentRoutingType.Utdid);
        }
        if (TextUtils.equals(ExperimentCognationPO.TYPE_ROOT_DOMAIN, experimentCognationPO.type)) {
            experimentCognation.setType(ExperimentCognationType.RootDomain);
        } else if (TextUtils.equals(ExperimentCognationPO.TYPE_DOMAIN, experimentCognationPO.type)) {
            experimentCognation.setType(ExperimentCognationType.Domain);
        } else if (TextUtils.equals(ExperimentCognationPO.TYPE_LAYER, experimentCognationPO.type)) {
            experimentCognation.setType(ExperimentCognationType.Layer);
        } else if (TextUtils.equals(ExperimentCognationPO.TYPE_LAUNCH_LAYER, experimentCognationPO.type)) {
            experimentCognation.setType(ExperimentCognationType.LaunchLayer);
        } else {
            experimentCognation.setType(ExperimentCognationType.Unknown);
        }
        ExperimentCognationPO experimentCognationPO2 = experimentCognationPO.child;
        if (experimentCognationPO2 != null) {
            ExperimentCognation experimentCognationM62275a = m62275a(experimentCognationPO2, experimentGroup);
            experimentCognationM62275a.setParent(experimentCognation);
            experimentCognation.setChild(experimentCognationM62275a);
        }
        return experimentCognation;
    }

    /* renamed from: b */
    public static ExperimentGroup m62276b(ExperimentGroupDO experimentGroupDO) {
        ExperimentGroup experimentGroup = (ExperimentGroup) AbstractC20727c.m66338a(experimentGroupDO.getData(), ExperimentGroup.class);
        if (experimentGroup == null || experimentGroup.getId() <= 0 || experimentGroup.getReleaseId() <= 0 || experimentGroup.getExperimentId() <= 0 || TextUtils.isEmpty(experimentGroup.getKey()) || experimentGroup.getType() == null) {
            return null;
        }
        if (experimentGroup.getType() == ExperimentType.AbUri || experimentGroup.getType() == ExperimentType.Redirect) {
            Uri uriM72816g = AbstractC22967g.m72816g(experimentGroupDO.getKey());
            if (uriM72816g == null) {
                return null;
            }
            experimentGroup.setUri(uriM72816g);
        }
        if (!TextUtils.isEmpty(experimentGroup.getFeatureCondition())) {
            AbstractC0272a.m854a(AbstractC20727c.m66338a(experimentGroup.getFeatureCondition(), AbstractC15357d.class));
            experimentGroup.setFeatureConditionExpression(null);
        }
        if (experimentGroup.getIgnoreUrls() != null && !experimentGroup.getIgnoreUrls().isEmpty()) {
            HashSet hashSet = new HashSet(experimentGroup.getIgnoreUrls().size());
            Iterator<String> it = experimentGroup.getIgnoreUrls().iterator();
            while (it.hasNext()) {
                Uri uriM72816g2 = AbstractC22967g.m72816g(it.next());
                if (uriM72816g2 != null) {
                    hashSet.add(uriM72816g2);
                }
            }
            if (!hashSet.isEmpty()) {
                experimentGroup.setIgnoreUris(hashSet);
            }
        }
        return experimentGroup;
    }

    /* renamed from: c */
    public static ExperimentGroupDO m62277c(ExperimentGroup experimentGroup) {
        ExperimentGroupDO experimentGroupDO = new ExperimentGroupDO();
        experimentGroupDO.setId(experimentGroup.getId());
        experimentGroupDO.setKey(experimentGroup.getKey());
        if (experimentGroup.getType() == null) {
            experimentGroupDO.setType(ExperimentType.AbComponent.getValue());
        } else {
            experimentGroupDO.setType(experimentGroup.getType().getValue());
        }
        experimentGroupDO.setBeginTime(experimentGroup.getBeginTime());
        experimentGroupDO.setEndTime(experimentGroup.getEndTime());
        experimentGroupDO.setData(AbstractC20727c.m66340c(experimentGroup));
        return experimentGroupDO;
    }

    /* renamed from: d */
    public static List m62278d(List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ExperimentGroupPO experimentGroupPO = (ExperimentGroupPO) it.next();
            ExperimentGroup experimentGroup = new ExperimentGroup();
            if (TextUtils.equals(ExperimentGroupPO.TYPE_AB_EXPERIMENT, experimentGroupPO.type)) {
                if (TextUtils.equals(experimentGroupPO.component, UTABTest.COMPONENT_URI)) {
                    experimentGroup.setType(ExperimentType.AbUri);
                } else {
                    experimentGroup.setType(ExperimentType.AbComponent);
                }
            } else if (TextUtils.equals(ExperimentGroupPO.TYPE_REDIRECT_EXPERIMENT, experimentGroupPO.type)) {
                experimentGroup.setType(ExperimentType.Redirect);
            } else {
                experimentGroup.setType(ExperimentType.AbComponent);
            }
            if (experimentGroup.getType() == ExperimentType.Redirect || experimentGroup.getType() == ExperimentType.AbUri) {
                Uri uriM72816g = AbstractC22967g.m72816g(experimentGroupPO.module);
                if (uriM72816g == null) {
                    AbstractC20728d.m66352j("ExperimentBuilder", "实验分组" + experimentGroupPO.f16332id + "解析URL错误。url=" + experimentGroupPO.module);
                } else {
                    experimentGroup.setUri(uriM72816g);
                    experimentGroup.setKey(experimentGroupPO.module);
                }
            } else {
                experimentGroup.setKey(AbstractC20739o.m66414b(experimentGroupPO.component, experimentGroupPO.module));
            }
            experimentGroup.setId(experimentGroupPO.f16332id);
            experimentGroup.setReleaseId(experimentGroupPO.releaseId);
            experimentGroup.setExperimentId(experimentGroupPO.experimentId);
            experimentGroup.setBeginTime(experimentGroupPO.beginTime);
            experimentGroup.setEndTime(experimentGroupPO.endTime);
            if (!TextUtils.isEmpty(experimentGroupPO.featureCondition)) {
                experimentGroup.setFeatureCondition(experimentGroupPO.featureCondition);
                AbstractC0272a.m854a(AbstractC20727c.m66338a(experimentGroupPO.featureCondition, AbstractC15357d.class));
                experimentGroup.setFeatureConditionExpression(null);
            }
            experimentGroup.setRatioRange(experimentGroupPO.ratioRange);
            experimentGroup.setGreyEndTime(experimentGroupPO.greyEndTime);
            experimentGroup.setGreyPhase(experimentGroupPO.greyPhase);
            experimentGroup.setGreyRoutingFactor(experimentGroupPO.greyRoutingFactor);
            if (experimentGroupPO.variations != null) {
                experimentGroup.setVariations(new HashMap(experimentGroupPO.variations));
            }
            ExperimentCognationPO experimentCognationPO = experimentGroupPO.cognation;
            if (experimentCognationPO != null) {
                experimentGroup.setCognation(m62275a(experimentCognationPO, experimentGroup));
            }
            List<ExperimentTrackPO> list2 = experimentGroupPO.tracks;
            if (list2 != null && !list2.isEmpty()) {
                experimentGroup.setTracks(m62281g(experimentGroupPO.tracks, experimentGroup));
            }
            experimentGroup.setIgnoreUrls(experimentGroupPO.ignoreUrls);
            Set<String> set = experimentGroupPO.ignoreUrls;
            if (set != null && !set.isEmpty()) {
                HashSet hashSet = new HashSet(experimentGroupPO.ignoreUrls.size());
                Iterator<String> it2 = experimentGroupPO.ignoreUrls.iterator();
                while (it2.hasNext()) {
                    Uri uriM72816g2 = AbstractC22967g.m72816g(it2.next());
                    if (uriM72816g2 != null) {
                        hashSet.add(uriM72816g2);
                    }
                }
                if (!hashSet.isEmpty()) {
                    experimentGroup.setIgnoreUris(hashSet);
                }
            }
            arrayList.add(experimentGroup);
        }
        return arrayList;
    }

    /* renamed from: e */
    public static List m62279e(List list, String str) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ExperimentServerTrackPO experimentServerTrackPO = (ExperimentServerTrackPO) it.next();
            if (experimentServerTrackPO == null || TextUtils.isEmpty(experimentServerTrackPO.trackConfigs) || experimentServerTrackPO.releaseId <= 0 || experimentServerTrackPO.bucketId <= 0 || TextUtils.isEmpty(experimentServerTrackPO.component) || TextUtils.isEmpty(experimentServerTrackPO.module)) {
                AbstractC20728d.m66355m("ExperimentBuilder", "服务端实验埋点规则内容不合法！埋点规则=" + str);
            } else if (TextUtils.equals(experimentServerTrackPO.type, ExperimentGroupPO.TYPE_INTELLIGENT_EXPERIMENT)) {
                AbstractC20728d.m66355m("ExperimentBuilder", "服务端智能实验埋点暂不处理。");
            } else {
                List list2 = (List) AbstractC20727c.m66339b(experimentServerTrackPO.trackConfigs, new a().getType());
                if (list2 == null || list2.isEmpty()) {
                    AbstractC20728d.m66355m("ExperimentBuilder", "服务端实验埋点规则内容为空或不合法！埋点规则=" + experimentServerTrackPO.trackConfigs);
                } else {
                    ExperimentGroup experimentGroup = new ExperimentGroup();
                    experimentGroup.setId(experimentServerTrackPO.bucketId);
                    experimentGroup.setReleaseId(experimentServerTrackPO.releaseId);
                    experimentGroup.setExperimentId(experimentServerTrackPO.experimentId);
                    if (TextUtils.equals(ExperimentGroupPO.TYPE_AB_EXPERIMENT, experimentServerTrackPO.type)) {
                        if (TextUtils.equals(experimentServerTrackPO.component, UTABTest.COMPONENT_URI)) {
                            experimentGroup.setType(ExperimentType.AbUri);
                        } else {
                            experimentGroup.setType(ExperimentType.AbComponent);
                        }
                    } else if (TextUtils.equals(ExperimentGroupPO.TYPE_REDIRECT_EXPERIMENT, experimentServerTrackPO.type)) {
                        experimentGroup.setType(ExperimentType.Redirect);
                    } else {
                        experimentGroup.setType(ExperimentType.AbComponent);
                    }
                    if (experimentGroup.getType() == ExperimentType.Redirect || experimentGroup.getType() == ExperimentType.AbUri) {
                        Uri uriM72816g = AbstractC22967g.m72816g(experimentServerTrackPO.module);
                        if (uriM72816g == null) {
                            AbstractC20728d.m66355m("ExperimentBuilder", "服务端实验埋点规则内容不合法，URI无法解析！URI=" + experimentServerTrackPO.module);
                        } else {
                            experimentGroup.setUri(uriM72816g);
                            experimentGroup.setKey(experimentServerTrackPO.module);
                        }
                    } else {
                        experimentGroup.setKey(AbstractC20739o.m66414b(experimentServerTrackPO.component, experimentServerTrackPO.module));
                    }
                    experimentGroup.setTracks(m62281g(list2, null));
                    arrayList.add(experimentGroup);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    public static ExperimentTrack m62280f(ExperimentTrackPO experimentTrackPO) {
        ExperimentTrack experimentTrack = new ExperimentTrack();
        experimentTrack.setPageNames(experimentTrackPO.pageNames);
        experimentTrack.setEventIds(experimentTrackPO.eventIds);
        experimentTrack.setAppScope(experimentTrackPO.appScope);
        return experimentTrack;
    }

    /* renamed from: g */
    public static List m62281g(List list, ExperimentGroup experimentGroup) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(m62280f((ExperimentTrackPO) it.next()));
        }
        return arrayList;
    }
}
