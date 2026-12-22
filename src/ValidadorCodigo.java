public class ValidadorCodigo {

    // TODO 4: Validar que codigo no sea null, no este vacio y comience con "EST-" seguido de 3 digitos.
    // Si no cumple, lanzar new CodigoEstudianteInvalidoException("Formato invalido (esperado EST-NNN)", codigo).
    // Si cumple, retornar "Codigo valido: " + codigo.
    public String validar(String codigo) throws CodigoEstudianteInvalidoException {
    if (codigo == null || !codigo.matches("EST-\\d{3}")) {
            throw new CodigoEstudianteInvalidoException("Formato invalido (esperado EST-NNN)", codigo);
        }
        return "Codigo valido: " + codigo;
    }
}
