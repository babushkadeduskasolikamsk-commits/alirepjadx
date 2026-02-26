package w30;

import com.adjust.sdk.Constants;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t30.C21734g;
import y30.C23132g;

/* renamed from: w30.g */
/* loaded from: classes.dex */
public class C22637g {

    /* renamed from: b */
    public static final Charset f67288b = Charset.forName(Constants.ENCODING);

    /* renamed from: a */
    public final C23132g f67289a;

    /* renamed from: w30.g$a */
    public class a extends JSONObject {

        /* renamed from: a */
        public final /* synthetic */ String f67290a;

        public a(String str) throws JSONException {
            this.f67290a = str;
            put("userId", str);
        }
    }

    public C22637g(C23132g c23132g) {
        this.f67289a = c23132g;
    }

    /* renamed from: e */
    public static Map m72082e(String str) {
        JSONObject jSONObject = new JSONObject(str);
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, m72089p(jSONObject, next));
        }
        return map;
    }

    /* renamed from: f */
    public static List m72083f(String str) throws JSONException {
        JSONArray jSONArray = new JSONObject(str).getJSONArray("rolloutsState");
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            String string = jSONArray.getString(i11);
            try {
                arrayList.add(AbstractC22640j.m72132a(string));
            } catch (Exception e11) {
                C21734g.m69545f().m69556l("Failed de-serializing rollouts state. " + string, e11);
            }
        }
        return arrayList;
    }

    /* renamed from: h */
    public static String m72084h(Map map) {
        return new JSONObject(map).toString();
    }

    /* renamed from: l */
    public static String m72085l(List list) {
        HashMap map = new HashMap();
        JSONArray jSONArray = new JSONArray();
        for (int i11 = 0; i11 < list.size(); i11++) {
            try {
                jSONArray.put(new JSONObject(AbstractC22640j.f67316a.mo50071b(list.get(i11))));
            } catch (JSONException e11) {
                C21734g.m69545f().m69556l("Exception parsing rollout assignment!", e11);
            }
        }
        map.put("rolloutsState", jSONArray);
        return new JSONObject(map).toString();
    }

    /* renamed from: m */
    public static void m72086m(File file) {
        if (file.exists() && file.delete()) {
            C21734g.m69545f().m69551g("Deleted corrupt file: " + file.getAbsolutePath());
        }
    }

    /* renamed from: n */
    public static void m72087n(File file, String str) {
        if (file.exists() && file.delete()) {
            C21734g.m69545f().m69551g(String.format("Deleted corrupt file: %s\nReason: %s", file.getAbsolutePath(), str));
        }
    }

    /* renamed from: o */
    public static String m72088o(String str) {
        return new a(str).toString();
    }

    /* renamed from: p */
    public static String m72089p(JSONObject jSONObject, String str) {
        if (jSONObject.isNull(str)) {
            return null;
        }
        return jSONObject.optString(str, null);
    }

    /* renamed from: a */
    public File m72090a(String str) {
        return this.f67289a.m73253q(str, "internal-keys");
    }

    /* renamed from: b */
    public File m72091b(String str) {
        return this.f67289a.m73253q(str, "keys");
    }

    /* renamed from: c */
    public File m72092c(String str) {
        return this.f67289a.m73253q(str, "rollouts-state");
    }

    /* renamed from: d */
    public File m72093d(String str) {
        return this.f67289a.m73253q(str, "user-data");
    }

    /* renamed from: g */
    public final String m72094g(String str) {
        return m72089p(new JSONObject(str), "userId");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [long] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.io.Closeable] */
    /* renamed from: i */
    public Map m72095i(String str, boolean z11) throws Throwable {
        Throwable th2;
        FileInputStream fileInputStream;
        Exception e11;
        File fileM72090a = z11 ? m72090a(str) : m72091b(str);
        if (fileM72090a.exists()) {
            ?? length = fileM72090a.length();
            if (length != 0) {
                try {
                    try {
                        fileInputStream = new FileInputStream(fileM72090a);
                    } catch (Exception e12) {
                        fileInputStream = null;
                        e11 = e12;
                    } catch (Throwable th3) {
                        length = 0;
                        th2 = th3;
                        CommonUtils.m43121f(length, "Failed to close user metadata file.");
                        throw th2;
                    }
                    try {
                        Map mapM72082e = m72082e(CommonUtils.m43115B(fileInputStream));
                        CommonUtils.m43121f(fileInputStream, "Failed to close user metadata file.");
                        return mapM72082e;
                    } catch (Exception e13) {
                        e11 = e13;
                        C21734g.m69545f().m69556l("Error deserializing user metadata.", e11);
                        m72086m(fileM72090a);
                        CommonUtils.m43121f(fileInputStream, "Failed to close user metadata file.");
                        return Collections.EMPTY_MAP;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    CommonUtils.m43121f(length, "Failed to close user metadata file.");
                    throw th2;
                }
            }
        }
        m72087n(fileM72090a, "The file has a length of zero for session: " + str);
        return Collections.EMPTY_MAP;
    }

    /* renamed from: j */
    public List m72096j(String str) throws Throwable {
        File fileM72092c = m72092c(str);
        if (!fileM72092c.exists() || fileM72092c.length() == 0) {
            m72087n(fileM72092c, "The file has a length of zero for session: " + str);
            return Collections.EMPTY_LIST;
        }
        FileInputStream fileInputStream = null;
        try {
            try {
                FileInputStream fileInputStream2 = new FileInputStream(fileM72092c);
                try {
                    List listM72083f = m72083f(CommonUtils.m43115B(fileInputStream2));
                    C21734g.m69545f().m69547b("Loaded rollouts state:\n" + listM72083f + "\nfor session " + str);
                    CommonUtils.m43121f(fileInputStream2, "Failed to close rollouts state file.");
                    return listM72083f;
                } catch (Exception e11) {
                    e = e11;
                    fileInputStream = fileInputStream2;
                    C21734g.m69545f().m69556l("Error deserializing rollouts state.", e);
                    m72086m(fileM72092c);
                    CommonUtils.m43121f(fileInputStream, "Failed to close rollouts state file.");
                    return Collections.EMPTY_LIST;
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStream2;
                    CommonUtils.m43121f(fileInputStream, "Failed to close rollouts state file.");
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e12) {
            e = e12;
        }
    }

    /* renamed from: k */
    public String m72097k(String str) throws Throwable {
        FileInputStream fileInputStream;
        File fileM72093d = m72093d(str);
        FileInputStream fileInputStream2 = null;
        if (!fileM72093d.exists() || fileM72093d.length() == 0) {
            C21734g.m69545f().m69547b("No userId set for session " + str);
            m72086m(fileM72093d);
            return null;
        }
        try {
            fileInputStream = new FileInputStream(fileM72093d);
        } catch (Exception e11) {
            e = e11;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            CommonUtils.m43121f(fileInputStream2, "Failed to close user metadata file.");
            throw th;
        }
        try {
            try {
                String strM72094g = m72094g(CommonUtils.m43115B(fileInputStream));
                C21734g.m69545f().m69547b("Loaded userId " + strM72094g + " for session " + str);
                CommonUtils.m43121f(fileInputStream, "Failed to close user metadata file.");
                return strM72094g;
            } catch (Throwable th3) {
                th = th3;
                fileInputStream2 = fileInputStream;
                CommonUtils.m43121f(fileInputStream2, "Failed to close user metadata file.");
                throw th;
            }
        } catch (Exception e12) {
            e = e12;
            C21734g.m69545f().m69556l("Error deserializing user metadata.", e);
            m72086m(fileM72093d);
            CommonUtils.m43121f(fileInputStream, "Failed to close user metadata file.");
            return null;
        }
    }

    /* renamed from: q */
    public void m72098q(String str, Map map) {
        m72099r(str, map, false);
    }

    /* renamed from: r */
    public void m72099r(String str, Map map, boolean z11) {
        File fileM72090a = z11 ? m72090a(str) : m72091b(str);
        BufferedWriter bufferedWriter = null;
        try {
            try {
                String strM72084h = m72084h(map);
                BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileM72090a), f67288b));
                try {
                    bufferedWriter2.write(strM72084h);
                    bufferedWriter2.flush();
                    CommonUtils.m43121f(bufferedWriter2, "Failed to close key/value metadata file.");
                } catch (Exception e11) {
                    e = e11;
                    bufferedWriter = bufferedWriter2;
                    C21734g.m69545f().m69556l("Error serializing key/value metadata.", e);
                    m72086m(fileM72090a);
                    CommonUtils.m43121f(bufferedWriter, "Failed to close key/value metadata file.");
                } catch (Throwable th2) {
                    th = th2;
                    bufferedWriter = bufferedWriter2;
                    CommonUtils.m43121f(bufferedWriter, "Failed to close key/value metadata file.");
                    throw th;
                }
            } catch (Exception e12) {
                e = e12;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Closeable] */
    /* renamed from: s */
    public void m72100s(String str, List list) {
        Throwable th2;
        BufferedWriter bufferedWriter;
        Exception e11;
        String strM72085l;
        File fileM72092c = m72092c(str);
        ?? IsEmpty = list.isEmpty();
        if (IsEmpty != 0) {
            m72087n(fileM72092c, "Rollout state is empty for session: " + str);
            return;
        }
        try {
            try {
                strM72085l = m72085l(list);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileM72092c), f67288b));
            } catch (Exception e12) {
                bufferedWriter = null;
                e11 = e12;
            } catch (Throwable th3) {
                IsEmpty = 0;
                th2 = th3;
                CommonUtils.m43121f(IsEmpty, "Failed to close rollouts state file.");
                throw th2;
            }
            try {
                bufferedWriter.write(strM72085l);
                bufferedWriter.flush();
                CommonUtils.m43121f(bufferedWriter, "Failed to close rollouts state file.");
            } catch (Exception e13) {
                e11 = e13;
                C21734g.m69545f().m69556l("Error serializing rollouts state.", e11);
                m72086m(fileM72092c);
                CommonUtils.m43121f(bufferedWriter, "Failed to close rollouts state file.");
            }
        } catch (Throwable th4) {
            th2 = th4;
            CommonUtils.m43121f(IsEmpty, "Failed to close rollouts state file.");
            throw th2;
        }
    }

    /* renamed from: t */
    public void m72101t(String str, String str2) {
        File fileM72093d = m72093d(str);
        BufferedWriter bufferedWriter = null;
        try {
            try {
                String strM72088o = m72088o(str2);
                BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileM72093d), f67288b));
                try {
                    bufferedWriter2.write(strM72088o);
                    bufferedWriter2.flush();
                    CommonUtils.m43121f(bufferedWriter2, "Failed to close user metadata file.");
                } catch (Exception e11) {
                    e = e11;
                    bufferedWriter = bufferedWriter2;
                    C21734g.m69545f().m69556l("Error serializing user metadata.", e);
                    CommonUtils.m43121f(bufferedWriter, "Failed to close user metadata file.");
                } catch (Throwable th2) {
                    th = th2;
                    bufferedWriter = bufferedWriter2;
                    CommonUtils.m43121f(bufferedWriter, "Failed to close user metadata file.");
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e12) {
            e = e12;
        }
    }
}
