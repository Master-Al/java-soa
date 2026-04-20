package com.project.si.bdd.etl.graphql;

import org.eclipse.microprofile.graphql.Query;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.graphql.GraphQLApi;

@GraphQLApi
@ApplicationScoped
public class QueryResource {

    @Query
    public String health() {
        return "OK";
    }
}
