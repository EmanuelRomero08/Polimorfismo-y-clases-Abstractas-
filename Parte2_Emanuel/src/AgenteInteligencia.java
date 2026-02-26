public abstract class AgenteInteligencia
{
    protected String nombre;
    protected int experiencia;

    public AgenteInteligencia(String nombre, int experiencia)
    {
        this.nombre = nombre;
        this.experiencia = experiencia;
    }

    public abstract void recopilarInformacion();

    public void mostrarInformacion()
    {
        System.out.println("Agente: " + nombre + "\nExperiencia: " + experiencia + "años");
    }
}
