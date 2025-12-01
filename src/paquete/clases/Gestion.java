/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package paquete.clases;

/**
 *
 * @author PAO
 */
public interface Gestion {
    void crear(Object entidad);
    void modificar(String id, Object nuevoDato);
    void eliminar(String id);
}
