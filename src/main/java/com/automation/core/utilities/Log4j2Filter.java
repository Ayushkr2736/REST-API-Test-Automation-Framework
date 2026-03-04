package com.automation.core.utilities;

import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Log4j2Filter implements Filter {

    private static final Logger logger = LogManager.getLogger(Log4j2Filter.class);

    @Override
    public Response filter(FilterableRequestSpecification requestSpec, FilterableResponseSpecification responseSpec,
            FilterContext ctx) {
        logger.info("Request Method: {}", requestSpec.getMethod());
        logger.info("Request URL: {}", requestSpec.getURI());
        if (requestSpec.getBody() != null) {
            logger.debug("Request Body: {}", requestSpec.getBody().toString());
        }

        Response response = ctx.next(requestSpec, responseSpec);

        logger.info("Response Status Code: {}", response.getStatusCode());
        logger.debug("Response Body: {}", response.asPrettyString());
        return response;
    }
}
