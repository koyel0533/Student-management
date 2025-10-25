package dao;
import model.Student;
import utility.DbConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDaoImpl implements StudentDao {

    @Override
    public boolean addStudent(Student s) {
        String sql="INSERT INTO students (id,name,age,course) VALUES (?,?,?,?)";
        try(Connection conn= DbConnection.getConnection();
            PreparedStatement ps=conn.prepareStatement(sql)
        ) {
            ps.setInt(1,s.getId());
            ps.setString(2,s.getName());
            ps.setInt(3,s.getAge());
            ps.setString(4,s.getCourse());
            return ps.executeUpdate()>0;
        } catch (SQLException e) {
            IO.println(e.getMessage());
        }
        return false;
    }

    @Override
    public boolean updateStudent(Student s) {
        String sql="update  students set name=?,age=?,course=? where id=?";
        try(Connection conn=DbConnection.getConnection();
            PreparedStatement ps=conn.prepareStatement(sql)
        ) {
            ps.setString(1,s.getName());
            ps.setInt(2,s.getAge());
            ps.setString(3,s.getCourse());
            ps.setInt(4,s.getId());
            return ps.executeUpdate()>0;
        } catch (SQLException e) {
            IO.println(e.getMessage());
        }
        return false;
    }

    @Override
    public boolean deleteStudent(int id) {
        String sql="delete from students where id=?";
        try(Connection conn=DbConnection.getConnection();
            PreparedStatement ps=conn.prepareStatement(sql)
        ) {
            ps.setInt(1,id);
            return ps.executeUpdate()>0;
        } catch (SQLException e) {
            IO.println(e.getMessage());
        }
        return false;


    }

    @Override
    public Student getStudentById(int id) {
        String sql="select * from students where id=?";
        try(Connection conn=DbConnection.getConnection();
            PreparedStatement ps=conn.prepareStatement(sql)
        ) {
            ps.setInt(1,id);
            ResultSet rs=ps.executeQuery();
            if(rs.next())
            {
                return new Student(rs.getInt("id"),rs.getString("name"),rs.getInt("age"),rs.getString("course"));
            }
        } catch (SQLException e) {
            IO.println(e.getMessage());
        }

        return null;
    }

    @Override
    public List<Student> getAllStudents() {
        List<Student> st=new ArrayList<>();
        String sql="select * from students";
        try(Connection conn=DbConnection.getConnection();
            Statement ps=conn.createStatement();
            ResultSet rs=ps.executeQuery(sql)

        ) {
            while(rs.next())
            {
                st.add(new Student(rs.getInt("id"),rs.getString("name"),rs.getInt("age"),rs.getString("course")));
            }
        } catch (SQLException e) {
            IO.println(e.getMessage());
        }

        return st;

    }
    /*

    @Override
    public boolean addStudent(Student s) {
        String sql="INSERT INTO students (id,name,age,course) VALUES (?,?,?,?)";
        try(Connection conn= DbConnection.getConnection();
            PreparedStatement ps=conn.prepareStatement(sql)
        ) {
             ps.setInt(1,s.getId());
             ps.setString(2,s.getName());
             ps.setInt(3,s.getAge());
             ps.setString(4,s.getCourse());
             return ps.executeUpdate()>0;
        } catch (SQLException e) {
            IO.println(e.getMessage());
        }
        return false;
    }

    @Override
    public boolean updateStudent(Student s) {
        String sql="update  students set name=?,age=?,course=? where id=?";
        try(Connection conn=DbConnection.getConnection();
            PreparedStatement ps=conn.prepareStatement(sql)
        ) {
            ps.setString(1,s.getName());
            ps.setInt(2,s.getAge());
            ps.setString(3,s.getCourse());
            ps.setInt(4,s.getId());
            return ps.executeUpdate()>0;
        } catch (SQLException e) {
            IO.println(e.getMessage());
        }
        return false;

    }

    @Override
    public boolean deleteStudent(int id) {
        String sql="delete from students where id=?";
        try(Connection conn=DbConnection.getConnection();
            PreparedStatement ps=conn.prepareStatement(sql)
        ) {
            ps.setInt(1,id);
            return ps.executeUpdate()>0;
        } catch (SQLException e) {
            IO.println(e.getMessage());
        }
        return false;

    }

    @Override
    public Student getStudentById(int id) {
        String sql="select * from students where id=?";
        try(Connection conn=DbConnection.getConnection();
            PreparedStatement ps=conn.prepareStatement(sql)
        ) {
            ps.setInt(1,id);
            ResultSet rs=ps.executeQuery();
            if(rs.next())
            {
                return new Student(rs.getInt("id"),rs.getString("name"),rs.getInt("age"),rs.getString("course"));
            }
        } catch (SQLException e) {
            IO.println(e.getMessage());
        }

        return null;

    }

    @Override
    public List<Student> getAllStudents() {
        List<Student> st=new ArrayList<>();
        String sql="select * from students";
        try(Connection conn=DbConnection.getConnection();
            Statement ps=conn.createStatement();
            ResultSet rs=ps.executeQuery(sql)

        ) {
            while(rs.next())
            {
                st.add(new Student(rs.getInt("id"),rs.getString("name"),rs.getInt("age"),rs.getString("course")));
            }
        } catch (SQLException e) {
            IO.println(e.getMessage());
        }

        return st;

    }

     */
}
