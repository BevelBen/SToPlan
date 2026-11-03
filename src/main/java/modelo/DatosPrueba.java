package modelo;

import modelo.repositorio.ClaseRepositorio;
import modelo.repositorio.UsuarioRepositorio;

public final class DatosPrueba {
    public static void cargar(UsuarioRepositorio usuarios, ClaseRepositorio clases) {
        Clase multivariable = new Clase("MAT101", "Multivariable");
        Clase fisica = new Clase("FIS101", "Física 1");
        Clase poo = new Clase("ICC101", "Programación Orientada a Objetos");
        clases.guardarClase(multivariable);
        clases.guardarClase(fisica);
        clases.guardarClase(poo);

        Estudiante estudiante1 = new Estudiante("22382508-7", "Benjamin", "1", 2025);
        Estudiante estudiante2 = new Estudiante("12537221-k", "Matias", "1", 2024);
        Estudiante estudiante3 = new Estudiante("60506192-3", "Sofia", "1", 2020);
        Estudiante estudiante4 = new Estudiante("29539487-0", "Luis", "1", 2023);
        Estudiante estudiante5 = new Estudiante("25502391-8", "Jose", "1", 2026);
        Estudiante estudiante6 = new Estudiante("15097928-5", "Carlos", "1", 2024);

        estudiante1.agregarClase(multivariable);
        estudiante2.agregarClase(multivariable);
        estudiante4.agregarClase(multivariable);
        estudiante6.agregarClase(multivariable);

        estudiante1.agregarClase(fisica);
        estudiante2.agregarClase(fisica);
        estudiante3.agregarClase(fisica);
        estudiante4.agregarClase(fisica);
        estudiante5.agregarClase(fisica);

        estudiante1.agregarClase(poo);
        estudiante3.agregarClase(poo);
        estudiante4.agregarClase(poo);
        estudiante6.agregarClase(poo);

        Administrador administrador1 = new Administrador("11.111.111-1", "Funcionario 1", "admin");
        Administrador administrador2 = new Administrador("32609384-k", "Funcionario 2", "admin");

        usuarios.guardarUsuario(estudiante1);
        usuarios.guardarUsuario(estudiante2);
        usuarios.guardarUsuario(estudiante3);
        usuarios.guardarUsuario(estudiante4);
        usuarios.guardarUsuario(estudiante5);
        usuarios.guardarUsuario(estudiante6);
        usuarios.guardarUsuario(administrador1);
        usuarios.guardarUsuario(administrador2);
    }
}
