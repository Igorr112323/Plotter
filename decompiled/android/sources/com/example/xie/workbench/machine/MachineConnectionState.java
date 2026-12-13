package com.example.xie.workbench.machine;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.core.app.NotificationCompat;
import com.example.xie.workbench.ModePreferences;
import com.example.xie.workbench.SessionLog;
import com.example.xie.workbench.machine.BoardParameter;
import com.example.xie.workbench.machine.MotionController;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: MachineConnectionState.kt */
@Metadata(m443d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b@\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010$\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0007\u0018\u00002\u00020\u0001B[\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u00122\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0017H\u0000¢\u0006\u0002\b&J\b\u0010'\u001a\u00020\u001eH\u0002J=\u00102\u001a\u00020\u001e2\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\u000e\b\u0002\u00107\u001a\b\u0012\u0004\u0012\u0002080\t2\u000e\b\u0002\u00109\u001a\b\u0012\u0004\u0012\u00020\u001e0\tH\u0000¢\u0006\u0002\b:J\u0015\u0010o\u001a\u00020\u00122\u0006\u0010p\u001a\u00020\u0017H\u0000¢\u0006\u0002\bqJ\u0015\u0010r\u001a\u00020\u001e2\u0006\u0010p\u001a\u00020\u0017H\u0000¢\u0006\u0002\bsJ\u0015\u0010u\u001a\u00020\u00122\u0006\u0010v\u001a\u00020\u0017H\u0000¢\u0006\u0002\bwJ\u0015\u0010x\u001a\u00020\u001e2\u0006\u0010v\u001a\u00020\u0017H\u0000¢\u0006\u0002\byJ\u0018\u0010\u008c\u0001\u001a\u00020\u001e2\u0007\u0010\u008d\u0001\u001a\u00020\u000eH\u0000¢\u0006\u0003\b\u008e\u0001J\u0007\u0010\u009e\u0001\u001a\u00020\u001eJ\u0007\u0010µ\u0001\u001a\u00020\u001eJ\u001e\u0010¶\u0001\u001a\u00020\u001e2\u0015\u0010·\u0001\u001a\u0010\u0012\u0005\u0012\u00030¹\u0001\u0012\u0004\u0012\u00020\u00170¸\u0001J\"\u0010º\u0001\u001a\u00020\u001e2\u0017\u0010·\u0001\u001a\u0012\u0012\u0005\u0012\u00030¹\u0001\u0012\u0004\u0012\u00020\u0017\u0018\u00010¸\u0001H\u0002J\u0013\u0010ï\u0001\u001a\u00020\u001e2\n\b\u0002\u0010ð\u0001\u001a\u00030¼\u0001J\u0012\u0010ñ\u0001\u001a\u00020\u001e2\t\b\u0002\u0010ò\u0001\u001a\u00020\u0012J\u0007\u0010ó\u0001\u001a\u00020\u001eJ\u001a\u0010ô\u0001\u001a\u00020\u001e2\u000f\u0010õ\u0001\u001a\n\u0012\u0005\u0012\u00030¼\u00010»\u0001H\u0002J$\u0010ö\u0001\u001a\u00020\u001e2\u000f\u0010õ\u0001\u001a\n\u0012\u0005\u0012\u00030¼\u00010»\u00012\b\u0010÷\u0001\u001a\u00030¹\u0001H\u0002J\"\u0010ø\u0001\u001a\u00020\u001e2\b\u0010ð\u0001\u001a\u00030¼\u00012\r\u0010ù\u0001\u001a\b\u0012\u0004\u0012\u00020\u001d0;H\u0002J\u001a\u0010ú\u0001\u001a\u00020\u001e2\u000f\u0010õ\u0001\u001a\n\u0012\u0005\u0012\u00030¼\u00010»\u0001H\u0002J\u001a\u0010û\u0001\u001a\u00020\u001e2\b\u0010ð\u0001\u001a\u00030¼\u00012\u0007\u0010ü\u0001\u001a\u00020\u0017J\u000f\u0010ý\u0001\u001a\u00020\u001e2\u0006\u0010c\u001a\u00020\u0012J\u0007\u0010þ\u0001\u001a\u00020\u001eJ\u0010\u0010ÿ\u0001\u001a\u00020\u001e2\u0007\u0010\u0080\u0002\u001a\u00020\u001dJ\t\u0010\u0081\u0002\u001a\u00020\u001eH\u0002J$\u0010\u0082\u0002\u001a\u00020\u001e2\b\u0010\u0083\u0002\u001a\u00030ì\u00012\b\u0010÷\u0001\u001a\u00030¹\u0001H\u0082@¢\u0006\u0003\u0010\u0084\u0002J\u001b\u0010\u0085\u0002\u001a\u00020\u001e2\u0007\u0010\u0080\u0002\u001a\u00020\u001d2\u0007\u0010\u0086\u0002\u001a\u00020\u0012H\u0002J\u001d\u0010\u0087\u0002\u001a\u00020\u001e2\b\u0010\u0083\u0002\u001a\u00030ì\u00012\b\u0010÷\u0001\u001a\u00030¹\u0001H\u0002J\u0012\u0010\u0088\u0002\u001a\u00020\u001e2\t\b\u0002\u0010ü\u0001\u001a\u00020\u0017J\u0007\u0010\u0089\u0002\u001a\u00020\u001eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001cX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R/\u0010*\u001a\u0004\u0018\u00010)2\b\u0010(\u001a\u0004\u0018\u00010)8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u000e\u00101\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R7\u0010<\u001a\b\u0012\u0004\u0012\u00020\u001d0;2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001d0;8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bA\u00100\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R/\u0010B\u001a\u0004\u0018\u00010\u001d2\b\u0010(\u001a\u0004\u0018\u00010\u001d8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bG\u00100\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR/\u0010I\u001a\u0004\u0018\u00010H2\b\u0010(\u001a\u0004\u0018\u00010H8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bN\u00100\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR7\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00170;2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00170;8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bR\u00100\u001a\u0004\bP\u0010>\"\u0004\bQ\u0010@R+\u0010S\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00128B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bX\u00100\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR+\u0010Y\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00128F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\\\u00100\u001a\u0004\bZ\u0010U\"\u0004\b[\u0010WR+\u0010]\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00128F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b`\u00100\u001a\u0004\b^\u0010U\"\u0004\b_\u0010WR\u0014\u0010a\u001a\b\u0012\u0004\u0012\u00020\u00120bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010c\u001a\u00020\u00128@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bd\u0010UR\u0016\u0010e\u001a\u0004\u0018\u00010\u00178@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bf\u0010gR+\u0010h\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00128B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bk\u00100\u001a\u0004\bi\u0010U\"\u0004\bj\u0010WR\u000e\u0010l\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010m\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010n\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010t\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010z\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b{\u0010gR\u0011\u0010|\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b}\u0010UR-\u0010~\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00128F@BX\u0086\u008e\u0002¢\u0006\u0014\n\u0005\b\u0081\u0001\u00100\u001a\u0004\b\u007f\u0010U\"\u0005\b\u0080\u0001\u0010WR4\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u00172\b\u0010(\u001a\u0004\u0018\u00010\u00178F@BX\u0086\u008e\u0002¢\u0006\u0016\n\u0005\b\u0086\u0001\u00100\u001a\u0005\b\u0083\u0001\u0010g\"\u0006\b\u0084\u0001\u0010\u0085\u0001R/\u0010\u0087\u0001\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00128F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u008a\u0001\u00100\u001a\u0005\b\u0088\u0001\u0010U\"\u0005\b\u0089\u0001\u0010WR\u0011\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R/\u0010\u008f\u0001\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00128F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0092\u0001\u00100\u001a\u0005\b\u0090\u0001\u0010U\"\u0005\b\u0091\u0001\u0010WR4\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u00172\b\u0010(\u001a\u0004\u0018\u00010\u00178F@BX\u0086\u008e\u0002¢\u0006\u0016\n\u0005\b\u0096\u0001\u00100\u001a\u0005\b\u0094\u0001\u0010g\"\u0006\b\u0095\u0001\u0010\u0085\u0001R/\u0010\u0097\u0001\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00128F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u009a\u0001\u00100\u001a\u0005\b\u0098\u0001\u0010U\"\u0005\b\u0099\u0001\u0010WR\u0011\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u009c\u0001\u001a\u00020\u00128F¢\u0006\u0007\u001a\u0005\b\u009d\u0001\u0010UR/\u0010\u009f\u0001\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00128F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b¢\u0001\u00100\u001a\u0005\b \u0001\u0010U\"\u0005\b¡\u0001\u0010WR=\u0010¤\u0001\u001a\t\u0012\u0005\u0012\u00030£\u00010;2\r\u0010(\u001a\t\u0012\u0005\u0012\u00030£\u00010;8F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b§\u0001\u00100\u001a\u0005\b¥\u0001\u0010>\"\u0005\b¦\u0001\u0010@R4\u0010¨\u0001\u001a\u0004\u0018\u00010\u00172\b\u0010(\u001a\u0004\u0018\u00010\u00178F@BX\u0086\u008e\u0002¢\u0006\u0016\n\u0005\b«\u0001\u00100\u001a\u0005\b©\u0001\u0010g\"\u0006\bª\u0001\u0010\u0085\u0001R/\u0010¬\u0001\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00128F@BX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b¯\u0001\u00100\u001a\u0005\b\u00ad\u0001\u0010U\"\u0005\b®\u0001\u0010WR\u0011\u0010°\u0001\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010±\u0001\u001a\u00020\u00128F¢\u0006\u0007\u001a\u0005\b²\u0001\u0010UR\u0013\u0010³\u0001\u001a\u00020\u00128F¢\u0006\u0007\u001a\u0005\b´\u0001\u0010URA\u0010½\u0001\u001a\n\u0012\u0005\u0012\u00030¼\u00010»\u00012\u000e\u0010(\u001a\n\u0012\u0005\u0012\u00030¼\u00010»\u00018F@BX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\bÂ\u0001\u00100\u001a\u0006\b¾\u0001\u0010¿\u0001\"\u0006\bÀ\u0001\u0010Á\u0001R\u0013\u0010Ã\u0001\u001a\u00020\u00128F¢\u0006\u0007\u001a\u0005\bÄ\u0001\u0010URA\u0010Å\u0001\u001a\n\u0012\u0005\u0012\u00030¼\u00010»\u00012\u000e\u0010(\u001a\n\u0012\u0005\u0012\u00030¼\u00010»\u00018F@BX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\bÈ\u0001\u00100\u001a\u0006\bÆ\u0001\u0010¿\u0001\"\u0006\bÇ\u0001\u0010Á\u0001R\u0017\u0010É\u0001\u001a\u0005\u0018\u00010¼\u00018F¢\u0006\b\u001a\u0006\bÊ\u0001\u0010Ë\u0001R7\u0010Ì\u0001\u001a\u0005\u0018\u00010¼\u00012\t\u0010(\u001a\u0005\u0018\u00010¼\u00018F@BX\u0086\u008e\u0002¢\u0006\u0017\n\u0005\bÐ\u0001\u00100\u001a\u0006\bÍ\u0001\u0010Ë\u0001\"\u0006\bÎ\u0001\u0010Ï\u0001R4\u0010Ñ\u0001\u001a\u0004\u0018\u00010\u00172\b\u0010(\u001a\u0004\u0018\u00010\u00178F@BX\u0086\u008e\u0002¢\u0006\u0016\n\u0005\bÔ\u0001\u00100\u001a\u0005\bÒ\u0001\u0010g\"\u0006\bÓ\u0001\u0010\u0085\u0001R0\u0010Õ\u0001\u001a\u00020\u00172\u0006\u0010(\u001a\u00020\u00178F@BX\u0086\u008e\u0002¢\u0006\u0016\n\u0005\bØ\u0001\u00100\u001a\u0005\bÖ\u0001\u0010g\"\u0006\b×\u0001\u0010\u0085\u0001R\u0013\u0010Ù\u0001\u001a\u00020\u00128F¢\u0006\u0007\u001a\u0005\bÚ\u0001\u0010UR\u0013\u0010Û\u0001\u001a\u00020\u00128F¢\u0006\u0007\u001a\u0005\bÜ\u0001\u0010UR\u0013\u0010Ý\u0001\u001a\u00020\u00128F¢\u0006\u0007\u001a\u0005\bÞ\u0001\u0010UR\u0013\u0010ß\u0001\u001a\u00020\u00128F¢\u0006\u0007\u001a\u0005\bà\u0001\u0010UR\u0013\u0010á\u0001\u001a\u00020\u00178F¢\u0006\u0007\u001a\u0005\bâ\u0001\u0010gR\u0013\u0010ã\u0001\u001a\u00020\u00128F¢\u0006\u0007\u001a\u0005\bä\u0001\u0010UR\u0013\u0010å\u0001\u001a\u00020\u00178F¢\u0006\u0007\u001a\u0005\bæ\u0001\u0010gR\u0011\u0010ç\u0001\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010è\u0001\u001a\u0010\u0012\u0005\u0012\u00030¼\u0001\u0012\u0004\u0012\u00020\u00150é\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010ê\u0001\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010ë\u0001\u001a\u0005\u0018\u00010ì\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010í\u0001\u001a\u00030¹\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010î\u0001\u001a\u00030¹\u0001X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u008a\u0002"}, m444d2 = {"Lcom/example/xie/workbench/machine/MachineConnectionState;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "backend", "Lcom/example/xie/workbench/machine/UsbBackend;", "sessionLog", "Lcom/example/xie/workbench/SessionLog;", "coordinates", "Lkotlin/Function0;", "Lcom/example/xie/workbench/machine/CoordinateConfig;", "speedSettings", "Lcom/example/xie/workbench/machine/MotionSettings;", "modeSettings", "Lcom/example/xie/workbench/ModePreferences;", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lcom/example/xie/workbench/machine/UsbBackend;Lcom/example/xie/workbench/SessionLog;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "autoEnabled", "", "autoSuppressed", "autoJob", "Lkotlinx/coroutines/Job;", "preferredDevice", "", "autoAttempts", "", "automaticAttempt", "onConnectedDevice", "Lkotlin/Function1;", "Lcom/example/xie/workbench/machine/UsbPortInfo;", "", "getOnConnectedDevice$app", "()Lkotlin/jvm/functions/Function1;", "setOnConnectedDevice$app", "(Lkotlin/jvm/functions/Function1;)V", "configureAutomaticConnection", "enabled", "preferred", "configureAutomaticConnection$app", "startAutomaticConnection", "<set-?>", "Lcom/example/xie/workbench/machine/MotionController;", "motion", "getMotion", "()Lcom/example/xie/workbench/machine/MotionController;", "setMotion", "(Lcom/example/xie/workbench/machine/MotionController;)V", "motion$delegate", "Landroidx/compose/runtime/MutableState;", "closeRequested", "enableMotion", "store", "Lcom/example/xie/workbench/machine/MotionJobStore;", "authority", "Lcom/example/xie/workbench/machine/MotionAuthority;", "completionOptions", "Lcom/example/xie/workbench/machine/MotionController$CompletionOptions;", "playCompletionSound", "enableMotion$app", "", "ports", "getPorts", "()Ljava/util/List;", "setPorts", "(Ljava/util/List;)V", "ports$delegate", "selected", "getSelected", "()Lcom/example/xie/workbench/machine/UsbPortInfo;", "setSelected", "(Lcom/example/xie/workbench/machine/UsbPortInfo;)V", "selected$delegate", "Lcom/example/xie/workbench/machine/GrblStatus;", NotificationCompat.CATEGORY_STATUS, "getStatus", "()Lcom/example/xie/workbench/machine/GrblStatus;", "setStatus", "(Lcom/example/xie/workbench/machine/GrblStatus;)V", "status$delegate", "firmware", "getFirmware", "setFirmware", "firmware$delegate", "connectionBusy", "getConnectionBusy", "()Z", "setConnectionBusy", "(Z)V", "connectionBusy$delegate", "awaitingBluetoothPairing", "getAwaitingBluetoothPairing", "setAwaitingBluetoothPairing", "awaitingBluetoothPairing$delegate", "waitingForForeground", "getWaitingForForeground", "setWaitingForForeground", "waitingForForeground$delegate", "foreground", "Lkotlinx/coroutines/flow/MutableStateFlow;", "isForeground", "isForeground$app", "connectionIdentity", "getConnectionIdentity$app", "()Ljava/lang/String;", "inspectionReady", "getInspectionReady", "setInspectionReady", "inspectionReady$delegate", "inspectionRejected", "retainedBluetooth", "resumeBluetoothPort", "retainBluetoothConnection", "key", "retainBluetoothConnection$app", "releaseBluetoothConnection", "releaseBluetoothConnection$app", "backgroundJobId", "retainForBackground", "jobId", "retainForBackground$app", "releaseBackground", "releaseBackground$app", "connectionStatusLabel", "getConnectionStatusLabel", "busy", "getBusy", "modeBusy", "getModeBusy", "setModeBusy", "modeBusy$delegate", "modeMessage", "getModeMessage", "setModeMessage", "(Ljava/lang/String;)V", "modeMessage$delegate", "modeError", "getModeError", "setModeError", "modeError$delegate", "modeJob", "applyModeSettings", "settings", "applyModeSettings$app", "alarmBusy", "getAlarmBusy", "setAlarmBusy", "alarmBusy$delegate", "alarmMessage", "getAlarmMessage", "setAlarmMessage", "alarmMessage$delegate", "alarmError", "getAlarmError", "setAlarmError", "alarmError$delegate", "alarmJob", "canUnlockAlarm", "getCanUnlockAlarm", "unlockAlarm", "boardBusy", "getBoardBusy", "setBoardBusy", "boardBusy$delegate", "Lcom/example/xie/workbench/machine/BoardParameter;", "boardParameters", "getBoardParameters", "setBoardParameters", "boardParameters$delegate", "boardMessage", "getBoardMessage", "setBoardMessage", "boardMessage$delegate", "boardError", "getBoardError", "setBoardError", "boardError$delegate", "boardJob", "canReadBoardParameters", "getCanReadBoardParameters", "canSaveBoardParameters", "getCanSaveBoardParameters", "readBoardParameters", "saveBoardParameters", "edited", "", "", "operateBoardParameters", "", "Lcom/example/xie/workbench/machine/DeviceTransport;", "searchedTransports", "getSearchedTransports", "()Ljava/util/Set;", "setSearchedTransports", "(Ljava/util/Set;)V", "searchedTransports$delegate", "searched", "getSearched", "searchingTransports", "getSearchingTransports", "setSearchingTransports", "searchingTransports$delegate", "searchingTransport", "getSearchingTransport", "()Lcom/example/xie/workbench/machine/DeviceTransport;", "errorTransport", "getErrorTransport", "setErrorTransport", "(Lcom/example/xie/workbench/machine/DeviceTransport;)V", "errorTransport$delegate", "error", "getError", "setError", "error$delegate", "message", "getMessage", "setMessage", "message$delegate", "hostSupported", "getHostSupported", "bluetoothSupported", "getBluetoothSupported", "bluetoothEnabled", "getBluetoothEnabled", "connected", "getConnected", "protocolLabel", "getProtocolLabel", "protocolSupportsRealtimeControl", "getProtocolSupportsRealtimeControl", "authorizationMessage", "getAuthorizationMessage", "operation", "searchJobs", "", "poller", "gateway", "Lcom/example/xie/workbench/machine/GrblReadGateway;", "generation", "searchGeneration", "search", NotificationCompat.CATEGORY_TRANSPORT, "searchAll", "includeBluetooth", "continueBluetoothSearch", "startSearch", "transports", "launchSearches", "session", "replacePorts", "found", "replacePortsForSearch", "reportConnectionError", "reason", "onForegroundChanged", "cancelSearch", "connect", "port", "confirmRetainedConnection", "inspectConnection", "reader", "(Lcom/example/xie/workbench/machine/GrblReadGateway;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "connectPort", "automatic", "startPolling", "disconnect", "close", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class MachineConnectionState {
    public static final int $stable = 8;

    /* renamed from: alarmBusy$delegate, reason: from kotlin metadata */
    private final MutableState alarmBusy;

    /* renamed from: alarmError$delegate, reason: from kotlin metadata */
    private final MutableState alarmError;
    private Job alarmJob;

    /* renamed from: alarmMessage$delegate, reason: from kotlin metadata */
    private final MutableState alarmMessage;
    private final Set<String> autoAttempts;
    private boolean autoEnabled;
    private Job autoJob;
    private boolean autoSuppressed;
    private boolean automaticAttempt;

    /* renamed from: awaitingBluetoothPairing$delegate, reason: from kotlin metadata */
    private final MutableState awaitingBluetoothPairing;
    private final UsbBackend backend;
    private String backgroundJobId;

    /* renamed from: boardBusy$delegate, reason: from kotlin metadata */
    private final MutableState boardBusy;

    /* renamed from: boardError$delegate, reason: from kotlin metadata */
    private final MutableState boardError;
    private Job boardJob;

    /* renamed from: boardMessage$delegate, reason: from kotlin metadata */
    private final MutableState boardMessage;

    /* renamed from: boardParameters$delegate, reason: from kotlin metadata */
    private final MutableState boardParameters;
    private boolean closeRequested;

    /* renamed from: connectionBusy$delegate, reason: from kotlin metadata */
    private final MutableState connectionBusy;
    private final Function0<CoordinateConfig> coordinates;

    /* renamed from: error$delegate, reason: from kotlin metadata */
    private final MutableState error;

    /* renamed from: errorTransport$delegate, reason: from kotlin metadata */
    private final MutableState errorTransport;

    /* renamed from: firmware$delegate, reason: from kotlin metadata */
    private final MutableState firmware;
    private final MutableStateFlow<Boolean> foreground;
    private GrblReadGateway gateway;
    private volatile int generation;

    /* renamed from: inspectionReady$delegate, reason: from kotlin metadata */
    private final MutableState inspectionReady;
    private boolean inspectionRejected;

    /* renamed from: message$delegate, reason: from kotlin metadata */
    private final MutableState message;

    /* renamed from: modeBusy$delegate, reason: from kotlin metadata */
    private final MutableState modeBusy;

    /* renamed from: modeError$delegate, reason: from kotlin metadata */
    private final MutableState modeError;
    private Job modeJob;

    /* renamed from: modeMessage$delegate, reason: from kotlin metadata */
    private final MutableState modeMessage;
    private final Function0<ModePreferences> modeSettings;

    /* renamed from: motion$delegate, reason: from kotlin metadata */
    private final MutableState motion;
    private Function1<? super UsbPortInfo, Unit> onConnectedDevice;
    private Job operation;
    private Job poller;

    /* renamed from: ports$delegate, reason: from kotlin metadata */
    private final MutableState ports;
    private String preferredDevice;
    private UsbPortInfo resumeBluetoothPort;
    private String retainedBluetooth;
    private final CoroutineScope scope;
    private volatile int searchGeneration;
    private final Map<DeviceTransport, Job> searchJobs;

    /* renamed from: searchedTransports$delegate, reason: from kotlin metadata */
    private final MutableState searchedTransports;

    /* renamed from: searchingTransports$delegate, reason: from kotlin metadata */
    private final MutableState searchingTransports;

    /* renamed from: selected$delegate, reason: from kotlin metadata */
    private final MutableState selected;
    private final SessionLog sessionLog;
    private final Function0<MotionSettings> speedSettings;

    /* renamed from: status$delegate, reason: from kotlin metadata */
    private final MutableState status;

    /* renamed from: waitingForForeground$delegate, reason: from kotlin metadata */
    private final MutableState waitingForForeground;

    public MachineConnectionState(CoroutineScope scope, UsbBackend backend, SessionLog sessionLog, Function0<CoordinateConfig> function0, Function0<MotionSettings> function02, Function0<ModePreferences> function03) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(backend, "backend");
        this.scope = scope;
        this.backend = backend;
        this.sessionLog = sessionLog;
        this.coordinates = function0;
        this.speedSettings = function02;
        this.modeSettings = function03;
        this.autoAttempts = new LinkedHashSet();
        this.motion = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.ports = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
        this.selected = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.status = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.firmware = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
        this.connectionBusy = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.awaitingBluetoothPairing = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.waitingForForeground = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.foreground = StateFlowKt.MutableStateFlow(true);
        this.inspectionReady = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.modeBusy = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.modeMessage = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.modeError = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.alarmBusy = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.alarmMessage = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.alarmError = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.boardBusy = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.boardParameters = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.emptyList(), null, 2, null);
        this.boardMessage = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.boardError = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.searchedTransports = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), null, 2, null);
        this.searchingTransports = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), null, 2, null);
        this.errorTransport = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.error = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this.message = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("用USB/OTG连接写字机，再搜索实际串口", null, 2, null);
        this.searchJobs = new LinkedHashMap();
        backend.setOnDetached(new Function1() { // from class: com.example.xie.workbench.machine.MachineConnectionState$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MachineConnectionState._init_$lambda$4(MachineConnectionState.this, ((Integer) obj).intValue());
            }
        });
    }

    public /* synthetic */ MachineConnectionState(CoroutineScope coroutineScope, UsbBackend usbBackend, SessionLog sessionLog, Function0 function0, Function0 function02, Function0 function03, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, usbBackend, (i & 4) != 0 ? null : sessionLog, (i & 8) != 0 ? null : function0, (i & 16) != 0 ? null : function02, (i & 32) != 0 ? null : function03);
    }

    public final Function1<UsbPortInfo, Unit> getOnConnectedDevice$app() {
        return this.onConnectedDevice;
    }

    public final void setOnConnectedDevice$app(Function1<? super UsbPortInfo, Unit> function1) {
        this.onConnectedDevice = function1;
    }

    public static /* synthetic */ void configureAutomaticConnection$app$default(MachineConnectionState machineConnectionState, boolean z, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        machineConnectionState.configureAutomaticConnection$app(z, str);
    }

    public final void configureAutomaticConnection$app(boolean enabled, String preferred) {
        this.preferredDevice = preferred;
        if (this.autoEnabled == enabled) {
            return;
        }
        this.autoEnabled = enabled;
        this.autoSuppressed = false;
        this.autoAttempts.clear();
        Job job = this.autoJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.autoJob = null;
        if (!enabled && this.automaticAttempt && !getConnected()) {
            disconnect("自动连接已关闭");
        }
        if (enabled) {
            startAutomaticConnection();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startAutomaticConnection() {
        Job launch$default;
        Job job = this.autoJob;
        if ((job == null || !job.isActive()) && this.autoEnabled && this.foreground.getValue().booleanValue() && !this.closeRequested) {
            launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new MachineConnectionState$startAutomaticConnection$1(this, null), 3, null);
            this.autoJob = launch$default;
        }
    }

    private final void setMotion(MotionController motionController) {
        this.motion.setValue(motionController);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final MotionController getMotion() {
        return (MotionController) this.motion.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void enableMotion$app$default(MachineConnectionState machineConnectionState, MotionJobStore motionJobStore, MotionAuthority motionAuthority, Function0 function0, Function0 function02, int i, Object obj) {
        if ((i & 4) != 0) {
            function0 = new Function0() { // from class: com.example.xie.workbench.machine.MachineConnectionState$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MachineConnectionState.enableMotion$lambda$0();
                }
            };
        }
        if ((i & 8) != 0) {
            function02 = new Function0() { // from class: com.example.xie.workbench.machine.MachineConnectionState$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit unit;
                    unit = Unit.INSTANCE;
                    return unit;
                }
            };
        }
        machineConnectionState.enableMotion$app(motionJobStore, motionAuthority, function0, function02);
    }

    static final MotionController.CompletionOptions enableMotion$lambda$0() {
        boolean z = false;
        return new MotionController.CompletionOptions(z, z, 3, null);
    }

    public final void enableMotion$app(MotionJobStore store, MotionAuthority authority, Function0<MotionController.CompletionOptions> completionOptions, Function0<Unit> playCompletionSound) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(authority, "authority");
        Intrinsics.checkNotNullParameter(completionOptions, "completionOptions");
        Intrinsics.checkNotNullParameter(playCompletionSound, "playCompletionSound");
        if (getMotion() != null) {
            return;
        }
        setMotion(new MotionController(this.scope, store, authority, new MachineConnectionState$enableMotion$3(this), this.sessionLog, completionOptions, playCompletionSound, this.coordinates, this.speedSettings, this.modeSettings));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPorts(List<UsbPortInfo> list) {
        this.ports.setValue(list);
    }

    public final List<UsbPortInfo> getPorts() {
        return (List) this.ports.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSelected(UsbPortInfo usbPortInfo) {
        this.selected.setValue(usbPortInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final UsbPortInfo getSelected() {
        return (UsbPortInfo) this.selected.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setStatus(GrblStatus grblStatus) {
        this.status.setValue(grblStatus);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final GrblStatus getStatus() {
        return (GrblStatus) this.status.getValue();
    }

    private final void setFirmware(List<String> list) {
        this.firmware.setValue(list);
    }

    public final List<String> getFirmware() {
        return (List) this.firmware.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean getConnectionBusy() {
        return ((Boolean) this.connectionBusy.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setConnectionBusy(boolean z) {
        this.connectionBusy.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAwaitingBluetoothPairing(boolean z) {
        this.awaitingBluetoothPairing.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getAwaitingBluetoothPairing() {
        return ((Boolean) this.awaitingBluetoothPairing.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setWaitingForForeground(boolean z) {
        this.waitingForForeground.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getWaitingForForeground() {
        return ((Boolean) this.waitingForForeground.getValue()).booleanValue();
    }

    public final boolean isForeground$app() {
        return this.foreground.getValue().booleanValue();
    }

    public final String getConnectionIdentity$app() {
        if (!getConnected()) {
            return null;
        }
        int i = this.generation;
        UsbPortInfo selected = getSelected();
        Intrinsics.checkNotNull(selected);
        return i + ":" + selected.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getInspectionReady() {
        return ((Boolean) this.inspectionReady.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setInspectionReady(boolean z) {
        this.inspectionReady.setValue(Boolean.valueOf(z));
    }

    public final boolean retainBluetoothConnection$app(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!Intrinsics.areEqual(getConnectionIdentity$app(), key)) {
            return false;
        }
        UsbPortInfo selected = getSelected();
        if ((selected != null ? selected.getTransport() : null) != DeviceTransport.BLUETOOTH) {
            return false;
        }
        this.retainedBluetooth = key;
        return true;
    }

    public final void releaseBluetoothConnection$app(String key) {
        MotionController motion;
        MotionController motion2;
        Intrinsics.checkNotNullParameter(key, "key");
        if (Intrinsics.areEqual(this.retainedBluetooth, key)) {
            this.retainedBluetooth = null;
            SessionLog sessionLog = this.sessionLog;
            if (sessionLog != null) {
                sessionLog.record("蓝牙保持", "连接保持服务已停止；保留现有连接，返回前台后重新建立保持服务");
            }
            if (this.foreground.getValue().booleanValue() || this.backgroundJobId != null || (motion = getMotion()) == null || !motion.getExecuting$app() || (motion2 = getMotion()) == null) {
                return;
            }
            MotionController.abort$default(motion2, "后台连接服务已停止，当前任务无法继续", false, false, 6, null);
        }
    }

    public final boolean retainForBackground$app(String jobId) {
        MotionController motion;
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        if (!getConnected()) {
            return false;
        }
        MotionController motion2 = getMotion();
        if (!Intrinsics.areEqual(motion2 != null ? motion2.getActiveJobId$app() : null, jobId) || (motion = getMotion()) == null || !motion.getCanRunInBackground()) {
            return false;
        }
        this.backgroundJobId = jobId;
        return true;
    }

    public final void releaseBackground$app(String jobId) {
        Intrinsics.checkNotNullParameter(jobId, "jobId");
        if (Intrinsics.areEqual(this.backgroundJobId, jobId)) {
            this.backgroundJobId = null;
            if (this.foreground.getValue().booleanValue() || Intrinsics.areEqual(this.retainedBluetooth, getConnectionIdentity$app())) {
                return;
            }
            MotionController motion = getMotion();
            disconnect((motion == null || !motion.getBusy()) ? "后台任务已结束" : "后台服务已停止，任务中断");
        }
    }

    public final String getConnectionStatusLabel() {
        return (getConnected() && getConnectionBusy()) ? "连接状态：正在确认机器状态…" : getWaitingForForeground() ? "连接状态：等待返回软件" : getAwaitingBluetoothPairing() ? "连接状态：请确认系统配对" : (!getConnected() || getConnectionBusy()) ? "连接状态：连接中…" : "连接状态：已连接";
    }

    public final boolean getBusy() {
        return getConnectionBusy() || getBoardBusy() || getAlarmBusy() || getModeBusy() || !getSearchingTransports().isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setModeBusy(boolean z) {
        this.modeBusy.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getModeBusy() {
        return ((Boolean) this.modeBusy.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setModeMessage(String str) {
        this.modeMessage.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getModeMessage() {
        return (String) this.modeMessage.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setModeError(boolean z) {
        this.modeError.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getModeError() {
        return ((Boolean) this.modeError.getValue()).booleanValue();
    }

    public final void applyModeSettings$app(ModePreferences settings) {
        GrblReadGateway grblReadGateway;
        Job launch$default;
        Intrinsics.checkNotNullParameter(settings, "settings");
        if (!getConnected()) {
            setModeError(false);
            setModeMessage("已保存，设备操作时同步");
            return;
        }
        if (getBusy()) {
            return;
        }
        MotionController motion = getMotion();
        if ((motion == null || !motion.getBusy()) && (grblReadGateway = this.gateway) != null) {
            int i = this.generation;
            setModeBusy(true);
            setModeError(false);
            setModeMessage("正在同步主板…");
            launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new MachineConnectionState$applyModeSettings$1(this, grblReadGateway, settings, i, null), 3, null);
            this.modeJob = launch$default;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAlarmBusy(boolean z) {
        this.alarmBusy.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getAlarmBusy() {
        return ((Boolean) this.alarmBusy.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAlarmMessage(String str) {
        this.alarmMessage.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getAlarmMessage() {
        return (String) this.alarmMessage.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAlarmError(boolean z) {
        this.alarmError.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getAlarmError() {
        return ((Boolean) this.alarmError.getValue()).booleanValue();
    }

    public final boolean getCanUnlockAlarm() {
        MotionController motion;
        MotionController motion2;
        if (getConnected() && !getBusy() && (((motion = getMotion()) == null || !motion.getBusy()) && ((motion2 = getMotion()) == null || !motion2.getConfiguring()))) {
            List listOf = CollectionsKt.listOf((Object[]) new String[]{"Idle", "Alarm"});
            GrblStatus status = getStatus();
            if (CollectionsKt.contains(listOf, status != null ? status.getState() : null)) {
                GrblReadGateway grblReadGateway = this.gateway;
                if ((grblReadGateway != null ? grblReadGateway.getDialect() : null) == ControllerDialect.GRBL) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void unlockAlarm() {
        GrblReadGateway grblReadGateway;
        Job launch$default;
        if (getCanUnlockAlarm() && (grblReadGateway = this.gateway) != null) {
            int i = this.generation;
            setAlarmBusy(true);
            setAlarmMessage(null);
            setAlarmError(false);
            SessionLog sessionLog = this.sessionLog;
            if (sessionLog != null) {
                sessionLog.record("解除警报", "点击解除警报");
            }
            launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new MachineConnectionState$unlockAlarm$1(this, grblReadGateway, i, null), 3, null);
            this.alarmJob = launch$default;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setBoardBusy(boolean z) {
        this.boardBusy.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getBoardBusy() {
        return ((Boolean) this.boardBusy.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setBoardParameters(List<BoardParameter> list) {
        this.boardParameters.setValue(list);
    }

    public final List<BoardParameter> getBoardParameters() {
        return (List) this.boardParameters.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setBoardMessage(String str) {
        this.boardMessage.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getBoardMessage() {
        return (String) this.boardMessage.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setBoardError(boolean z) {
        this.boardError.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getBoardError() {
        return ((Boolean) this.boardError.getValue()).booleanValue();
    }

    public final boolean getCanReadBoardParameters() {
        if (!getConnected() || getBusy()) {
            return false;
        }
        MotionController motion = getMotion();
        if (motion != null && motion.getBusy()) {
            return false;
        }
        MotionController motion2 = getMotion();
        return motion2 == null || !motion2.getConfiguring();
    }

    public final boolean getCanSaveBoardParameters() {
        MotionController motion;
        if (!getCanReadBoardParameters()) {
            return false;
        }
        MotionController motion2 = getMotion();
        return motion2 == null || !motion2.getManualMode() || ((motion = getMotion()) != null && motion.getManualPenRaised());
    }

    public final void readBoardParameters() {
        operateBoardParameters(null);
    }

    public final void saveBoardParameters(Map<Integer, String> edited) {
        Intrinsics.checkNotNullParameter(edited, "edited");
        operateBoardParameters(MapsKt.toMap(edited));
    }

    private final void operateBoardParameters(final Map<Integer, String> edited) {
        GrblReadGateway grblReadGateway;
        Job launch$default;
        String str;
        if (getCanReadBoardParameters()) {
            if (edited != null && !getCanSaveBoardParameters()) {
                setBoardError(true);
                setBoardMessage("请先抬笔，再保存主板参数");
                return;
            }
            if ((edited == null || !getBoardParameters().isEmpty()) && (grblReadGateway = this.gateway) != null) {
                int i = this.generation;
                List list = CollectionsKt.toList(getBoardParameters());
                setBoardBusy(true);
                setBoardError(false);
                setBoardMessage(edited == null ? "读取中…" : "保存中…");
                if (edited == null) {
                    setBoardParameters(CollectionsKt.emptyList());
                }
                SessionLog sessionLog = this.sessionLog;
                if (sessionLog != null) {
                    if (edited == null) {
                        str = "读取参数";
                    } else {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : list) {
                            BoardParameter boardParameter = (BoardParameter) obj;
                            BoardParameter.Companion companion = BoardParameter.INSTANCE;
                            String str2 = edited.get(Integer.valueOf(boardParameter.getNumber()));
                            if (str2 == null) {
                                str2 = boardParameter.getValue();
                            }
                            if (!companion.sameValue(str2, boardParameter.getValue())) {
                                arrayList.add(obj);
                            }
                        }
                        str = "保存修改：" + CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.machine.MachineConnectionState$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return MachineConnectionState.operateBoardParameters$lambda$3(edited, (BoardParameter) obj2);
                            }
                        }, 31, null);
                    }
                    sessionLog.record("主板参数", str);
                }
                launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new MachineConnectionState$operateBoardParameters$3(this, grblReadGateway, edited, list, i, null), 3, null);
                this.boardJob = launch$default;
            }
        }
    }

    static final CharSequence operateBoardParameters$lambda$3(Map map, BoardParameter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKey() + "=" + it.getValue() + " → " + map.get(Integer.valueOf(it.getNumber()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSearchedTransports(Set<? extends DeviceTransport> set) {
        this.searchedTransports.setValue(set);
    }

    public final Set<DeviceTransport> getSearchedTransports() {
        return (Set) this.searchedTransports.getValue();
    }

    public final boolean getSearched() {
        return getSearchedTransports().contains(DeviceTransport.USB);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSearchingTransports(Set<? extends DeviceTransport> set) {
        this.searchingTransports.setValue(set);
    }

    public final Set<DeviceTransport> getSearchingTransports() {
        return (Set) this.searchingTransports.getValue();
    }

    public final DeviceTransport getSearchingTransport() {
        return (DeviceTransport) CollectionsKt.singleOrNull(getSearchingTransports());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setErrorTransport(DeviceTransport deviceTransport) {
        this.errorTransport.setValue(deviceTransport);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final DeviceTransport getErrorTransport() {
        return (DeviceTransport) this.errorTransport.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setError(String str) {
        this.error.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getError() {
        return (String) this.error.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setMessage(String str) {
        this.message.setValue(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getMessage() {
        return (String) this.message.getValue();
    }

    public final boolean getHostSupported() {
        return this.backend.getHostSupported();
    }

    public final boolean getBluetoothSupported() {
        return this.backend.getBluetoothSupported();
    }

    public final boolean getBluetoothEnabled() {
        return this.backend.getBluetoothEnabled();
    }

    public final boolean getConnected() {
        return (getSelected() == null || getStatus() == null || this.gateway == null) ? false : true;
    }

    public final String getProtocolLabel() {
        ControllerDialect dialect;
        String label;
        GrblReadGateway grblReadGateway = this.gateway;
        return (grblReadGateway == null || (dialect = grblReadGateway.getDialect()) == null || (label = dialect.getLabel()) == null) ? "GRBL" : label;
    }

    public final boolean getProtocolSupportsRealtimeControl() {
        ControllerDialect dialect;
        GrblReadGateway grblReadGateway = this.gateway;
        if (grblReadGateway == null || (dialect = grblReadGateway.getDialect()) == null) {
            return true;
        }
        return dialect.getSupportsRealtimeControl();
    }

    public final String getAuthorizationMessage() {
        return getMotion() == null ? "真实运动未开放：请先配置机器控制。USB访问许可或登录成功均不能代替任务校验。" : "正式操作需登录并校验完整任务；固定内容试写仅支持笔。激光加工需GRBL控制器，停止或断线后不自动续写。";
    }

    static final Unit _init_$lambda$4(MachineConnectionState machineConnectionState, int i) {
        BuildersKt__Builders_commonKt.launch$default(machineConnectionState.scope, null, null, new MachineConnectionState$1$1(machineConnectionState, i, null), 3, null);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void search$default(MachineConnectionState machineConnectionState, DeviceTransport deviceTransport, int i, Object obj) {
        if ((i & 1) != 0) {
            deviceTransport = DeviceTransport.USB;
        }
        machineConnectionState.search(deviceTransport);
    }

    public final void search(DeviceTransport transport) {
        Intrinsics.checkNotNullParameter(transport, "transport");
        startSearch(SetsKt.setOf(transport));
    }

    public static /* synthetic */ void searchAll$default(MachineConnectionState machineConnectionState, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        machineConnectionState.searchAll(z);
    }

    public final void searchAll(boolean includeBluetooth) {
        Set createSetBuilder = SetsKt.createSetBuilder();
        createSetBuilder.add(DeviceTransport.USB);
        if (includeBluetooth && this.backend.getBluetoothSupported()) {
            createSetBuilder.add(DeviceTransport.BLUETOOTH);
        }
        Set<? extends DeviceTransport> build = SetsKt.build(createSetBuilder);
        if (getConnected() || getConnectionBusy()) {
            return;
        }
        setPorts(CollectionsKt.emptyList());
        setSearchedTransports(SetsKt.emptySet());
        startSearch(build);
    }

    public final void continueBluetoothSearch() {
        if (getConnected() || getConnectionBusy() || !getBluetoothSupported() || getSearchingTransports().contains(DeviceTransport.BLUETOOTH)) {
            return;
        }
        launchSearches(SetsKt.setOf(DeviceTransport.BLUETOOTH), this.searchGeneration);
    }

    private final void startSearch(Set<? extends DeviceTransport> transports) {
        if (getConnected() || getConnectionBusy() || transports.isEmpty()) {
            return;
        }
        cancelSearch();
        this.searchGeneration++;
        int i = this.searchGeneration;
        setError(null);
        setErrorTransport(null);
        launchSearches(transports, i);
    }

    private final void launchSearches(Set<? extends DeviceTransport> transports, int session) {
        Job launch$default;
        SessionLog sessionLog = this.sessionLog;
        if (sessionLog != null) {
            sessionLog.record("设备搜索", "开始搜索" + CollectionsKt.joinToString$default(transports, null, null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.machine.MachineConnectionState$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MachineConnectionState.launchSearches$lambda$6((DeviceTransport) obj);
                }
            }, 31, null));
        }
        replacePortsForSearch(transports);
        Set<? extends DeviceTransport> set = transports;
        setSearchingTransports(SetsKt.plus((Set) getSearchingTransports(), (Iterable) set));
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        for (DeviceTransport deviceTransport : set) {
            launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, CoroutineStart.LAZY, new MachineConnectionState$launchSearches$jobs$1$job$1(this, deviceTransport, session, null), 1, null);
            this.searchJobs.put(deviceTransport, launch$default);
            arrayList.add(launch$default);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Job) it.next()).start();
        }
    }

    static final CharSequence launchSearches$lambda$6(DeviceTransport it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getLabel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void replacePorts(DeviceTransport transport, List<UsbPortInfo> found) {
        List<UsbPortInfo> ports = getPorts();
        ArrayList arrayList = new ArrayList();
        for (Object obj : ports) {
            if (((UsbPortInfo) obj).getTransport() != transport) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : found) {
            if (((UsbPortInfo) obj2).getTransport() == transport) {
                arrayList3.add(obj2);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList3) {
            if (hashSet.add(((UsbPortInfo) obj3).getId())) {
                arrayList4.add(obj3);
            }
        }
        setPorts(CollectionsKt.plus((Collection) arrayList2, (Iterable) arrayList4));
    }

    private final void replacePortsForSearch(Set<? extends DeviceTransport> transports) {
        List<UsbPortInfo> ports = getPorts();
        ArrayList arrayList = new ArrayList();
        for (Object obj : ports) {
            if (!transports.contains(((UsbPortInfo) obj).getTransport())) {
                arrayList.add(obj);
            }
        }
        setPorts(arrayList);
        setSearchedTransports(SetsKt.minus((Set) getSearchedTransports(), (Iterable) transports));
    }

    public final void reportConnectionError(DeviceTransport transport, String reason) {
        Intrinsics.checkNotNullParameter(transport, "transport");
        Intrinsics.checkNotNullParameter(reason, "reason");
        setErrorTransport(transport);
        setError(reason);
    }

    public final void onForegroundChanged(boolean isForeground) {
        MotionController motion;
        MotionController motion2;
        MotionController motion3;
        MotionController motion4;
        UsbPortInfo usbPortInfo;
        MotionController motion5;
        MotionController motion6;
        boolean booleanValue = this.foreground.getValue().booleanValue();
        this.foreground.setValue(Boolean.valueOf(isForeground));
        if (isForeground) {
            if (!booleanValue) {
                this.autoSuppressed = false;
                this.autoAttempts.clear();
            }
            if (!booleanValue && getConnected() && !getBusy()) {
                UsbPortInfo selected = getSelected();
                if ((selected != null ? selected.getTransport() : null) == DeviceTransport.BLUETOOTH && (((motion5 = getMotion()) == null || !motion5.getBusy()) && ((motion6 = getMotion()) == null || !motion6.getConfiguring()))) {
                    confirmRetainedConnection();
                    return;
                }
            }
            if (!booleanValue && !getConnected() && !getBusy() && (usbPortInfo = this.resumeBluetoothPort) != null) {
                this.resumeBluetoothPort = null;
                connectPort(usbPortInfo, true);
                return;
            } else {
                startAutomaticConnection();
                return;
            }
        }
        Job job = this.autoJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.autoJob = null;
        String str = this.backgroundJobId;
        if (str != null) {
            MotionController motion7 = getMotion();
            if (Intrinsics.areEqual(str, motion7 != null ? motion7.getActiveJobId$app() : null) && (motion4 = getMotion()) != null && motion4.getBusy()) {
                SessionLog sessionLog = this.sessionLog;
                if (sessionLog != null) {
                    sessionLog.record("后台运行", "离开前台，继续当前书写任务");
                    return;
                }
                return;
            }
        }
        if (getConnected()) {
            UsbPortInfo selected2 = getSelected();
            if ((selected2 != null ? selected2.getTransport() : null) == DeviceTransport.BLUETOOTH && ((motion2 = getMotion()) == null || !motion2.getExecuting$app() || (Intrinsics.areEqual(this.retainedBluetooth, getConnectionIdentity$app()) && (motion3 = getMotion()) != null && motion3.getCanKeepRunningInBackground$app()))) {
                this.resumeBluetoothPort = getSelected();
                SessionLog sessionLog2 = this.sessionLog;
                if (sessionLog2 != null) {
                    MotionController motion8 = getMotion();
                    sessionLog2.record("蓝牙保持", (motion8 == null || !motion8.getExecuting$app()) ? "离开前台，保留蓝牙；返回后重新确认状态" : "离开前台，保留蓝牙并继续当前任务");
                    return;
                }
                return;
            }
        }
        if (getAwaitingBluetoothPairing() && getConnectionBusy() && !getConnected() && ((motion = getMotion()) == null || !motion.getBusy())) {
            SessionLog sessionLog3 = this.sessionLog;
            if (sessionLog3 != null) {
                sessionLog3.record("蓝牙配对", "系统配对期间离开前台，保留配对请求；返回软件后继续连接");
                return;
            }
            return;
        }
        disconnect("APP已离开前台：任务中断并请求停止，需重新连接核对坐标；请确认机器实际停稳");
    }

    public final void cancelSearch() {
        if (getSearchingTransports().isEmpty()) {
            return;
        }
        SessionLog sessionLog = this.sessionLog;
        if (sessionLog != null) {
            sessionLog.record("设备搜索", "取消" + CollectionsKt.joinToString$default(getSearchingTransports(), null, null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.machine.MachineConnectionState$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MachineConnectionState.cancelSearch$lambda$14((DeviceTransport) obj);
                }
            }, 31, null) + "搜索");
        }
        this.searchGeneration++;
        Iterator<T> it = this.searchJobs.values().iterator();
        while (it.hasNext()) {
            Job.DefaultImpls.cancel$default((Job) it.next(), (CancellationException) null, 1, (Object) null);
        }
        this.searchJobs.clear();
        setSearchingTransports(SetsKt.emptySet());
        setMessage("已取消搜索");
    }

    static final CharSequence cancelSearch$lambda$14(DeviceTransport it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getLabel();
    }

    public final void connect(UsbPortInfo port) {
        Intrinsics.checkNotNullParameter(port, "port");
        connectPort(port, false);
    }

    private final void confirmRetainedConnection() {
        UsbPortInfo selected;
        Job launch$default;
        GrblReadGateway grblReadGateway = this.gateway;
        if (grblReadGateway == null || (selected = getSelected()) == null) {
            return;
        }
        int i = this.generation;
        setConnectionBusy(true);
        setInspectionReady(false);
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new MachineConnectionState$confirmRetainedConnection$1(this, grblReadGateway, i, selected, null), 3, null);
        this.operation = launch$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01fa A[Catch: ControllerReplyException -> 0x022f, TryCatch #0 {ControllerReplyException -> 0x022f, blocks: (B:45:0x01f4, B:47:0x01fa, B:49:0x0200, B:51:0x0203, B:54:0x0220, B:55:0x0225, B:56:0x022e), top: B:44:0x01f4 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0225 A[Catch: ControllerReplyException -> 0x022f, TryCatch #0 {ControllerReplyException -> 0x022f, blocks: (B:45:0x01f4, B:47:0x01fa, B:49:0x0200, B:51:0x0203, B:54:0x0220, B:55:0x0225, B:56:0x022e), top: B:44:0x01f4 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c2 A[Catch: ControllerReplyException -> 0x0232, TRY_LEAVE, TryCatch #8 {ControllerReplyException -> 0x0232, blocks: (B:77:0x01ae, B:79:0x01c2), top: B:76:0x01ae }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0033  */
    /* JADX WARN: Type inference failed for: r0v35, types: [T, com.example.xie.workbench.machine.GrblStatus] */
    /* JADX WARN: Type inference failed for: r0v51, types: [T, com.example.xie.workbench.machine.GrblStatus] */
    /* JADX WARN: Type inference failed for: r6v1, types: [T, com.example.xie.workbench.machine.GrblStatus] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object inspectConnection(com.example.xie.workbench.machine.GrblReadGateway r22, int r23, kotlin.coroutines.Continuation<? super kotlin.Unit> r24) {
        /*
            Method dump skipped, instructions count: 821
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.machine.MachineConnectionState.inspectConnection(com.example.xie.workbench.machine.GrblReadGateway, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    static final String inspectConnection$lambda$17(MachineConnectionState machineConnectionState, Ref.ObjectRef objectRef) {
        return machineConnectionState.getMessage() + "；原始状态=" + ((GrblStatus) objectRef.element).getRaw();
    }

    static final String inspectConnection$lambda$18(ControllerReplyException controllerReplyException, GrblReadGateway grblReadGateway) {
        return controllerReplyException.getMessage() + "；" + GrblReadGateway.diagnosticSnapshot$default(grblReadGateway, 0, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void connectPort(UsbPortInfo port, boolean automatic) {
        Job launch$default;
        SessionLog sessionLog = this.sessionLog;
        if (sessionLog != null) {
            sessionLog.record("设备连接", "点击连接" + port.getTransport().getLabel() + "设备");
        }
        if (getConnected() || !port.getSupported()) {
            return;
        }
        if (!getSearchingTransports().isEmpty()) {
            cancelSearch();
        }
        if (getBusy()) {
            return;
        }
        this.generation++;
        int i = this.generation;
        setAlarmMessage(null);
        setAlarmError(false);
        this.automaticAttempt = automatic;
        setConnectionBusy(true);
        setError(null);
        setErrorTransport(null);
        setSelected(port);
        setStatus(null);
        setFirmware(CollectionsKt.emptyList());
        setMessage("连接中…");
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new MachineConnectionState$connectPort$1(this, port, i, null), 3, null);
        this.operation = launch$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startPolling(GrblReadGateway reader, int session) {
        Job launch$default;
        Job job = this.poller;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new MachineConnectionState$startPolling$1(session, this, reader, null), 3, null);
        this.poller = launch$default;
    }

    public static /* synthetic */ void disconnect$default(MachineConnectionState machineConnectionState, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "已断开连接；旧状态和许可不可复用";
        }
        machineConnectionState.disconnect(str);
    }

    public final void disconnect(String reason) {
        SessionLog sessionLog;
        DeviceTransport transport;
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.autoSuppressed = true;
        if ((getSelected() != null || getConnected() || getBusy()) && (sessionLog = this.sessionLog) != null) {
            UsbPortInfo selected = getSelected();
            String label = (selected == null || (transport = selected.getTransport()) == null) ? null : transport.getLabel();
            if (label == null) {
                label = "";
            }
            sessionLog.record("设备连接", "断开" + label + "设备");
        }
        MotionController motion = getMotion();
        if (motion != null && motion.getExecuting$app()) {
            MotionController motion2 = getMotion();
            Intrinsics.checkNotNull(motion2);
            motion2.disconnected$app(reason);
            return;
        }
        MotionController motion3 = getMotion();
        if (motion3 != null) {
            motion3.disconnected$app(reason);
        }
        cancelSearch();
        this.generation++;
        Job job = this.operation;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job job2 = this.poller;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.gateway = null;
        this.backgroundJobId = null;
        this.retainedBluetooth = null;
        this.resumeBluetoothPort = null;
        setInspectionReady(false);
        this.inspectionRejected = false;
        Job job3 = this.alarmJob;
        if (job3 != null) {
            Job.DefaultImpls.cancel$default(job3, (CancellationException) null, 1, (Object) null);
        }
        this.alarmJob = null;
        setAlarmMessage(getAlarmBusy() ? "解除未完成：" + reason : null);
        setAlarmError(getAlarmBusy());
        setAlarmBusy(false);
        Job job4 = this.boardJob;
        if (job4 != null) {
            Job.DefaultImpls.cancel$default(job4, (CancellationException) null, 1, (Object) null);
        }
        this.boardJob = null;
        setBoardBusy(false);
        setBoardParameters(CollectionsKt.emptyList());
        setBoardMessage(null);
        setBoardError(false);
        Job job5 = this.modeJob;
        if (job5 != null) {
            Job.DefaultImpls.cancel$default(job5, (CancellationException) null, 1, (Object) null);
        }
        this.modeJob = null;
        setModeBusy(false);
        setSelected(null);
        setStatus(null);
        setFirmware(CollectionsKt.emptyList());
        setConnectionBusy(false);
        this.automaticAttempt = false;
        setAwaitingBluetoothPairing(false);
        setWaitingForForeground(false);
        setMessage(reason);
        setError(null);
        setErrorTransport(null);
        boolean z = this.closeRequested;
        UsbBackend usbBackend = this.backend;
        if (z) {
            usbBackend.close();
        } else {
            usbBackend.closePort();
        }
    }

    public final void close() {
        this.closeRequested = true;
        Job job = this.autoJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        disconnect$default(this, null, 1, null);
    }
}
