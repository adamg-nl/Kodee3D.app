package com.jetbrains.common.logging

interface LogField<T> {
    val name: kotlin.String

    enum class String : LogField<kotlin.String> { HOST, USER, COMMAND, LINE, BRANCH, PATH, COMMIT, HASH, URL, CLASS_NAME }
    enum class Number : LogField<kotlin.Number> { PORT, DURATION_MS, STATUS_CODE }
    enum class Bool : LogField<kotlin.Boolean> { DRY_RUN, CACHED }
}
