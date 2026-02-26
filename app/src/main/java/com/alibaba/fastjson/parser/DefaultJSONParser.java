package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.deserializer.ExtraProcessor;
import com.alibaba.fastjson.parser.deserializer.ExtraTypeProvider;
import com.alibaba.fastjson.parser.deserializer.FieldDeserializer;
import com.alibaba.fastjson.parser.deserializer.FieldTypeResolver;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.serializer.IntegerCodec;
import com.alibaba.fastjson.serializer.StringCodec;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.TypeUtils;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.io.Closeable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* loaded from: classes.dex */
public class DefaultJSONParser implements Closeable {
    public static final int NONE = 0;
    public static final int NeedToResolve = 1;
    public static final int TypeNameRedirect = 2;
    public ParserConfig config;
    protected ParseContext contex;
    private ParseContext[] contextArray;
    private int contextArrayIndex;
    private DateFormat dateFormat;
    private String dateFormatPattern;
    protected List<ExtraProcessor> extraProcessors;
    protected List<ExtraTypeProvider> extraTypeProviders;
    public FieldTypeResolver fieldTypeResolver;
    public final JSONLexer lexer;
    public int resolveStatus;
    private List<ResolveTask> resolveTaskList;
    public final SymbolTable symbolTable;

    /* loaded from: classes4.dex */
    public static class ResolveTask {
        private final ParseContext context;
        public FieldDeserializer fieldDeserializer;
        public ParseContext ownerContext;
        private final String referenceValue;

        public ResolveTask(ParseContext parseContext, String str) {
            this.context = parseContext;
            this.referenceValue = str;
        }
    }

    public DefaultJSONParser(String str) {
        this(str, ParserConfig.global, JSON.DEFAULT_PARSER_FEATURE);
    }

    public final void accept(int i11) {
        JSONLexer jSONLexer = this.lexer;
        if (jSONLexer.token == i11) {
            jSONLexer.nextToken();
            return;
        }
        throw new JSONException("syntax error, expect " + JSONToken.name(i11) + ", actual " + JSONToken.name(this.lexer.token));
    }

    public void addResolveTask(ResolveTask resolveTask) {
        if (this.resolveTaskList == null) {
            this.resolveTaskList = new ArrayList(2);
        }
        this.resolveTaskList.add(resolveTask);
    }

    public void checkListResolve(Collection collection) {
        if (collection instanceof List) {
            ResolveTask lastResolveTask = getLastResolveTask();
            lastResolveTask.fieldDeserializer = new ResolveFieldDeserializer(this, (List) collection, collection.size() - 1);
            lastResolveTask.ownerContext = this.contex;
            this.resolveStatus = 0;
            return;
        }
        ResolveTask lastResolveTask2 = getLastResolveTask();
        lastResolveTask2.fieldDeserializer = new ResolveFieldDeserializer(collection);
        lastResolveTask2.ownerContext = this.contex;
        this.resolveStatus = 0;
    }

