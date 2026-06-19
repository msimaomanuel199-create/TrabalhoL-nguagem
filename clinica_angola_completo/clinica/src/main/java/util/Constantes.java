package util;

public class Constantes {

    // Províncias de Angola
    public static final String[] PROVINCIAS = {
        "Bengo", "Benguela", "Bié", "Cabinda", "Cuando Cubango",
        "Cuanza Norte", "Cuanza Sul", "Cunene", "Huambo", "Huíla",
        "Luanda", "Lunda Norte", "Lunda Sul", "Malanje", "Moxico",
        "Namibe", "Uíge", "Zaire"
    };

    // Especialidades médicas comuns em Angola
    public static final String[] ESPECIALIDADES = {
        "Clínica Geral", "Cardiologia", "Dermatologia", "Endocrinologia",
        "Gastroenterologia", "Ginecologia", "Neurologia", "Oftalmologia",
        "Ortopedia", "Otorrinolaringologia", "Pediatria", "Pneumologia",
        "Psiquiatria", "Reumatologia", "Urologia", "Medicina Interna",
        "Cirurgia Geral", "Oncologia", "Nefrologia", "Infectologia"
    };

    // Perfis de acesso
    public static final String PERFIL_ADMIN        = "ADMINISTRADOR";
    public static final String PERFIL_MEDICO       = "MEDICO";
    public static final String PERFIL_RECEPCIONISTA = "RECEPCIONISTA";

    // Status de consulta
    public static final String STATUS_AGENDADA   = "AGENDADA";
    public static final String STATUS_CONFIRMADA = "CONFIRMADA";
    public static final String STATUS_REALIZADA  = "REALIZADA";
    public static final String STATUS_CANCELADA  = "CANCELADA";

    // Símbolo monetário
    public static final String MOEDA = "Kz";

    private Constantes() {}
}
