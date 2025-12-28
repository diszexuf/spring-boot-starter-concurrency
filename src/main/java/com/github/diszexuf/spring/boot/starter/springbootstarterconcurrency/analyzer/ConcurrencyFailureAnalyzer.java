package com.github.diszexuf.spring.boot.starter.springbootstarterconcurrency.analyzer;

import com.github.diszexuf.spring.boot.starter.springbootstarterconcurrency.exception.ConcurrencyStartupException;
import org.jspecify.annotations.Nullable;
import org.springframework.boot.diagnostics.AbstractFailureAnalyzer;
import org.springframework.boot.diagnostics.FailureAnalysis;

public class ConcurrencyFailureAnalyzer extends AbstractFailureAnalyzer<ConcurrencyStartupException> {
    @Override
    protected @Nullable FailureAnalysis analyze(Throwable rootFailure, ConcurrencyStartupException cause) {
        return new FailureAnalysis(cause.getMessage(), "Укажите валидные значения для свойств", cause);
    }
}
