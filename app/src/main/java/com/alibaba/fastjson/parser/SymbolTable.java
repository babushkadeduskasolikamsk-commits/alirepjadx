package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSON;

/* loaded from: classes.dex */
public class SymbolTable {
    private final int indexMask;
    private final Entry[] symbols;

    public static class Entry {
        final char[] chars;
        final int hashCode;
        final String value;

        public Entry(String str, int i11) {
            this.value = str;
            this.chars = str.toCharArray();
            this.hashCode = i11;
        }
    }

    public SymbolTable(int i11) {
        this.indexMask = i11 - 1;
        this.symbols = new Entry[i11];
        addSymbol("$ref", 0, 4, 1185263);
        addSymbol(JSON.DEFAULT_TYPE_KEY, 0, 5, 62680954);
    }

    private static String subString(String str, int i11, int i12) {
        char[] cArr = new char[i12];
        str.getChars(i11, i12 + i11, cArr, 0);
        return new String(cArr);
    }

    public String addSymbol(char[] cArr, int i11, int i12, int i13) {
        int i14 = this.indexMask & i13;
        Entry entry = this.symbols[i14];
        if (entry == null) {
            String strIntern = new String(cArr, i11, i12).intern();
            this.symbols[i14] = new Entry(strIntern, i13);
            return strIntern;
        }
        if (i13 == entry.hashCode && i12 == entry.chars.length) {
            for (int i15 = 0; i15 < i12; i15++) {
                if (cArr[i11 + i15] == entry.chars[i15]) {
                }
            }
            return entry.value;
        }
        return new String(cArr, i11, i12);
    }

    public String addSymbol(String str, int i11, int i12, int i13) {
        int i14 = this.indexMask & i13;
        Entry entry = this.symbols[i14];
        if (entry != null) {
            if (i13 == entry.hashCode && i12 == entry.chars.length && str.regionMatches(i11, entry.value, 0, i12)) {
                return entry.value;
            }
            return subString(str, i11, i12);
        }
        if (i12 != str.length()) {
            str = subString(str, i11, i12);
        }
        String strIntern = str.intern();
        this.symbols[i14] = new Entry(strIntern, i13);
        return strIntern;
    }
}
