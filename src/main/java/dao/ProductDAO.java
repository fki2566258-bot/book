package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import bean.Product;
//		DAOクラスを継承する
public class ProductDAO extends DAO {
//		productrテーブルに関するメソッドを定義する
	public List<Product> search(String keyword) throws Exception {
		List<Product> list=new ArrayList<>();

		Connection con=getConnection();

		PreparedStatement st=con.prepareStatement(
			"select * from product where name like ?");
		st.setString(1, "%"+keyword+"%");
		ResultSet rs=st.executeQuery();

		while (rs.next()) {
			Product p=new Product();
			p.setId(rs.getInt("id"));
			p.setName(rs.getString("name"));
			p.setPrice(rs.getInt("price"));
			list.add(p);
		}

		st.close();
		con.close();

		return list;
	}

	public int insert(Product product) throws Exception {
		Connection con=getConnection();

		PreparedStatement st=con.prepareStatement(
			"insert into product(name, price) values(?, ?)");
		st.setString(1, product.getName());
		st.setInt(2, product.getPrice());
		int line=st.executeUpdate();

		st.close();
		con.close();
		return line;
	}
	
	public List<Product> search(String keyword, int minPrice, int maxPrice) throws Exception {
	    List<Product> list = new ArrayList<>();
	    Connection con = getConnection();

	    // 名前が一致し、かつ価格が範囲内にあるものを検索
	    PreparedStatement st = con.prepareStatement(
	        "select * from product where name like ? and price between ? and ?"
	    );
	    st.setString(1, "%" + keyword + "%");
	    st.setInt(2, minPrice);
	    st.setInt(3, maxPrice);
	    
	    ResultSet rs = st.executeQuery();

	    while (rs.next()) {
	        Product p = new Product();
	        p.setId(rs.getInt("id")); //
	        p.setName(rs.getString("name")); //
	        p.setPrice(rs.getInt("price")); //
	        list.add(p);
	    }

	    st.close();
	    con.close();
	    return list;
	}
	// ProductDAO.java に追加
	public Product searchById(int id) throws Exception {
	    Product p = null;
	    Connection con = getConnection();

	    // 指定されたIDの商品を1件だけ検索
	    PreparedStatement st = con.prepareStatement(
	        "select * from product where id = ?"
	    );
	    st.setInt(1, id);
	    ResultSet rs = st.executeQuery();

	    if (rs.next()) {
	        p = new Product();
	        p.setId(rs.getInt("id"));
	        p.setName(rs.getString("name"));
	        p.setPrice(rs.getInt("price"));
	    }

	    st.close();
	    con.close();

	    return p;
	}
}