    public void checkMapResolve(Map map, Object obj) {
        ResolveFieldDeserializer resolveFieldDeserializer = new ResolveFieldDeserializer(map, obj);
        ResolveTask lastResolveTask = getLastResolveTask();
        lastResolveTask.fieldDeserializer = resolveFieldDeserializer;
        lastResolveTask.ownerContext = this.contex;
        this.resolveStatus = 0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            JSONLexer jSONLexer = this.lexer;
            if (jSONLexer.token == 20) {
                jSONLexer.close();
                return;
            }
            throw new JSONException("not close json text, token : " + JSONToken.name(this.lexer.token));
        } catch (Throwable th2) {
            this.lexer.close();
            throw th2;
        }
    }

    public void config(Feature feature, boolean z11) {
        this.lexer.config(feature, z11);
    }

    public String getDateFomartPattern() {
        return this.dateFormatPattern;
    }

    public DateFormat getDateFormat() {
        if (this.dateFormat == null) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(this.dateFormatPattern, this.lexer.locale);
            this.dateFormat = simpleDateFormat;
            simpleDateFormat.setTimeZone(this.lexer.timeZone);
        }
        return this.dateFormat;
    }

    public List<ExtraProcessor> getExtraProcessors() {
        if (this.extraProcessors == null) {
            this.extraProcessors = new ArrayList(2);
        }
        return this.extraProcessors;
    }

    public List<ExtraTypeProvider> getExtraTypeProviders() {
        if (this.extraTypeProviders == null) {
            this.extraTypeProviders = new ArrayList(2);
        }
        return this.extraTypeProviders;
    }

    public ResolveTask getLastResolveTask() {
        return this.resolveTaskList.get(r0.size() - 1);
    }

    public void handleResovleTask(Object obj) {
        List<ResolveTask> list = this.resolveTaskList;
        if (list == null) {
            return;
        }
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            ResolveTask resolveTask = this.resolveTaskList.get(i11);
            FieldDeserializer fieldDeserializer = resolveTask.fieldDeserializer;
            if (fieldDeserializer != null) {
                ParseContext parseContext = resolveTask.ownerContext;
                Object obj2 = null;
                Object obj3 = parseContext != null ? parseContext.object : null;
                String str = resolveTask.referenceValue;
                if (str.startsWith("$")) {
                    for (int i12 = 0; i12 < this.contextArrayIndex; i12++) {
                        if (str.equals(this.contextArray[i12].toString())) {
                            obj2 = this.contextArray[i12].object;
                        }
                    }
                } else {
                    obj2 = resolveTask.context.object;
                }
                fieldDeserializer.setValue(obj3, obj2);
            }
        }
    }

    public Object parse() {
        return parse(null);
    }

    public <T> List<T> parseArray(Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        parseArray((Class<?>) cls, (Collection) arrayList);
        return arrayList;
    }

    public Object parseArrayWithType(Type type) {
        JSONLexer jSONLexer = this.lexer;
        if (jSONLexer.token == 8) {
            jSONLexer.nextToken();
            return null;
        }
        Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
        if (actualTypeArguments.length != 1) {
            throw new JSONException("not support type " + type);
        }
        Type type2 = actualTypeArguments[0];
        if (type2 instanceof Class) {
            ArrayList arrayList = new ArrayList();
            parseArray((Class<?>) type2, (Collection) arrayList);
            return arrayList;
        }
        if (type2 instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) type2;
            Type type3 = wildcardType.getUpperBounds()[0];
            if (!Object.class.equals(type3)) {
                ArrayList arrayList2 = new ArrayList();
                parseArray((Class<?>) type3, (Collection) arrayList2);
                return arrayList2;
            }
            if (wildcardType.getLowerBounds().length == 0) {
                return parse();
            }
            throw new JSONException("not support type : " + type);
        }
        if (type2 instanceof TypeVariable) {
            TypeVariable typeVariable = (TypeVariable) type2;
            Type[] bounds = typeVariable.getBounds();
            if (bounds.length != 1) {
                throw new JSONException("not support : " + typeVariable);
            }
            Type type4 = bounds[0];
            if (type4 instanceof Class) {
                ArrayList arrayList3 = new ArrayList();
                parseArray((Class<?>) type4, (Collection) arrayList3);
                return arrayList3;
            }
        }
        if (type2 instanceof ParameterizedType) {
            ArrayList arrayList4 = new ArrayList();
            parseArray((ParameterizedType) type2, arrayList4);
            return arrayList4;
        }
        throw new JSONException("TODO : " + type);
    }

    /* JADX WARN: Code restructure failed: missing block: B:133:0x023a, code lost:
    
        r4.nextToken(16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0241, code lost:
    
        if (r4.token != 13) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0243, code lost:
    
        r4.nextToken(16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0246, code lost:
    
        r2 = r21.config.getDeserializer(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x024e, code lost:
    
        if ((r2 instanceof com.alibaba.fastjson.parser.JavaBeanDeserializer) == false) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0250, code lost:
    
        r2 = (com.alibaba.fastjson.parser.JavaBeanDeserializer) r2;
        r3 = r2.createInstance((com.alibaba.fastjson.parser.DefaultJSONParser) r21, r7);
        r0 = r22.entrySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0262, code lost:
    
        if (r0.hasNext() == false) goto L432;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0264, code lost:
    
        r4 = (java.util.Map.Entry) r0.next();
        r5 = r4.getKey();
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0270, code lost:
    
        if ((r5 instanceof java.lang.String) == false) goto L436;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0272, code lost:
    
        r5 = r2.getFieldDeserializer((java.lang.String) r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0278, code lost:
    
        if (r5 == null) goto L437;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x027a, code lost:
    
        r5.setValue(r3, r4.getValue());
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0282, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0284, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0285, code lost:
    
        if (r3 != null) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0289, code lost:
    
        if (r7 != java.lang.Cloneable.class) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x028b, code lost:
    
        r3 = new java.util.HashMap();
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0297, code lost:
    
        if ("java.util.Collections$EmptyMap".equals(r6) == false) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0299, code lost:
    
        r3 = java.util.Collections.EMPTY_MAP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x029c, code lost:
    
        r3 = r7.newInstance();
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x02a0, code lost:
    
        if (r14 != false) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x02a2, code lost:
    
        r21.contex = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x02a4, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x02ac, code lost:
    
        throw new com.alibaba.fastjson.JSONException("create instance error", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x02ad, code lost:
    
        r21.resolveStatus = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x02b2, code lost:
    
        if (r21.contex == null) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x02b6, code lost:
    
        if ((r23 instanceof java.lang.Integer) != false) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x02b8, code lost:
    
        popContext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x02bf, code lost:
    
        if (r22.size() <= 0) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x02c1, code lost:
    
        r0 = com.alibaba.fastjson.util.TypeUtils.cast((java.lang.Object) r22, (java.lang.Class<java.lang.Object>) r7, r21.config);
        parseObject(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x02ca, code lost:
    
        if (r14 != false) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x02cc, code lost:
    
        r21.contex = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x02ce, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x02cf, code lost:
    
        r0 = r21.config.getDeserializer(r7).deserialze(r21, r7, r23);
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x02d9, code lost:
    
        if (r14 != false) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x02db, code lost:
    
        r21.contex = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x02dd, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:381:0x0628, code lost:
    
        return r22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01c9 A[Catch: all -> 0x0078, TryCatch #1 {all -> 0x0078, blocks: (B:21:0x0066, B:24:0x0070, B:30:0x007f, B:34:0x0092, B:36:0x009c, B:39:0x00a4, B:40:0x00c2, B:101:0x01c9, B:105:0x01de, B:121:0x01fd, B:125:0x020c, B:127:0x0212, B:129:0x021a, B:131:0x022d, B:133:0x023a, B:135:0x0243, B:136:0x0246, B:138:0x0250, B:139:0x025e, B:141:0x0264, B:143:0x0272, B:145:0x027a, B:152:0x028b, B:153:0x0291, B:155:0x0299, B:156:0x029c, B:160:0x02a5, B:161:0x02ac, B:162:0x02ad, B:164:0x02b4, B:166:0x02b8, B:167:0x02bb, B:169:0x02c1, B:173:0x02cf, B:181:0x02e7, B:183:0x02ef, B:185:0x02f6, B:187:0x0305, B:189:0x030d, B:192:0x0312, B:194:0x0316, B:213:0x0361, B:215:0x0365, B:219:0x036f, B:220:0x0387, B:195:0x0319, B:197:0x0321, B:200:0x0327, B:201:0x0333, B:204:0x033c, B:207:0x0342, B:210:0x0348, B:211:0x0354, B:221:0x0388, B:222:0x03a4, B:225:0x03a9, B:231:0x03b8, B:233:0x03be, B:235:0x03ca, B:236:0x03d0, B:238:0x03d5, B:337:0x0570, B:341:0x057a, B:344:0x0583, B:348:0x0598, B:347:0x0592, B:351:0x05a0, B:355:0x05b5, B:357:0x05be, B:361:0x05d3, B:378:0x061f, B:360:0x05cd, B:364:0x05de, B:368:0x05f3, B:367:0x05ed, B:371:0x05fe, B:375:0x0613, B:374:0x060d, B:376:0x061a, B:354:0x05af, B:382:0x0629, B:383:0x0641, B:239:0x03d9, B:247:0x03ec, B:250:0x03f8, B:254:0x0411, B:256:0x041a, B:260:0x0426, B:262:0x0430, B:264:0x0437, B:266:0x043b, B:274:0x0452, B:275:0x046a, B:263:0x0434, B:259:0x0423, B:253:0x040b, B:278:0x046f, B:282:0x0484, B:284:0x0495, B:288:0x04a9, B:290:0x04b0, B:293:0x04b6, B:296:0x04c0, B:298:0x04c8, B:302:0x04db, B:305:0x04e3, B:306:0x04e5, B:308:0x04ea, B:310:0x04f3, B:313:0x04fc, B:314:0x04ff, B:316:0x0505, B:318:0x050c, B:325:0x0519, B:326:0x0531, B:311:0x04f7, B:285:0x04a0, B:281:0x047e, B:329:0x0538, B:331:0x0544, B:334:0x0557, B:336:0x0563, B:384:0x0642, B:386:0x0654, B:387:0x0658, B:389:0x0661, B:396:0x0673, B:397:0x068b, B:104:0x01d8, B:124:0x0207, B:44:0x00ca, B:48:0x00db, B:47:0x00d5, B:54:0x00ee, B:56:0x00f8, B:57:0x00fb, B:60:0x0100, B:61:0x0116, B:73:0x012d, B:74:0x0132, B:76:0x0137, B:79:0x0144, B:80:0x0148, B:83:0x014e, B:84:0x0166, B:77:0x013c, B:85:0x0167, B:86:0x017f, B:92:0x0189, B:95:0x0198, B:96:0x019e, B:97:0x01bc, B:98:0x01bd, B:398:0x068c, B:399:0x06a4, B:400:0x06a5, B:401:0x06bd), top: B:407:0x0066, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0207 A[Catch: all -> 0x0078, TryCatch #1 {all -> 0x0078, blocks: (B:21:0x0066, B:24:0x0070, B:30:0x007f, B:34:0x0092, B:36:0x009c, B:39:0x00a4, B:40:0x00c2, B:101:0x01c9, B:105:0x01de, B:121:0x01fd, B:125:0x020c, B:127:0x0212, B:129:0x021a, B:131:0x022d, B:133:0x023a, B:135:0x0243, B:136:0x0246, B:138:0x0250, B:139:0x025e, B:141:0x0264, B:143:0x0272, B:145:0x027a, B:152:0x028b, B:153:0x0291, B:155:0x0299, B:156:0x029c, B:160:0x02a5, B:161:0x02ac, B:162:0x02ad, B:164:0x02b4, B:166:0x02b8, B:167:0x02bb, B:169:0x02c1, B:173:0x02cf, B:181:0x02e7, B:183:0x02ef, B:185:0x02f6, B:187:0x0305, B:189:0x030d, B:192:0x0312, B:194:0x0316, B:213:0x0361, B:215:0x0365, B:219:0x036f, B:220:0x0387, B:195:0x0319, B:197:0x0321, B:200:0x0327, B:201:0x0333, B:204:0x033c, B:207:0x0342, B:210:0x0348, B:211:0x0354, B:221:0x0388, B:222:0x03a4, B:225:0x03a9, B:231:0x03b8, B:233:0x03be, B:235:0x03ca, B:236:0x03d0, B:238:0x03d5, B:337:0x0570, B:341:0x057a, B:344:0x0583, B:348:0x0598, B:347:0x0592, B:351:0x05a0, B:355:0x05b5, B:357:0x05be, B:361:0x05d3, B:378:0x061f, B:360:0x05cd, B:364:0x05de, B:368:0x05f3, B:367:0x05ed, B:371:0x05fe, B:375:0x0613, B:374:0x060d, B:376:0x061a, B:354:0x05af, B:382:0x0629, B:383:0x0641, B:239:0x03d9, B:247:0x03ec, B:250:0x03f8, B:254:0x0411, B:256:0x041a, B:260:0x0426, B:262:0x0430, B:264:0x0437, B:266:0x043b, B:274:0x0452, B:275:0x046a, B:263:0x0434, B:259:0x0423, B:253:0x040b, B:278:0x046f, B:282:0x0484, B:284:0x0495, B:288:0x04a9, B:290:0x04b0, B:293:0x04b6, B:296:0x04c0, B:298:0x04c8, B:302:0x04db, B:305:0x04e3, B:306:0x04e5, B:308:0x04ea, B:310:0x04f3, B:313:0x04fc, B:314:0x04ff, B:316:0x0505, B:318:0x050c, B:325:0x0519, B:326:0x0531, B:311:0x04f7, B:285:0x04a0, B:281:0x047e, B:329:0x0538, B:331:0x0544, B:334:0x0557, B:336:0x0563, B:384:0x0642, B:386:0x0654, B:387:0x0658, B:389:0x0661, B:396:0x0673, B:397:0x068b, B:104:0x01d8, B:124:0x0207, B:44:0x00ca, B:48:0x00db, B:47:0x00d5, B:54:0x00ee, B:56:0x00f8, B:57:0x00fb, B:60:0x0100, B:61:0x0116, B:73:0x012d, B:74:0x0132, B:76:0x0137, B:79:0x0144, B:80:0x0148, B:83:0x014e, B:84:0x0166, B:77:0x013c, B:85:0x0167, B:86:0x017f, B:92:0x0189, B:95:0x0198, B:96:0x019e, B:97:0x01bc, B:98:0x01bd, B:398:0x068c, B:399:0x06a4, B:400:0x06a5, B:401:0x06bd), top: B:407:0x0066, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x03b8 A[Catch: all -> 0x0078, TryCatch #1 {all -> 0x0078, blocks: (B:21:0x0066, B:24:0x0070, B:30:0x007f, B:34:0x0092, B:36:0x009c, B:39:0x00a4, B:40:0x00c2, B:101:0x01c9, B:105:0x01de, B:121:0x01fd, B:125:0x020c, B:127:0x0212, B:129:0x021a, B:131:0x022d, B:133:0x023a, B:135:0x0243, B:136:0x0246, B:138:0x0250, B:139:0x025e, B:141:0x0264, B:143:0x0272, B:145:0x027a, B:152:0x028b, B:153:0x0291, B:155:0x0299, B:156:0x029c, B:160:0x02a5, B:161:0x02ac, B:162:0x02ad, B:164:0x02b4, B:166:0x02b8, B:167:0x02bb, B:169:0x02c1, B:173:0x02cf, B:181:0x02e7, B:183:0x02ef, B:185:0x02f6, B:187:0x0305, B:189:0x030d, B:192:0x0312, B:194:0x0316, B:213:0x0361, B:215:0x0365, B:219:0x036f, B:220:0x0387, B:195:0x0319, B:197:0x0321, B:200:0x0327, B:201:0x0333, B:204:0x033c, B:207:0x0342, B:210:0x0348, B:211:0x0354, B:221:0x0388, B:222:0x03a4, B:225:0x03a9, B:231:0x03b8, B:233:0x03be, B:235:0x03ca, B:236:0x03d0, B:238:0x03d5, B:337:0x0570, B:341:0x057a, B:344:0x0583, B:348:0x0598, B:347:0x0592, B:351:0x05a0, B:355:0x05b5, B:357:0x05be, B:361:0x05d3, B:378:0x061f, B:360:0x05cd, B:364:0x05de, B:368:0x05f3, B:367:0x05ed, B:371:0x05fe, B:375:0x0613, B:374:0x060d, B:376:0x061a, B:354:0x05af, B:382:0x0629, B:383:0x0641, B:239:0x03d9, B:247:0x03ec, B:250:0x03f8, B:254:0x0411, B:256:0x041a, B:260:0x0426, B:262:0x0430, B:264:0x0437, B:266:0x043b, B:274:0x0452, B:275:0x046a, B:263:0x0434, B:259:0x0423, B:253:0x040b, B:278:0x046f, B:282:0x0484, B:284:0x0495, B:288:0x04a9, B:290:0x04b0, B:293:0x04b6, B:296:0x04c0, B:298:0x04c8, B:302:0x04db, B:305:0x04e3, B:306:0x04e5, B:308:0x04ea, B:310:0x04f3, B:313:0x04fc, B:314:0x04ff, B:316:0x0505, B:318:0x050c, B:325:0x0519, B:326:0x0531, B:311:0x04f7, B:285:0x04a0, B:281:0x047e, B:329:0x0538, B:331:0x0544, B:334:0x0557, B:336:0x0563, B:384:0x0642, B:386:0x0654, B:387:0x0658, B:389:0x0661, B:396:0x0673, B:397:0x068b, B:104:0x01d8, B:124:0x0207, B:44:0x00ca, B:48:0x00db, B:47:0x00d5, B:54:0x00ee, B:56:0x00f8, B:57:0x00fb, B:60:0x0100, B:61:0x0116, B:73:0x012d, B:74:0x0132, B:76:0x0137, B:79:0x0144, B:80:0x0148, B:83:0x014e, B:84:0x0166, B:77:0x013c, B:85:0x0167, B:86:0x017f, B:92:0x0189, B:95:0x0198, B:96:0x019e, B:97:0x01bc, B:98:0x01bd, B:398:0x068c, B:399:0x06a4, B:400:0x06a5, B:401:0x06bd), top: B:407:0x0066, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:241:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x04db A[Catch: all -> 0x0078, TryCatch #1 {all -> 0x0078, blocks: (B:21:0x0066, B:24:0x0070, B:30:0x007f, B:34:0x0092, B:36:0x009c, B:39:0x00a4, B:40:0x00c2, B:101:0x01c9, B:105:0x01de, B:121:0x01fd, B:125:0x020c, B:127:0x0212, B:129:0x021a, B:131:0x022d, B:133:0x023a, B:135:0x0243, B:136:0x0246, B:138:0x0250, B:139:0x025e, B:141:0x0264, B:143:0x0272, B:145:0x027a, B:152:0x028b, B:153:0x0291, B:155:0x0299, B:156:0x029c, B:160:0x02a5, B:161:0x02ac, B:162:0x02ad, B:164:0x02b4, B:166:0x02b8, B:167:0x02bb, B:169:0x02c1, B:173:0x02cf, B:181:0x02e7, B:183:0x02ef, B:185:0x02f6, B:187:0x0305, B:189:0x030d, B:192:0x0312, B:194:0x0316, B:213:0x0361, B:215:0x0365, B:219:0x036f, B:220:0x0387, B:195:0x0319, B:197:0x0321, B:200:0x0327, B:201:0x0333, B:204:0x033c, B:207:0x0342, B:210:0x0348, B:211:0x0354, B:221:0x0388, B:222:0x03a4, B:225:0x03a9, B:231:0x03b8, B:233:0x03be, B:235:0x03ca, B:236:0x03d0, B:238:0x03d5, B:337:0x0570, B:341:0x057a, B:344:0x0583, B:348:0x0598, B:347:0x0592, B:351:0x05a0, B:355:0x05b5, B:357:0x05be, B:361:0x05d3, B:378:0x061f, B:360:0x05cd, B:364:0x05de, B:368:0x05f3, B:367:0x05ed, B:371:0x05fe, B:375:0x0613, B:374:0x060d, B:376:0x061a, B:354:0x05af, B:382:0x0629, B:383:0x0641, B:239:0x03d9, B:247:0x03ec, B:250:0x03f8, B:254:0x0411, B:256:0x041a, B:260:0x0426, B:262:0x0430, B:264:0x0437, B:266:0x043b, B:274:0x0452, B:275:0x046a, B:263:0x0434, B:259:0x0423, B:253:0x040b, B:278:0x046f, B:282:0x0484, B:284:0x0495, B:288:0x04a9, B:290:0x04b0, B:293:0x04b6, B:296:0x04c0, B:298:0x04c8, B:302:0x04db, B:305:0x04e3, B:306:0x04e5, B:308:0x04ea, B:310:0x04f3, B:313:0x04fc, B:314:0x04ff, B:316:0x0505, B:318:0x050c, B:325:0x0519, B:326:0x0531, B:311:0x04f7, B:285:0x04a0, B:281:0x047e, B:329:0x0538, B:331:0x0544, B:334:0x0557, B:336:0x0563, B:384:0x0642, B:386:0x0654, B:387:0x0658, B:389:0x0661, B:396:0x0673, B:397:0x068b, B:104:0x01d8, B:124:0x0207, B:44:0x00ca, B:48:0x00db, B:47:0x00d5, B:54:0x00ee, B:56:0x00f8, B:57:0x00fb, B:60:0x0100, B:61:0x0116, B:73:0x012d, B:74:0x0132, B:76:0x0137, B:79:0x0144, B:80:0x0148, B:83:0x014e, B:84:0x0166, B:77:0x013c, B:85:0x0167, B:86:0x017f, B:92:0x0189, B:95:0x0198, B:96:0x019e, B:97:0x01bc, B:98:0x01bd, B:398:0x068c, B:399:0x06a4, B:400:0x06a5, B:401:0x06bd), top: B:407:0x0066, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:308:0x04ea A[Catch: all -> 0x0078, TryCatch #1 {all -> 0x0078, blocks: (B:21:0x0066, B:24:0x0070, B:30:0x007f, B:34:0x0092, B:36:0x009c, B:39:0x00a4, B:40:0x00c2, B:101:0x01c9, B:105:0x01de, B:121:0x01fd, B:125:0x020c, B:127:0x0212, B:129:0x021a, B:131:0x022d, B:133:0x023a, B:135:0x0243, B:136:0x0246, B:138:0x0250, B:139:0x025e, B:141:0x0264, B:143:0x0272, B:145:0x027a, B:152:0x028b, B:153:0x0291, B:155:0x0299, B:156:0x029c, B:160:0x02a5, B:161:0x02ac, B:162:0x02ad, B:164:0x02b4, B:166:0x02b8, B:167:0x02bb, B:169:0x02c1, B:173:0x02cf, B:181:0x02e7, B:183:0x02ef, B:185:0x02f6, B:187:0x0305, B:189:0x030d, B:192:0x0312, B:194:0x0316, B:213:0x0361, B:215:0x0365, B:219:0x036f, B:220:0x0387, B:195:0x0319, B:197:0x0321, B:200:0x0327, B:201:0x0333, B:204:0x033c, B:207:0x0342, B:210:0x0348, B:211:0x0354, B:221:0x0388, B:222:0x03a4, B:225:0x03a9, B:231:0x03b8, B:233:0x03be, B:235:0x03ca, B:236:0x03d0, B:238:0x03d5, B:337:0x0570, B:341:0x057a, B:344:0x0583, B:348:0x0598, B:347:0x0592, B:351:0x05a0, B:355:0x05b5, B:357:0x05be, B:361:0x05d3, B:378:0x061f, B:360:0x05cd, B:364:0x05de, B:368:0x05f3, B:367:0x05ed, B:371:0x05fe, B:375:0x0613, B:374:0x060d, B:376:0x061a, B:354:0x05af, B:382:0x0629, B:383:0x0641, B:239:0x03d9, B:247:0x03ec, B:250:0x03f8, B:254:0x0411, B:256:0x041a, B:260:0x0426, B:262:0x0430, B:264:0x0437, B:266:0x043b, B:274:0x0452, B:275:0x046a, B:263:0x0434, B:259:0x0423, B:253:0x040b, B:278:0x046f, B:282:0x0484, B:284:0x0495, B:288:0x04a9, B:290:0x04b0, B:293:0x04b6, B:296:0x04c0, B:298:0x04c8, B:302:0x04db, B:305:0x04e3, B:306:0x04e5, B:308:0x04ea, B:310:0x04f3, B:313:0x04fc, B:314:0x04ff, B:316:0x0505, B:318:0x050c, B:325:0x0519, B:326:0x0531, B:311:0x04f7, B:285:0x04a0, B:281:0x047e, B:329:0x0538, B:331:0x0544, B:334:0x0557, B:336:0x0563, B:384:0x0642, B:386:0x0654, B:387:0x0658, B:389:0x0661, B:396:0x0673, B:397:0x068b, B:104:0x01d8, B:124:0x0207, B:44:0x00ca, B:48:0x00db, B:47:0x00d5, B:54:0x00ee, B:56:0x00f8, B:57:0x00fb, B:60:0x0100, B:61:0x0116, B:73:0x012d, B:74:0x0132, B:76:0x0137, B:79:0x0144, B:80:0x0148, B:83:0x014e, B:84:0x0166, B:77:0x013c, B:85:0x0167, B:86:0x017f, B:92:0x0189, B:95:0x0198, B:96:0x019e, B:97:0x01bc, B:98:0x01bd, B:398:0x068c, B:399:0x06a4, B:400:0x06a5, B:401:0x06bd), top: B:407:0x0066, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:310:0x04f3 A[Catch: all -> 0x0078, TryCatch #1 {all -> 0x0078, blocks: (B:21:0x0066, B:24:0x0070, B:30:0x007f, B:34:0x0092, B:36:0x009c, B:39:0x00a4, B:40:0x00c2, B:101:0x01c9, B:105:0x01de, B:121:0x01fd, B:125:0x020c, B:127:0x0212, B:129:0x021a, B:131:0x022d, B:133:0x023a, B:135:0x0243, B:136:0x0246, B:138:0x0250, B:139:0x025e, B:141:0x0264, B:143:0x0272, B:145:0x027a, B:152:0x028b, B:153:0x0291, B:155:0x0299, B:156:0x029c, B:160:0x02a5, B:161:0x02ac, B:162:0x02ad, B:164:0x02b4, B:166:0x02b8, B:167:0x02bb, B:169:0x02c1, B:173:0x02cf, B:181:0x02e7, B:183:0x02ef, B:185:0x02f6, B:187:0x0305, B:189:0x030d, B:192:0x0312, B:194:0x0316, B:213:0x0361, B:215:0x0365, B:219:0x036f, B:220:0x0387, B:195:0x0319, B:197:0x0321, B:200:0x0327, B:201:0x0333, B:204:0x033c, B:207:0x0342, B:210:0x0348, B:211:0x0354, B:221:0x0388, B:222:0x03a4, B:225:0x03a9, B:231:0x03b8, B:233:0x03be, B:235:0x03ca, B:236:0x03d0, B:238:0x03d5, B:337:0x0570, B:341:0x057a, B:344:0x0583, B:348:0x0598, B:347:0x0592, B:351:0x05a0, B:355:0x05b5, B:357:0x05be, B:361:0x05d3, B:378:0x061f, B:360:0x05cd, B:364:0x05de, B:368:0x05f3, B:367:0x05ed, B:371:0x05fe, B:375:0x0613, B:374:0x060d, B:376:0x061a, B:354:0x05af, B:382:0x0629, B:383:0x0641, B:239:0x03d9, B:247:0x03ec, B:250:0x03f8, B:254:0x0411, B:256:0x041a, B:260:0x0426, B:262:0x0430, B:264:0x0437, B:266:0x043b, B:274:0x0452, B:275:0x046a, B:263:0x0434, B:259:0x0423, B:253:0x040b, B:278:0x046f, B:282:0x0484, B:284:0x0495, B:288:0x04a9, B:290:0x04b0, B:293:0x04b6, B:296:0x04c0, B:298:0x04c8, B:302:0x04db, B:305:0x04e3, B:306:0x04e5, B:308:0x04ea, B:310:0x04f3, B:313:0x04fc, B:314:0x04ff, B:316:0x0505, B:318:0x050c, B:325:0x0519, B:326:0x0531, B:311:0x04f7, B:285:0x04a0, B:281:0x047e, B:329:0x0538, B:331:0x0544, B:334:0x0557, B:336:0x0563, B:384:0x0642, B:386:0x0654, B:387:0x0658, B:389:0x0661, B:396:0x0673, B:397:0x068b, B:104:0x01d8, B:124:0x0207, B:44:0x00ca, B:48:0x00db, B:47:0x00d5, B:54:0x00ee, B:56:0x00f8, B:57:0x00fb, B:60:0x0100, B:61:0x0116, B:73:0x012d, B:74:0x0132, B:76:0x0137, B:79:0x0144, B:80:0x0148, B:83:0x014e, B:84:0x0166, B:77:0x013c, B:85:0x0167, B:86:0x017f, B:92:0x0189, B:95:0x0198, B:96:0x019e, B:97:0x01bc, B:98:0x01bd, B:398:0x068c, B:399:0x06a4, B:400:0x06a5, B:401:0x06bd), top: B:407:0x0066, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:311:0x04f7 A[Catch: all -> 0x0078, TryCatch #1 {all -> 0x0078, blocks: (B:21:0x0066, B:24:0x0070, B:30:0x007f, B:34:0x0092, B:36:0x009c, B:39:0x00a4, B:40:0x00c2, B:101:0x01c9, B:105:0x01de, B:121:0x01fd, B:125:0x020c, B:127:0x0212, B:129:0x021a, B:131:0x022d, B:133:0x023a, B:135:0x0243, B:136:0x0246, B:138:0x0250, B:139:0x025e, B:141:0x0264, B:143:0x0272, B:145:0x027a, B:152:0x028b, B:153:0x0291, B:155:0x0299, B:156:0x029c, B:160:0x02a5, B:161:0x02ac, B:162:0x02ad, B:164:0x02b4, B:166:0x02b8, B:167:0x02bb, B:169:0x02c1, B:173:0x02cf, B:181:0x02e7, B:183:0x02ef, B:185:0x02f6, B:187:0x0305, B:189:0x030d, B:192:0x0312, B:194:0x0316, B:213:0x0361, B:215:0x0365, B:219:0x036f, B:220:0x0387, B:195:0x0319, B:197:0x0321, B:200:0x0327, B:201:0x0333, B:204:0x033c, B:207:0x0342, B:210:0x0348, B:211:0x0354, B:221:0x0388, B:222:0x03a4, B:225:0x03a9, B:231:0x03b8, B:233:0x03be, B:235:0x03ca, B:236:0x03d0, B:238:0x03d5, B:337:0x0570, B:341:0x057a, B:344:0x0583, B:348:0x0598, B:347:0x0592, B:351:0x05a0, B:355:0x05b5, B:357:0x05be, B:361:0x05d3, B:378:0x061f, B:360:0x05cd, B:364:0x05de, B:368:0x05f3, B:367:0x05ed, B:371:0x05fe, B:375:0x0613, B:374:0x060d, B:376:0x061a, B:354:0x05af, B:382:0x0629, B:383:0x0641, B:239:0x03d9, B:247:0x03ec, B:250:0x03f8, B:254:0x0411, B:256:0x041a, B:260:0x0426, B:262:0x0430, B:264:0x0437, B:266:0x043b, B:274:0x0452, B:275:0x046a, B:263:0x0434, B:259:0x0423, B:253:0x040b, B:278:0x046f, B:282:0x0484, B:284:0x0495, B:288:0x04a9, B:290:0x04b0, B:293:0x04b6, B:296:0x04c0, B:298:0x04c8, B:302:0x04db, B:305:0x04e3, B:306:0x04e5, B:308:0x04ea, B:310:0x04f3, B:313:0x04fc, B:314:0x04ff, B:316:0x0505, B:318:0x050c, B:325:0x0519, B:326:0x0531, B:311:0x04f7, B:285:0x04a0, B:281:0x047e, B:329:0x0538, B:331:0x0544, B:334:0x0557, B:336:0x0563, B:384:0x0642, B:386:0x0654, B:387:0x0658, B:389:0x0661, B:396:0x0673, B:397:0x068b, B:104:0x01d8, B:124:0x0207, B:44:0x00ca, B:48:0x00db, B:47:0x00d5, B:54:0x00ee, B:56:0x00f8, B:57:0x00fb, B:60:0x0100, B:61:0x0116, B:73:0x012d, B:74:0x0132, B:76:0x0137, B:79:0x0144, B:80:0x0148, B:83:0x014e, B:84:0x0166, B:77:0x013c, B:85:0x0167, B:86:0x017f, B:92:0x0189, B:95:0x0198, B:96:0x019e, B:97:0x01bc, B:98:0x01bd, B:398:0x068c, B:399:0x06a4, B:400:0x06a5, B:401:0x06bd), top: B:407:0x0066, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:313:0x04fc A[Catch: all -> 0x0078, TryCatch #1 {all -> 0x0078, blocks: (B:21:0x0066, B:24:0x0070, B:30:0x007f, B:34:0x0092, B:36:0x009c, B:39:0x00a4, B:40:0x00c2, B:101:0x01c9, B:105:0x01de, B:121:0x01fd, B:125:0x020c, B:127:0x0212, B:129:0x021a, B:131:0x022d, B:133:0x023a, B:135:0x0243, B:136:0x0246, B:138:0x0250, B:139:0x025e, B:141:0x0264, B:143:0x0272, B:145:0x027a, B:152:0x028b, B:153:0x0291, B:155:0x0299, B:156:0x029c, B:160:0x02a5, B:161:0x02ac, B:162:0x02ad, B:164:0x02b4, B:166:0x02b8, B:167:0x02bb, B:169:0x02c1, B:173:0x02cf, B:181:0x02e7, B:183:0x02ef, B:185:0x02f6, B:187:0x0305, B:189:0x030d, B:192:0x0312, B:194:0x0316, B:213:0x0361, B:215:0x0365, B:219:0x036f, B:220:0x0387, B:195:0x0319, B:197:0x0321, B:200:0x0327, B:201:0x0333, B:204:0x033c, B:207:0x0342, B:210:0x0348, B:211:0x0354, B:221:0x0388, B:222:0x03a4, B:225:0x03a9, B:231:0x03b8, B:233:0x03be, B:235:0x03ca, B:236:0x03d0, B:238:0x03d5, B:337:0x0570, B:341:0x057a, B:344:0x0583, B:348:0x0598, B:347:0x0592, B:351:0x05a0, B:355:0x05b5, B:357:0x05be, B:361:0x05d3, B:378:0x061f, B:360:0x05cd, B:364:0x05de, B:368:0x05f3, B:367:0x05ed, B:371:0x05fe, B:375:0x0613, B:374:0x060d, B:376:0x061a, B:354:0x05af, B:382:0x0629, B:383:0x0641, B:239:0x03d9, B:247:0x03ec, B:250:0x03f8, B:254:0x0411, B:256:0x041a, B:260:0x0426, B:262:0x0430, B:264:0x0437, B:266:0x043b, B:274:0x0452, B:275:0x046a, B:263:0x0434, B:259:0x0423, B:253:0x040b, B:278:0x046f, B:282:0x0484, B:284:0x0495, B:288:0x04a9, B:290:0x04b0, B:293:0x04b6, B:296:0x04c0, B:298:0x04c8, B:302:0x04db, B:305:0x04e3, B:306:0x04e5, B:308:0x04ea, B:310:0x04f3, B:313:0x04fc, B:314:0x04ff, B:316:0x0505, B:318:0x050c, B:325:0x0519, B:326:0x0531, B:311:0x04f7, B:285:0x04a0, B:281:0x047e, B:329:0x0538, B:331:0x0544, B:334:0x0557, B:336:0x0563, B:384:0x0642, B:386:0x0654, B:387:0x0658, B:389:0x0661, B:396:0x0673, B:397:0x068b, B:104:0x01d8, B:124:0x0207, B:44:0x00ca, B:48:0x00db, B:47:0x00d5, B:54:0x00ee, B:56:0x00f8, B:57:0x00fb, B:60:0x0100, B:61:0x0116, B:73:0x012d, B:74:0x0132, B:76:0x0137, B:79:0x0144, B:80:0x0148, B:83:0x014e, B:84:0x0166, B:77:0x013c, B:85:0x0167, B:86:0x017f, B:92:0x0189, B:95:0x0198, B:96:0x019e, B:97:0x01bc, B:98:0x01bd, B:398:0x068c, B:399:0x06a4, B:400:0x06a5, B:401:0x06bd), top: B:407:0x0066, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0576  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0583 A[Catch: all -> 0x0078, TryCatch #1 {all -> 0x0078, blocks: (B:21:0x0066, B:24:0x0070, B:30:0x007f, B:34:0x0092, B:36:0x009c, B:39:0x00a4, B:40:0x00c2, B:101:0x01c9, B:105:0x01de, B:121:0x01fd, B:125:0x020c, B:127:0x0212, B:129:0x021a, B:131:0x022d, B:133:0x023a, B:135:0x0243, B:136:0x0246, B:138:0x0250, B:139:0x025e, B:141:0x0264, B:143:0x0272, B:145:0x027a, B:152:0x028b, B:153:0x0291, B:155:0x0299, B:156:0x029c, B:160:0x02a5, B:161:0x02ac, B:162:0x02ad, B:164:0x02b4, B:166:0x02b8, B:167:0x02bb, B:169:0x02c1, B:173:0x02cf, B:181:0x02e7, B:183:0x02ef, B:185:0x02f6, B:187:0x0305, B:189:0x030d, B:192:0x0312, B:194:0x0316, B:213:0x0361, B:215:0x0365, B:219:0x036f, B:220:0x0387, B:195:0x0319, B:197:0x0321, B:200:0x0327, B:201:0x0333, B:204:0x033c, B:207:0x0342, B:210:0x0348, B:211:0x0354, B:221:0x0388, B:222:0x03a4, B:225:0x03a9, B:231:0x03b8, B:233:0x03be, B:235:0x03ca, B:236:0x03d0, B:238:0x03d5, B:337:0x0570, B:341:0x057a, B:344:0x0583, B:348:0x0598, B:347:0x0592, B:351:0x05a0, B:355:0x05b5, B:357:0x05be, B:361:0x05d3, B:378:0x061f, B:360:0x05cd, B:364:0x05de, B:368:0x05f3, B:367:0x05ed, B:371:0x05fe, B:375:0x0613, B:374:0x060d, B:376:0x061a, B:354:0x05af, B:382:0x0629, B:383:0x0641, B:239:0x03d9, B:247:0x03ec, B:250:0x03f8, B:254:0x0411, B:256:0x041a, B:260:0x0426, B:262:0x0430, B:264:0x0437, B:266:0x043b, B:274:0x0452, B:275:0x046a, B:263:0x0434, B:259:0x0423, B:253:0x040b, B:278:0x046f, B:282:0x0484, B:284:0x0495, B:288:0x04a9, B:290:0x04b0, B:293:0x04b6, B:296:0x04c0, B:298:0x04c8, B:302:0x04db, B:305:0x04e3, B:306:0x04e5, B:308:0x04ea, B:310:0x04f3, B:313:0x04fc, B:314:0x04ff, B:316:0x0505, B:318:0x050c, B:325:0x0519, B:326:0x0531, B:311:0x04f7, B:285:0x04a0, B:281:0x047e, B:329:0x0538, B:331:0x0544, B:334:0x0557, B:336:0x0563, B:384:0x0642, B:386:0x0654, B:387:0x0658, B:389:0x0661, B:396:0x0673, B:397:0x068b, B:104:0x01d8, B:124:0x0207, B:44:0x00ca, B:48:0x00db, B:47:0x00d5, B:54:0x00ee, B:56:0x00f8, B:57:0x00fb, B:60:0x0100, B:61:0x0116, B:73:0x012d, B:74:0x0132, B:76:0x0137, B:79:0x0144, B:80:0x0148, B:83:0x014e, B:84:0x0166, B:77:0x013c, B:85:0x0167, B:86:0x017f, B:92:0x0189, B:95:0x0198, B:96:0x019e, B:97:0x01bc, B:98:0x01bd, B:398:0x068c, B:399:0x06a4, B:400:0x06a5, B:401:0x06bd), top: B:407:0x0066, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:420:0x0505 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:422:0x059c A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r21v0, types: [com.alibaba.fastjson.parser.DefaultJSONParser] */
    /* JADX WARN: Type inference failed for: r7v62, types: [java.util.Date] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object parseObject(java.util.Map r22, java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 1731
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.DefaultJSONParser.parseObject(java.util.Map, java.lang.Object):java.lang.Object");
    }

    public String parseString() {
        JSONLexer jSONLexer = this.lexer;
        int i11 = jSONLexer.token;
        if (i11 != 4) {
            if (i11 == 2) {
                String strNumberString = jSONLexer.numberString();
                this.lexer.nextToken(16);
                return strNumberString;
            }
            Object obj = parse();
            if (obj == null) {
                return null;
            }
            return obj.toString();
        }
        String strStringVal = jSONLexer.stringVal();
        JSONLexer jSONLexer2 = this.lexer;
        char c11 = jSONLexer2.f14494ch;
        char cCharAt = JSONLexer.EOI;
        if (c11 == ',') {
            int i12 = jSONLexer2.f14493bp + 1;
            jSONLexer2.f14493bp = i12;
            if (i12 < jSONLexer2.len) {
                cCharAt = jSONLexer2.text.charAt(i12);
            }
            jSONLexer2.f14494ch = cCharAt;
            this.lexer.token = 16;
            return strStringVal;
        }
        if (c11 == ']') {
            int i13 = jSONLexer2.f14493bp + 1;
            jSONLexer2.f14493bp = i13;
            if (i13 < jSONLexer2.len) {
                cCharAt = jSONLexer2.text.charAt(i13);
            }
            jSONLexer2.f14494ch = cCharAt;
            this.lexer.token = 15;
            return strStringVal;
        }
        if (c11 != '}') {
            jSONLexer2.nextToken();
            return strStringVal;
        }
        int i14 = jSONLexer2.f14493bp + 1;
        jSONLexer2.f14493bp = i14;
        if (i14 < jSONLexer2.len) {
            cCharAt = jSONLexer2.text.charAt(i14);
        }
        jSONLexer2.f14494ch = cCharAt;
        this.lexer.token = 13;
        return strStringVal;
    }

    public void popContext() {
        this.contex = this.contex.parent;
        ParseContext[] parseContextArr = this.contextArray;
        int i11 = this.contextArrayIndex;
        parseContextArr[i11 - 1] = null;
        this.contextArrayIndex = i11 - 1;
    }

    public void setContext(ParseContext parseContext) {
        if (this.lexer.disableCircularReferenceDetect) {
            return;
        }
        this.contex = parseContext;
    }

    public void setDateFomrat(DateFormat dateFormat) {
        this.dateFormat = dateFormat;
    }

    public void setDateFormat(String str) {
        this.dateFormatPattern = str;
        this.dateFormat = null;
    }

    public DefaultJSONParser(String str, ParserConfig parserConfig) {
        this(new JSONLexer(str, JSON.DEFAULT_PARSER_FEATURE), parserConfig);
    }

    public Object parse(Object obj) {
        JSONLexer jSONLexer = this.lexer;
        int i11 = jSONLexer.token;
        if (i11 == 2) {
            Number numberIntegerValue = jSONLexer.integerValue();
            this.lexer.nextToken();
            return numberIntegerValue;
        }
        if (i11 == 3) {
            Number numberDecimalValue = jSONLexer.decimalValue((jSONLexer.features & Feature.UseBigDecimal.mask) != 0);
            this.lexer.nextToken();
            return numberDecimalValue;
        }
        if (i11 == 4) {
            String strStringVal = jSONLexer.stringVal();
            this.lexer.nextToken(16);
            if ((this.lexer.features & Feature.AllowISO8601DateFormat.mask) == 0) {
                return strStringVal;
            }
            JSONLexer jSONLexer2 = new JSONLexer(strStringVal);
            try {
                return jSONLexer2.scanISO8601DateIfMatch(true) ? jSONLexer2.calendar.getTime() : strStringVal;
            } finally {
                jSONLexer2.close();
            }
        }
        if (i11 == 12) {
            return parseObject((jSONLexer.features & Feature.OrderedField.mask) != 0 ? new JSONObject(new LinkedHashMap()) : new JSONObject(), obj);
        }
        if (i11 == 14) {
            JSONArray jSONArray = new JSONArray();
            parseArray(jSONArray, obj);
            return jSONArray;
        }
        switch (i11) {
            case 6:
                jSONLexer.nextToken(16);
                return Boolean.TRUE;
            case 7:
                jSONLexer.nextToken(16);
                return Boolean.FALSE;
            case 8:
                break;
            case 9:
                jSONLexer.nextToken(18);
                JSONLexer jSONLexer3 = this.lexer;
                if (jSONLexer3.token != 18) {
                    throw new JSONException("syntax error, " + this.lexer.info());
                }
                jSONLexer3.nextToken(10);
                accept(10);
                long jLongValue = this.lexer.integerValue().longValue();
                accept(2);
                accept(11);
                return new Date(jLongValue);
            default:
                switch (i11) {
                    case 20:
                        if (jSONLexer.isBlankInput()) {
                            return null;
                        }
                        throw new JSONException("syntax error, " + this.lexer.info());
                    case 21:
                        jSONLexer.nextToken();
                        HashSet hashSet = new HashSet();
                        parseArray(hashSet, obj);
                        return hashSet;
                    case 22:
                        jSONLexer.nextToken();
                        TreeSet treeSet = new TreeSet();
                        parseArray(treeSet, obj);
                        return treeSet;
                    case 23:
                        break;
                    default:
                        throw new JSONException("syntax error, " + this.lexer.info());
                }
        }
        jSONLexer.nextToken();
        return null;
    }

    public DefaultJSONParser(String str, ParserConfig parserConfig, int i11) {
        this(new JSONLexer(str, i11), parserConfig);
    }

    public void parseArray(Class<?> cls, Collection collection) {
        parseArray((Type) cls, collection);
    }

    public ParseContext setContext(ParseContext parseContext, Object obj, Object obj2) {
        if (this.lexer.disableCircularReferenceDetect) {
            return null;
        }
        this.contex = new ParseContext(parseContext, obj, obj2);
        int i11 = this.contextArrayIndex;
        this.contextArrayIndex = i11 + 1;
        ParseContext[] parseContextArr = this.contextArray;
        if (parseContextArr == null) {
            this.contextArray = new ParseContext[8];
        } else if (i11 >= parseContextArr.length) {
            ParseContext[] parseContextArr2 = new ParseContext[(parseContextArr.length * 3) / 2];
            System.arraycopy(parseContextArr, 0, parseContextArr2, 0, parseContextArr.length);
            this.contextArray = parseContextArr2;
        }
        ParseContext[] parseContextArr3 = this.contextArray;
        ParseContext parseContext2 = this.contex;
        parseContextArr3[i11] = parseContext2;
        return parseContext2;
    }

    public DefaultJSONParser(char[] cArr, int i11, ParserConfig parserConfig, int i12) {
        this(new JSONLexer(cArr, i11, i12), parserConfig);
    }

    public void parseArray(Type type, Collection collection) {
        parseArray(type, collection, null);
    }

    public DefaultJSONParser(JSONLexer jSONLexer) {
        this(jSONLexer, ParserConfig.global);
    }

    public void parseArray(Type type, Collection collection, Object obj) {
        ObjectDeserializer deserializer;
        String strStringVal;
        JSONLexer jSONLexer = this.lexer;
        int i11 = jSONLexer.token;
        if (i11 == 21 || i11 == 22) {
            jSONLexer.nextToken();
        }
        JSONLexer jSONLexer2 = this.lexer;
        if (jSONLexer2.token == 14) {
            Class cls = Integer.TYPE;
            if (cls != type) {
                if (String.class == type) {
                    deserializer = StringCodec.instance;
                    jSONLexer2.nextToken(4);
                } else {
                    deserializer = this.config.getDeserializer(type);
                    this.lexer.nextToken(12);
                }
            } else {
                deserializer = IntegerCodec.instance;
                jSONLexer2.nextToken(2);
            }
            ParseContext parseContext = this.contex;
            if (!this.lexer.disableCircularReferenceDetect) {
                setContext(parseContext, collection, obj);
            }
            int i12 = 0;
            while (true) {
                try {
                    JSONLexer jSONLexer3 = this.lexer;
                    int i13 = jSONLexer3.token;
                    if (i13 == 16) {
                        jSONLexer3.nextToken();
                    } else {
                        if (i13 == 15) {
                            this.contex = parseContext;
                            jSONLexer3.nextToken(16);
                            return;
                        }
                        Object objDeserialze = null;
                        String string = null;
                        if (cls != type) {
                            if (String.class == type) {
                                if (i13 == 4) {
                                    strStringVal = jSONLexer3.stringVal();
                                    this.lexer.nextToken(16);
                                } else {
                                    Object obj2 = parse();
                                    if (obj2 != null) {
                                        string = obj2.toString();
                                    }
                                    strStringVal = string;
                                }
                                collection.add(strStringVal);
                            } else {
                                if (i13 == 8) {
                                    jSONLexer3.nextToken();
                                } else {
                                    objDeserialze = deserializer.deserialze(this, type, Integer.valueOf(i12));
                                }
                                collection.add(objDeserialze);
                                if (this.resolveStatus == 1) {
                                    checkListResolve(collection);
                                }
                            }
                        } else {
                            collection.add(IntegerCodec.instance.deserialze(this, null, null));
                        }
                        JSONLexer jSONLexer4 = this.lexer;
                        if (jSONLexer4.token == 16) {
                            jSONLexer4.nextToken();
                        }
                        i12++;
                    }
                } catch (Throwable th2) {
                    this.contex = parseContext;
                    throw th2;
                }
            }
        } else {
            throw new JSONException("exepct '[', but " + JSONToken.name(this.lexer.token) + AVFSCacheConstants.COMMA_SEP + this.lexer.info());
        }
    }

    public DefaultJSONParser(JSONLexer jSONLexer, ParserConfig parserConfig) {
        this.dateFormatPattern = JSON.DEFFAULT_DATE_FORMAT;
        this.contextArrayIndex = 0;
        this.resolveStatus = 0;
        this.extraTypeProviders = null;
        this.extraProcessors = null;
        this.fieldTypeResolver = null;
        this.lexer = jSONLexer;
        this.config = parserConfig;
        this.symbolTable = parserConfig.symbolTable;
        char c11 = jSONLexer.f14494ch;
        char c12 = JSONLexer.EOI;
        if (c11 == '{') {
            int i11 = jSONLexer.f14493bp + 1;
            jSONLexer.f14493bp = i11;
            jSONLexer.f14494ch = i11 < jSONLexer.len ? jSONLexer.text.charAt(i11) : c12;
            jSONLexer.token = 12;
            return;
        }
        if (c11 == '[') {
            int i12 = jSONLexer.f14493bp + 1;
            jSONLexer.f14493bp = i12;
            jSONLexer.f14494ch = i12 < jSONLexer.len ? jSONLexer.text.charAt(i12) : c12;
            jSONLexer.token = 14;
            return;
        }
        jSONLexer.nextToken();
    }

    public Object[] parseArray(Type[] typeArr) {
        Object objCast;
        Class<?> componentType;
        boolean zIsArray;
        int i11;
        JSONLexer jSONLexer = this.lexer;
        int i12 = jSONLexer.token;
        int i13 = 8;
        if (i12 == 8) {
            jSONLexer.nextToken(16);
            return null;
        }
        if (i12 != 14) {
            throw new JSONException("syntax error, " + this.lexer.info());
        }
        Object[] objArr = new Object[typeArr.length];
        if (typeArr.length == 0) {
            jSONLexer.nextToken(15);
            JSONLexer jSONLexer2 = this.lexer;
            if (jSONLexer2.token != 15) {
                throw new JSONException("syntax error, " + this.lexer.info());
            }
            jSONLexer2.nextToken(16);
            return new Object[0];
        }
        jSONLexer.nextToken(2);
        int i14 = 0;
        while (i14 < typeArr.length) {
            JSONLexer jSONLexer3 = this.lexer;
            int i15 = jSONLexer3.token;
            if (i15 == i13) {
                jSONLexer3.nextToken(16);
                objCast = null;
            } else {
                Type type = typeArr[i14];
                if (type == Integer.TYPE || type == Integer.class) {
                    if (i15 == 2) {
                        objCast = Integer.valueOf(jSONLexer3.intValue());
                        this.lexer.nextToken(16);
                    } else {
                        objCast = TypeUtils.cast(parse(), type, this.config);
                    }
                } else if (type != String.class) {
                    if (i14 == typeArr.length - 1 && (type instanceof Class)) {
                        Class cls = (Class) type;
                        zIsArray = cls.isArray();
                        componentType = cls.getComponentType();
                    } else {
                        componentType = null;
                        zIsArray = false;
                    }
                    if (zIsArray && this.lexer.token != 14) {
                        ArrayList arrayList = new ArrayList();
                        ObjectDeserializer deserializer = this.config.getDeserializer(componentType);
                        if (this.lexer.token != 15) {
                            while (true) {
                                arrayList.add(deserializer.deserialze(this, type, null));
                                JSONLexer jSONLexer4 = this.lexer;
                                i11 = jSONLexer4.token;
                                if (i11 != 16) {
                                    break;
                                }
                                jSONLexer4.nextToken(12);
                            }
                            if (i11 != 15) {
                                throw new JSONException("syntax error, " + this.lexer.info());
                            }
                        }
                        objCast = TypeUtils.cast(arrayList, type, this.config);
                    } else {
                        objCast = this.config.getDeserializer(type).deserialze(this, type, null);
                    }
                } else if (i15 == 4) {
                    objCast = jSONLexer3.stringVal();
                    this.lexer.nextToken(16);
                } else {
                    objCast = TypeUtils.cast(parse(), type, this.config);
                }
            }
            objArr[i14] = objCast;
            JSONLexer jSONLexer5 = this.lexer;
            int i16 = jSONLexer5.token;
            if (i16 == 15) {
                break;
            }
            if (i16 != 16) {
                throw new JSONException("syntax error, " + this.lexer.info());
            }
            if (i14 == typeArr.length - 1) {
                jSONLexer5.nextToken(15);
            } else {
                jSONLexer5.nextToken(2);
            }
            i14++;
            i13 = 8;
        }
        JSONLexer jSONLexer6 = this.lexer;
        if (jSONLexer6.token != 15) {
            throw new JSONException("syntax error, " + this.lexer.info());
        }
        jSONLexer6.nextToken(16);
        return objArr;
    }

    public final void parseArray(Collection collection) {
        parseArray(collection, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x01d9 A[Catch: all -> 0x0049, TryCatch #0 {all -> 0x0049, blocks: (B:12:0x0028, B:15:0x003c, B:22:0x004e, B:26:0x0060, B:35:0x007e, B:37:0x0084, B:39:0x0090, B:43:0x00a2, B:45:0x00ab, B:48:0x00b3, B:42:0x009c, B:50:0x00bc, B:54:0x00ce, B:56:0x00d7, B:57:0x00da, B:53:0x00c8, B:61:0x00e4, B:62:0x00e7, B:64:0x00ed, B:85:0x011c, B:115:0x01e7, B:117:0x01ee, B:118:0x01f1, B:120:0x01f7, B:122:0x01fb, B:127:0x020b, B:130:0x0217, B:134:0x022b, B:133:0x0225, B:135:0x022e, B:87:0x0124, B:91:0x012e, B:92:0x013b, B:93:0x0143, B:94:0x014a, B:95:0x014b, B:97:0x0158, B:99:0x0168, B:98:0x0163, B:100:0x0171, B:101:0x0179, B:102:0x0183, B:103:0x018d, B:105:0x01a5, B:107:0x01b0, B:108:0x01b6, B:109:0x01bb, B:111:0x01c8, B:113:0x01d3, B:112:0x01ce, B:114:0x01d9, B:25:0x005a, B:27:0x0067, B:29:0x006c, B:32:0x0077), top: B:142:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01ee A[Catch: all -> 0x0049, TryCatch #0 {all -> 0x0049, blocks: (B:12:0x0028, B:15:0x003c, B:22:0x004e, B:26:0x0060, B:35:0x007e, B:37:0x0084, B:39:0x0090, B:43:0x00a2, B:45:0x00ab, B:48:0x00b3, B:42:0x009c, B:50:0x00bc, B:54:0x00ce, B:56:0x00d7, B:57:0x00da, B:53:0x00c8, B:61:0x00e4, B:62:0x00e7, B:64:0x00ed, B:85:0x011c, B:115:0x01e7, B:117:0x01ee, B:118:0x01f1, B:120:0x01f7, B:122:0x01fb, B:127:0x020b, B:130:0x0217, B:134:0x022b, B:133:0x0225, B:135:0x022e, B:87:0x0124, B:91:0x012e, B:92:0x013b, B:93:0x0143, B:94:0x014a, B:95:0x014b, B:97:0x0158, B:99:0x0168, B:98:0x0163, B:100:0x0171, B:101:0x0179, B:102:0x0183, B:103:0x018d, B:105:0x01a5, B:107:0x01b0, B:108:0x01b6, B:109:0x01bb, B:111:0x01c8, B:113:0x01d3, B:112:0x01ce, B:114:0x01d9, B:25:0x005a, B:27:0x0067, B:29:0x006c, B:32:0x0077), top: B:142:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01f7 A[Catch: all -> 0x0049, TryCatch #0 {all -> 0x0049, blocks: (B:12:0x0028, B:15:0x003c, B:22:0x004e, B:26:0x0060, B:35:0x007e, B:37:0x0084, B:39:0x0090, B:43:0x00a2, B:45:0x00ab, B:48:0x00b3, B:42:0x009c, B:50:0x00bc, B:54:0x00ce, B:56:0x00d7, B:57:0x00da, B:53:0x00c8, B:61:0x00e4, B:62:0x00e7, B:64:0x00ed, B:85:0x011c, B:115:0x01e7, B:117:0x01ee, B:118:0x01f1, B:120:0x01f7, B:122:0x01fb, B:127:0x020b, B:130:0x0217, B:134:0x022b, B:133:0x0225, B:135:0x022e, B:87:0x0124, B:91:0x012e, B:92:0x013b, B:93:0x0143, B:94:0x014a, B:95:0x014b, B:97:0x0158, B:99:0x0168, B:98:0x0163, B:100:0x0171, B:101:0x0179, B:102:0x0183, B:103:0x018d, B:105:0x01a5, B:107:0x01b0, B:108:0x01b6, B:109:0x01bb, B:111:0x01c8, B:113:0x01d3, B:112:0x01ce, B:114:0x01d9, B:25:0x005a, B:27:0x0067, B:29:0x006c, B:32:0x0077), top: B:142:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0231 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007e A[Catch: all -> 0x0049, TryCatch #0 {all -> 0x0049, blocks: (B:12:0x0028, B:15:0x003c, B:22:0x004e, B:26:0x0060, B:35:0x007e, B:37:0x0084, B:39:0x0090, B:43:0x00a2, B:45:0x00ab, B:48:0x00b3, B:42:0x009c, B:50:0x00bc, B:54:0x00ce, B:56:0x00d7, B:57:0x00da, B:53:0x00c8, B:61:0x00e4, B:62:0x00e7, B:64:0x00ed, B:85:0x011c, B:115:0x01e7, B:117:0x01ee, B:118:0x01f1, B:120:0x01f7, B:122:0x01fb, B:127:0x020b, B:130:0x0217, B:134:0x022b, B:133:0x0225, B:135:0x022e, B:87:0x0124, B:91:0x012e, B:92:0x013b, B:93:0x0143, B:94:0x014a, B:95:0x014b, B:97:0x0158, B:99:0x0168, B:98:0x0163, B:100:0x0171, B:101:0x0179, B:102:0x0183, B:103:0x018d, B:105:0x01a5, B:107:0x01b0, B:108:0x01b6, B:109:0x01bb, B:111:0x01c8, B:113:0x01d3, B:112:0x01ce, B:114:0x01d9, B:25:0x005a, B:27:0x0067, B:29:0x006c, B:32:0x0077), top: B:142:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e7 A[Catch: all -> 0x0049, PHI: r5
  0x00e7: PHI (r5v4 boolean) = (r5v3 boolean), (r5v3 boolean), (r5v3 boolean), (r5v8 boolean) binds: [B:34:0x007c, B:36:0x0082, B:61:0x00e4, B:48:0x00b3] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0049, blocks: (B:12:0x0028, B:15:0x003c, B:22:0x004e, B:26:0x0060, B:35:0x007e, B:37:0x0084, B:39:0x0090, B:43:0x00a2, B:45:0x00ab, B:48:0x00b3, B:42:0x009c, B:50:0x00bc, B:54:0x00ce, B:56:0x00d7, B:57:0x00da, B:53:0x00c8, B:61:0x00e4, B:62:0x00e7, B:64:0x00ed, B:85:0x011c, B:115:0x01e7, B:117:0x01ee, B:118:0x01f1, B:120:0x01f7, B:122:0x01fb, B:127:0x020b, B:130:0x0217, B:134:0x022b, B:133:0x0225, B:135:0x022e, B:87:0x0124, B:91:0x012e, B:92:0x013b, B:93:0x0143, B:94:0x014a, B:95:0x014b, B:97:0x0158, B:99:0x0168, B:98:0x0163, B:100:0x0171, B:101:0x0179, B:102:0x0183, B:103:0x018d, B:105:0x01a5, B:107:0x01b0, B:108:0x01b6, B:109:0x01bb, B:111:0x01c8, B:113:0x01d3, B:112:0x01ce, B:114:0x01d9, B:25:0x005a, B:27:0x0067, B:29:0x006c, B:32:0x0077), top: B:142:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ed A[Catch: all -> 0x0049, LOOP:1: B:63:0x00eb->B:64:0x00ed, LOOP_END, TryCatch #0 {all -> 0x0049, blocks: (B:12:0x0028, B:15:0x003c, B:22:0x004e, B:26:0x0060, B:35:0x007e, B:37:0x0084, B:39:0x0090, B:43:0x00a2, B:45:0x00ab, B:48:0x00b3, B:42:0x009c, B:50:0x00bc, B:54:0x00ce, B:56:0x00d7, B:57:0x00da, B:53:0x00c8, B:61:0x00e4, B:62:0x00e7, B:64:0x00ed, B:85:0x011c, B:115:0x01e7, B:117:0x01ee, B:118:0x01f1, B:120:0x01f7, B:122:0x01fb, B:127:0x020b, B:130:0x0217, B:134:0x022b, B:133:0x0225, B:135:0x022e, B:87:0x0124, B:91:0x012e, B:92:0x013b, B:93:0x0143, B:94:0x014a, B:95:0x014b, B:97:0x0158, B:99:0x0168, B:98:0x0163, B:100:0x0171, B:101:0x0179, B:102:0x0183, B:103:0x018d, B:105:0x01a5, B:107:0x01b0, B:108:0x01b6, B:109:0x01bb, B:111:0x01c8, B:113:0x01d3, B:112:0x01ce, B:114:0x01d9, B:25:0x005a, B:27:0x0067, B:29:0x006c, B:32:0x0077), top: B:142:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void parseArray(java.util.Collection r17, java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 613
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.parser.DefaultJSONParser.parseArray(java.util.Collection, java.lang.Object):void");
    }

    public <T> T parseObject(Class<T> cls) {
        return (T) parseObject(cls, (Object) null);
    }

    public <T> T parseObject(Type type) {
        return (T) parseObject(type, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T parseObject(Type type, Object obj) {
        JSONLexer jSONLexer = this.lexer;
        int i11 = jSONLexer.token;
        if (i11 == 8) {
            jSONLexer.nextToken();
            return null;
        }
        if (i11 == 4) {
            if (type == byte[].class) {
                T t11 = (T) jSONLexer.bytesValue();
                this.lexer.nextToken();
                return t11;
            }
            if (type == char[].class) {
                String strStringVal = jSONLexer.stringVal();
                this.lexer.nextToken();
                return (T) strStringVal.toCharArray();
            }
        }
        try {
            return (T) this.config.getDeserializer(type).deserialze(this, type, obj);
        } catch (JSONException e11) {
            throw e11;
        } catch (Exception e12) {
            throw new JSONException(e12.getMessage(), e12);
        }
    }

    public void parseObject(Object obj) {
        Object objDeserialze;
        Class<?> cls = obj.getClass();
        ObjectDeserializer deserializer = this.config.getDeserializer(cls);
        JavaBeanDeserializer javaBeanDeserializer = deserializer instanceof JavaBeanDeserializer ? (JavaBeanDeserializer) deserializer : null;
        int i11 = this.lexer.token;
        if (i11 != 12 && i11 != 16) {
            throw new JSONException("syntax error, expect {, actual " + JSONToken.name(i11));
        }
        while (true) {
            String strScanSymbol = this.lexer.scanSymbol(this.symbolTable);
            if (strScanSymbol == null) {
                JSONLexer jSONLexer = this.lexer;
                int i12 = jSONLexer.token;
                if (i12 == 13) {
                    jSONLexer.nextToken(16);
                    return;
                } else if (i12 == 16) {
                    continue;
                }
            }
            FieldDeserializer fieldDeserializer = javaBeanDeserializer != null ? javaBeanDeserializer.getFieldDeserializer(strScanSymbol) : null;
            if (fieldDeserializer == null) {
                JSONLexer jSONLexer2 = this.lexer;
                if ((jSONLexer2.features & Feature.IgnoreNotMatch.mask) != 0) {
                    jSONLexer2.nextTokenWithChar(':');
                    parse();
                    JSONLexer jSONLexer3 = this.lexer;
                    if (jSONLexer3.token == 13) {
                        jSONLexer3.nextToken();
                        return;
                    }
                } else {
                    throw new JSONException("setter not found, class " + cls.getName() + ", property " + strScanSymbol);
                }
            } else {
                FieldInfo fieldInfo = fieldDeserializer.fieldInfo;
                Class<?> cls2 = fieldInfo.fieldClass;
                Type type = fieldInfo.fieldType;
                if (cls2 == Integer.TYPE) {
                    this.lexer.nextTokenWithChar(':');
                    objDeserialze = IntegerCodec.instance.deserialze(this, type, null);
                } else if (cls2 == String.class) {
                    this.lexer.nextTokenWithChar(':');
                    objDeserialze = parseString();
                } else if (cls2 == Long.TYPE) {
                    this.lexer.nextTokenWithChar(':');
                    objDeserialze = IntegerCodec.instance.deserialze(this, type, null);
                } else {
                    ObjectDeserializer deserializer2 = this.config.getDeserializer(cls2, type);
                    this.lexer.nextTokenWithChar(':');
                    objDeserialze = deserializer2.deserialze(this, type, null);
                }
                fieldDeserializer.setValue(obj, objDeserialze);
                JSONLexer jSONLexer4 = this.lexer;
                int i13 = jSONLexer4.token;
                if (i13 != 16 && i13 == 13) {
                    jSONLexer4.nextToken(16);
                    return;
                }
            }
        }
    }

    public Object parseObject(Map map) {
        return parseObject(map, (Object) null);
    }

    public JSONObject parseObject() {
        return (JSONObject) parseObject((this.lexer.features & Feature.OrderedField.mask) != 0 ? new JSONObject(new LinkedHashMap()) : new JSONObject(), (Object) null);
    }
}
