package com.krakedev.jdbc.videojuegoss;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.krakedev.jdbc.Conexion;
import com.krakedev.videojuegos.entidades.Videojuegos;

public class VideojuegoJdbc {
	private static final Logger log = LogManager.getLogger(VideojuegoJdbc.class);

	public static Videojuegos insert(Videojuegos juegos) {
		Connection con = null;
		PreparedStatement ps = null;
		String sql = """
				insert into videojuegos(codigo, nombre,	plataforma,	precio,	disponible,	genero)
				values(?,?,?,?,?,?);
				""";
		Videojuegos vj = null;
		try {
			con = Conexion.getConnetion();
			ps = con.prepareStatement(sql);

			ps.setString(1, juegos.getCodigo());
			ps.setString(2, juegos.getNombre());
			ps.setString(3, juegos.getPlataforma());
			ps.setBigDecimal(4, juegos.getPrecio());
			ps.setBoolean(5, juegos.getDisponible());
			ps.setString(6, juegos.getGenero());

			vj = new Videojuegos(juegos.getCodigo(), juegos.getNombre(), juegos.getPlataforma(), juegos.getPrecio(),
					juegos.getDisponible(), juegos.getGenero());
			int filas = ps.executeUpdate();
			log.info("Videojuegos insertado: " + filas);
		} catch (Exception e) {
			log.error("Error de conexion" + e.getMessage());
			throw new RuntimeException("Error al insertar: "+e.getMessage());
		} finally {
			try {
				con.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return vj;
	};
	public static List<Videojuegos> listar() {
		List<Videojuegos> videojuegos = new ArrayList<>();
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs=null;
		String sql=""" 
					select * from videojuegos
					""";
		
		try {
			con = Conexion.getConnetion();
			ps=con.prepareStatement(sql);
			rs=ps.executeQuery();
			
			while(rs.next()) {
				Videojuegos vj= new Videojuegos(rs.getString("codigo"),rs.getString("nombre"),rs.getString("plataforma"),rs.getBigDecimal("precio"),rs.getBoolean("disponible"),rs.getString("genero"));
				videojuegos.add(vj);
				//log.info("Cliente: Codigo: "+vj.getCodigo()+" Nombre: "+vj.getNombre()+" Plataforma: "+vj.getPlataforma()+" Precio: $"+vj.getPrecio()+" Disponible: "+vj.getDisponible()+" Genero: "+vj.getGenero());
				log.info(vj.toString());
			}
			
		}catch(Exception e) {
			log.error("Error al Listar videojuegos: "+e.getMessage());
			throw new RuntimeException("Error al listar: "+e.getMessage());
		}finally {
			try {
				con.close();
			} catch (SQLException e) {
				log.error("Error de conexion"+e.getMessage());
			}
		}
		return videojuegos;
		
	};
	public static Videojuegos buscar(String codigo) {
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs=null;
		Videojuegos vj = null;
		String sql=""" 
					select * from videojuegos where codigo=?
					""";
		
		try {
			con = Conexion.getConnetion();
			ps=con.prepareStatement(sql);
			
			ps.setString(1, codigo);
			
			rs=ps.executeQuery();
			if(rs.next()) {
				vj = new Videojuegos(rs.getString("codigo"),rs.getString("nombre"),rs.getString("plataforma"),rs.getBigDecimal("precio"),rs.getBoolean("disponible"),rs.getString("genero"));
				log.info(vj.toString());
			}
			
		}catch(Exception e) {
			log.error("Error al buscar videojuegos"+e.getMessage());
			throw new RuntimeException("Error al buscar: "+e.getMessage());
		}finally {
			try {
				con.close();
			} catch (SQLException e) {
				log.error("Error de conexion"+e.getMessage());
			}
		}
		return vj;
		
	};
	public static Videojuegos actualizar(String codigo,Videojuegos juegos) {
		Connection con = null;
		PreparedStatement ps = null;
		Videojuegos vj = null;
		String sql = """
					update videojuegos set nombre=?, plataforma=?, precio=?, disponible=?, genero=? where codigo=?;
					""";

		try {
			con = Conexion.getConnetion();
			ps = con.prepareStatement(sql);

			ps.setString(1, juegos.getNombre());
			ps.setString(2, juegos.getPlataforma());
			ps.setBigDecimal(3, juegos.getPrecio());
			ps.setBoolean(4, juegos.getDisponible());
			ps.setString(5, juegos.getGenero());
			ps.setString(6, codigo);

			vj = new Videojuegos(codigo, juegos.getNombre(), juegos.getPlataforma(), juegos.getPrecio(),
					juegos.getDisponible(), juegos.getGenero());
			
			int filas = ps.executeUpdate();
			log.info("Videojuegos actualizados: " + filas);

		} catch (Exception e) {
			log.error("Error al actualizar videojuegos" + e.getMessage());
			throw new RuntimeException("Error al actualizar: "+e.getMessage());
		} finally {
			try {
				con.close();
			} catch (SQLException e) {
				log.error("Error de conexion" + e.getMessage());
			}
		}
		return vj;
	};
	public static boolean eliminar(String codigo) {
		Connection con = null;
		PreparedStatement ps = null;
		String sql = """
					delete from videojuegos where codigo=?;
					""";
		
		try {
			con = Conexion.getConnetion();
			
			ps = con.prepareStatement(sql);
			ps.setString(1, codigo);
			
			int filas = ps.executeUpdate();
			log.info("Filas eliminadas: " + filas);
			return true;
		} catch (Exception e) {
			log.error("Error al eliminar videojuegos" + e.getMessage());
			throw new RuntimeException("Error al eliminar: "+e.getMessage());
			
		} finally {
			try {
				con.close();
			} catch (SQLException e) {
				log.error("Error de conexion" + e.getMessage());
			}
		}
	};
}
