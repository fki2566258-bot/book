package chapter25;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class CartAllRemoveAction extends Action {
    public String execute(
        HttpServletRequest request, HttpServletResponse response
    ) throws Exception {

        HttpSession session = request.getSession();
        
        // セッションからカート（List<Item>）を完全に削除
        session.removeAttribute("cart");

        // 削除後、再びカート画面を表示する
        return "cart.jsp"; 
    }
}