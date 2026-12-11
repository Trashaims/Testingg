package com.gbox.utils;

import java.util.List;
/* loaded from: classes.jar:com/gbox/utils/ShellUtils.class */
public class ShellUtils {
    public static final String COMMAND_EXIT = "exit\n";
    public static final String COMMAND_LINE_END = "\n";
    public static final String COMMAND_SH = "sh";
    public static final String COMMAND_SU = "su";

    /* loaded from: classes.jar:com/gbox/utils/ShellUtils$CommandResult.class */
    public static class CommandResult {
        public int result;
        public String successMsg;

        public CommandResult(int i) {
            this.result = i;
        }

        public CommandResult(int i, String str) {
            this.result = i;
            this.successMsg = str;
        }
    }

    private ShellUtils() {
        throw new AssertionError();
    }

    public static boolean checkRootPermission() {
        boolean z = true;
        if (execCommand("echo root", true, false).result != 0) {
            z = false;
        }
        return z;
    }

    public static CommandResult execCommand(String str, boolean z, boolean z2) {
        return execCommand(new String[]{str}, z, z2);
    }

    public static CommandResult execCommand(List<String> list, boolean z) {
        return execCommand(list == null ? null : (String[]) list.toArray(new String[0]), z, true);
    }

    public static CommandResult execCommand(List<String> list, boolean z, boolean z2) {
        return execCommand(list == null ? null : (String[]) list.toArray(new String[0]), z, z2);
    }

    public static CommandResult execCommand(String[] strArr, boolean z) {
        return execCommand(strArr, z, true);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:(5:5|6|(1:8)(1:116)|9|10)|(10:11|12|13|14|15|16|(4:19|(1:24)(2:21|22)|23|17)|25|26|27)|(14:47|48|49|50|51|(5:52|53|54|55|(1:57)(0))|31|(1:33)|35|(1:37)|38|(1:40)(1:44)|41|42)(1:29)|30|31|(0)|35|(0)|38|(0)(0)|41|42) */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x012a, code lost:
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x012b, code lost:
        r5.printStackTrace();
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01b1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x020f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0122 A[Catch: IOException -> 0x012a, TRY_ENTER, TRY_LEAVE, TryCatch #6 {IOException -> 0x012a, blocks: (B:46:0x0118, B:48:0x0122), top: B:112:0x0118 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01c1 A[Catch: IOException -> 0x01b9, TRY_ENTER, TRY_LEAVE, TryCatch #0 {IOException -> 0x01b9, blocks: (B:71:0x01b1, B:76:0x01c1), top: B:106:0x01b1 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0221 A[Catch: IOException -> 0x0217, TRY_ENTER, TRY_LEAVE, TryCatch #1 {IOException -> 0x0217, blocks: (B:92:0x020f, B:97:0x0221), top: B:108:0x020f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.gbox.utils.ShellUtils.CommandResult execCommand(java.lang.String[] r5, boolean r6, boolean r7) {
        /*
            Method dump skipped, instructions count: 580
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gbox.utils.ShellUtils.execCommand(java.lang.String[], boolean, boolean):com.gbox.utils.ShellUtils$CommandResult");
    }

    public static void execCommand(String str, boolean z) {
        execCommand(new String[]{str}, z, true);
    }
}
