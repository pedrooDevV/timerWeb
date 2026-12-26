create or replace FUNCTION retorna_dados_usuario(
    user_id number,
    v_coluna VARCHAR2
) return varchar2
IS

v_retorno varchar2(4000);

BEGIN

 select
        case
            when
                upper(v_coluna) = upper('id')
                    then (select to_char(id) from usuario where id = user_id)
            when
                upper(v_coluna) = upper('nome')
                    then (select nome from usuario where id = user_id)
            when
                upper(v_coluna) = upper('email')
                    then (select email from usuario where id = user_id)
            when
                upper(v_coluna) = upper('senha')
                    then (select senha from usuario where id = user_id)
            else 'coluna não existe'
        end
        into
            v_retorno
        from dual;


        return v_retorno;
END retorna_dados_usuario;
