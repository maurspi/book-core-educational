package com.maurspi.book_core.state;

import com.maurspi.book_core.entities.LibroEntity;

public interface EstadoLibro {
    //En esta abstracción defino el QUÉ se puede hacer : prestar , devolver, vender, etc... Defino comportamientos
    //void prestar (LibroEntity libro,String datosCliente); --> TODO 
    void prestar (LibroEntity libro,String amigo);
    void devolver (LibroEntity libro);

    //Método util para el convertidor de jpa
    String getDatos();
}
