package com.krakedev.jdbc.videojuegos.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.krakedev.jdbc.videojuegoss.VideojuegoJdbc;
import com.krakedev.videojuegos.entidades.Videojuegos;


@Service
public class ServicioVideojuegoJdbc {
	public Videojuegos crear(Videojuegos juegos) {
		return VideojuegoJdbc.insert(juegos);
	}
	
	public List<Videojuegos> listar(){
		return VideojuegoJdbc.listar();
	}
	
	public Videojuegos buscar(String cedula) {
		return VideojuegoJdbc.buscar(cedula);
	}
	
	public Videojuegos actualizar(String cedula,Videojuegos juegos) {
		return VideojuegoJdbc.actualizar(juegos);
	}
	
	public boolean eliminar(String cedula) {	
		return VideojuegoJdbc.eliminar(cedula);
	}

}
