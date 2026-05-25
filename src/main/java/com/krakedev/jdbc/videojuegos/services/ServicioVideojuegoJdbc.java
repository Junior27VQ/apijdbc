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
	
	public Videojuegos buscar(String codigo) {
		return VideojuegoJdbc.buscar(codigo);
	}
	
	public Videojuegos actualizar(String codigo,Videojuegos juegos) {
		return VideojuegoJdbc.actualizar(codigo,juegos);
	}
	
	public boolean eliminar(String codigo) {	
		return VideojuegoJdbc.eliminar(codigo);
	}

}
