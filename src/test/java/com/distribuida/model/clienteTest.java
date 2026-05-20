package com.distribuida.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.sound.midi.MidiChannel;

public class clienteTest {
private Cliente cliente;
@BeforeEach
    public void stUp(){
    cliente = new Cliente(1,"1701234562", "Bob", "Esponja", "El mar", "0987654321", "besponja@correo.com");
}
@Test
    public void testCliente(){
    cliente.setIdcliente(1);
    cliente.setCedula("1701234562");
    cliente.setNombre("Bob");
    cliente.setApellido("Esponja");
    cliente.setDireccion("El mar");
    cliente.setTelefono("0987654321");
    cliente.setCorreo("besponja@correo.com");

}
}


