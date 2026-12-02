package no.nav.ordre.processor.oebs.repository;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Types;
import java.util.Map;

@Slf4j
@Repository
public class CreateOrdreProcedure {

    private static final String SCHEMA = "apps";
    private static final String PACKAGE = "xxrtv_oe_digihot_ordre_staging_pkg";
    private static final String PROCEDURE = "kall_ordre_api";

    private static final String IN_PARAM_CORRID = "korrelasjonsid";

    private final SimpleJdbcCall brukerInfoCall;

    @Autowired
    public CreateOrdreProcedure(DataSource dataSource) {
        this.brukerInfoCall = new SimpleJdbcCall(dataSource)
                .withSchemaName(SCHEMA)
                .withCatalogName(PACKAGE)
                .withProcedureName(PROCEDURE)
                .withoutProcedureColumnMetaDataAccess()
                .declareParameters(
                        new SqlParameter(IN_PARAM_CORRID, Types.VARCHAR)
                );
    }

    public void excecuteProcedure(String korrelasjonsid) {
        MapSqlParameterSource inputParams = new MapSqlParameterSource()
                .addValue(IN_PARAM_CORRID, korrelasjonsid);
        brukerInfoCall.execute(inputParams);
    }

}
