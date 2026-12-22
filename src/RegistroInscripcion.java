public class RegistroInscripcion {

    // TODO 2: Si cuposDisponibles <= 0, lanzar new CupoAgotadoException("No hay cupos disponibles", curso, cuposDisponibles).
    // Si hay cupos, retornar "Inscripcion confirmada: " + estudiante + " en " + curso.
   public String inscribir(String estudiante, String curso, int cuposDisponibles) throws CupoAgotadoException {
        if (cuposDisponibles <= 0) {
            throw new CupoAgotadoException("No hay cupos disponibles", curso, cuposDisponibles);
        }
        return "Inscripcion confirmada: " + estudiante + " en " + curso;
    }
}
