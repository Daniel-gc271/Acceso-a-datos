package oad;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import entity.Alumno;
import util.ConexionBD;

public class AlumnoOAD {
	//Operaciones dek crud
	
	public static int insert(Alumno a) throws Exception {
		String sql ="INSERT INTO matriculas.alumnos (nombre,apellidos,ciclo,curso) VALUES (?,?,?,?)";
		
		try (Connection conBD = ConexionBD.getConnection()) {
			PreparedStatement ps= conBD.prepareStatement(sql);
			ps.setString(1, a.getNombre());
			ps.setString(2, a.getApellido());
			ps.setString(3, a.getCiclo());
			ps.setString(4, a.getCurso());
			
			return ps.executeUpdate();
		}
		
		
		
	}
	public static int delete(Alumno a) throws Exception {
		String sql ="DELETE FROM matriculas.alumnos WHERE id_matricula = ?";
		
		try (Connection conBD = ConexionBD.getConnection()) {
			PreparedStatement ps= conBD.prepareStatement(sql);
			ps.setInt(1, a.getID_MATRICULA());
						
			return ps.executeUpdate();
		}

	}
	public static int update(Alumno a)throws Exception {
		String sql= "UPDATE matriculas.alumnos SET CICLO=?,CURSO=? WHERE id_matricula = ?";
		try (Connection conBD = ConexionBD.getConnection()) {
			PreparedStatement ps= conBD.prepareStatement(sql);
			ps.setString(1, a.getCiclo());
			ps.setString(2, a.getCurso());
			ps.setInt(3, a.getID_MATRICULA());
						
			return ps.executeUpdate();
		}
		
	}
	public static boolean selectID(Alumno a) throws Exception {
		
		String sql= "SELECT * FROM matriculas.alumnos WHERE id_matricula = ?";
		boolean exists=false;
		try (Connection conBD = ConexionBD.getConnection()) {
			PreparedStatement ps= conBD.prepareStatement(sql);
			
			ps.setInt(1, a.getID_MATRICULA());
						
			ResultSet rs=ps.executeQuery();
			if (rs.next()) {exists = true;}

		}
		return  exists;		
		
		
	}
public static Alumno select(Alumno alumnoBuscado) throws Exception {
		
		String sql= "SELECT * FROM matriculas.alumnos WHERE id_matricula = ?";
		Alumno alumno=null;
		try (Connection conBD = ConexionBD.getConnection()) {
			PreparedStatement ps= conBD.prepareStatement(sql);
			ps.setInt(1, alumnoBuscado.getID_MATRICULA());
			ResultSet rs=ps.executeQuery();

			if (rs.next()) {
			alumno=new Alumno(rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5));	
			}
		}
		return alumno;
	}
public static Alumno select(int ID-Alumno_buscado) throws Exception {
	
	String sql= "SELECT * FROM matriculas.alumnos WHERE id_matricula = ?";
	Alumno alumno=null;
	try (Connection conBD = ConexionBD.getConnection()) {
		PreparedStatement ps= conBD.prepareStatement(sql);
		ps.setInt(1, ID-Alumno_buscado);
		ResultSet rs=ps.executeQuery();
		
		if (rs.next()) {
			alumno=new Alumno(rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5));	
		}
	}
	return alumno;
}
}
