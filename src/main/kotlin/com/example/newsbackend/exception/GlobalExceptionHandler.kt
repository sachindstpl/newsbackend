package com.example.newsbackend.exception

import jakarta.servlet.http.HttpServletRequest
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.http.converter.HttpMessageNotReadableException
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import org.springframework.web.server.ResponseStatusException

@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidationException(
        exception: MethodArgumentNotValidException,
        request: HttpServletRequest
    ): ResponseEntity<ApiError> {

        val message = exception.bindingResult.fieldErrors
            .joinToString("; ") {
                "${it.field}: ${it.defaultMessage}"
            }
            .ifBlank {
                "Request validation failed"
            }

        return createErrorResponse(
            status = HttpStatus.BAD_REQUEST,
            message = message,
            path = request.requestURI
        )
    }

    @ExceptionHandler(HttpMessageNotReadableException::class)
    fun handleInvalidJson(
        exception: HttpMessageNotReadableException,
        request: HttpServletRequest
    ): ResponseEntity<ApiError> {

        return createErrorResponse(
            status = HttpStatus.BAD_REQUEST,
            message = "Request body is missing or contains invalid JSON",
            path = request.requestURI
        )
    }

    @ExceptionHandler(ResponseStatusException::class)
    fun handleResponseStatusException(
        exception: ResponseStatusException,
        request: HttpServletRequest
    ): ResponseEntity<ApiError> {

        val status = HttpStatus.valueOf(
            exception.statusCode.value()
        )

        return createErrorResponse(
            status = status,
            message = exception.reason ?: status.reasonPhrase,
            path = request.requestURI
        )
    }


    private fun createErrorResponse(
        status: HttpStatus,
        message: String,
        path: String
    ): ResponseEntity<ApiError> {

        val body = ApiError(
            status = status.value(),
            error = status.reasonPhrase,
            message = message,
            path = path
        )

        return ResponseEntity
            .status(status)
            .body(body)
    }
}