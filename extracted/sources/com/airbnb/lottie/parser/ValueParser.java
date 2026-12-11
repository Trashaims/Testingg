package com.airbnb.lottie.parser;

import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;
/* loaded from: classes.jar:com/airbnb/lottie/parser/ValueParser.class */
interface ValueParser<V> {
    V parse(JsonReader jsonReader, float f) throws IOException;
}
