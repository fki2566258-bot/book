package chapter25;

import java.util.ArrayList;
import java.util.List;

import bean.Item;
import bean.Product;
import dao.ProductDAO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class CartAddAction extends Action {

	@SuppressWarnings("unchecked")
	public String execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
	    HttpSession session = request.getSession();
	    int id = Integer.parseInt(request.getParameter("id"));

	    // カートを取得（なければ作成）
	    List<Item> cart = (List<Item>)session.getAttribute("cart");
	    if (cart == null) {
	        cart = new ArrayList<>();
	    }

	    // すでにカートに入っているかチェック
	    for (Item item : cart) {
	        if (item.getProduct().getId() == id) {
	            item.setCount(item.getCount() + 1); // 個数を増やす
	            return "cart.jsp"; 
	        }
	    }

	    // カートにないので新しく追加
	    ProductDAO dao = new ProductDAO();
	    Product p = dao.searchById(id);
	    
	    Item item = new Item();
	    item.setProduct(p);
	    item.setCount(1);
	    cart.add(item); // ここで List<Item> に Item を追加

	    session.setAttribute("cart", cart);
	    return "cart.jsp";
	}
}
