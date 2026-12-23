package br.com.bd.pcosta.Service;

import br.com.bd.pcosta.DTO.PontoResponse;
import org.springframework.data.jdbc.core.JdbcAggregateOperationsExtensionsKt;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.time.LocalDateTime;

@Service
public class PontoService {

    private final String proc_sql = "call CONSISTE_PONTO(?)";

    private Connection connection;

    public PontoResponse registraPonto(Long id) throws SQLException {
        CallableStatement callableStatement =  connection.prepareCall(proc_sql);

        callableStatement.setLong("USER_ID",id);

        callableStatement.registerOutParameter(2, Types.VARCHAR);


        String nome = callableStatement.getString(2);
        LocalDateTime data = callableStatement.getTimestamp(3)
                .toLocalDateTime();


        callableStatement.execute();

        PontoResponse pontoResponse = new PontoResponse(
                id, nome, data
        );

        callableStatement.close();
        return pontoResponse;
    }

}
