package com.gbox.utils.compat;

import black.android.content.pm.BRParceledListSlice;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.jar:com/gbox/utils/compat/ParceledListSliceCompat.class */
public class ParceledListSliceCompat {
    public static Object create(List<?> list) {
        Object _new = BRParceledListSlice.get()._new(list);
        if (_new != null) {
            return _new;
        }
        Object _new2 = BRParceledListSlice.get()._new();
        Iterator<?> it = list.iterator();
        while (it.hasNext()) {
            BRParceledListSlice.get(_new2).append(it.next());
        }
        BRParceledListSlice.get(_new2).setLastSlice(true);
        return _new2;
    }

    public static boolean isParceledListSlice(Object obj) {
        return obj != null && obj.getClass() == BRParceledListSlice.getRealClass();
    }

    public static boolean isReturnParceledListSlice(Method method) {
        return method != null && method.getReturnType() == BRParceledListSlice.getRealClass();
    }
}
