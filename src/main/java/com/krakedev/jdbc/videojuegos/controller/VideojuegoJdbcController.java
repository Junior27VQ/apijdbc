package com.krakedev.jdbc.videojuegos.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.krakedev.jdbc.videojuegos.services.ServicioVideojuegoJdbc;
import com.krakedev.videojuegos.entidades.Videojuegos;

@RestController
@RequestMapping("/videojuegos")
public class VideojuegoJdbcController {
	public final ServicioVideojuegoJdbc servicio;

	public VideojuegoJdbcController(ServicioVideojuegoJdbc servicio) {
		this.servicio = servicio;
	}

	@PostMapping
	public Videojuegos crear(@RequestBody Videojuegos juegos) {
		return servicio.crear(juegos);
	}

	@GetMapping
	public List<Videojuegos> listar() {
		return servicio.listar();
	}

	@GetMapping("/{codigo}")
	public Videojuegos buscar(@PathVariable String codigo) {
		return servicio.buscar(codigo);
	}

	@PutMapping("/{codigo}")
	public Videojuegos actualizar(@PathVariable String codigo, @RequestBody Videojuegos juegos) {
		return servicio.actualizar(codigo, juegos);
	}

	@DeleteMapping("/{codigo}")
	public boolean eliminar(@PathVariable String codigo) {
		return servicio.eliminar(codigo);
	}

}
