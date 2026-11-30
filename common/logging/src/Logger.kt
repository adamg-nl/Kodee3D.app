package com.jetbrains.common.logging

import io.github.oshai.kotlinlogging.DirectLoggerFactory
import io.github.oshai.kotlinlogging.KLogger
import io.github.oshai.kotlinlogging.KLoggingEventBuilder
import io.github.oshai.kotlinlogging.KotlinLogging
import io.github.oshai.kotlinlogging.KotlinLoggingConfiguration
import io.github.oshai.kotlinlogging.Level
import kotlin.properties.PropertyDelegateProvider
import kotlin.properties.ReadOnlyProperty
import kotlin.reflect.KClass

class Logger(private val owner : String) {

    enum class Level {
        TRACE, DEBUG, INFO, WARN, ERROR, SUCCESS
    }

    fun trace(message: String, cause: Throwable? = null, payload: () -> Map<LogField<*>, Any?> = { emptyMap() }) {
        log(Level.TRACE, message, cause, payload)
    }

    fun debug(message: String, cause: Throwable? = null, payload: () -> Map<LogField<*>, Any?> = { emptyMap() }) {
        log(Level.DEBUG, message, cause, payload)
    }

    fun info(message: String, cause: Throwable? = null, payload: () -> Map<LogField<*>, Any?> = { emptyMap() }) {
        log(Level.INFO, message, cause, payload)
    }

    fun warn(message: String, cause: Throwable? = null, payload: () -> Map<LogField<*>, Any?> = { emptyMap() }) {
        log(Level.WARN, message, cause, payload)
    }

    fun error(message: String, cause: Throwable? = null, payload: () -> Map<LogField<*>, Any?> = { emptyMap() }) {
        log(Level.ERROR, message, cause, payload)
    }

    fun success(message: String, cause: Throwable? = null, payload: () -> Map<LogField<*>, Any?> = { emptyMap() }) {
        log(Level.SUCCESS, message, cause, payload)
    }

    private fun log(level: Level, message: String, cause: Throwable? = null, payload: () -> Map<LogField<*>, Any?> = { emptyMap() }) {
        if (level < Companion.level) {
            return
        }
        val resolvedPayload = payload().mapKeys { it.key.name }.toMutableMap()
        resolvedPayload["CLASS_NAME"] = owner
        oshaiLogger.at(toOshaiLevel(level)) {
            this.message = message
            this.cause = cause
            this.payload = resolvedPayload
        }
    }

    private fun toOshaiLevel(level: Logger.Level): io.github.oshai.kotlinlogging.Level {
        return when(level) {
            Level.TRACE -> io.github.oshai.kotlinlogging.Level.TRACE
            Level.DEBUG -> io.github.oshai.kotlinlogging.Level.DEBUG
            Level.INFO -> io.github.oshai.kotlinlogging.Level.INFO
            Level.WARN -> io.github.oshai.kotlinlogging.Level.WARN
            Level.ERROR -> io.github.oshai.kotlinlogging.Level.ERROR
            Level.SUCCESS -> io.github.oshai.kotlinlogging.Level.INFO
        }
    }

    companion object {
        var level = Level.INFO

        private val oshaiLogger = makeOshaiLogger()

        private fun makeOshaiLogger(): KLogger {
            KotlinLoggingConfiguration.logStartupMessage = false
            KotlinLoggingConfiguration.loggerFactory = DirectLoggerFactory
            KotlinLoggingConfiguration.direct.logLevel = io.github.oshai.kotlinlogging.Level.TRACE
            return KotlinLogging.logger {}
        }

        fun getLogger(owner : KClass<*>?): Logger {
            val name = owner?.qualifiedName
                ?.removeSuffix(".Companion")
                ?: owner?.simpleName
                ?: "Anonymous"
            return Logger(name)
        }

        fun logger(): PropertyDelegateProvider<Any?, ReadOnlyProperty<Any?, Logger>> {
            return PropertyDelegateProvider { thisRef, _ ->
                val resolved = if (thisRef != null) getLogger(thisRef::class) else getLogger(null)
                ReadOnlyProperty { _, _ -> resolved }
            }
        }
    }
}
