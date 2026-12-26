create or replace PROCEDURE CONSISTE_PONTO(
    P_USER_ID IN USUARIO.ID%TYPE,
    P_NOME OUT VARCHAR2,
    P_DATA_PONTO OUT TIMESTAMP
)
IS
    V_DIA_DA_SEMANA VARCHAR2(2);
BEGIN

    P_DATA_PONTO := SYSTIMESTAMP;

    V_DIA_DA_SEMANA := VALIDA_DATA_DIA_SEMANA(P_DATA_PONTO);

    P_NOME := RETORNA_DADOS_USUARIO(P_USER_ID, 'NOME');

    IF V_DIA_DA_SEMANA = 'DA' THEN

        INSERT INTO PONTO (
            USER_ID,
            DT_INICIO
        ) VALUES (
            P_USER_ID,
            P_DATA_PONTO
        );

    ELSE
        RAISE_APPLICATION_ERROR(
            -20001,
            'Não é permitido registrar ponto aos finais de semana.'
        );
    END IF;

END CONSISTE_PONTO;
