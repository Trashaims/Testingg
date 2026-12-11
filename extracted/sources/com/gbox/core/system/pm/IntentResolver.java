package com.gbox.core.system.pm;

import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.util.ArrayMap;
import android.util.MutableInt;
import android.util.PrintWriterPrinter;
import com.gbox.core.system.pm.BPackage;
import com.gbox.core.system.pm.BPackage.IntentInfo;
import com.gbox.utils.Slog;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
/* loaded from: classes.jar:com/gbox/core/system/pm/IntentResolver.class */
public abstract class IntentResolver<F extends BPackage.IntentInfo, R> {
    private static final boolean DEBUG = false;
    private static final String TAG = "IntentResolver";
    private static final boolean localLOGV = false;
    private static final boolean localVerificationLOGV = false;
    private static final Comparator mResolvePrioritySorter = new Comparator() { // from class: com.gbox.core.system.pm.IntentResolver$$ExternalSyntheticLambda0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int compare;
            compare = Integer.compare(((IntentFilter) obj2).getPriority(), ((IntentFilter) obj).getPriority());
            return compare;
        }
    };
    private final HashSet<F> mFilters = new HashSet<>();
    private final ArrayMap<String, F[]> mTypeToFilter = new ArrayMap<>();
    private final ArrayMap<String, F[]> mBaseTypeToFilter = new ArrayMap<>();
    private final ArrayMap<String, F[]> mWildTypeToFilter = new ArrayMap<>();
    private final ArrayMap<String, F[]> mSchemeToFilter = new ArrayMap<>();
    private final ArrayMap<String, F[]> mActionToFilter = new ArrayMap<>();
    private final ArrayMap<String, F[]> mTypedActionToFilter = new ArrayMap<>();

    /* loaded from: classes.jar:com/gbox/core/system/pm/IntentResolver$IteratorWrapper.class */
    private class IteratorWrapper implements Iterator<F> {
        private F mCur;
        private final Iterator<F> mI;
        final IntentResolver this$0;

        IteratorWrapper(IntentResolver intentResolver, Iterator<F> it) {
            this.this$0 = intentResolver;
            this.mI = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.mI.hasNext();
        }

        @Override // java.util.Iterator
        public F next() {
            F next = this.mI.next();
            this.mCur = next;
            return next;
        }

        @Override // java.util.Iterator
        public void remove() {
            F f = this.mCur;
            if (f != null) {
                this.this$0.removeFilterInternal(f);
            }
            this.mI.remove();
        }
    }

    private final void addFilter(ArrayMap<String, F[]> arrayMap, String str, F f) {
        F[] fArr = arrayMap.get(str);
        if (fArr == null) {
            F[] newArray = newArray(2);
            arrayMap.put(str, newArray);
            newArray[0] = f;
            return;
        }
        int length = fArr.length;
        int i = length;
        while (i > 0 && fArr[i - 1] == null) {
            i--;
        }
        if (i < length) {
            fArr[i] = f;
            return;
        }
        F[] newArray2 = newArray((length * 3) / 2);
        System.arraycopy(fArr, 0, newArray2, 0, length);
        newArray2[length] = f;
        arrayMap.put(str, newArray2);
    }

    private void buildResolveList(Intent intent, FastImmutableArraySet<String> fastImmutableArraySet, boolean z, boolean z2, String str, String str2, F[] fArr, List<R> list, int i) {
        boolean z3;
        F f;
        boolean z4;
        String action = intent.getAction();
        Uri data = intent.getData();
        String str3 = intent.getPackage();
        int length = fArr != null ? fArr.length : 0;
        int i2 = 0;
        boolean z5 = false;
        while (true) {
            z3 = z5;
            if (i2 >= length || (f = fArr[i2]) == null) {
                break;
            }
            if (z) {
                Slog.v(TAG, "Matching against filter " + f);
            }
            if (str3 == null || isPackageForFilter(str3, f)) {
                if (allowFilterResult(f, list)) {
                    int match = f.intentFilter.match(action, str, str2, data, fastImmutableArraySet, TAG);
                    if (match >= 0) {
                        if (z) {
                            Slog.v(TAG, "  Filter matched!  match=0x" + Integer.toHexString(match) + " hasDefault=" + f.intentFilter.hasCategory("android.intent.category.DEFAULT"));
                        }
                        if (!z2 || f.intentFilter.hasCategory("android.intent.category.DEFAULT")) {
                            R newResult = newResult(f, match, i);
                            if (z) {
                                Slog.v(TAG, "    Created result: " + newResult);
                            }
                            z4 = z3;
                            if (newResult != null) {
                                list.add(newResult);
                                z4 = z3;
                            }
                        } else {
                            z4 = true;
                        }
                    } else {
                        z4 = z3;
                        if (z) {
                            Slog.v(TAG, "  Filter did not match: ".concat(match != -4 ? match != -3 ? match != -2 ? match != -1 ? "unknown reason" : "type" : "data" : "action" : "category"));
                            z4 = z3;
                        }
                    }
                    i2++;
                    z5 = z4;
                } else if (z) {
                    Slog.v(TAG, "  Filter's target already added");
                }
            } else if (z) {
                Slog.v(TAG, "  Filter is not from package " + str3 + "; skipping");
            }
            z4 = z3;
            i2++;
            z5 = z4;
        }
        if (z && z3) {
            if (list.size() == 0) {
                Slog.v(TAG, "resolveIntent failed: found match, but none with CATEGORY_DEFAULT");
            } else if (list.size() > 1) {
                Slog.v(TAG, "resolveIntent: multiple matches, only some with CATEGORY_DEFAULT");
            }
        }
    }

    private ArrayList<F> collectFilters(F[] fArr, IntentFilter intentFilter) {
        ArrayList<F> arrayList = null;
        ArrayList<F> arrayList2 = null;
        if (fArr != null) {
            int i = 0;
            while (true) {
                arrayList = arrayList2;
                if (i >= fArr.length) {
                    break;
                }
                F f = fArr[i];
                if (f == null) {
                    arrayList = arrayList2;
                    break;
                }
                ArrayList<F> arrayList3 = arrayList2;
                if (filterEquals(f.intentFilter, intentFilter)) {
                    arrayList3 = arrayList2;
                    if (arrayList2 == null) {
                        arrayList3 = new ArrayList<>();
                    }
                    arrayList3.add(f);
                }
                i++;
                arrayList2 = arrayList3;
            }
        }
        return arrayList;
    }

    public static boolean filterEquals(IntentFilter intentFilter, IntentFilter intentFilter2) {
        int countActions = intentFilter.countActions();
        if (countActions != intentFilter2.countActions()) {
            return false;
        }
        for (int i = 0; i < countActions; i++) {
            if (!intentFilter2.hasAction(intentFilter.getAction(i))) {
                return false;
            }
        }
        int countCategories = intentFilter.countCategories();
        if (countCategories != intentFilter2.countCategories()) {
            return false;
        }
        for (int i2 = 0; i2 < countCategories; i2++) {
            if (!intentFilter2.hasCategory(intentFilter.getCategory(i2))) {
                return false;
            }
        }
        int countDataSchemes = intentFilter.countDataSchemes();
        if (countDataSchemes != intentFilter2.countDataSchemes()) {
            return false;
        }
        for (int i3 = 0; i3 < countDataSchemes; i3++) {
            if (!intentFilter2.hasDataScheme(intentFilter.getDataScheme(i3))) {
                return false;
            }
        }
        return intentFilter.countDataSchemeSpecificParts() == intentFilter2.countDataSchemeSpecificParts();
    }

    private static FastImmutableArraySet<String> getFastIntentCategories(Intent intent) {
        Set<String> categories = intent.getCategories();
        if (categories == null) {
            return null;
        }
        return new FastImmutableArraySet<>((String[]) categories.toArray(new String[categories.size()]));
    }

    private final int register_intent_filter(F f, Iterator<String> it, ArrayMap<String, F[]> arrayMap, String str) {
        int i = 0;
        if (it == null) {
            return 0;
        }
        while (it.hasNext()) {
            i++;
            addFilter(arrayMap, it.next(), f);
        }
        return i;
    }

    private final int register_mime_types(F f, String str) {
        String str2;
        Iterator<String> typesIterator = f.intentFilter.typesIterator();
        if (typesIterator == null) {
            return 0;
        }
        int i = 0;
        while (typesIterator.hasNext()) {
            String next = typesIterator.next();
            i++;
            int indexOf = next.indexOf(47);
            if (indexOf > 0) {
                str2 = next.substring(0, indexOf).intern();
            } else {
                str2 = next;
                next = next + "/*";
            }
            addFilter(this.mTypeToFilter, next, f);
            if (indexOf > 0) {
                addFilter(this.mBaseTypeToFilter, str2, f);
            } else {
                addFilter(this.mWildTypeToFilter, str2, f);
            }
        }
        return i;
    }

    private final void remove_all_objects(ArrayMap<String, F[]> arrayMap, String str, Object obj) {
        int i;
        F[] fArr = arrayMap.get(str);
        if (fArr != null) {
            int length = fArr.length - 1;
            while (length >= 0 && fArr[length] == null) {
                length--;
            }
            int i2 = length;
            while (true) {
                i = i2;
                if (length < 0) {
                    break;
                }
                int i3 = i;
                if (fArr[length] == obj) {
                    int i4 = i - length;
                    if (i4 > 0) {
                        System.arraycopy(fArr, length + 1, fArr, length, i4);
                    }
                    fArr[i] = null;
                    i3 = i - 1;
                }
                length--;
                i2 = i3;
            }
            if (i < 0) {
                arrayMap.remove(str);
            } else if (i < fArr.length / 2) {
                F[] newArray = newArray(i + 2);
                System.arraycopy(fArr, 0, newArray, 0, i + 1);
                arrayMap.put(str, newArray);
            }
        }
    }

    private final int unregister_intent_filter(F f, Iterator<String> it, ArrayMap<String, F[]> arrayMap, String str) {
        int i = 0;
        if (it == null) {
            return 0;
        }
        while (it.hasNext()) {
            i++;
            remove_all_objects(arrayMap, it.next(), f);
        }
        return i;
    }

    private final int unregister_mime_types(F f, String str) {
        String str2;
        Iterator<String> typesIterator = f.intentFilter.typesIterator();
        if (typesIterator == null) {
            return 0;
        }
        int i = 0;
        while (typesIterator.hasNext()) {
            String next = typesIterator.next();
            i++;
            int indexOf = next.indexOf(47);
            if (indexOf > 0) {
                str2 = next;
                next = next.substring(0, indexOf).intern();
            } else {
                str2 = next + "/*";
            }
            remove_all_objects(this.mTypeToFilter, str2, f);
            if (indexOf > 0) {
                remove_all_objects(this.mBaseTypeToFilter, next, f);
            } else {
                remove_all_objects(this.mWildTypeToFilter, next, f);
            }
        }
        return i;
    }

    public void addFilter(F f) {
        this.mFilters.add(f);
        int register_intent_filter = register_intent_filter(f, f.intentFilter.schemesIterator(), this.mSchemeToFilter, "      Scheme: ");
        int register_mime_types = register_mime_types(f, "      Type: ");
        if (register_intent_filter == 0 && register_mime_types == 0) {
            register_intent_filter(f, f.intentFilter.actionsIterator(), this.mActionToFilter, "      Action: ");
        }
        if (register_mime_types != 0) {
            register_intent_filter(f, f.intentFilter.actionsIterator(), this.mTypedActionToFilter, "      TypedAction: ");
        }
    }

    protected boolean allowFilterResult(F f, List<R> list) {
        return true;
    }

    protected void dumpFilter(PrintWriter printWriter, String str, F f) {
        printWriter.print(str);
        printWriter.println(f);
    }

    protected void dumpFilterLabel(PrintWriter printWriter, String str, Object obj, int i) {
        printWriter.print(str);
        printWriter.print(obj);
        printWriter.print(": ");
        printWriter.println(i);
    }

    boolean dumpMap(PrintWriter printWriter, String str, String str2, String str3, ArrayMap<String, F[]> arrayMap, String str4, boolean z, boolean z2) {
        String str5;
        PrintWriterPrinter printWriterPrinter;
        F f;
        String str6 = str3 + "  ";
        String str7 = str3 + "    ";
        ArrayMap arrayMap2 = new ArrayMap();
        String str8 = str2;
        int i = 0;
        boolean z3 = false;
        PrintWriterPrinter printWriterPrinter2 = null;
        while (true) {
            PrintWriterPrinter printWriterPrinter3 = printWriterPrinter2;
            if (i >= arrayMap.size()) {
                return z3;
            }
            F[] valueAt = arrayMap.valueAt(i);
            int length = valueAt.length;
            if (!z2 || z) {
                int i2 = 0;
                boolean z4 = false;
                boolean z5 = z3;
                while (true) {
                    str5 = str8;
                    printWriterPrinter = printWriterPrinter3;
                    z3 = z5;
                    if (i2 < length) {
                        F f2 = valueAt[i2];
                        str5 = str8;
                        printWriterPrinter = printWriterPrinter3;
                        z3 = z5;
                        if (f2 != null) {
                            if (str4 == null || isPackageForFilter(str4, f2)) {
                                String str9 = str8;
                                if (str8 != null) {
                                    printWriter.print(str);
                                    printWriter.println(str8);
                                    str9 = null;
                                }
                                boolean z6 = z4;
                                if (!z4) {
                                    printWriter.print(str6);
                                    printWriter.print(arrayMap.keyAt(i));
                                    printWriter.println(":");
                                    z6 = true;
                                }
                                dumpFilter(printWriter, str7, f2);
                                PrintWriterPrinter printWriterPrinter4 = printWriterPrinter3;
                                if (z) {
                                    printWriterPrinter4 = printWriterPrinter3;
                                    if (printWriterPrinter3 == null) {
                                        printWriterPrinter4 = new PrintWriterPrinter(printWriter);
                                    }
                                    f2.intentFilter.dump(printWriterPrinter4, str7 + "  ");
                                }
                                z5 = true;
                                z4 = z6;
                                printWriterPrinter3 = printWriterPrinter4;
                                str8 = str9;
                            }
                            i2++;
                        }
                    }
                }
            } else {
                arrayMap2.clear();
                for (int i3 = 0; i3 < length && (f = valueAt[i3]) != null; i3++) {
                    if (str4 == null || isPackageForFilter(str4, f)) {
                        Object filterToLabel = filterToLabel(f);
                        int indexOfKey = arrayMap2.indexOfKey(filterToLabel);
                        if (indexOfKey < 0) {
                            arrayMap2.put(filterToLabel, new MutableInt(1));
                        } else {
                            ((MutableInt) arrayMap2.valueAt(indexOfKey)).value++;
                        }
                    }
                }
                int i4 = 0;
                boolean z7 = false;
                str5 = str8;
                while (i4 < arrayMap2.size()) {
                    String str10 = str5;
                    if (str5 != null) {
                        printWriter.print(str);
                        printWriter.println(str5);
                        str10 = null;
                    }
                    boolean z8 = z7;
                    if (!z7) {
                        printWriter.print(str6);
                        printWriter.print(arrayMap.keyAt(i));
                        printWriter.println(":");
                        z8 = true;
                    }
                    dumpFilterLabel(printWriter, str7, arrayMap2.keyAt(i4), ((MutableInt) arrayMap2.valueAt(i4)).value);
                    i4++;
                    z3 = true;
                    str5 = str10;
                    z7 = z8;
                }
                printWriterPrinter = printWriterPrinter3;
            }
            i++;
            str8 = str5;
            printWriterPrinter2 = printWriterPrinter;
        }
    }

    public Iterator<F> filterIterator() {
        return new IteratorWrapper(this, this.mFilters.iterator());
    }

    protected void filterResults(List<R> list) {
    }

    public Set<F> filterSet() {
        return Collections.unmodifiableSet(this.mFilters);
    }

    protected Object filterToLabel(F f) {
        return "IntentFilter";
    }

    public ArrayList<F> findFilters(IntentFilter intentFilter) {
        if (intentFilter.countDataSchemes() == 1) {
            return collectFilters(this.mSchemeToFilter.get(intentFilter.getDataScheme(0)), intentFilter);
        }
        if (intentFilter.countDataTypes() == 0 || intentFilter.countActions() != 1) {
            if (intentFilter.countDataTypes() == 0 && intentFilter.countDataSchemes() == 0 && intentFilter.countActions() == 1) {
                return collectFilters(this.mActionToFilter.get(intentFilter.getAction(0)), intentFilter);
            }
            Iterator<F> it = this.mFilters.iterator();
            ArrayList<F> arrayList = null;
            while (it.hasNext()) {
                F next = it.next();
                if (filterEquals(next.intentFilter, intentFilter)) {
                    ArrayList<F> arrayList2 = arrayList;
                    if (arrayList == null) {
                        arrayList2 = new ArrayList<>();
                    }
                    arrayList2.add(next);
                    arrayList = arrayList2;
                }
            }
            return arrayList;
        }
        return collectFilters(this.mTypedActionToFilter.get(intentFilter.getAction(0)), intentFilter);
    }

    protected boolean isFilterStopped(F f, int i) {
        return false;
    }

    protected abstract boolean isPackageForFilter(String str, F f);

    protected abstract F[] newArray(int i);

    /* JADX WARN: Multi-variable type inference failed */
    protected R newResult(F f, int i, int i2) {
        return f;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x035a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<R> queryIntent(android.content.Intent r12, java.lang.String r13, boolean r14, int r15) {
        /*
            Method dump skipped, instructions count: 922
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gbox.core.system.pm.IntentResolver.queryIntent(android.content.Intent, java.lang.String, boolean, int):java.util.List");
    }

    public List<R> queryIntentFromList(Intent intent, String str, boolean z, ArrayList<F[]> arrayList, int i) {
        ArrayList arrayList2 = new ArrayList();
        boolean z2 = (intent.getFlags() & 8) != 0;
        FastImmutableArraySet<String> fastIntentCategories = getFastIntentCategories(intent);
        String scheme = intent.getScheme();
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            buildResolveList(intent, fastIntentCategories, z2, z, str, scheme, arrayList.get(i2), arrayList2, i);
        }
        filterResults(arrayList2);
        return arrayList2;
    }

    public void removeFilter(F f) {
        removeFilterInternal(f);
        this.mFilters.remove(f);
    }

    void removeFilterInternal(F f) {
        int unregister_intent_filter = unregister_intent_filter(f, f.intentFilter.schemesIterator(), this.mSchemeToFilter, "      Scheme: ");
        int unregister_mime_types = unregister_mime_types(f, "      Type: ");
        if (unregister_intent_filter == 0 && unregister_mime_types == 0) {
            unregister_intent_filter(f, f.intentFilter.actionsIterator(), this.mActionToFilter, "      Action: ");
        }
        if (unregister_mime_types != 0) {
            unregister_intent_filter(f, f.intentFilter.actionsIterator(), this.mTypedActionToFilter, "      TypedAction: ");
        }
    }

    protected void sortResults(List<R> list) {
        Collections.sort(list, mResolvePrioritySorter);
    }
}
