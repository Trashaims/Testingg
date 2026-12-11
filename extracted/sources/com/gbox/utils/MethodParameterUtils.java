package com.gbox.utils;

import com.gbox.GBoxCore;
import com.gbox.app.GActivityThread;
import java.util.Arrays;
import java.util.HashSet;
/* loaded from: classes.jar:com/gbox/utils/MethodParameterUtils.class */
public class MethodParameterUtils {
    public static Class<?>[] getAllInterface(Class cls) {
        HashSet hashSet = new HashSet();
        getAllInterfaces(cls, hashSet);
        Class<?>[] clsArr = new Class[hashSet.size()];
        hashSet.toArray(clsArr);
        return clsArr;
    }

    public static void getAllInterfaces(Class cls, HashSet<Class<?>> hashSet) {
        Class<?>[] interfaces = cls.getInterfaces();
        if (interfaces.length != 0) {
            hashSet.addAll(Arrays.asList(interfaces));
        }
        if (cls.getSuperclass() != Object.class) {
            getAllInterfaces(cls.getSuperclass(), hashSet);
        }
    }

    public static <T> T getFirstParam(Object[] objArr, Class<T> cls) {
        int indexOfFirst;
        if (objArr == null || (indexOfFirst = ArrayUtils.indexOfFirst(objArr, cls)) == -1) {
            return null;
        }
        return (T) objArr[indexOfFirst];
    }

    public static int getIndex(Object[] objArr, Class<?> cls) {
        return getIndex(objArr, cls, 0);
    }

    public static int getIndex(Object[] objArr, Class<?> cls, int i) {
        while (i < objArr.length) {
            Object obj = objArr[i];
            if ((obj == null || obj.getClass() != cls) && !cls.isInstance(obj)) {
                i++;
            }
            return i;
        }
        return -1;
    }

    public static int getParamsIndex(Class[] clsArr, Class<?> cls) {
        for (int i = 0; i < clsArr.length; i++) {
            if (clsArr[i].equals(cls)) {
                return i;
            }
        }
        return -1;
    }

    public static void replaceAllAppPkg(Object[] objArr) {
        if (objArr == null) {
            return;
        }
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            if (obj != null && (obj instanceof String)) {
                if (GBoxCore.get().isInstalled((String) obj, GActivityThread.getUserId())) {
                    objArr[i] = GBoxCore.getHostPkg();
                }
            }
        }
    }

    public static String replaceFirstAppPkg(Object[] objArr) {
        if (objArr == null) {
            return null;
        }
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            if (obj instanceof String) {
                String str = (String) obj;
                if (GBoxCore.get().isInstalled(str, GActivityThread.getUserId())) {
                    objArr[i] = GBoxCore.getHostPkg();
                    return str;
                }
            }
        }
        return null;
    }

    public static void replaceFirstUid(Object[] objArr) {
        if (objArr == null) {
            return;
        }
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            if ((obj instanceof Integer) && ((Integer) obj).intValue() == GActivityThread.getBUid()) {
                objArr[i] = Integer.valueOf(GBoxCore.getHostUid());
            }
        }
    }

    public static void replaceLastAppPkg(Object[] objArr) {
        int indexOfLast = ArrayUtils.indexOfLast(objArr, String.class);
        if (indexOfLast != -1) {
            if (GBoxCore.get().isInstalled((String) objArr[indexOfLast], GActivityThread.getUserId())) {
                objArr[indexOfLast] = GBoxCore.getHostPkg();
            }
        }
    }

    public static void replaceLastUid(Object[] objArr) {
        int indexOfLast = ArrayUtils.indexOfLast(objArr, Integer.class);
        if (indexOfLast == -1 || ((Integer) objArr[indexOfLast]).intValue() != GActivityThread.getBUid()) {
            return;
        }
        objArr[indexOfLast] = Integer.valueOf(GBoxCore.getHostUid());
    }

    public static String replaceSequenceAppPkg(Object[] objArr, int i) {
        int indexOf = ArrayUtils.indexOf(objArr, String.class, i);
        if (indexOf != -1) {
            String str = (String) objArr[indexOf];
            if (GBoxCore.get().isInstalled(str, GActivityThread.getUserId())) {
                objArr[indexOf] = GBoxCore.getHostPkg();
            }
            return str;
        }
        return null;
    }
}
